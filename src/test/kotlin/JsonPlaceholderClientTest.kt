package test

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import io.qameta.allure.Epic
import io.qameta.allure.Feature
import io.qameta.allure.Story
import io.qameta.allure.Description

@Serializable
data class Post(
    val userId: Int? = null,
    val id: Int? = null,
    val title: String? = null,
    val body: String? = null,
)

@Epic("Public APIs")
@Feature("JSONPlaceholder")
class JsonPlaceholderClientTest {
    private fun httpClient(): HttpClient = HttpClient(CIO) {
        install(ContentNegotiation) { json() }
    }

    @Test
    @Story("GET posts by id")
    @Description("Verify GET /posts/1 returns 200 and valid body")
    fun `GET posts 1 success`() = runBlocking {
        val client = httpClient()
        val response: HttpResponse = client.get("https://jsonplaceholder.typicode.com/posts/1")
        assertEquals(HttpStatusCode.OK, response.status)
        val post: Post = response.body()
        assertEquals(1, post.id)
        assertTrue(!post.title.isNullOrBlank())
        client.close()
    }

    @Test
    @Story("GET invalid resource")
    @Description("Verify GET /postz/1 returns 404")
    fun `GET invalid resource 404`() = runBlocking {
        val client = httpClient()
        val response: HttpResponse = client.get("https://jsonplaceholder.typicode.com/postz/1")
        assertEquals(HttpStatusCode.NotFound, response.status)
        client.close()
    }

    @Test
    @Story("POST create post")
    @Description("Verify POST /posts returns 201 and id present")
    fun `POST posts success`() = runBlocking {
        val client = httpClient()
        val response: HttpResponse = client.post("https://jsonplaceholder.typicode.com/posts") {
            contentType(ContentType.Application.Json)
            setBody(Post(title = "foo", body = "bar", userId = 1))
        }
        assertEquals(HttpStatusCode.Created, response.status)
        val post: Post = response.body()
        assertTrue((post.id ?: 0) > 0)
        client.close()
    }

    @Test
    @Story("POST invalid resource")
    @Description("Verify POST /postz returns 404")
    fun `POST invalid resource 404`() = runBlocking {
        val client = httpClient()
        val response: HttpResponse = client.post("https://jsonplaceholder.typicode.com/postz") {
            contentType(ContentType.Application.Json)
            setBody(Post(title = "foo"))
        }
        assertEquals(HttpStatusCode.NotFound, response.status)
        client.close()
    }

    @Test
    @Story("PUT update post")
    @Description("Verify PUT /posts/1 returns 200 and echoes id=1")
    fun `PUT posts 1 success`() = runBlocking {
        val client = httpClient()
        val response: HttpResponse = client.put("https://jsonplaceholder.typicode.com/posts/1") {
            contentType(ContentType.Application.Json)
            setBody(Post(id = 1, title = "updated", body = "content", userId = 1))
        }
        assertEquals(HttpStatusCode.OK, response.status)
        val post: Post = response.body()
        assertEquals(1, post.id)
        client.close()
    }

    @Test
    @Story("PUT invalid resource")
    @Description("Verify PUT /postz/1 returns 404")
    fun `PUT invalid resource 404`() = runBlocking {
        val client = httpClient()
        val response: HttpResponse = client.put("https://jsonplaceholder.typicode.com/postz/1") {
            contentType(ContentType.Application.Json)
            setBody(Post(id = 1))
        }
        assertEquals(HttpStatusCode.NotFound, response.status)
        client.close()
    }
}


