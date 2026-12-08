package `in`.gopalpoddar.kubuddy_app.screen.settings

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.gopalpoddar.kubuddy_app.domain.repository.StudyMaterialRepository
import `in`.gopalpoddar.kubuddy_app.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.launch

class SettingViewModel (
    private val userPreferencesRepository: UserPreferencesRepository,
    private val studyMaterialRepository: StudyMaterialRepository
): ViewModel(){

    fun clearLocalData(){
        viewModelScope.launch {
            studyMaterialRepository.clearLocalData()
        }
    }

    fun changeSemesterInLocal(semester: String){
        viewModelScope.launch {
            userPreferencesRepository.changeSemesterInLocal(semester)
        }
    }

    fun sendFeedbackMail(context: Context){
        val email = "kubuddy.contact@gmail.com"
        val subject = "Feedback for KU Buddy App"
        val body = "My feedback is to.."

        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:")
            putExtra(Intent.EXTRA_EMAIL,arrayOf(email))
            putExtra(Intent.EXTRA_SUBJECT,subject)
            putExtra(Intent.EXTRA_TEXT,body)

        }
        try {
            context.startActivity(intent)
        }catch (e: Exception){
            Toast.makeText(context,e.message, Toast.LENGTH_SHORT).show()
        }
    }
}