package com.example.ai37a

//Array
//fun main(args: Array<String>) {
//    var age = arrayOf(1,2,3)
//    println(age)
//    println("The first element of age is"+age[0])
//    println("The second element of age is"+age[1])
//    println("The third element of age is"+age[2])
//
//    var name=arrayOf("ram","shyam","Hari")
//    name[1]="sandis"
//    println("The first element of name is"+name[0])
//    println("The second element of name is"+name[1])
//    println("The third element of name is"+name[2])
//    println(name.size)
//}

//ArrayList
// We can add value only after our array is initialize
//     var age1=ArrayList<Int>()
//     age1.add(1)
//     age1.add(1,20)
//      age1.add(5)
      // We can add value directly in array while initilaizing variables
//var age2=arrayListOf<String>("sandis","ram","shyam")
//name.add("hari")
//        name.add(4,Sita)
//        name.remove("shyam")
//        name.removeAt(0)
//        println(name)

//var mixArrayList=arrayListOf<Any>("hello",5,2.0)
//println(mixArrayList[0]);
//println(mixArrayList[1]);
//println(mixArrayList[2]);

//List
//fun main() {
//    //Immutable List
//    val lst=listOf("one","two","three")
//    println("Mutuable List")
//    for(i in lst.indices)
//        println(lst[i])
//}
//Mutuable List
//val mutableLst =mutableListOf("one","two","three")
//mutableLst.add("Four")
//        println("Immutable List")
//        for(i in mutableLst.indices)
//          println(mutableLst[i])


//task
//Create a Dictionary app using mapOf() function where
//user will type a word and your program should return
//the meaning of that word.
fun main() {
    // Create a dictionary using mapOf()
    val dictionary = mapOf(
        "computer" to "An electronic device used for storing and processing data.",
        "internet" to "A global computer network providing information and communication facilities.",
        "programming" to "The process of writing instructions that a computer can execute.",
        "keyboard" to "An input device used to enter characters and functions into the computer.",
        "mouse" to "A pointing device that detects two-dimensional motion relative to a surface."
    )

    // Ask user for a word
    print("Enter a word to search meaning: ")
    val word = readLine()?.lowercase()

    // Check if word exists and display meaning
    if (word != null) {
        val meaning = dictionary[word]
        if (meaning != null) {
            println("Meaning of '$word': $meaning")
        } else {
            println("Sorry, the word '$word' is not found in the dictionary.")
        }
    } else {
        println("Invalid input!")
    }
}
