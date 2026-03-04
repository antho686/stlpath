package ca.stlpath.api.helloworld

import ca.stlpath.api.helloworld.impl.HelloWorldServiceImpl
import org.junit.jupiter.api.Test

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest
import org.springframework.context.annotation.Import
import org.springframework.test.web.reactive.server.WebTestClient

@WebFluxTest(HelloWorldController::class)
@Import(HelloWorldServiceImpl::class)
class HelloWorldControllerTests {
    @Autowired
    lateinit var webTestClient: WebTestClient

    @Test
    fun `GET hello world returns Hello, World!`() {
        webTestClient.get()
            .uri("/hello/world")
            .exchange()
            .expectStatus().isOk
            .expectBody(String::class.java)
            .isEqualTo("Hello, World!")
    }

    @Test
    fun `GET hello name returns Hello, name!`() {
        val name = "Alice"
        webTestClient.get()
            .uri("/hello/$name")
            .exchange()
            .expectStatus().isOk
            .expectBody(String::class.java)
            .isEqualTo("Hello, $name!")
    }
}
