package com.example.cleanarchitectureapp.feauture_note.domain.util

sealed class OrderType {
    object Ascending: OrderType()
    object Descending: OrderType()
}