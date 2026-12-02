package demo.rare

/** Kotlin's own singleton: an `object`. Look for: `@Singleton`, as the object has state; a stateless one is a `@UtilityClass`. */
object Clock {
    private var ticks = 0L

    fun tick(): Long = ++ticks
}
