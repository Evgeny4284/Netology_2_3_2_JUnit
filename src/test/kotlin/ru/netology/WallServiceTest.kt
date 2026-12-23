package ru.netology

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class WallServiceTest {

    @Before
    fun setUp() {
        WallService.clear()
    }

    @Test
    fun createComment_shouldAddCommentToExistingPost() {
        val post = WallService.add(
            Post(text = "Пост для комментирования")
        )
        val comment = Comment(
            fromId = 1,
            date = 1_700_000_000,
            text = "Тестовый комментарий"
        )

        val result = WallService.createComment(post.id, comment)

        assertEquals(comment, result)
    }

    @Test(expected = PostNotFoundException::class)
    fun createComment_shouldThrowForNonExistingPost() {
        WallService.createComment(
            postId = 999,
            comment = Comment(text = "Комментарий к несуществующему посту")
        )
    }
}