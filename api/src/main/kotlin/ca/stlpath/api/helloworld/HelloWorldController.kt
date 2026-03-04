package ca.stlpath.api.helloworld

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/hello")
class HelloWorldController(private val svc: HelloWorldService) {

    @GetMapping("world")
    fun helloWorld(): String = svc.getHelloWorld()

    @GetMapping("{name}")
    fun helloName(@PathVariable name: String): String = svc.getHelloName(name)
}
