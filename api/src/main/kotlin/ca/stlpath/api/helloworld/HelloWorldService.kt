package ca.stlpath.api.helloworld

interface HelloWorldService {
    fun getHelloWorld(): String

    fun getHelloName(name: String): String
}
