package com.example.rickandmorty.data.mapper

import com.example.rickandmorty.domain.model.User
import com.google.firebase.auth.FirebaseUser
import javax.inject.Inject

class FirebaseUserMapper @Inject constructor() {
    fun toUser(firebaseUser: FirebaseUser?): User? {
        return firebaseUser?.let {
            User(
                id = it.uid,
                email = it.email,
                name = it.displayName,
                photoUrl = it.photoUrl?.toString(),
            )
        }
    }
}