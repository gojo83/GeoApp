package com.example.geoapp.model


data class Landmark(
    val id: Int,
    val title: String,
    val lat: Double,
    val lon: Double,
    val image: String,
    val is_active: Int,
    val visit_count: Int,
    val avg_distance: Double,
    val score: Double
)