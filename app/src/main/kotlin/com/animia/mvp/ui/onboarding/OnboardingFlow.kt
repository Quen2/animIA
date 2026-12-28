package com.animia.mvp.ui.onboarding

/** Étapes du tutoriel : chaque « Suivant » ajoute une bulle au-dessus des précédentes (spec US-02). */
class OnboardingFlow(val steps: List<String> = STEPS, val current: Int = 0) {

    init {
        require(steps.isNotEmpty() && current in steps.indices)
    }

    val isLast: Boolean get() = current == steps.lastIndex

    /** Bulles affichées : de la première à l'étape courante. */
    val visibleSteps: List<String> get() = steps.take(current + 1)

    /** « Étape 2 sur 3 », lu par TalkBack. */
    val progressLabel: String get() = "Étape ${current + 1} sur ${steps.size}"

    fun next(): OnboardingFlow = if (isLast) this else OnboardingFlow(steps, current + 1)

    companion object {
        val STEPS = listOf(
            "Salut ! Moi c'est Chenille, ta guide dans AnimIA.",
            "Pose-moi une question, prends un animal en photo ou fais-moi écouter son cri.",
            "Je te réponds et je te montre ce qu'en disent les scientifiques. On y va ?"
        )
    }
}
