abstract class Bankaccount (val accountname:String, hpbalance:Double ){
    private var balance =hpbalance
    fun diposit (diposite_amount: Double) {
        if (diposite_amount > 0) {
            balance = balance + diposite_amount
            println("$diposite_amount is deposit to $accountname")
        } else {
            println("Invalid Balance")
        }
    }
    fun withdraw ( withdaw_amount: Double){
        if (withdaw_amount<balance && withdaw_amount>0){
            balance=balance-withdaw_amount
            println("$withdaw_amount is withdawn from $accountname")
        }else{
            println("Insuficient Balance")
        }

    }
    fun showBalance():Double{
        return balance
    }

    abstract fun calculateInterest(): Double
}
class SavingAccount(val accountName : String, hpbalance : Double):Bankaccount(accountName,hpbalance){
    override fun calculateInterest(): Double {
        var interest:Double = 0.02
        interest =showBalance()*interest
        return interest

    }

}
class currentAccount(val accountName: String, hpbalance: Double):Bankaccount(accountName,hpbalance) {
    override fun calculateInterest(): Double {
        var interest: Double = 0.07
        interest = showBalance() * interest
        return interest
    }
}
fun main(){
    val mm =SavingAccount("1212121 mazad",10000.0)
    val hh =SavingAccount("2323232 hasib",10100.0)
    mm.withdraw(0.0)
    mm.diposit(10032.0)
    mm.showBalance()
    hh.withdraw(0.0)
    hh.diposit(10032.0)
    hh.showBalance()
    print(hh.calculateInterest())
}