package com.example.finalproj

import com.google.firebase.database.DataSnapshot
class Recipe {
    private var id : String = ""
    private var title : String = ""
    private var description : String = ""
    private var ingredients : ArrayList<String> = ArrayList<String>()
    private var instructions : String = ""
    private var time : Int = 0

    constructor(id : String, title : String, description : String, ingredients : ArrayList<String>, instructions : String, time : Int) {
        this.id = id
        this.title = title
        this.description = description
        this.ingredients = ingredients
        this.instructions = instructions
        if (time > 0){
            this.time = time
        }else{
            this.time = 0
        }
    }

    fun getTitle() : String {return title}
    fun getDescription() : String {return description}
    fun getIngredients() : ArrayList<String> {return ingredients}
    fun getInstructions() : String {return instructions}
    fun getTime() : Int {return time}
    fun getId() : String {return id}

    fun setId(id : String) {this.id = id}

    fun ingredientsAsString() : String {return ingredients.joinToString( ", " )}

    fun toMap() : HashMap<String, Any> {
        val map : HashMap<String, Any> = HashMap<String, Any>()
        map["title"] = title
        map["description"] = description
        map["ingredients"] = ingredients
        map["instructions"] = instructions
        map["time"] = time
        return map
    }

    companion object {
        fun fromSnapshot(snapshot : DataSnapshot) : Recipe {
            val ingredients : ArrayList<String> = ArrayList<String>()
            for (child in snapshot.child("ingredients").children)
                ingredients.add(child.value.toString())

            val time : Int = snapshot.child("time").value.toString().toIntOrNull() ?: 0

            return Recipe(
                snapshot.key ?: "",
                snapshot.child("title").value?.toString() ?: "",
                snapshot.child("description").value?.toString() ?: "",
                ingredients,
                snapshot.child("instructions").value?.toString() ?: "",
                time
            )
        }
    }
}