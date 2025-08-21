package com.modoo.modoobox.feature.settings.Policy

import com.modoo.modoobox.core.utils.feature.base.BaseContainerHost
import dagger.hilt.android.lifecycle.HiltViewModel
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject

@HiltViewModel
class PolicyViewModel @Inject constructor(

): BaseContainerHost<PolicyUiState, PolicySideEffect>() {

    override val container = container<PolicyUiState, PolicySideEffect>(
        initialState = PolicyUiState()
    )
}

data class PolicyUiState(
    val policy: String = ""
)

sealed interface PolicySideEffect