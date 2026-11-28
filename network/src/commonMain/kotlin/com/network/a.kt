package com.network


//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import io.ktor.client.HttpClient
//import io.ktor.client.call.body
//import io.ktor.client.engine.cio.CIO
//import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
//import io.ktor.client.request.get
//import io.ktor.serialization.kotlinx.json.json
//import kotlinx.serialization.Serializable
//import kotlinx.serialization.json.Json
//
//@Composable
//fun a(): String{
//    var wb by remember { mutableStateOf("") }
//    LaunchedEffect(Unit) {
//        val a1 = loadMenu()
//        for (i in a1){
//            wb += i
//        }
//    }
//    return wb
//}
//
//@Serializable
//data class Giteereleases(
//    val id: Int,
//    val tag_name: String,
//    val target_commitish: String,
//    val prerelease: Boolean,
//    val name: String,
//    val body: String,
//    val author: Author,
//    val created_at: String,
//    val assets: List<Assets>
//)
//
//@Serializable
//data class Author(
//    val id: Int,
//    val login: String,
//    val name: String,
//    val avatar_url: String,
//    val url: String,
//    val html_url: String,
//    val remark: String,
//    val followers_url: String,
//    val following_url: String,
//    val gists_url: String,
//    val starred_url: String,
//    val subscriptions_url: String,
//    val organizations_url: String,
//    val repos_url: String,
//    val events_url: String,
//    val received_events_url: String,
//    val type: String,
//)
//
//@Serializable
//data class Assets(
//    val browser_download_url: String,
//    val name: String,
//)
//
//suspend fun loadMenu(): List<Giteereleases> {
//    val client = HttpClient(CIO) {
//        // 其他通用配置，如安装插件、默认请求参数等
//        install(ContentNegotiation) {
//            json(Json {
//                ignoreUnknownKeys = true
//                prettyPrint = true
//                isLenient = true
//                explicitNulls = false
//            })
//        }
//    }
//    val response = client.get("https://gitee.com/api/v5/repos/dxycw/shuju/releases?access_token=e656dcd17c2cbe56da5769189da4464d")
//    return response.body()
//}