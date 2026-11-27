package com.veteram.newsfeed.presentation.common

import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class ErrorMessageTest {

    private fun httpException(code: Int) = HttpException(
        Response.error<Any>(code, "".toResponseBody())
    )

    @Test
    fun unknownHost_mapsToNoInternet() {
        val error = UnknownHostException("jsonplaceholder.typicode.com")

        assertEquals("Нет подключения к интернету", error.toUserMessage())
    }

    @Test
    fun connectException_mapsToServerUnavailable() {
        assertEquals(
            "Не удалось подключиться к серверу",
            ConnectException().toUserMessage()
        )
    }

    @Test
    fun timeout_mapsToTimeoutMessage() {
        assertEquals(
            "Сервер не отвечает. Попробуйте позже",
            SocketTimeoutException().toUserMessage()
        )
    }

    @Test
    fun http404_mapsToNotFound() {
        assertEquals("Ничего не найдено (404)", httpException(404).toUserMessage())
    }

    @Test
    fun http403_mapsToForbidden() {
        assertEquals("Доступ запрещён (403)", httpException(403).toUserMessage())
    }

    @Test
    fun http503_mapsToServerError() {
        assertEquals("Ошибка на сервере (503)", httpException(503).toUserMessage())
    }

    @Test
    fun unknownHttpCode_keepsCodeInMessage() {
        assertEquals("Ошибка запроса (418)", httpException(418).toUserMessage())
    }

    @Test
    fun genericIoException_mapsToNetworkError() {
        assertEquals(
            "Ошибка сети. Проверьте подключение",
            IOException().toUserMessage()
        )
    }

    @Test
    fun unexpectedError_mapsToFallback() {
        assertEquals(
            "Что-то пошло не так. Попробуйте позже",
            IllegalStateException("raw technical text").toUserMessage()
        )
    }
}
