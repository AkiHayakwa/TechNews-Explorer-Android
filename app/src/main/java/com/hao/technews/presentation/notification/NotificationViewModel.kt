package com.hao.technews.presentation.notification

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hao.technews.data.local.dao.NotificationDao
import com.hao.technews.data.local.entity.NotificationEntity
import com.hao.technews.domain.model.Notification
import com.hao.technews.domain.model.NotificationType
import com.hao.technews.domain.model.UserId
import java.time.Instant
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotificationViewModel(
        private val currentUserId: UserId,
        private val notificationDao: NotificationDao,
) : ViewModel() {

    /** Tất cả thông báo – mới nhất trước, tự cập nhật */
    val notifications: StateFlow<List<Notification>> =
            notificationDao
                    .observeByUser(currentUserId)
                    .map { list -> list.map { it.toDomain() } }
                    .stateIn(
                            scope = viewModelScope,
                            started = SharingStarted.WhileSubscribed(5_000),
                            initialValue = emptyList(),
                    )

    /** Số thông báo chưa đọc – dùng cho badge */
    val unreadCount: StateFlow<Int> =
            notificationDao
                    .observeUnreadCount(currentUserId)
                    .stateIn(
                            scope = viewModelScope,
                            started = SharingStarted.WhileSubscribed(5_000),
                            initialValue = 0,
                    )

    fun onMarkAsRead(notificationId: String) {
        viewModelScope.launch {
            notificationDao.markAsRead(notificationId, Instant.now().toEpochMilli())
        }
    }

    fun onMarkAllAsRead() {
        viewModelScope.launch {
            notificationDao.markAllAsRead(currentUserId, Instant.now().toEpochMilli())
        }
    }

    fun onDelete(notificationId: String) {
        viewModelScope.launch { notificationDao.deleteById(notificationId) }
    }

    // ── Mapper nội bộ ────────────────────────────────────────────────────────

    private fun NotificationEntity.toDomain(): Notification =
            Notification(
                    id = id,
                    recipientUserId = recipientUserId,
                    type = NotificationType.valueOf(type),
                    title = title,
                    body = body,
                    targetEntityId = targetEntityId,
                    isRead = isRead,
                    createdAt = Instant.ofEpochMilli(createdAt),
                    readAt = readAt?.let { Instant.ofEpochMilli(it) },
            )
}
