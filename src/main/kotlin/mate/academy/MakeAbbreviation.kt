package mate.academy

fun makeAbbr(source: String) : String {
    return source.split(" ").map { i -> i.firstOrNull()?.uppercaseChar() }.joinToString("")
}
