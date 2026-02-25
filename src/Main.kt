import javax.naming.Reference

//ejercicio notificaciones kotlin
/*
fun main() {
    val morningNotification = 51
    val eveningNotification = 130

    printNotificationSummary(morningNotification)
    printNotificationSummary(eveningNotification)
}
fun printNotificationSummary(numberOfmessages: Int) {
    if (numberOfmessages < 100) {
        println("you have $numberOfmessages notifications.")
    }else {
        println("you phone is blowing up! you have 99+ notification.")
}
}
========================================================================================================================
========================================================================================================================

 */
//ejercicio entradas de cine
/*
fun main () {
    val child = 5
    val adult = 28
    val senior = 87

    val isMonday = true

    println("the movie price for a person aged $child is \$${ticketPrice(child, isMonday)}")
    println("the movie price for a person aged $adult is \$${ticketPrice(adult, isMonday)}")
    println("the movie price for a person aged $senior is \$${ticketPrice(senior, isMonday)}")
}
fun ticketPrice(age: Int, isMonday: Boolean): Int {
    if (age >0 && age <=12 ){
        return (15)
    }
    else if (age >= 13 && age <= 60 ){
        if (isMonday){
            return 25
        }else {
            return 30
        }
    }
    else if (age >= 61 && age <= 100 ){
        return 20
    }
    else {
        return -1
    }
}
========================================================================================================================
========================================================================================================================
 */
//ejercicio convertor de temperatura
/*
fun main () {
    // celsius a fahrenheit
    prinFinalTemperatura(
        27.0 ,
        "celsius",
        "fahrenheit"
    ) {
        celsius -> (9.0 / 5.0) * celsius + 32.0
    }
    //kelvin a celsius
    prinFinalTemperatura(
        350.0 ,
        "kelvin",
        "celsius"
    ){
        kelvin -> kelvin - 273.15
    }
    // fahrenheit a kelvin
    prinFinalTemperatura(
        10.0,
        "fahrenheit",
        "kelvin"
    ){
        fahrenheit ->

        5.0/ 9.0 * (fahrenheit - 32) + 273.15
    }
}
fun prinFinalTemperatura(
    initialMeasurement : Double,
    initialUnit : String ,
    finalUnit :String ,
    conversionFormula : (Double) -> Double){
    val finalMeasurement = String.format("%.2f", conversionFormula(initialMeasurement))
    println("$initialMeasurement degrees $initialUnit is $finalMeasurement degrees $finalUnit")
}
========================================================================================================================
========================================================================================================================
 */
// app music
/*
fun main(){
    //descripcion
    val song1 = Song("Everything I Wanted", "Billie Eilish ",2019, 50000)
    println("¿es popular? ${song1.esPopular}")

     song1.printDescripcion()
}
class Song(
    //propiedades
    val titulo: String,
    val artista: String,
    val añoPublicaion: Int,
    val reproducciones: Int
){
    //propiedad para saber si es popular
    val esPopular : Boolean
        get() = reproducciones >= 1000
    // metodo para imprimir descripcion
    fun printDescripcion(){
        println("$titulo,interpretada por $artista, se lanzo en $añoPublicaion , teniendo $reproducciones millones de reproducciones")
    }
}
//perfil de internet
 */
fun main() {
    val amanda = Person("Amanda", 33, "play tennis", null)
    val atiqah = Person("Atiqah", 28, "climb", amanda )

    amanda.showProfile()
    atiqah.showProfile()
}
class Person (
    val name: String,
    val age: Int,
    val hobby: String?,
    val referrer: Person?
){
    fun showProfile() {
        println("Name: $name")
        println("age: $age")

        if (hobby != null){
            println("likes to $hobby.")
    }
        if (referrer == null) {
            println("Doesn't have a referrer.")
        } else {
            println(" Has a referrer named ${referrer.name}, who likes to ${referrer.hobby}.")
        }
    println()
    }
}
