package `in`.gopalpoddar.kubuddy_app.screen.settings

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import `in`.gopalpoddar.kubuddy_app.common.ChangeSemester
import `in`.gopalpoddar.kubuddy_app.common.ShareApp
import `in`.gopalpoddar.kubuddy_app.core.util.AppIntentUtils

@Composable
fun SettingScreen(
    viewModel: SettingViewModel,
    onBackPress:()-> Unit
){
    val context = LocalContext.current
    var showShareDialog by remember { mutableStateOf(false) }
    var showEditSemesterDialog by remember { mutableStateOf(false) }


    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        item {
            HeaderSettingScreen { onBackPress() }
        }

        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                QuickActionRow("Change Semester", Icons.Default.Create) {
                    showEditSemesterDialog=true
                }
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = MaterialTheme.colorScheme.outlineVariant
                )
                QuickActionRow("Refresh study material", Icons.Default.Refresh) {
                    Toast.makeText(context,"Refreshed", Toast.LENGTH_SHORT).show()
                    viewModel.clearLocalData()
                }
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = MaterialTheme.colorScheme.outlineVariant
                )
                QuickActionRow("Share app", Icons.Default.Share) {
                    showShareDialog = true
                }
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = MaterialTheme.colorScheme.outlineVariant
                )
                QuickActionRow("Feedback", Icons.Default.Email) {
                    AppIntentUtils.sendFeedbackEmail(context)
                }
            }
        }

        //SHOW APP VERSION TO USERS
        item {
            Spacer(Modifier.height(24.dp))
            Text(
                "App Version 10.0",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(Modifier.height(40.dp))
        }
    }

    if (showEditSemesterDialog){
        ChangeSemester({
            showEditSemesterDialog=false}
            ,{
                viewModel.changeSemesterInLocal(it)
                Toast.makeText(context,"Semester changed!", Toast.LENGTH_SHORT).show()
            })
    }

    //TRIGGER SHARE DIALOG
    if (showShareDialog){
        ShareApp {
            showShareDialog = false
        }
    }


}

@Composable
//QUICK ACTION ROW — used inside grouped cards
fun QuickActionRow(
    label: String,
    icon: ImageVector,
    tintColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurface,
    onClick:()-> Unit
){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                onClick = { onClick() }
            )
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = tintColor,
            modifier = Modifier.size(20.dp)
        )

        Spacer(Modifier.width(16.dp))

        Text(
            text = label,
            fontWeight = FontWeight.Medium,
            color = tintColor,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )

        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = "Navigate",
            tint = tintColor.copy(alpha = 0.5f),
            modifier = Modifier.size(20.dp)
        )
    }
}