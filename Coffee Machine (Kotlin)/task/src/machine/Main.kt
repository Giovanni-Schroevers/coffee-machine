package machine

import java.util.Locale

enum class Command(val value: String) {
    BUY("buy"),
    FILL("fill"),
    TAKE("take"),
    REMAINING("remaining"),
    EXIT("exit");

    companion object {
        private val byValue = entries.associateBy { it.value.lowercase(Locale.ROOT) }

        fun fromValue(input: String): Command? =
            byValue[input.trim().lowercase(Locale.ROOT)]
    }

}

class CoffeeMachine(
    var money: Int = 550,
    var water: Int = 400,
    var milk: Int = 540,
    var beans: Int = 120,
    var cups: Int = 9
) {

    fun showStatus() {
        println("The coffee machine has:")
        println("$water ml of water")
        println("$milk ml of milk")
        println("$beans g of coffee beans")
        println("$cups disposable cups")
        println("$$money of money")
    }

    fun makeCoffee(money: Int, water: Int = 0, milk: Int = 0, beans: Int = 0) {
        val resources = listOf(
            "water" to this.water - water,
            "milk" to this.milk - milk,
            "beans" to this.beans - beans,
            "cups" to this.cups - 1
        )

        val lacking = resources.filter { it.second < 0 }.map { it.first }

        if (lacking.isNotEmpty()) {
            println("Sorry, not enough ${lacking.joinToString(", ")}!")
            return
        }

        println("I have enough resources, making you a coffee!")
        this.water -= water
        this.milk -= milk
        this.beans -= beans
        this.cups--
        this.money += money
    }

    fun buy() {
        println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino:")
        when(readln()) {
            "1" -> makeCoffee(money = 4, water = 250, beans = 16)
            "2" -> makeCoffee(money = 7, water = 350, milk = 75, beans = 20)
            "3" -> makeCoffee(money = 6, water = 200, milk = 100, beans = 12)
            "back" -> return
            else -> println("Invalid input")
        }
    }
    fun fill() {
        println("Write how many ml of water you want to add:")
        this.water += readln().toInt()
        println("Write how many ml of milk you want to add:")
        this.milk += readln().toInt()
        println("Write how many grams of coffee beans you want to add:")
        this.beans += readln().toInt()
        println("Write how many disposable cups you want to add:")
        this.cups += readln().toInt()
    }

    fun take() {
        println("I gave you $${this.money}")
        this.money = 0
    }

    fun takeCommand(input: String) {
        println("Write action (buy, fill, take):")
        val command: Command? = Command.fromValue(input)
        println()
        when (command) {
            Command.BUY -> buy()
            Command.FILL -> fill()
            Command.TAKE -> take()
            Command.REMAINING -> showStatus()
            Command.EXIT -> return
            else -> println("Unknown command")
        }
        println()
        takeCommand(readln())
    }
}

fun main() {
    val machine = CoffeeMachine()
    machine.takeCommand(readln())
}
