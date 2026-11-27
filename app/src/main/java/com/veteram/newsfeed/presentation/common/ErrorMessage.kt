package com.veteram.newsfeed.presentation.common

import retrofit2.HttpException
import java.io.IOException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

fun Throwable.toUserMessage(): String = when (this) {
    is UnknownHostException -> "Нет подключения к интернету"
    is ConnectException -> "Не удалось подключиться к серверу"
    is SocketTimeoutException -> "Сервер не отвечает. Попробуйте позже"
    is HttpException -> httpMessage(code())
    is IOException -> "Ошибка сети. Проверьте подключение"
    else -> "Что-то пошло не так. Попробуйте позже"
}

private fun httpMessage(code: Int): String = when (code) {
    400 -> "Некорректный запрос (400)"
    401 -> "Требуется авторизация (401)"
    403 -> "Доступ запрещён (403)"
    404 -> "Ничего не найдено (404)"
    429 -> "Слишком много запросов (429)"
    in 500..599 -> "Ошибка на сервере ($code)"
    else -> "Ошибка запроса ($code)"
}
