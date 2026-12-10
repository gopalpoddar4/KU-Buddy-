package `in`.gopalpoddar.kubuddy_app.screen.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.gopalpoddar.kubuddy_app.domain.repository.StudyMaterialRepository
import `in`.gopalpoddar.kubuddy_app.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.launch

class SettingViewModel(
    private val userPreferencesRepository: UserPreferencesRepository,
    private val studyMaterialRepository: StudyMaterialRepository
) : ViewModel() {

    fun clearLocalData() {
        viewModelScope.launch {
            studyMaterialRepository.clearLocalData()
        }
    }

    fun changeSemesterInLocal(semester: String) {
        viewModelScope.launch {
            userPreferencesRepository.changeSemesterInLocal(semester)
        }
    }
}