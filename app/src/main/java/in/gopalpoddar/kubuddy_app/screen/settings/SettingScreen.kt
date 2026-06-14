package `in`.gopalpoddar.kubuddy_app.screen.settings

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import `in`.gopalpoddar.kubuddy_app.R
import `in`.gopalpoddar.kubuddy_app.common.ShareApp
import `in`.gopalpoddar.kubuddy_app.data.model.User

@Composable
fun SettingScreen(
    viewModel: SettingViewModel,
    onBackPress:()-> Unit,
    onLogout:()-> Unit
){
    val userState = viewModel.userState
    val logoutSate = viewModel.logoutState
    val accountDeleteState = viewModel.accountDeleteState
    val context = LocalContext.current
    var showDeleteDialog by remember { mutableStateOf(false) }
    var showShareDialog by remember { mutableStateOf(false) }
    var showEditSemesterDialog by remember { mutableStateOf(false) }


    LaunchedEffect(logoutSate.Logout) {
        if (logoutSate.Logout){
            onLogout()
        }
    }

    LaunchedEffect(accountDeleteState.Success) {
        if (accountDeleteState.Success){
            onLogout()
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            SettingHeader(onBackPress = onBackPress)
        }
        item { ProfileSummary(userState,{
            showEditSemesterDialog=true
        }) }

        // ── Quick Actions: Neutral Group ──
        item {
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Quick Actions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
            )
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
                QuickActionRow("Refresh study material", Icons.Default.Refresh) {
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
                    viewModel.sendFeedbackMail(context)
                }
            }
        }

        // ── Destructive Actions Group ──
        item {
            Spacer(Modifier.height(16.dp))
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.4f)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                QuickActionRow(
                    label = "Logout",
                    icon = Icons.AutoMirrored.Filled.ExitToApp,
                    tintColor = MaterialTheme.colorScheme.error
                ) {
                    viewModel.logout()
                }
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = MaterialTheme.colorScheme.error.copy(alpha = 0.2f)
                )
                QuickActionRow(
                    label = "Delete account",
                    icon = Icons.Default.Delete,
                    tintColor = MaterialTheme.colorScheme.error
                ) {
                    showDeleteDialog = true
                }
            }
        }

        //SHOW APP VERSION TO USERS
        item {
            Spacer(Modifier.height(24.dp))
            Text(
                "App Version 3.0",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(Modifier.height(40.dp))
        }
    }

    //TRIGGER DELETE DIALOG
    if (showDeleteDialog){
        DeleteAccountSection(viewModel,{
            showDeleteDialog=false
        })
    }

    //TRIGGER SHARE DIALOG
    if (showShareDialog){
        ShareApp(context) {
            showShareDialog = false
        }
    }

    if (showEditSemesterDialog){
        EditSemesterDialog(viewModel,{
            showEditSemesterDialog=false
        })
    }
}

@Composable
fun EditSemesterDialog(viewModel: SettingViewModel,onDismis:()-> Unit){
    val context = LocalContext.current
    var semester by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = { onDismis() },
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
                    shape = RoundedCornerShape(12.dp)
                )
            }
        },
        confirmButton = {
            Button(onClick = {
                viewModel.changeSemester(semester,{
                    Toast.makeText(context,"Something went wrong", Toast.LENGTH_SHORT).show()
                    onDismis()
                },{
                    Toast.makeText(context,"Semester changed! Please restart the app.", Toast.LENGTH_SHORT).show()
                    onDismis()
                })
            },
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Change")
            }
        },
        dismissButton = {
            TextButton(onClick = {
                onDismis()
            }) {
                Text("Cancel")
            }
        },
        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
//ALERT DIALOG FOR DELETE ACCOUNT
fun DeleteAccountSection(viewModel: SettingViewModel,onDismis:()-> Unit) {
    val context = LocalContext.current
    var password by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { onDismis() },
            title = {
                Text(
                    "Confirm Deletion",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
            },
            text = {
                Column {
                    Text(
                        "Enter password for confirmation",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("Password") },
                        visualTransformation = PasswordVisualTransformation(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteUserAccount(password,{
                            Toast.makeText(context,"Account Deleted Successfully", Toast.LENGTH_SHORT).show()
                        },{
                            Toast.makeText(context,it, Toast.LENGTH_SHORT).show()
                        })
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Confirm Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    onDismis()
                }) {
                    Text("Cancel")
                }
            },
            properties = DialogProperties(
                dismissOnBackPress = false, // Back button se band nahi hoga
                dismissOnClickOutside = false // Bahar click karne se band nahi hoga
            ),
            shape = RoundedCornerShape(24.dp)
        )

}

@Composable
//PROFILE SUMMARY SECTION FOR BASIC USER INFORMATION
fun ProfileSummary(state: User?,editSemster:()-> Unit){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
    ) {
        val context = LocalContext.current

        Text(
            "Profile Summary",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                ProfileSummaryRow("Name",state?.name?:"Username",{
                    Toast.makeText(context,"Feature coming soon.", Toast.LENGTH_SHORT).show()
                })

                ProfileSummaryRowDivider()

                ProfileSummaryRow("Email",state?.email?:"username@email.in",{
                    Toast.makeText(context,"You can't change your email.", Toast.LENGTH_SHORT).show()
                })

                ProfileSummaryRowDivider()

                ProfileSummaryRow("Semester",state?.semester?:"1",{
                    editSemster()
                })

                ProfileSummaryRowDivider()

                ProfileSummaryRow("University",state?.university?:"User University",{
                    Toast.makeText(context,"You can't change your university for now.", Toast.LENGTH_SHORT).show()
                })
            }
        }
    }
}

@Composable
//SETTING/PROFILE SCREEN HEADER PART
fun SettingHeader(onBackPress: () -> Unit){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.5f) // Teal ka hi soft version
                    )
                )
            )
            .padding(start = 8.dp, end = 16.dp, top = 56.dp, bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(
                onClick = { onBackPress() }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Back",
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        // Avatar
        Box(
            modifier = Modifier
                .size(88.dp)
                .background(
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(50)
                )
                .padding(2.dp)
                .background(
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(50)
                )
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ){
            Icon(
                painter = painterResource(R.drawable.person),
                contentDescription = "Profile avatar",
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(36.dp)
            )
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = "You can change your semester by clicking on semester.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
        )
    }
}

@Composable
//PROFILE SUMMARY ROW FOR NAME, EMAIL, SEMESTER & UNIVERSITY
fun ProfileSummaryRow(label:String,value: String, onClick: () -> Unit){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                onClick = {
                    onClick()
                }
            )
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Medium,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = value,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.width(8.dp))
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = "Edit $label",
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Composable
//DIVIDER IN PROFILE SUMMARY ROWS
fun ProfileSummaryRowDivider(){
    Spacer(Modifier.height(4.dp))
    HorizontalDivider(
        modifier = Modifier.fillMaxWidth(),
        thickness = 1.dp,
        color = MaterialTheme.colorScheme.outlineVariant
    )
    Spacer(Modifier.height(4.dp))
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