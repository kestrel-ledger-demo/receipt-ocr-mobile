package ca.kestrel.ocr

// Low-end phone subset (Phone E, Phone F: 310 receipts) of the held-out phone test set, scored sharp vs blurry
// captures separately so blur and the model can be told apart.
val LOW_END_PHONES = setOf("Phone E", "Phone F")

fun lowEndSubset(all: List<Receipt>) = all.filter { it.phone in LOW_END_PHONES }

fun byCapture(rs: List<Receipt>) = rs.groupBy { if (it.blurScore > 0.4) "blurry" else "sharp" }
