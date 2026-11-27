package fr.esgi.profilcompose

import androidx.lifecycle.ViewModel
import java.text.Normalizer
import java.util.Locale
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

internal class ProfileViewModel : ViewModel() {
    private val projects = melvynProfile.projects
    private val diacritics = Regex("\\p{M}+")
    private val _uiState = MutableStateFlow(ProfileUiState(visibleProjects = projects))
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        val search = normalize(query.trim())
        _uiState.update { state ->
            state.copy(
                searchQuery = query,
                visibleProjects = projects.filter { project ->
                    search.isEmpty() || (project.technologies + project.title + project.description)
                        .any { normalize(it).contains(search) }
                }
            )
        }
    }

    private fun normalize(text: String): String =
        Normalizer.normalize(text.lowercase(Locale.ROOT), Normalizer.Form.NFD)
            .replace(diacritics, "")
}
