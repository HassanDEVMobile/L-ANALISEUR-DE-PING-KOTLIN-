fun main(){
    var ping : Int
    println("Veuillez saisir votre ping actuel :")
    ping = readln().toInt()
    if(ping < 50){
        println("Excellente connexion (Niveau pro)")
    }else if(ping >= 50 && ping <= 100)
    {println("Connexion Stable(jouable)")}else if(ping >= 100 && ping <= 200)
    {println("Latence élévée (Besoin d'optimisation)")}else if(ping >= 200)
    {println("Injouable (Connexion critique)")}
}




