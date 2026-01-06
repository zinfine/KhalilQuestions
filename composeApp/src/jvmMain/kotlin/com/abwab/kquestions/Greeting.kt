package com.abwab.kquestions

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Selam, ${platform.name}!"
    }
}