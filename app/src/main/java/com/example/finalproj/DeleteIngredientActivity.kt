package com.example.finalproj

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DeleteIngredientActivity : AppCompatActivity() {

    private lateinit var kitchen : Kitchen
    private lateinit var radioGroup : RadioGroup

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_delete_ingredient)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        kitchen = Kitchen(this)
        radioGroup = findViewById<RadioGroup>(R.id.radio_group)

        val deleteButton : Button = findViewById<Button>(R.id.delete)
        deleteButton.setOnClickListener { delete() }

        val backButton : Button = findViewById<Button>(R.id.back)
        backButton.setOnClickListener { finish() }

        updateIngredientButtons()
    }

    fun updateIngredientButtons() {
        radioGroup.removeAllViews()
        val ingredients : ArrayList<Ingredient> = kitchen.getIngredients()

        if (ingredients.isEmpty()) {
            val empty : TextView = TextView(this)
            empty.text = "Nothing to delete."
            radioGroup.addView(empty)
            return
        }

        for (ingredient in ingredients) {
            val button : RadioButton = RadioButton(this)
            button.id = View.generateViewId()
            button.text = ingredient.toStringNoId()
            button.textSize = 18f
            button.tag = ingredient.getId()
            radioGroup.addView(button)
        }
    }

    fun delete() {
        val checkedId : Int = radioGroup.checkedRadioButtonId
        if (checkedId == -1) {
            Toast.makeText(this, "Select an ingredient first", Toast.LENGTH_SHORT).show()
            return
        }

        val button : RadioButton = findViewById<RadioButton>(checkedId)
        val ingredientId : Int = button.tag as Int
        val name : String = button.text.toString()

        kitchen.delete(this, ingredientId)
        radioGroup.clearCheck()
        updateIngredientButtons()
        Toast.makeText(this, "Deleted " + name, Toast.LENGTH_SHORT).show()
        finish()
    }
}