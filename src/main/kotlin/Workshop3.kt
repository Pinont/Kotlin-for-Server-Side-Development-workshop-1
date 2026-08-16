/**
 * Returns true when [id] is a valid Thai citizen ID format and checksum.
 */
fun validateCitizenId(id: String): Boolean {
    if (id.length != 13 || !id.all { it in '0'..'9' }) {
        return false
    }

    val weightedSum = id.take(12)
        .mapIndexed { index, character ->
            character.digitToInt() * (13 - index)
        }
        .sum()

    val expectedCheckDigit = (11 - (weightedSum % 11)) % 10
    return id.last().digitToInt() == expectedCheckDigit
}
