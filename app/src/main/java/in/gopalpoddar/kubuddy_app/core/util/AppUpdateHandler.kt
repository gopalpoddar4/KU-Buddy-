package `in`.gopalpoddar.kubuddy_app.core.util

import android.app.Activity
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.appupdate.AppUpdateOptions
import com.google.android.play.core.install.InstallStateUpdatedListener
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.InstallStatus
import com.google.android.play.core.install.model.UpdateAvailability

@Composable
fun InAppUpdateHandler(
    updateType: Int = AppUpdateType.FLEXIBLE
){
    val context = LocalContext.current
    val appUpdateManager = remember { AppUpdateManagerFactory.create(context.applicationContext) }

    val updateLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult()
    ) { result->
        if (result.resultCode != Activity.RESULT_OK){
            Toast.makeText(context,"Update cancelled", Toast.LENGTH_SHORT).show()
        }
    }

    val installStateUpdateListner = remember {
        InstallStateUpdatedListener{state->
            if (state.installStatus() == InstallStatus.DOWNLOADED){
                Toast.makeText(context, "Update downloaded! Restarting...", Toast.LENGTH_LONG).show()
                appUpdateManager.completeUpdate()
            }
        }
    }

    DisposableEffect(Unit) {
        var isDisposed = false
        if (updateType == AppUpdateType.FLEXIBLE){
            appUpdateManager.registerListener(installStateUpdateListner)
        }

        appUpdateManager.appUpdateInfo.addOnSuccessListener { appUpdateInfo->

            if (isDisposed) return@addOnSuccessListener

            if (updateType == AppUpdateType.FLEXIBLE &&
                appUpdateInfo.installStatus() == InstallStatus.DOWNLOADED
            ){
                appUpdateManager.completeUpdate()
                return@addOnSuccessListener
            }

            val isUpdateAvailable = appUpdateInfo.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE &&
                    appUpdateInfo.isUpdateTypeAllowed(updateType)

            val isImmediateInProgress = updateType== AppUpdateType.IMMEDIATE &&
                    appUpdateInfo.updateAvailability() == UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS

            if (isUpdateAvailable || isImmediateInProgress){
                try {
                    appUpdateManager.startUpdateFlowForResult(
                        appUpdateInfo,
                        updateLauncher,
                        AppUpdateOptions.newBuilder(updateType).build()
                    )
                }catch (e: Exception){
                    Log.e("InAppUpdate", "Failed to start update flow", e)
                }
            }

        }.addOnFailureListener { e->
            Log.w("InAppUpdate", "Update check failed: ${e.message}")
        }
        onDispose {
            isDisposed=true
            if (updateType == AppUpdateType.FLEXIBLE){
                appUpdateManager.unregisterListener(installStateUpdateListner)
            }
        }

    }
}