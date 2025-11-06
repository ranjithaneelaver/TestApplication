package com.example.usertestapplication.di

import com.example.usertestapplication.data.RepositoryModule
import com.example.usertestapplication.data.UserResult
import com.example.usertestapplication.data.model.Users
import com.example.usertestapplication.domain.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Singleton

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [RepositoryModule::class]
)
object TestAppModule {

    @Provides
    fun provideFakeUserRepository(): UserRepository {
        val userDetailState = MutableStateFlow<UserResult<Users>>(UserResult.Loading)
        fun setUserDetailState(state: UserResult<Users>) {
            userDetailState.value = state
        }
        fun getUserData(user:List<Users>): List<Users>{
            return user
        }

        return object : UserRepository {
            override suspend fun getUserData(): List<Users> {
                return listOf(
                    Users(id = 1, name = "Test"),
                    Users(id = 2, name = "Test1")
                )
            }

            override suspend fun getUserDetailsData(id: Int): Users {
                return Users(id = 1, name = "Test")

            }
        }
    }
}