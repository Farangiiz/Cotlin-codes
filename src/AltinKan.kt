//open class Golden{
//    private var owner: String = "Farangiz Artiqbayeva"
//    var gold: Double = 10.5
//
//    fun makingRing(){
//        println("We are making rings")
//    }
//}
//
//class Cartier: Golden(){
//    fun MakingEarring(){
//        println("We are making earrings")
//    }
//}
//
//fun main(){
//    val g = Golden()
//    val c = Cartier()
//    c.MakingEarring()
//}


//abstract class Animal(){
//    abstract fun makingSound()
//}
//
//class Bird: Animal(){
//    override fun makingSound(){
//        println("Chip Chip")
//    }
//}
//
//class dog: Animal(){
//    override fun makingSound() {
//        println("Woof Woof")
//    }
//}


/*open class Terek {
    var name: String = "Tut"

   open fun Japiraqlaydi() {
        println("$name Japiraq shigaradi ham miywe berdi")
    }
}

class Shinar: Terek(){
    override fun Japiraqlaydi() {
        println("$name japiraq shig'aradi")
    }
}

fun main() {
    val terek = Shinar()
    terek.name = "Shinar"
    terek.Japiraqlaydi()
}

 */


data class Uy(val mebel: String){

    class Kvartira(var mebel: String){

    }
    fun main() {
      val shakhsanemUyi = Uy(mebel = "")
        shakhsanemUyi.mebel = "televizor"

    }
}






