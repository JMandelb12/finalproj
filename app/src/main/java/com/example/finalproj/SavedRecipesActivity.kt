package com.example.finalproj

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.*
import android.util.Log

class SavedRecipesActivity  : AppCompatActivity() {
    private lateinit var kitchen : Kitchen
    private lateinit var savedRecipes : SavedRecipes
    private lateinit var recipeList : LinearLayout
    private lateinit var reference : DatabaseReference
    private lateinit var listener : DataListener

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_all_recipes)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<TextView>(R.id.recipes_header).text = "Saved Recipes"
        recipeList = findViewById<LinearLayout>(R.id.recipe_list)

        val backButton : Button = findViewById<Button>(R.id.recipes_back)
        backButton.setOnClickListener { finish() }

        val firebase : FirebaseDatabase = FirebaseDatabase.getInstance()
        reference = firebase.getReference("recipes")
        listener = DataListener()
    }

    override fun onResume() {
        super.onResume()
        kitchen = Kitchen(this)
        savedRecipes = SavedRecipes(this)
        reference.addValueEventListener(listener)
    }

    override fun onPause() {
        super.onPause()
        reference.removeEventListener(listener)
    }

    fun updateView(recipes : ArrayList<Recipe>) {
        recipeList.removeAllViews()
        if (recipes.isEmpty()) {
            Toast.makeText(this, "There are no recipes", Toast.LENGTH_SHORT).show()
            return
        }

        for (recipe in recipes) {
            val have : Int = kitchen.countHave(recipe.getIngredients())
            val view : RecipeView = RecipeView(this, recipe, have, "Unsave")

            view.getButton().setOnClickListener {unsave(view)}
            view.getProgressArea().setOnClickListener {
                view.toggleMissing(kitchen.missingIngredients(recipe.getIngredients()))
            }

            recipeList.addView(view)
        }
    }

    fun unsave(view : RecipeView) {
        savedRecipes.unsave(this, view.getRecipe().getId())
        recipeList.removeView(view)
        Toast.makeText(this, "Removed " + view.getRecipe().getTitle(), Toast.LENGTH_SHORT).show()
    }

    inner class DataListener : ValueEventListener {
        override fun onDataChange(snapshot : DataSnapshot) {
            val recipes : ArrayList<Recipe> = ArrayList<Recipe>()
            for (child in snapshot.children) {
                if (savedRecipes.isSaved(child.key ?: ""))
                    recipes.add(Recipe.fromSnapshot(child))
            }
            updateView(recipes)
        }

        override fun onCancelled(error : DatabaseError) {
            Log.w("MainActivity", "error: " + error.message)
        }
    }

}