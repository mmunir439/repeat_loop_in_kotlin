//repeat executes the block of code and it is a loop
// the number inside pranthesis tell how much time block of code will executes.
fun repeatCode(){
    repeat(2){
        println("what is your name?")
        var name=readLine()!!;
        println("what is your age?")
        var age=readLine()!!.toInt();
        println("my name is $name and i am $age years old")
    }
}
fun main(){
    repeatCode();
}