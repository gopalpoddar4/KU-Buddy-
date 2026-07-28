package `in`.gopalpoddar.kubuddy_app.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import `in`.gopalpoddar.kubuddy_app.R


@Composable
fun HeaderHomeScreen(onShareClick:()-> Unit, onSettingsClick:()->Unit, onSemesterChangeClick:()-> Unit){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(start = 20.dp, end = 20.dp, top = 56.dp, bottom = 30.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Welcome to,",
                    style = MaterialTheme.typography.titleMedium

                )
                Text(
                    text = "KU Buddy",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            TopRightMenu(onShareClick = {
                onShareClick()
            }, onSemesterChangeClick = {
                onSemesterChangeClick()
            }, onSettingsClick = {
                onSettingsClick()
            })
           /* Icon(
                painter = painterResource(R.drawable.menu),
                contentDescription = "Right Menu",
                modifier = Modifier
                    .size(30.dp)
                    .clickable(
                        onClick = {
                            onMenuClick()
                        }
                    )

            )*/
        }

    }
}