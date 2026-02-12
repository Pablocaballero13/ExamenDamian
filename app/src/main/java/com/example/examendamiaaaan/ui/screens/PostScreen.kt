package com.example.examendamiaaaan.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.examendamiaaaan.data.model.Post
import com.example.examendamiaaaan.presentationViewModel.PostViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostScreen(viewModel: PostViewModel = viewModel()) {
    val posts = viewModel.postList
    val loading = viewModel.isLoading
    val error = viewModel.errorMessage

    Scaffold(
        topBar = { TopAppBar(title = { Text("Listado de Posts") }) }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            if (loading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else if (error != null) {
                Text(text = error, modifier = Modifier.align(Alignment.Center), color = Color.Red)
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(posts) { item ->
                        PostCard(post = item)
                    }
                }
            }
        }
    }
}

@Composable
fun PostCard(post: Post) {
    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = post.title, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = post.body)
        }
    }
}

@Composable
fun PostCard(post: Post) {
    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Si 'title' o 'body' salen en rojo, revisa tu archivo Post.kt
            Text(text = post.title, fontWeight = FontWeight.Bold)
            Text(text = post.body)
        }
    }
}