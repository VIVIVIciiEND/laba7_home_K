package artifact

class Weapon(
    name: String,
    power : Int,
    rarity : String,
    val damageTipe : String,
    val isTwoHanded : Boolean
) : MagicItem(name,power,rarity){
    override fun describe(){
        println("$name , $power , $rarity, $damageTipe , $isTwoHanded")
    }
    override fun use(): String{
        return "Наносит $damageTipe урон силой $power"
    }
}