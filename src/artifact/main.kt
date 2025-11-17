package artifact

fun main(){
    val weapon = Weapon("меч",50,"Epic" , "огненный " , true)
    weapon.describe()
    println(weapon.use())
}