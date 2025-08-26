package com.designwaala.notes

import android.R.attr.x
import android.widget.Space
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    noteViewModel: NoteLiveData,
    noteId: Int
) {

    LaunchedEffect(Unit) {
        noteViewModel.getNote(noteId)
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = {Text( if(noteId == 0)  "Add Note" else "Edit Note", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.SemiBold)},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
            )
        },
    ) {
        padding ->
        Column(
            modifier = Modifier.padding(padding).padding(horizontal = 32.dp, vertical = 16.dp)
        ) {


            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = noteViewModel.title,

                onValueChange = {
                    noteViewModel.title = it
                },
                placeholder = { Text("Add Title") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Blue,
                    unfocusedBorderColor = Color.Gray
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = noteViewModel.description,

                onValueChange = {
                    noteViewModel.description = it
                },
                maxLines = 5,
                placeholder = { Text("Add Description") },
                singleLine = false,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),

                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Blue,
                    unfocusedBorderColor = Color.Gray
                )
            )

            Spacer(modifier = Modifier.weight(1f))


            if (noteViewModel.isInsertingData) {
                CircularProgressIndicator()
            } else {
                Button(
                    onClick = {
                        noteViewModel.addNote()
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add")
                }
            }

        }
    }
}