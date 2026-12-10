package com.example.finalproj

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.view.View

// VIEW: one recipe card (like CandyButton, but a whole card)
class RecipeView : LinearLayout {
    private var recipe : Recipe
    private var button : Button
    private var progressArea : LinearLayout
    private var missingText : TextView

    constructor(context : Context, recipe : Recipe, have : Int, buttonText : String) : super(context) {
        this.recipe = recipe
        orientation = VERTICAL
        setPadding(50, 50, 50, 50)

        LayoutInflater.from(context).inflate(R.layout.recipe, this, true)

        findViewById<TextView>(R.id.recipe_title).text = recipe.getTitle()

        var info : String = "" + recipe.getTime() + " minutes"
        if (recipe.getDescription().isNotEmpty()){
            info += "  -  " + recipe.getDescription()
        }
        findViewById<TextView>(R.id.recipe_info).text = info

        findViewById<TextView>(R.id.recipe_ingredients).text = "Ingredients: " + recipe.ingredientsAsString()

        val total : Int = recipe.getIngredients().size
        val progressBar : ProgressBar = findViewById<ProgressBar>(R.id.recipe_progress)
        progressBar.max = total
        progressBar.progress = have
        findViewById<TextView>(R.id.recipe_progress_text).text =
            "You have " + have + " of " + total + " ingredients (tap to see missing)"

        progressArea = findViewById<LinearLayout>(R.id.recipe_progress_area)
        button = findViewById<Button>(R.id.recipe_button)
        missingText = findViewById<TextView>(R.id.recipe_missing)
        button.text = buttonText
    }

    fun getRecipe() : Recipe { return recipe }
    fun getButton() : Button { return button }
    fun getProgressArea() : LinearLayout { return progressArea }

    fun toggleMissing(missing : ArrayList<String>) {
        if (missingText.visibility == View.VISIBLE) {
            missingText.visibility = View.GONE
            return
        }
        if (missing.isEmpty()){
            missingText.text = "You have everything!"
        }else{
            missingText.text = "Missing:\n- " + missing.joinToString("\n- ")
        }
        missingText.visibility = View.VISIBLE
    }
}