package dev.thoq.conduit

/**
 * The Pipe Operator.
 *
 * Facilitates a functional, left-to-right data flow by passing the value on the
 * left-hand side as the sole argument to the transformation function on the
 * right-hand side.
 *
 * This operator is designed to eliminate deeply nested function calls and
 * improve code readability, mimicking the `|>` operator found in languages
 * like Elixir, F#, or the proposed Pipe Operator in JavaScript.
 *
 * ### Example Usage:
 * ```kotlin
 * val result = "hello" `~` ::addExclamation `~` ::addExclamation
 * // result: "hello!!"
 * ```
 *
 * ### Multi-argument functions:
 * To pipe into a function with multiple arguments, use a lambda to specify the position:
 * ```kotlin
 * fun multiply(a: Int, b: Int) = a * b
 * * val result = 10 `~` { multiply(it, 5) }
 * // math: 50
 * ```
 *
 * @param T The type of the receiver/input value.
 * @param R The type of the result returned by the transformation [block].
 * @param block A lambda or function reference that processes the value of type [T].
 * @return The result of applying [block] to the receiver.
 */
infix fun <T, R> T.`~`(block: (T) -> R): R = block(this)
