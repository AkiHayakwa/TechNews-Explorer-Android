package com.hao.technews.domain.model

import java.time.Instant

/**
 * Quan hệ follow giữa hai người dùng.
 *
 * [followerId] là người đang follow. [followingId] là người được follow (Contributor/tác giả).
 *
 * Khi tác giả publish bài mới, hệ thống thông báo cho tất cả follower.
 */
data class UserFollow(
        val id: FollowId,
        val followerId: UserId,
        val followingId: UserId,
        val followedAt: Instant,
)
