package com.example.myapp

import com.google.gson.annotations.SerializedName

data class ProductResponse(
    val product: Product?
)

data class Product(
    @SerializedName("product_name_ja") val productName: String?,
    val brands: String?,
    @SerializedName("labels_tags") val labelsTags: List<String>?,
    @SerializedName("ingredients_text_ja") val ingredients: String?,
    @SerializedName("image_front_url") val imageFrontUrl: String?,
    @SerializedName("image_ingredients_url") val imageIngredientsUrl: String?,
    @SerializedName("image_nutrition_url") val imageNutritionUrl: String?
)
