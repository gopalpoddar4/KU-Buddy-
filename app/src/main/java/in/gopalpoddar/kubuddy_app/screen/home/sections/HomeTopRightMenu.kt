package `in`.gopalpoddar.kubuddy_app.screen.home.sections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import `in`.gopalpoddar.kubuddy_app.R

@Composable
fun TopRightMenu(onShareClick:()-> Unit, onSemesterChangeClick:()-> Unit, onSettingsClick:()-> Unit){
    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.wrapContentSize(Alignment.TopEnd)
            .background(MaterialTheme.colorScheme.background)
    ) {
        IconButton(
            onClick = {expanded = true}
        ) {
            Icon(
                painter = painterResource(R.drawable.menu),
                contentDescription = "Right Menu",
                modifier = Modifier
                    .size(30.dp)

            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {expanded = false},
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
        ) {
            DropdownMenuItem(
                text = { Text("Share App") },
                onClick = {
                    expanded=false
                    onShareClick()
                }
            )
            DropdownMenuItem(
                text = { Text("Change Semester") },
                onClick = {
                    expanded=false
                    onSemesterChangeClick()
                }
            )
            DropdownMenuItem(
                text = {Text("Settings")},
                onClick = {
                    expanded=false
                    onSettingsClick()
                }
            )
        }
    }
}