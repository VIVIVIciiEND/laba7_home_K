package artifact

open class MagicItem(
    val name: String,
    val power : Int,
    val rarity : String
){
    open  fun describe(){
        println("$name , $power , $rarity ")
    }
    open fun use(): String{
        return ""
    }
}
