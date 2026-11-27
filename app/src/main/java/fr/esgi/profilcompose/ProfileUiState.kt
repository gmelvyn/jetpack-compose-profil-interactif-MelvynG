package fr.esgi.profilcompose

internal data class ProfileUiState(
    val visibleProjects: List<Project>,
    val searchQuery: String = "",
    val showOnlyFavorites: Boolean = false,
    val favoriteProjectIds: Set<String> = emptySet()
)
