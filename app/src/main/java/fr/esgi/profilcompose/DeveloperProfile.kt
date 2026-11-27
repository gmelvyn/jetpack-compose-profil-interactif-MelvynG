package fr.esgi.profilcompose

import androidx.annotation.DrawableRes

internal data class DeveloperProfile(
    val name: String,
    val role: String,
    val bio: String,
    val availability: String,
    val email: String,
    @DrawableRes val avatar: Int,
    val skills: List<String>,
    val projects: List<Project>
)

internal data class Project(
    val id: String,
    val title: String,
    val description: String,
    val technologies: List<String>,
    @DrawableRes val icon: Int
)

internal val melvynProfile = DeveloperProfile(
    name = "Melvyn G.",
    role = "Développeur Android junior",
    bio = "Étudiant à l’ESGI, je crée des apps Android avec Kotlin et Jetpack Compose.",
    availability = "A la recherche de projets",
    email = "melvyn.goualard@gmail.com",
    avatar = R.drawable.avatar_melvyn,
    skills = listOf("Kotlin", "Jetpack Compose", "Git & GitHub"),
    projects = listOf(
        Project(
            id = "profil-developpeur",
            title = "Profil développeur",
            description = "Une fiche Android avec des composants Compose réutilisables.",
            technologies = listOf("Kotlin", "Jetpack Compose", "Material 3"),
            icon = R.drawable.ic_code
        ),
        Project(
            id = "carnet-de-taches",
            title = "Carnet de tâches",
            description = "Un prototype pour organiser et cocher ses tâches du quotidien.",
            technologies = listOf("Kotlin", "Jetpack Compose"),
            icon = R.drawable.ic_checklist
        )
    )
)
