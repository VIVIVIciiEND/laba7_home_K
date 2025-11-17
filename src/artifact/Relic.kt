package artifact

class Relic (
    name: String,
    power : Int,
    rarity : String,
    val origin : String,
    var charges: Int
) : MagicItem(name,power,rarity){
    override fun describe(){
        println("$name , $power , $rarity, $origin")
    }
    override fun use(): String {
       charges-=1
        return "$charges"
    }
}