import kotlinx.coroutines.*
import java.util.Scanner


suspend fun main() = coroutineScope {
    val scanner = Scanner(System.`in`)
    val calls = arrayOfNulls<PhoneCall>(3)

    println("\nВВЕДИТЕ ДАННЫЕ ДЛЯ 3 ЗВОНКОВ:\n")

    for (i in 0..2) {
        println("ЗВОНОК ${i + 1}")

        print("Номер телефона: ")
        val phone = scanner.nextLine()

        print("Дата (ГГГГ-ММ-ДД): ")
        val date = scanner.nextLine()

        print("Длительность (сек): ")
        val duration = scanner.nextInt()

        print("Код города: ")
        val code = scanner.nextInt()
        scanner.nextLine() // очистка буфера

        calls[i] = PhoneCall(phone, date, duration, code)
        println("Звонок добавлен\n")
    }

    println("\n" + "═".repeat(50))
    println("ВЫВОД ИНФОРМАЦИИ О ЗВОНКАХ (задержка 2 сек)")
    println("═".repeat(50))

    for (call in calls) {
        call?.displayInfo()
        println("Задержка 2 секунды...")
        Thread.sleep(2000) // задержка 2 секунды
    }

    println("\n" + "═".repeat(50))
    print("Сколько раз запустить обработку каждого звонка? ")
    val repeatCount = scanner.nextInt()

    if (repeatCount <= 0) {
        println("Количество запусков должно быть положительным. Установлено значение 1")
    }
    val actualRepeatCount = if (repeatCount > 0) repeatCount else 1

    println("\n" + "═".repeat(50))
    println("ОБРАБОТКА ЗВОНКОВ (сопрограммы)")
    println("═".repeat(50))
    println("Количество запусков: $actualRepeatCount\n")

    val jobs = mutableListOf<Job>()

    repeat(actualRepeatCount) { iteration ->
        println("--- Запуск #${iteration + 1} ---")
        for (call in calls) {
            val job = launch {
                call?.processCall()
            }
            jobs.add(job)
        }
        println()
    }
    jobs.joinAll()

    println("\n" + "═".repeat(50))
    println("ИТОГОВАЯ СТАТИСТИКА")
    println("═".repeat(50))

    var totalCost = 0.0
    var totalWithTax = 0.0

    calls.forEachIndexed { index, call ->
        call?.let {
            println("\nЗвонок ${index + 1}:")
            println(" Номер: ${it.phoneNumber}")
            println(" Длительность: ${it.duration} сек")
            println(" Стоимость: ${it.getCoat()} руб")
            println(" С НДС: ${it.nalog()} руб")
            totalCost += it.getCoat()
            totalWithTax += it.nalog()
        }
    }

    println("\n" + "-".repeat(30))
    println("ОБЩАЯ СУММА:")
    println(" Без НДС: ${String.format("%.2f", totalCost)} руб")
    println(" С НДС: ${String.format("%.2f", totalWithTax)} руб")
    println(" НДС: ${String.format("%.2f", totalWithTax - totalCost)} руб")

    println("\nПРОГРАММА ЗАВЕРШЕНА ✨")
    println("Нажмите Enter для выхода...")
    scanner.nextLine()
    scanner.nextLine()
}