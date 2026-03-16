import java.util.Scanner

//fun main(){
//    val input = Scanner(System.`in`)
//    val texnika1 = Technologyy()
//
//
//    texnika1.name = "TV"
//    texnika1.company = "Fara"
//    texnika1.price = 10000.0
//
//    texnika1.turnof()
//
//
//    val texnika2 = Technologyy()
//    texnika2.name = "Fridge"
//    texnika2.company = "LG"
//    texnika2.price = 1000.0
//
//
//    val texnika3 = Technologyy()
//    texnika3.name = "Fridge"
//    texnika3.company = "LG"
//    texnika3.price = 1000.0
//
//
//    val texnika4 = Technologyy()
//    texnika4.name = "Phone"
//    texnika4.company = "LG"
//    texnika4.price = 450.0
//
//
//    val texnika5 = Technologyy()
//    texnika5.name = "Konditsaner"
//    texnika5.company = "Shivaki"
//    texnika5.price = 500.0
//
//    val products = mutableListOf(texnika1, texnika2, texnika3, texnika4, texnika5)
//
//    println("Welcome to our love store")
//    while (true){
//        println("Select option")
//        println("1. Show products")
//        println("2. Search")
//        println("3. Stop")
//
//        val option = input.nextInt()
//
//
//        when(option) {
//            1 -> {
//                for (produktt in products){
//                    println("${produktt.name}, ${produktt.company}")
//                }
//            }
//            2 -> {
//                println("1. Search by name")
//                println("2. Search by brand")
//                val option2 = input.nextInt()
//                when(option2){
//                    1 -> {
//                        val Search = input.next()
//                        val searchList = products.filter {
//                            it.name.lowercase().contains(other = Search.lowercase())
//                        }
//                        ShowList(searchList)
////                        val SearchList = mutableListOf<Technologyy>()
////
////                        for (p in products){
////                            if (p.name.lowercase().contains(Search)){
////                                SearchList.add(p)
////                            }
////                        }
////                        ShowList(products = SearchList)
//                    }
//                    2 -> {
//                        val Search2 = input.next()
//                        val searchList = products.filter {
//                            it.company.lowercase().contains(other = Search2.lowercase())
//                        }
//                        ShowList(searchList)
//                    }
//
//                    else -> {
//
//                    }
//                }
//            }
//            else -> return
//        }
//    }
//}
//
//fun ShowList(products: List<Technologyy>){
//    for (produktt in products){
//        println("${produktt.name}, ${produktt.company}")
//    }
//
//}
//
//
