package com.modoo.data.error

import kotlin.coroutines.cancellation.CancellationException

internal inline fun <R> runCatchingWith(
    vararg definedErrors: RootError,
    block: () -> R
): Result<R> {
    return try {
        Result.success(block())
    } catch (e: RemoteError) {
        definedErrors.find { definedError ->
            e.errorCode == definedError.code
        }?.let { Result.failure(it) } ?: Result.failure(e)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Throwable) {
        Result.failure(e)
    }
}

abstract class RootError: Throwable() {
    open val code: Int = 0

    companion object : ErrorFactory {
        override fun createErrorInstances(): Array<RootError> {
            throw NotImplementedError("createErrorInstances() 메서드가 재정의 되지 않았습니다.")
        }
    }
}

internal interface ErrorFactory {
    fun createErrorInstances(): Array<RootError>
}