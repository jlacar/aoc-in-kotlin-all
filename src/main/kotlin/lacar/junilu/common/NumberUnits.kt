package lacar.junilu.common

// Extension functions to append units to numbers

fun Int.units(singularForm: String, pluralForm: String = "+s") =
    when (this) {
        1 -> "$this $singularForm"
        else -> "$this ${pluralize(singularForm, pluralForm)}"
    }

fun Long.units(singularForm: String, pluralForm: String = "+s") =
    when (this) {
        1L -> "$this $singularForm"
        else -> "$this ${pluralize(singularForm, pluralForm)}"
    }

private fun pluralize(singularForm: String, pluralForm: String) =
    when {
        pluralForm == "*" -> singularForm
        pluralForm.startsWith("+") -> "${singularForm}${pluralForm.drop(1)}"
        pluralForm.startsWith("-") -> "${singularForm.dropLast(1)}${pluralForm.drop(1)}"
        else -> pluralForm
    }
