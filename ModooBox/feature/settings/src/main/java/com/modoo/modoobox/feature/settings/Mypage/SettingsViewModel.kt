package com.modoo.modoobox.feature.settings.Mypage

import android.content.Context
import android.net.Uri
import android.util.Log
import com.modoo.domain.repository.ProfileRepository
import com.modoo.modoobox.core.utils.feature.base.BaseContainerHost
import dagger.hilt.android.lifecycle.HiltViewModel
import org.orbitmvi.orbit.viewmodel.container
import java.io.File
import java.io.FileOutputStream
import java.net.URLEncoder
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseContainerHost<SettingsUiState, SettingsSideEffect>() {

    override val container =
        container<SettingsUiState, SettingsSideEffect>(initialState = SettingsUiState())

    init {
        fetchUserInfo()
    }

    private fun fetchUserInfo() = intent {
        val result = profileRepository.fetchProfile()

        result
            .onSuccess {profile ->
                reduce {
                    state.copy(
                        userName = profile.nickname,
                        photoUri = profile.profile_image_url,
                        joinedTeam = profile.joined_team_count,
                        payback = profile.total_payback
                    )
                }
            }
            .onFailure {  e ->
                Log.d("log", "유저 정보 fetch 실패: ${e.message}")
            }
    }

    //사진 접근 권한 처음에 묻기
    fun onPermissionRequested() = intent {
        reduce {
            state.copy(requestPhotoPermission = true)
        }
    }

    //사진 접근 권한이 있는지 / 없는지 확인함.
    fun onPermissionHandled() = intent {
        reduce {
            state.copy(requestPhotoPermission = false)
        }
    }

    // 사진 접근 권한이 없었던 경우 묻는 다이얼로그 띄움
    fun showPermissionDialog() = intent {
        reduce {
            state.copy(showPermissionDialog = true)
        }
    }

    fun hidePermissionDialog() = intent {
        reduce {
            state.copy(showPermissionDialog = false)
        }
    }

    //사진 접근 권한 관련 설정으로 이동
    fun onPermissionSettingClick(packageName: String) = intent {
        postSideEffect(SettingsSideEffect.NavigateToSettings(packageName))
        reduce {
            state.copy(showPermissionDialog = false)
        }
    }

    //사진 수정 관련 다이얼로그
    fun showProfileEditDialog() = intent {
        reduce {
            state.copy(showProfileEditDialog = true)
        }
    }

    fun hideProfileEditDialog() = intent {
        reduce {
            state.copy(showProfileEditDialog = false)
        }
    }

    fun onSaveClicked(userName: String, selectedPhotoUri: String, context: Context) = intent {
        reduce { state.copy(userName = userName, photoUri = selectedPhotoUri) }

        val isPhotoEdited = selectedPhotoUri.startsWith("content://")
        val finalImageUrl = if (isPhotoEdited) {
            try {
                val file = uriToFile(Uri.parse(selectedPhotoUri), context)

                //파일 이름만 가지고 preSigned Url 요청
                val presignResult = profileRepository.getPresignedUrl(file.name).getOrElse {
                    Log.e("SettingsViewModel", "Presigned URL 실패: ${it.message}")
                    return@intent
                }

                //받은 Presigned Url에다가 파일 업로드
                profileRepository.uploadImageToS3(presignResult, file).getOrElse {
                    Log.e("SettingsViewModel", "S3 업로드 실패: ${it.message}")
                    return@intent
                }

                presignResult
            } catch (e: Exception) {
                Log.e("SettingsViewModel", "파일 처리 실패: ${e.message}")
                return@intent
            }
        } else {
            selectedPhotoUri
        }

        val result = profileRepository.updateProfile(userName, finalImageUrl)
        result
            .onSuccess { Log.d("SettingsViewModel", "프로필 수정 성공") }
            .onFailure { Log.e("SettingsViewModel", "프로필 수정 실패: ${it.message}") }
    }

    private fun uriToFile(uri: Uri, context: Context): File {
        val inputStream = context.contentResolver.openInputStream(uri)
            ?: throw IllegalArgumentException("Input stream 불러오기 실패")
        val file = File(context.cacheDir, "profile_${System.currentTimeMillis()}.jpg")
        inputStream.use { input ->
            FileOutputStream(file).use { output -> input.copyTo(output) }
        }
        return file
    }
}

data class SettingsUiState(
    val userName: String = "활발한 새우",
    val photoUri: String = "",
    val joinedTeam: Int = 15,
    val payback: Int = 44000,
    val requestPhotoPermission: Boolean = false,
    val showPermissionDialog: Boolean = false,
    val showProfileEditDialog: Boolean = false,
)

sealed interface SettingsSideEffect {
    data class NavigateToSettings(val packageName: String) : SettingsSideEffect
}