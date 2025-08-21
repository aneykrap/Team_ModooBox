package com.modoo.modoobox.feature.settings.Alert

import com.modoo.modoobox.core.designsystem.component.AreaAddBarStatus
import com.modoo.modoobox.core.utils.feature.base.BaseContainerHost
import dagger.hilt.android.lifecycle.HiltViewModel
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject

// ViewModel
@HiltViewModel
class AlertViewModel @Inject constructor() : BaseContainerHost<AlertUiState, AlertSideEffect>() {

    override val container = container<AlertUiState, AlertSideEffect>(
        initialState = AlertUiState()
    )

    fun toggleTeamCreatedAlert() = intent {
        reduce { state.copy(teamCreatedAlertEnabled = !state.teamCreatedAlertEnabled) }
    }

    fun toggleTeamResultAlert() = intent {
        reduce { state.copy(teamResultAlertEnabled = !state.teamResultAlertEnabled) }
    }
}

data class AlertUiState(
    val teamCreatedAlertEnabled: Boolean = false,
    val teamResultAlertEnabled: Boolean = false
)

sealed interface AlertSideEffect