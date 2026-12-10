package com.example.finalproj


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AddIngredientActivity : AppCompatActivity() {
    private lateinit var nameEnter : EditText
    private lateinit var quantityEnter : EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_ingredient)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        nameEnter = findViewById<EditText>(R.id.ingredient_name)
        quantityEnter = findViewById<EditText>(R.id.ingredient_quantity)

        val addButton : Button = findViewById<Button>(R.id.add)
        addButton.setOnClickListener { addIngredient() }

        val backButton : Button = findViewById<Button>(R.id.back)
        backButton.setOnClickListener { finish() }
    }

    fun addIngredient() {
        val name : String = nameEnter.text.toString().trim()
        val quantity : Int? = quantityEnter.text.toString().trim().toIntOrNull()

        if (name.isEmpty() || quantity == null || quantity <= 0) {
            Toast.makeText(this, "Enter an ingredient name / quantity", Toast.LENGTH_SHORT).show()
            return
        }

        val kitchen : Kitchen = Kitchen(this)

        if (kitchen.add(this, name, quantity)) {
            Toast.makeText(this, "Added " + name, Toast.LENGTH_SHORT).show()
            nameEnter.setText("")
            quantityEnter.setText("")
        } else {
            Toast.makeText(this, "Added " + quantity + " more " + name, Toast.LENGTH_SHORT).show()
            nameEnter.setText("")
            quantityEnter.setText("")
        }
        finish()
    }
}