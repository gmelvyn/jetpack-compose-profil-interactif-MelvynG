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
        _uiState.update { state -> withVisibleProjects(state.copy(searchQuery = query)) }
    }

    fun onToggleFavoriteFilter() {
        _uiState.update { state ->
            withVisibleProjects(state.copy(showOnlyFavorites = !state.showOnlyFavorites))
        }
    }

    fun onFavoriteClick(projectId: String) {
        _uiState.update { state ->
            val favorites = state.favoriteProjectIds
            val updatedFavorites = if (projectId in favorites) {
                favorites - projectId
            } else {
                favorites + projectId
            }
            withVisibleProjects(state.copy(favoriteProjectIds = updatedFavorites))
        }
    }

    private fun withVisibleProjects(state: ProfileUiState): ProfileUiState {
        val search = normalize(state.searchQuery.trim())
        val visibleProjects = projects.filter { project ->
            val matchesFavoriteFilter =
                !state.showOnlyFavorites || project.id in state.favoriteProjectIds
            val matchesSearch = search.isEmpty() ||
                (project.technologies + project.title + project.description)
                    .any { normalize(it).contains(search) }
            matchesFavoriteFilter && matchesSearch
        }
        return state.copy(visibleProjects = visibleProjects)
    }

    private fun normalize(text: String): String =
        Normalizer.normalize(text.lowercase(Locale.ROOT), Normalizer.Form.NFD)
            .replace(diacritics, "")
}
