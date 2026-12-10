package com.example.finalproj

import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import org.json.JSONArray
import org.json.JSONException

class SavedRecipes {

    private var ids : ArrayList<String> = ArrayList<String>()

    constructor(context : Context) {
        load(context)
    }

    private fun pref(context : Context) : SharedPreferences =
        context.getSharedPreferences(
            context.packageName + "_preferences", Context.MODE_PRIVATE
        )

    fun getIds() : ArrayList<String> {
        return ids
    }

    fun isSaved(id : String) : Boolean {
        return ids.contains(id)
    }

    fun save(context : Context, id : String) {
        if (id.isEmpty() || isSaved(id))
            return
        ids.add(id)
        store(context)
    }

    fun unsave(context : Context, id : String) {
        ids.remove(id)
        store(context)
    }

    private fun store(context : Context) {
        val jsonArray : JSONArray = JSONArray(ids)
        pref(context).edit().putString("saved_recipes", jsonArray.toString()).apply()
    }

    private fun load(context : Context) {
        ids.clear()
        val json : String = pref(context).getString("saved_recipes", "[]") ?: "[]"
        try {
            val jsonArray : JSONArray = JSONArray(json)
            for (i in 0..jsonArray.length() - 1)
                ids.add(jsonArray.getString(i))
        } catch (e : JSONException) {
            Log.w("MainActivity", "json exception: " + e.message)
        }
    }

}