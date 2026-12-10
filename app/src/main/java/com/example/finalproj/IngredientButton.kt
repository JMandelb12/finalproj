package com.example.finalproj

import android.content.Context
import androidx.appcompat.widget.AppCompatButton
import android.text.TextUtils
import android.view.Gravity

class IngredientButton : AppCompatButton {
    private var ingredient : Ingredient

    constructor(context : Context, ingredient : Ingredient) : super(context) {
        this.ingredient = ingredient
        text = ingredient.toStringNoId()
        isAllCaps = false
        maxLines = 2
        ellipsize = TextUtils.TruncateAt.END
        gravity = Gravity.CENTER

    }

    fun getIngredient() : Ingredient {
        return ingredient
    }
}