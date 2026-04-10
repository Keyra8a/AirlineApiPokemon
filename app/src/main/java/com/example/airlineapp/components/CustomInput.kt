package com.example.airlineapp.components

import android.media.session.PlaybackState
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun CustomInput(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
){
    Column(
        modifier = Modifier.fillMaxSize()
    ){
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxSize().border(5.dp, Color.Gray,
                RoundedCornerShape(8.dp)
            ).padding(all = 12.dp)
        ){

        }
    }
}

@Preview(showBackground = true)
@Composable
fun CustomInputPreview(){
    CustomInput("", {}, "" )
}