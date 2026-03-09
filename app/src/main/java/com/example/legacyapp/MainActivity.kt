package com.example.legacyapp

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.legacyapp.data.local.QuoteDatabase
import com.example.legacyapp.data.remote.QuoteService
import com.example.legacyapp.data.remote.RetrofitHelper
import com.example.legacyapp.data.repository.QuoteRepositoryImpl
import com.example.legacyapp.domain.repository.QuoteRepository
import com.example.legacyapp.presentationn.viewmodels.MainViewModel
import com.example.legacyapp.presentationn.viewmodels.MainViewModelFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    private val repository by lazy { (application as QuoteApplication).repository }

    private val viewModel: MainViewModel by lazy {
        ViewModelProvider(
            this,
            MainViewModelFactory(repository)
        )[MainViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        lifecycleScope.launch {
//            repeatOnLifecycle(Lifecycle.State.CREATED){
//                viewModel.quotes.collect {
//                    Log.d("TAG", "REST API: $it")
//                    withContext(Dispatchers.Main){
//                        it?.let { it1 -> Toast.makeText(this@MainActivity, it1.count.toString(), Toast.LENGTH_SHORT) }
//                            ?.show()
//                    }
//                }
//            }
//        }
    }

    fun onAction(view: View) {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.CREATED){
                viewModel.quotes.collect {
                    Log.d("TAG", "REST API: $it")
                    withContext(Dispatchers.Main){
                        it?.let { it1 -> Toast.makeText(this@MainActivity, it1.count.toString(), Toast.LENGTH_SHORT) }
                            ?.show()
                    }
                }
            }
        }
    }
}