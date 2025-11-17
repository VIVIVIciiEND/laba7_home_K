open class Transport (
    val name : String,
    val speed : Int,
    val capacity: Int
){
    fun describe(){
        println("$name , $speed , $capacity }")
    }
    open fun move(){
        println("$name движется ")
    }
    open fun specialAbility(){
        println("$name")
    }
}
