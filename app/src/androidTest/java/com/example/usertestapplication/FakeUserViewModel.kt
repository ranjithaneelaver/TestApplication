package com.example.usertestapplication

import com.example.usertestapplication.data.UserResult
import com.example.usertestapplication.data.model.Users
import com.example.usertestapplication.presenter.viewmodel.UserViewModel
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class FakeUserViewModel @Inject constructor(): UserViewModel(mockk()) {
    private val _fakeUserData = MutableStateFlow<UserResult<List<Users>>>(UserResult.Success(listOf(
        Users(id = 1, name = "Alice"),
        Users(id = 2, name = "Bob")
    )))
    override val _userData: StateFlow<UserResult<List<Users>>> = _fakeUserData

}