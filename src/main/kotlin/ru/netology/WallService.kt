package ru.netology

object WallService {
    private var posts = emptyArray<Post>()
    private var comments = emptyArray<Comment>()
    private var nextPostId = 1

    fun add(post: Post): Post {
        val newPost = post.copy(id = nextPostId++)
        posts += newPost
        return newPost
    }

    fun update(post: Post): Boolean {
        for (index in posts.indices) {
            if (posts[index].id == post.id) {
                posts[index] = post.copy()
                return true
            }
        }
        return false
    }

    fun createComment(postId: Int, comment: Comment): Comment {
        val postExists = posts.any { it.id == postId }

        if (!postExists) {
            throw PostNotFoundException(
                "Невозможно добавить комментарий: пост с id $postId не найден"
            )
        }

        comments += comment
        return comment
    }

    fun clear() {
        posts = emptyArray()
        comments = emptyArray()
        nextPostId = 1
    }
}