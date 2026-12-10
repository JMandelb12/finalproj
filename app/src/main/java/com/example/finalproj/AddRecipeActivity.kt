package com.example.finalproj

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.LinearLayout
import android.widget.TextView
import com.google.firebase.database.*

class AddRecipeActivity  : AppCompatActivity() {

    private lateinit var titleEnter : EditText
    private lateinit var descriptionEnter : EditText
    private lateinit var ingredientEnter : EditText
    private lateinit var instructionsEnter : EditText
    private lateinit var timeEnter : EditText
    private lateinit var ingredientList : LinearLayout
    private lateinit var kitchen : Kitchen
    private var ingredients : ArrayList<String> = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_recipe)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        kitchen = Kitchen(this)

        titleEnter = findViewById<EditText>(R.id.recipe_title)
        descriptionEnter = findViewById<EditText>(R.id.recipe_description)
        ingredientEnter = findViewById<EditText>(R.id.recipe_ingredients)
        instructionsEnter = findViewById<EditText>(R.id.recipe_instructions)
        timeEnter = findViewById<EditText>(R.id.recipe_time)
        ingredientList = findViewById<LinearLayout>(R.id.recipe_ingredient_list)

        val addButton : Button = findViewById<Button>(R.id.add_recipe)
        addButton.setOnClickListener { addRecipe() }

        val addIngredientButton : Button = findViewById<Button>(R.id.add_ingredient_recipe)
        addIngredientButton.setOnClickListener { addIngredient() }

        val backButton : Button = findViewById<Button>(R.id.back_recipe)
        backButton.setOnClickListener { finish() }

        updateIngredientList()
    }

    fun addIngredient() {
        val name : String = ingredientEnter.text.toString().trim()
        if (name.isEmpty()) {
            Toast.makeText(this, "Type an ingredient first", Toast.LENGTH_SHORT).show()
            return
        }

        for (ingredient in ingredients) {
            if (ingredient.uppercase() == name.uppercase()) {
                Toast.makeText(this, name + " is already in this recipe", Toast.LENGTH_SHORT).show()
                return
            }
        }

        ingredients.add(name)
        ingredientEnter.setText("")
        updateIngredientList()
    }

    fun updateIngredientList() {
        ingredientList.removeAllViews()

        if (ingredients.isEmpty()) {
            val empty : TextView = TextView(this)
            empty.text = "No ingredients yet"
            empty.setPadding(50, 50, 50, 50)
            ingredientList.addView(empty)
            return
        }

        for (name in ingredients) {
            val row : TextView = TextView(this)
            if (kitchen.contains(name))
                row.text = "- " + name + "   (in your kitchen)"
            else
                row.text = "- " + name
            row.textSize = 16f
            row.setPadding(50, 50, 50, 50)
            row.setOnClickListener { removeIngredient(name) }
            ingredientList.addView(row)
        }
    }

    fun removeIngredient(name : String) {
        ingredients.remove(name)
        updateIngredientList()
    }

    fun addRecipe() {
        val title : String = titleEnter.text.toString().trim()
        val description : String = descriptionEnter.text.toString().trim()
        val instructions : String = instructionsEnter.text.toString().trim()
        val time : Int? = timeEnter.text.toString().trim().toIntOrNull()

        if (title.isEmpty()) {
            Toast.makeText(this, "Enter a title", Toast.LENGTH_SHORT).show()
            return
        }
        if (ingredients.isEmpty()) {
            Toast.makeText(this, "Add at least one ingredient", Toast.LENGTH_SHORT).show()
            return
        }
        if (instructions.isEmpty()) {
            Toast.makeText(this, "Enter instructions", Toast.LENGTH_SHORT).show()
            return
        }
        if (time == null || time <= 0) {
            Toast.makeText(this, "Enter a time in minutes", Toast.LENGTH_SHORT).show()
            return
        }

        val recipe : Recipe = Recipe("", title, description, ArrayList(ingredients), instructions, time)

        val firebase : FirebaseDatabase = FirebaseDatabase.getInstance()
        val reference : DatabaseReference = firebase.getReference("recipes").push()
        recipe.setId(reference.key ?: "")
        reference.setValue(recipe.toMap())

        Toast.makeText(this, "Recipe added!", Toast.LENGTH_SHORT).show()
        finish()
    }


}