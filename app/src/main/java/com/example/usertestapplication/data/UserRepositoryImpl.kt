package com.example.usertestapplication.data

import com.example.usertestapplication.data.model.Users
import com.example.usertestapplication.domain.UserRepository
import jakarta.inject.Inject

class UserRepositoryImpl @Inject constructor(private val apiService: ApiService) :
    UserRepository {
    override suspend fun getUserData(): List<Users> {
       return apiService.getData()
    }

    override suspend fun getUserDetailsData(id: Int): Users {
        return apiService.getUserDetail(id)
    }
}