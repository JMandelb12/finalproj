package com.example.finalproj

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject

class Kitchen {

    private var ingredients : ArrayList<Ingredient> = ArrayList<Ingredient>()

    constructor(context : Context) {
        getKitchenIngredients(context)
    }

    private fun pref (context: Context): SharedPreferences =
        context.getSharedPreferences(
            context.packageName + "_preferences", Context.MODE_PRIVATE
        )

    fun getIngredients() : ArrayList<Ingredient> {
        return ingredients
    }

    fun getIngredientNames() : ArrayList<String> {
        val names : ArrayList<String> = ArrayList<String>()
        for(ingredient in ingredients)
            names.add(ingredient.getName())
        return names
    }

    fun find(name : String) : Ingredient? {
        for(ingredient in ingredients) {
            if(ingredient.getName().uppercase().trim() == name.uppercase().trim())
                return ingredient
        }
        return null
    }

    fun contains(name : String) : Boolean {
        return find(name) != null
    }

    fun add(context : Context, name : String, quantity : Int) : Boolean{
        val existing : Ingredient? = find(name)
        if(existing != null){
            existing.setQuantity(existing.getQuantity() + quantity)
            setKitchenIngredients(context, getJSONIngredients())
            return false
        }
        var nextId : Int = 0
        for(ingredient in ingredients) {
            if(ingredient.getId() >= nextId)
                nextId = ingredient.getId() + 1
        }
        ingredients.add(Ingredient(nextId, name, quantity))
        setKitchenIngredients(context, getJSONIngredients())
        return true
    }

    fun delete(context : Context, id : Int) {
        for(i in 0..ingredients.size - 1) {
            if(ingredients[i].getId() == id) {
                ingredients.removeAt(i)
                break
            }
        }
        setKitchenIngredients(context, getJSONIngredients())
    }

    fun countHave(recipeIngredients : ArrayList<String>) : Int {
        var count : Int = 0
        for (name in recipeIngredients) {
            if (this.contains(name))
                count++
        }
        return count
    }

    fun missingIngredients(recipeIngredients : ArrayList<String>) : ArrayList<String> {
        val missing : ArrayList<String> = ArrayList<String>()
        for (name in recipeIngredients) {
            if (!this.contains(name))
                missing.add(name)
        }
        return missing
    }

    private fun getJSONIngredients() : JSONArray{
        val jsonArray : JSONArray = JSONArray()
        for(ingredient in ingredients) {
            val obj : JSONObject = JSONObject()
            obj.put("id", ingredient.getId())
            obj.put("name", ingredient.getName())
            obj.put("quantity", ingredient.getQuantity())
            jsonArray.put(obj)
        }
        return jsonArray
    }

    private fun setKitchenIngredients(context : Context, jsonIngredients : JSONArray){
        val editor : SharedPreferences.Editor = pref(context).edit()
        editor.putString("ingredients", jsonIngredients.toString())
        editor.apply()
    }

    fun getKitchenIngredients(context : Context) : ArrayList<Ingredient> {
        ingredients.clear()
        var json = pref(context).getString("ingredients", "[]")
        val jsonIngredients : JSONArray = JSONArray(json)
        for (i in 0..jsonIngredients.length() - 1){
            val obj : JSONObject = jsonIngredients.getJSONObject(i)
            ingredients.add(Ingredient(obj.getInt("id"), obj.getString("name"), obj.getInt("quantity")))
        }
        return ingredients
    }
}