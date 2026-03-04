package ca.stlpath.api.helloworld.impl

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class HelloWorldServiceImplTests {
    private val svc = HelloWorldServiceImpl()

    @Test
    fun `getHelloWorld returns Hello, World!`() {
        val result = svc.getHelloWorld()

        Assertions.assertEquals("Hello, World!", result)
    }

    @Test
    fun `getHelloName returns Hello, name!`() {
        val name = "Bob"
        val result = svc.getHelloName(name)

        Assertions.assertEquals("Hello, Bob!", result)
    }

    @Test
    fun `getHelloName handles empty name`() {
        val result = svc.getHelloName("")

        Assertions.assertEquals("Hello, !", result)
    }
}
