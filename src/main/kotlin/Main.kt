fun calculateCommission(cardType: String = "Мир", monthlyTotal: Double = 0.0, amount: Double): String {
    if (amount > 150000) {
        return "Ошибка: превышен суточный лимит (150000 руб.)"
    }
    if (monthlyTotal + amount > 600000) {
        return "Ошибка: превышен месячный лимит (600000 руб.)"
    }
    val commission = when (cardType) {
        "Мир" -> 0.0
        "Visa" -> {
            val visacom = amount * 0.0075
            if (visacom < 35) 35.0 else visacom
        }
        "Mastercard" -> {
            val total = monthlyTotal + amount
            if (total <= 75000) 0.0
            else (total - 75000) * 0.006 + 20
        }

        else -> 0.0  // на случай неверного типа карты
    }

    return "Комиссия: ${commission} руб. Итого к списанию: ${commission} руб."
}

fun main() {
    // Примеры вызовов
    println(calculateCommission("Мир", 0.0, 100000.0))
    println(calculateCommission("Visa", 0.0, 50000.0))
    println(calculateCommission("Mastercard", 70000.0, 10000.0))
    println(calculateCommission("Mastercard", 70000.0, 20000.0))
    println(calculateCommission("Visa", 0.0, 1000.0))
    println(calculateCommission("Мир", 0.0, 200000.0))
    println(calculateCommission("Mastercard", 590000.0, 20000.0))
}
