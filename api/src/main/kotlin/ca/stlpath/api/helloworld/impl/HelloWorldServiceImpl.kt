package ca.stlpath.api.helloworld.impl;

import ca.stlpath.api.helloworld.HelloWorldService
import org.springframework.stereotype.Service

@Service
class HelloWorldServiceImpl : HelloWorldService {
    override fun getHelloWorld(): String = "Hello, World!"

    override fun getHelloName(name: String): String = "Hello, $name!"
}

