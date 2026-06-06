package `in`.gopalpoddar.kubuddy_app.screen.settings

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
            .padding(bottom = 40.dp)
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            SettingHeader(onBackPress = onBackPress)
        }
        item { ProfileSummary(userState,{
            showEditSemesterDialog=true
        }) }

        //CLEAR CACHE BUTTON
        item {
            QuickActionButton("Refresh study material", Icons.Default.Refresh) {
                viewModel.clearLocalData()
            }
        }
        //CHANGE VARIABLE TO SHOW SHARE DIALOG
        item {
            QuickActionButton("Share app", Icons.Default.Share) {
                showShareDialog = true
            }
        }

        //FEEDBACK
        item {
            QuickActionButton("Feedback", Icons.Default.Email) {
                viewModel.sendFeedbackMail(context)
            }
        }

        //LOGOUT USER
        item {
            QuickActionButton("Logout", Icons.Default.ExitToApp) {
                viewModel.logout()
            }
        }

        //CHANGE VARIABLE TO SHOW DELETE DIALOG
        item {
            QuickActionButton("Account delete", Icons.Default.Person) {
                showDeleteDialog = true
            }
        }

        //SHOW APP VERSION TO USERS
        item {
            Spacer(Modifier.height(20.dp))
            Text("V 3.0",color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f), fontSize = 12.sp)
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
        title = { Text("Change semester") },
        text = {
            Column {

                TextField(
                    value = semester,
                    onValueChange = {newValue->
                        if (newValue.length<=1){
                            semester=newValue
                        }
                    },
                    placeholder = { Text("Semester") },
                   singleLine = true,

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
            }) {
                Text("Change")
            }
        },
        dismissButton = {
            TextButton(onClick = {
                onDismis()
            }) {
                Text("Cancel")
            }
        }
    )
}
@Composable
//ALERT DIALOG FOR DELETE ACCOUNT
fun DeleteAccountSection(viewModel: SettingViewModel,onDismis:()-> Unit) {
    val context = LocalContext.current
    var password by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { onDismis() },
            title = { Text("Confirm Deletion") },
            text = {
                Column {
                    Text("Enter password for confirmation")
                    Spacer(modifier = Modifier.height(8.dp))
                    TextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("Password") },
                        visualTransformation = PasswordVisualTransformation()
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    viewModel.deleteUserAccount(password,{
                        Toast.makeText(context,"Account Deleted Successfully", Toast.LENGTH_SHORT).show()
                    },{
                        Toast.makeText(context,it, Toast.LENGTH_SHORT).show()
                    })
                }) {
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
        )

}

@Composable
//PROFILE SUMMARY SECTION FOR BASIC USER INFORMATION
fun ProfileSummary(state: User?,editSemster:()-> Unit){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
    ) {
        val context = LocalContext.current

        Spacer(Modifier.height(5.dp))
        Text("Profile Summary", fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(3.dp))
        Column(
            modifier = Modifier
                .background(
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                    RoundedCornerShape(7.dp)
                )
                .padding(12.dp)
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

@Composable
//SETTING/PROFILE SCREEN HEADER PART
fun SettingHeader(onBackPress: () -> Unit){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.8f))
            .padding(16.dp, 60.dp, 16.dp, 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(imageVector = Icons.Default.KeyboardArrowLeft,
                contentDescription = "Back Button",
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onPrimary),
                modifier = Modifier
                    .size(35.dp)
                    .clickable(
                        onClick = {
                            onBackPress()
                        }
                    )
            )
        }

        Spacer(Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .size(90.dp)
                .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(50))
                .padding(15.dp),

            contentAlignment = Alignment.Center
        ){
            Image(
                painter = painterResource(R.drawable.person),
                contentDescription = "",
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onPrimary)
            )
        }

        Spacer(Modifier.height(10.dp))

        Text(
            text = "You can change your semester by clicking on semester.",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onPrimary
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
    ) {
        Text(label, color = MaterialTheme.colorScheme.onBackground,fontWeight = FontWeight.SemiBold,modifier = Modifier.weight(1f))
        Text(value,color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f))
    }
}

@Composable
//DIVIDER IN PROFILE SUMMARY ROWS
fun ProfileSummaryRowDivider(){
    Spacer(Modifier.height(5.dp))
    Divider(Modifier.fillMaxWidth(), thickness = 1.dp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f))
    Spacer(Modifier.height(5.dp))
}

@Composable
//QUICK ACTION FOR SHARE, FEEDBACK, LOGOUT & ACCOUNT DELETE
fun QuickActionButton(label: String,icon: ImageVector,onClick:()-> Unit){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                onClick = {
                    onClick()
                }
            )
            .padding(horizontal = 14.dp, vertical = 4.dp)
            .background(
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                RoundedCornerShape(7.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(imageVector = icon,
            "",
            colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onBackground),
            modifier = Modifier.size(17.dp)
            )

        Spacer(Modifier.width(10.dp))
        Text(label,fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onBackground, fontSize = 14.sp)
    }
}