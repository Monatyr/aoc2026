package util

import java.io.File
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse

class InputUtils {
    companion object {
        private fun getToken(): String =
            File(".env")
                .readLines()
                .filter { it.startsWith("SESSION_TOKEN") }
                .map { it -> it.split("=")[1] }
                .last()

        private fun fetchInput(day: Int, filepath: String): Boolean {
            val aocToken = getToken()
            val client = HttpClient.newHttpClient()
            val request = HttpRequest.newBuilder()
                .uri(URI.create("https://adventofcode.com/2026/day/$day/input"))
                .header("Cookie", "session=${aocToken}")
                .GET()
                .build()
            val response = client.send(request, HttpResponse.BodyHandlers.ofString())

            if (response.statusCode() != 200) {
                println("Error: ${response.statusCode()}")
                return false
            }

            saveToFile(response.body(), filepath)
            return true
        }

        private fun saveToFile(body: String, filepath: String) {
            File(filepath).writeText(body)
        }

        fun getInput(day: Int): List<String> {
            val filepath = "res/day${day}/input.txt"
            if (!File(filepath).exists()) {
                if (!fetchInput(day, filepath)) {
                    return emptyList()
                }
            }
            return File(filepath).readLines()
        }
    }
}