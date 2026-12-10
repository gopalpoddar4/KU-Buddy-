package `in`.gopalpoddar.kubuddy_app.screen.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.gopalpoddar.kubuddy_app.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SemesterSelectionViewModel(
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SemesterSelectionUiState())
    val uiState: StateFlow<SemesterSelectionUiState> = _uiState.asStateFlow()

    fun onSemesterChange(value: String) {
        _uiState.update { it.copy(semester = value, semesterError = null, errorMessage = null) }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    fun saveSemester() {
        viewModelScope.launch {
            val selectedSemester = _uiState.value.semester
            _uiState.update { it.copy(isSuccess = false, isLoading = true, errorMessage = null) }

            if (selectedSemester.isEmpty()) {
                _uiState.update {
                    it.copy(
                        isSuccess = false,
                        isLoading = false,
                        errorMessage = "Please select semester"
                    )
                }
                return@launch
            }

            userPreferencesRepository.changeSemesterInLocal(selectedSemester)
            val semester = userPreferencesRepository.getSemester()

            if (semester != "0") {
                _uiState.update { it.copy(isSuccess = true, isLoading = false) }
            } else {
                _uiState.update {
                    it.copy(
                        isSuccess = false,
                        isLoading = false,
                        errorMessage = "Please select semester"
                    )
                }
            }
        }
    }
}
