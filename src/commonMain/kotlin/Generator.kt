package com.waitaminute.security

import kotlin.random.Random

object PasswordGenerator {
    private val upper = "ABCDEFGHJKLMNPQRSTUVWXYZ"
    private val lower = "abcdefghijkmnopqrstuvwxyz"
    private val digits = "23456789"
    private val symbols = "!@#$%^&*()-_=+"
    private val allChars = upper + lower + digits + symbols

    fun generate(length: Int = 18): String {
        return (1..length)
            .map { allChars[Random.nextInt(allChars.length)] }
            .shuffled()
            .joinToString("")
    }
}
