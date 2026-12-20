package `in`.gopalpoddar.kubuddy_app.screen.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import `in`.gopalpoddar.kubuddy_app.domain.model.PDFModel
import `in`.gopalpoddar.kubuddy_app.domain.repository.NoticeRepository
import `in`.gopalpoddar.kubuddy_app.domain.repository.RecentPdfRepository
import `in`.gopalpoddar.kubuddy_app.domain.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val userPreferencesRepository: UserPreferencesRepository,
    private val noticeRepository: NoticeRepository,
    private val recentPdfRepository: RecentPdfRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        observeSemester()
        getNotice()
    }

    private fun observeSemester() {
        viewModelScope.launch {
            userPreferencesRepository.observeSemester().collect { semester ->
                _uiState.update { it.copy(semester = semester) }
            }
        }
    }

    fun changeSemesterInLocal(semester: String) {
        viewModelScope.launch {
            userPreferencesRepository.changeSemesterInLocal(semester)
        }
    }

    fun getNotice() {
        viewModelScope.launch {
            _uiState.update { it.copy(isNoticeLoading = true, noticeError = null) }
            try {
                val notice = noticeRepository.getNotice()
                if (notice != null) {
                    Log.d("NOTICE", notice)
                }
                _uiState.update {
                    it.copy(
                        notice = notice ?: it.notice,
                        isNoticeLoading = false,
                        noticeError = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isNoticeLoading = false,
                        noticeError = e.message
                    )
                }
            }
        }
    }

    val recentPdf: StateFlow<List<PDFModel>> = recentPdfRepository.getRecentPdf()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}