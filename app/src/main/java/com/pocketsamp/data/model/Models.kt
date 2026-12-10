package com.pocketsamp.data.model

enum class ProcessState {
    STOPPED,
    STARTING,
    RUNNING,
    ERROR
}

data class HardwareStats(
    val batteryTemp: Float = 0.0f,
    val ramUsedMb: Long = 0L,
    val ramTotalMb: Long = 0L,
    val ipAddress: String = "127.0.0.1"
)

/**
 * Progres instalasi/ekstraksi aset (dipakai untuk progress bar di dashboard).
 * fraction: 0f..1f (0%..100%). isInstalling=false berarti tidak ada instalasi berjalan.
 */
data class InstallProgress(
    val isInstalling: Boolean = false,
    val currentStep: Int = 0,
    val totalSteps: Int = 5,
    val stepLabel: String = "",
    val fraction: Float = 0f
)

data class RunnerUiState(
    val serverState: ProcessState = ProcessState.STOPPED,
    val databaseState: ProcessState = ProcessState.STOPPED,
    val serverDirectory: String? = null,
    val hardwareStats: HardwareStats = HardwareStats(),
    val logs: List<String> = emptyList(),
    val errorMessage: String? = null,
    val installProgress: InstallProgress = InstallProgress()
)
