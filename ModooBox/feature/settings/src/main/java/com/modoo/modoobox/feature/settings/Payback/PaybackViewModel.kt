package com.modoo.modoobox.feature.settings.Payback

import android.util.Log
import com.modoo.domain.repository.ProfileRepository
import com.modoo.modoobox.core.utils.feature.base.BaseContainerHost
import dagger.hilt.android.lifecycle.HiltViewModel
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject

@HiltViewModel
class PaybackViewModel @Inject constructor(
    private val profileRepository: ProfileRepository
): BaseContainerHost<PaybackUiState, PaybackSideEffect>() {

    override val container = container<PaybackUiState, PaybackSideEffect>(
        initialState = PaybackUiState()
    )

    init {
        fetchPayback()
    }

    fun fetchPayback() = intent {
        val result = profileRepository.fetchPaybackHistory()
        result
            .onSuccess { amount ->
                reduce { state.copy(totalPayback = amount) }
            }
            .onFailure {
                Log.e("Payback", "페이백 조회 실패: ${it.message}")
            }
    }

}

data class PaybackUiState(
    val totalPayback: Int = 0

)

sealed interface PaybackSideEffect