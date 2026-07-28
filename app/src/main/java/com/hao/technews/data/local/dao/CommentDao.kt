package com.hao.technews.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.hao.technews.data.local.entity.CommentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CommentDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(comment: CommentEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(comments: List<CommentEntity>)

    @Query("SELECT * FROM comments WHERE id = :id") suspend fun getById(id: String): CommentEntity?

    /** Top-level comments (không phải reply) của một bài viết. */
    @Query(
            """
        SELECT * FROM comments 
        WHERE article_id = :articleId AND parent_comment_id IS NULL AND is_deleted = 0
        ORDER BY created_at ASC
    """
    )
    fun observeTopLevel(articleId: String): Flow<List<CommentEntity>>

    /** Replies của một comment cha. */
    @Query(
            """
        SELECT * FROM comments 
        WHERE parent_comment_id = :parentId AND is_deleted = 0
        ORDER BY created_at ASC
    """
    )
    fun observeReplies(parentId: String): Flow<List<CommentEntity>>

    /** Soft delete – không xóa hẳn để giữ thread. */
    @Query(
            """
        UPDATE comments 
        SET is_deleted = 1, deleted_at = :deletedAt, content = '[Đã xóa]'
        WHERE id = :commentId
    """
    )
    suspend fun softDelete(commentId: String, deletedAt: Long)

    /** Hard delete – dùng khi cần xóa toàn bộ (mod/admin). */
    @Query("DELETE FROM comments WHERE id = :commentId") suspend fun hardDelete(commentId: String)

    @Query("UPDATE comments SET like_count = like_count + :delta WHERE id = :commentId")
    suspend fun updateLikeCount(commentId: String, delta: Int)

    @Query("DELETE FROM comments WHERE article_id = :articleId")
    suspend fun deleteAllByArticle(articleId: String)
}
