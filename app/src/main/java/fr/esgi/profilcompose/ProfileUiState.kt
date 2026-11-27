package fr.esgi.profilcompose

internal data class ProfileUiState(
    val visibleProjects: List<Project>,
    val searchQuery: String = ""
)
