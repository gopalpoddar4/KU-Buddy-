package `in`.gopalpoddar.kubuddy_app.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun ChangeSemester(onDismiss:()-> Unit, confirmClick:(String)->Unit){
    var semester by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = { onDismiss() },
        title = {
            Text(
                "Change semester",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )
        },
        text = {
            Column {
                OutlinedTextField(
                    value = semester,
                    onValueChange = {newValue->
                        if (newValue.length<=1){
                            semester=newValue
                        }
                    },
                    placeholder = { Text("Semester") },
                    singleLine = true,

                    shape = RoundedCornerShape(12.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )
                )
            }
        },
        confirmButton = {
            val isValidSemester = semester in listOf("1", "2", "3", "4", "5", "6")
            Button(
                onClick = {
                    if (isValidSemester) {
                        confirmClick(semester)
                        onDismiss()
                    }
                },
                enabled = isValidSemester,
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Change")
            }
        },
        dismissButton = {
            TextButton(onClick = {
                onDismiss()
            }) {
                Text("Cancel")
            }
        }
    )
}