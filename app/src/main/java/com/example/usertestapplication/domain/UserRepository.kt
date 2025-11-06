package com.example.usertestapplication.domain

import com.example.usertestapplication.data.model.Users

interface UserRepository{

    suspend fun getUserData(): List<Users>

    suspend fun getUserDetailsData(id: Int): Users
}
