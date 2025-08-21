package com.modoo.modoobox.feature.gallery.photoEdit

import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.lifecycle.SavedStateHandle
import com.modoo.domain.model.ShipmentExtractResult
import com.modoo.domain.model.UploadResult
import com.modoo.domain.repository.TeamListRepository
import com.modoo.modoobox.core.utils.feature.base.BaseContainerHost
import dagger.hilt.android.lifecycle.HiltViewModel
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import org.orbitmvi.orbit.viewmodel.container
import java.io.File
import java.io.FileOutputStream
import javax.inject.Inject

@HiltViewModel
class PhotoEditViewModel @Inject constructor(
    private val teamListRepository: TeamListRepository,
    savedStateHandle: SavedStateHandle
) : BaseContainerHost<PhotoEditState, PhotoEditSideEffect>() {

    override val container = container<PhotoEditState, PhotoEditSideEffect>(
        initialState = PhotoEditState()
    )

    fun selectTool(tool: EditTool) = intent {
        reduce { state.copy(selectedTool = tool) }
    }

    val photoId: String = checkNotNull(savedStateHandle["photoId"])

    fun clearTool() = intent {
        reduce { state.copy(selectedTool = null) }
    }

    fun uploadPhoto(uri: Uri, teamId: Int, context: Context) = intent {
        reduce { state.copy(isLoading = true) }

        try {
            val file = uriToFile(uri, context)
            val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
            val body = MultipartBody.Part.createFormData("image_file", file.name, requestFile)

            val result = teamListRepository.uploadShipmentImage(body, teamId)

            when (result) {
                is UploadResult.Success -> {
                    reduce { state.copy(uploadResult = result.result, isLoading = false) }
                    showSuccessDialog()
                }
                is UploadResult.Failure -> {
                    reduce {
                        state.copy(
                            isLoading = false,
                            errorCode = result.error.code,
                            errorMsg = result.error.message,
                            uploadResult = null,
                        )
                    }
                    showErrorDialog()
                }
            }
        } catch (e: Exception) {
            reduce { state.copy(
                isLoading = false,
            ) }
        }
    }

    fun showSuccessDialog() = intent {
        reduce {
            state.copy(
                showSuccessDialog = true
            )
        }
    }

    fun hideSuccessDialog() = intent {
        reduce {
            state.copy(
                showSuccessDialog = false
            )
        }
    }

    fun showErrorDialog() = intent {
        reduce {
            state.copy(
                showErrorDialog = true
            )
        }
    }

    fun hideErrorDialog() = intent {
        reduce {
            state.copy(
                showErrorDialog = false
            )
        }
    }

    private fun uriToFile(uri: Uri, context: Context): File {
        val inputStream = context.contentResolver.openInputStream(uri) ?: throw IllegalArgumentException("Cannot open input stream from URI")
        val file = File(context.cacheDir, "upload_image_${System.currentTimeMillis()}.jpg")
        val outputStream = FileOutputStream(file)
        inputStream.copyTo(outputStream)
        outputStream.close()
        inputStream.close()
        return file
    }
}

enum class EditTool {
    Crop, Draw
}

data class PhotoEditState(
    val selectedTool: EditTool? = null,
    val uploadResult: ShipmentExtractResult? = null,
    val errorCode: String = "",
    val errorMsg: String = "",
    val showSuccessDialog: Boolean = false,
    val showErrorDialog: Boolean = false,
    val isLoading: Boolean = false,
)

sealed interface PhotoEditSideEffect