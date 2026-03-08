package com.example.legacyapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    fun insertContact() = viewModelScope.launch{
        ContactDatabase.getDatabase(getApplication()).contactDao().insertContact(
            Contact(
                0,
                "John Doe",
                "8989898882"
            )
        )
    }

    fun getContacts(): LiveData<List<Contact>> {
        return ContactDatabase.getDatabase(getApplication()).contactDao().getContact()
    }
}