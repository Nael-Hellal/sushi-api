package org.ldv.sushiapp

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SushiAppApplication

fun main(args: Array<String>) {
    runApplication<SushiAppApplication>(*args)
}
