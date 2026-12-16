package q1

class BankAccount(val accountID: String, var balance: Double) {

    fun money(x: Double): String {
        if (x % 1.0 == 0.0) {
            return x.toInt().toString()
        }
        return x.toString()
    }

    constructor() : this("Unknown", 0.0)

    fun deposit(amount: Double) {
        balance = balance + amount
        println("Deposited ${money(amount)} -> New balance: ${money(balance)}")
    }

    fun withdraw(amount: Double) {
        if (amount <= balance) {
            balance = balance - amount
            println("Withdrew ${money(amount)} -> New balance: ${money(balance)}")
        } else {
            println("Error: Insufficient balance to withdraw ${money(amount)}")
        }
    }
}


fun main(){
    val account = BankAccount("ACC-101", 1000.0)
    println("Account ${account.accountID} created with balance: ${account.money(account.balance)}")
    account.deposit(500.0)
    account.withdraw(400.0)
    account.withdraw(2000.0)
}