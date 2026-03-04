package ca.stlpath.api

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class StlpathApiApplication

fun main(args: Array<String>) {
	runApplication<StlpathApiApplication>(*args)
}
