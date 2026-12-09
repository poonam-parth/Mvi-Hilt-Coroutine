package com.example.mvi_hilt_coroutine.base

import kotlinx.coroutines.flow.*


fun <ResponseT> wrap(s: suspend () -> ResponseT): Flow<Result<ResponseT>> {
    return wrap(s.asFlow())
}

fun <ResponseT> wrap(f: Flow<ResponseT>): Flow<Result<ResponseT>> {
    return flow<Result<ResponseT>> {
        emit(Result.Progress())
        f.collect {
            emit(Result.Success(it))
        }
    }.catch {
        emit(Result.Failure(it))
    }

}