package aoicia.awmusic.com.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * NeteaseCloudMusicApi adapter.
 * Do not ship with a public third-party server URL or collect passwords in logs.
 * Configure a trusted self-hosted base URL before enabling authentication.
 */
interface NeteaseApi {
    @GET("captcha/sent")
    suspend fun sendCaptcha(@Query("phone") phone: String, @Query("ctcode") countryCode: String = "86"): ApiResult

    @GET("login/cellphone")
    suspend fun loginByCaptcha(
        @Query("phone") phone: String,
        @Query("captcha") captcha: String,
        @Query("countrycode") countryCode: String = "86"
    ): ApiResult

    @GET("search")
    suspend fun search(@Query("keywords") keywords: String, @Query("type") type: Int = 1): ApiResult
}

data class ApiResult(val code: Int? = null, val message: String? = null, val cookie: String? = null)

object NeteaseApiFactory {
    fun create(baseUrl: String): NeteaseApi {
        require(baseUrl.startsWith("https://")) { "API 地址必须使用 HTTPS" }
        require(baseUrl.endsWith("/")) { "API 地址必须以 / 结尾" }
        return Retrofit.Builder().baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create()).build()
            .create(NeteaseApi::class.java)
    }
}
