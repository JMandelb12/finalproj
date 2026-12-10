package com.example.finalproj

class Ingredient {
    private var id : Int = 0
    private var name : String = ""
    private var quantity : Int = 0

    constructor(id : Int, name : String, quantity : Int) {
        setId(id)
        setName(name)
        setQuantity(quantity)
    }

    fun getName() : String {return name}
    fun getId() : Int {return id}
    fun getQuantity() : Int {return quantity}

    fun setId(id : Int) {this.id = id}
    fun setName(name: String) {this.name = name}
    fun setQuantity(quantity : Int) {
        if (quantity >= 0)
            this.quantity = quantity
    }
    override fun toString(): String {
        return "" + id + "- " + name + ": " + quantity
    }
    fun toStringNoId(): String {
        return name + ": " + quantity
    }
}