import java.util.Random
import java.util.Scanner
import kotlin.system.exitProcess

fun main() {
    val sc = Scanner(System.`in`)
    while (true) {
        println()
        println("Игры из игры Кальмара")
        println("Выбери игру:")
        println(" 1. Красный Зеленый")
        println(" 2. Перетягивание каната")
        println(" 3. Шарики")
        println(" 4. Стеклянный мост")
        println(" 0. Выйти")
        val a = readStr(sc)
        when (a) {
            "1" -> ig1(sc)
            "2" -> ig2(sc)
            "3" -> ig3(sc)
            "4" -> ig4(sc)
            "0" -> { println("Пока"); exitProcess(0) }
            else -> println("Не то вводишь.")
        }
    }
}

fun ig1(sc: Scanner) {
    println()
    println("Зеленый Красный")
    println("Нужно набрать 20 шагов. На GREEN можно идти, на RED нельзя двигаться.")
    var pos = 0
    val r = Random()
    var hod = 1
    while (true) {
        val x = r.nextInt(100)
        val svet = if (x < 60) "GREEN" else "RED"
        println()
        println("Ход $hod. Свет: $svet")

        if (svet == "GREEN") {
            print("Сколько шагов сделаешь (1..5): ")
            val s = readInt(sc, 1, 5)
            pos += s
            println("Ты идёшь на $s. Позиция: $pos / 20")
            if (pos >= 20) {
                println("Ты дошёл! Победа.")
                return
            }
        } else {
            println("RED: если нажмёшь Enter — стоишь. Если введёшь что-то — проиграешь.")
            print("-> ")
            val t = sc.nextLine()
            if (t != "") {
                println("Двигался на RED. Проигрыш.")
                return
            } else {
                println("Стоишь нормально.")
            }
        }

        hod++
        if (hod > 40) {
            println("Много ходов, время вышло. Проигрыш.")
            return
        }
    }
}

fun ig2(sc: Scanner) {
    println("3 раунда. Выбирай стратегию.")
    val r = Random()
    var ochki1 = 0
    var ochki2 = 0
    var st = 10
    for (i in 1..3) {
        println()
        println("Раунд $i. Твоя выносливость: $st")
        println("1 - Сила   2 - Тактика   3 - Координация")
        print("-> ")
        val a = readInt(sc, 1, 3)
        var sila = 0
        if (a == 1) {
            sila = 5 + r.nextInt(6)
            st -= 4
        } else if (a == 2) {
            sila = 3 + r.nextInt(5)
            st -= 2
        } else {
            sila = 2 + r.nextInt(4)
            st -= 1
        }
        if (st < 0) st = 0
        val en = 3 + r.nextInt(8)
        println("Твоя сила: $sila  |  Враг: $en")

        if (sila > en) { println("Раунд выиграл"); ochki1++ }
        else if (sila < en) { println("Раунд проиграл"); ochki2++ }
        else println("Ничья")
    }

    println()
    println("Счёт: $ochki1 : $ochki2")
    if (ochki1 > ochki2) println("Ты победил!")
    else println("Ты проиграл.")
}

fun ig3(sc: Scanner) {
    println("У тебя 10 шариков, если угадаешь 1 - нечет 2 - четные, получаешь ставку врага.")
    var s = 10
    val r = Random()
    while (s > 0) {
        println("У тебя $s шариков.")
        print("Ставь (1..5 или 0 чтобы выйти): ")
        val st = readInt(sc, 0, 5)
        if (st == 0) {
            println("Выход.")
            return
        }
        if (st > s) {
            println("У тебя столько нет.")
            continue
        }

        print("Угадай  1 нечёт 2 - чёт")
        val ug = readInt(sc, 1, 2)

        val bot = 1 + r.nextInt(5)
        val sum = st + bot
        val ch = (sum % 2 == 0)
        println("Ты: $st, Бот: $bot, Сумма $sum (${if (ch) "чет" else "нечет"})")

        val ugadal = (ug == 2 && ch) || (ug == 1 && !ch)

        if (ugadal) {
            println("Угадал! +$bot шариков.")
            s += bot
        } else {
            println("Не угадал, отдаёшь $st.")
            s -= st
        }

        if (s <= 0) {
            println("Шариков нет. Проигрыш.")
            return
        }
    }
}

fun ig4(sc: Scanner) {
    println("6 шагов. На каждом выбирай L или R.")
    sc.nextLine()
    val r = Random()
    val n = 6
    val arr = BooleanArray(n)
    for (i in 0 until n) arr[i] = r.nextBoolean()

    for (i in 0 until n) {
        println("Шаг ${i+1}. L или R?")
        var c = ""
        while (true) {
            print("-> ")
            c = sc.nextLine().trim().uppercase()
            if (c == "L" || c == "R") break
            println("Введите L или R")
        }
        val l = (c == "L")
        val ok = if (arr[i]) l else !l
        if (!ok) {
            println("Плитка разбилась. Проигрыш.")
            return
        } else {
            println("Безопасно, идём дальше.")
        }
    }
    println("Ты прошёл мост! Победа!")
}

fun readStr(sc: Scanner): String {
    var s: String? = null
    try { s = sc.nextLine() } catch (e: Exception) { s = "" }
    return s!!.trim()
}

fun readInt(sc: Scanner, mn: Int, mx: Int): Int {
    while (true) {
        val t = readStr(sc)
        try {
            val x = t.toInt()
            if (x in mn..mx) return x
            print("Нужно от $mn до $mx -> ")
        } catch (e: Exception) {
            print("Число надо -> ")
        }
    }
}
