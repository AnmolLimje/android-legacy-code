package com.example.legacyapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import kotlinx.coroutines.launch
import java.util.Date

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val contactDAO: ContactDAO by lazy {
        ContactDatabase.getDatabase(getApplication()).contactDao()
    }

    fun insertContact(name:String, phoneNumber: String) = viewModelScope.launch{
        contactDAO.insertContact(
            Contact(
                0,
                name,
                phoneNumber,
                Date()
            )
        )
    }

    fun getContacts(): LiveData<List<Contact>> {
        return contactDAO.getContact()
    }
}