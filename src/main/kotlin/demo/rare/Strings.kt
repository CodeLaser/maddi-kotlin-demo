package demo.rare

/**
 * Extension functions on [String], compiled into the facade class `StringsKt`: the shape `@ExtensionClass`
 * describes. Look for: `@NotModified` on the functions. The analyzer computes `@ExtensionClass(of=String.class)` on
 * `StringsKt`, but the facade has no declaration in the source to show it on.
 */
fun String.reversed2(): String = StringBuilder(this).reverse().toString()

fun String.isPalindrome(): Boolean = this == reversed2()

fun String.twice(): String = this + this
