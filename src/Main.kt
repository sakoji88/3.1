fun main() {
    println("=== Задача 1: Подсчет различных цифр в двумерном массиве ===\n")

    try {
        print("Введите количество строк: ")
        val rows = readLine()?.toIntOrNull()
            ?: throw IllegalArgumentException("Некорректное количество строк")

        print("Введите количество столбцов: ")
        val cols = readLine()?.toIntOrNull()
            ?: throw IllegalArgumentException("Некорректное количество столбцов")

        if (rows <= 0 || cols <= 0) {
            throw IllegalArgumentException("Количество строк и столбцов должно быть больше 0")
        }

        val matrix = Array(rows) { IntArray(cols) }
        val allDigits = mutableSetOf<Char>()

        println("\nВводите трехзначные числа:")
        for (i in 0 until rows) {
            for (j in 0 until cols) {
                print("Элемент [$i][$j]: ")
                val num = readLine()?.toIntOrNull()
                    ?: throw IllegalArgumentException("Некорректное число")

                if (num !in 100..999 && num !in -999..-100) {
                    throw IllegalArgumentException("Число должно быть трехзначным (от 100 до 999 или от -999 до -100)")
                }

                matrix[i][j] = num
                // Добавляем все цифры числа в множество
                num.toString().filter { it.isDigit() }.forEach { allDigits.add(it) }
            }
        }

        // Вывод массива
        println("\nПолученный массив:")
        for (row in matrix) {
            println(row.joinToString("   ") { it.toString().padStart(4) })
        }

        println("\nВ массиве использовано ${allDigits.size} различных цифр")
        println("Цифры: ${allDigits.sorted().joinToString(", ")}")

    } catch (e: Exception) {
        println("Ошибка: ${e.message}")
    }
}