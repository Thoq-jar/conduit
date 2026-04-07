package dev.thoq.conduit

import kotlin.test.Test
import kotlin.test.assertEquals

class PipeTest {

    @Test
    fun `test basic string transformation`() {
        val result = "  conduit  " `~` { it.trim() } `~` { it.uppercase() }
        assertEquals("CONDUIT", result)
    }

    @Test
    fun `test type transformation from string to int`() {
        val result = "123" `~` { it.toInt() } `~` { it * 2 }
        assertEquals(246, result)
    }

    @Test
    fun `test piping with function references`() {
        fun addExclamation(s: String) = "$s!"

        val result = "hello" `~` ::addExclamation `~` ::addExclamation
        assertEquals("hello!!", result)
    }

    @Test
    fun `test piping into multi-argument functions`() {
        fun multiply(a: Int, b: Int) = a * b

        val result = 10 `~` { multiply(it, 5) }
        assertEquals(50, result)
    }
}
