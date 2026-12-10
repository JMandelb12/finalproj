package com.example.finalproj

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.ViewGroup
import android.widget.GridLayout
import android.widget.RelativeLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.*
import android.util.Log

class MainActivity : AppCompatActivity() {

    private lateinit var kitchen : Kitchen
    private lateinit var scrollView : ScrollView
    private var buttonWidth : Int = 0
    private var buttonHeight : Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar : Toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        scrollView = findViewById<ScrollView>(R.id.scroll_view)
        buttonWidth = resources.displayMetrics.widthPixels / 2
        buttonHeight = resources.displayMetrics.heightPixels / 15



    }

    override fun onResume() {
        super.onResume()
        kitchen = Kitchen(this)
        kitchen.getKitchenIngredients(this)
        updateView()
    }

    fun updateView() {
        scrollView.removeAllViews()
        val ingredients : ArrayList<Ingredient> = kitchen.getIngredients()

        if (ingredients.isEmpty()) {
            val empty : TextView = TextView(this)
            empty.text = "Your kitchen is empty.\nUse the menu to add ingredients."
            empty.setPadding(50, 50, 50, 50)
            scrollView.addView(empty)
            return
        }

        val grid : GridLayout = GridLayout(this)
        grid.columnCount = 2
        grid.rowCount = (ingredients.size + 1) / 2

        for (i in 0..ingredients.size - 1) {
            val ingredient : IngredientButton = IngredientButton(this, ingredients[i])
            grid.addView(ingredient, buttonWidth, buttonHeight)
        }

        scrollView.addView(grid)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        var id : Int = item.itemId
        if(id == R.id.action_add_ingredient){
            startActivity(Intent(this, AddIngredientActivity::class.java))
            return true
        }else if (id == R.id.action_delete_ingredient) {
            startActivity(Intent(this, DeleteIngredientActivity::class.java))
            return true
        } else if (id == R.id.action_make_recipe) {
            startActivity(Intent(this, AddRecipeActivity::class.java))
            return true
        } else if (id == R.id.action_all_recipes) {
            startActivity(Intent(this, AllRecipesActivity::class.java))
            return true
        } else if (id == R.id.action_saved_recipes) {
            startActivity(Intent(this, SavedRecipesActivity::class.java))
            return true
        }
        return false
    }
}