package com.secondbrain.inboxservice

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class InboxServiceApplication

fun main(args: Array<String>) {
    runApplication<InboxServiceApplication>(args = args)
}