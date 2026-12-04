import kotlinx.coroutines.*

suspend fun fetchUserProfile(userId: String): String {
    delay(1000)
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(800)
    return listOf("Post 1", "Post 2", "Post 3")
}

fun main() = runBlocking {
    val startTime = System.currentTimeMillis()

    val profile = async { fetchUserProfile("u-1") }
    val posts = async { fetchUserPosts("u-1") }

    println(profile.await())
    println("Posts: ${posts.await()}")

    val endTime = System.currentTimeMillis()
    println("Waktu: ${endTime - startTime}ms")
}
