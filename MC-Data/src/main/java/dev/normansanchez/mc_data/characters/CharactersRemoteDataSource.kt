package dev.normansanchez.mc_data.characters

import dev.normansanchez.mc_domain.characters.*
import okhttp3.ResponseBody
import org.json.JSONArray
import org.json.JSONObject
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header

internal interface CharactersRemoteDataSource {
    @GET("all.json")
    suspend fun catalog(@Header("If-None-Match") eTag: String?): Response<ResponseBody>
}

private fun JSONObject.text(key: String): String? = optString(key).trim()
    .takeUnless { it.isEmpty() || it == "-" || it.equals("null", ignoreCase = true) }

private fun JSONObject.values(key: String): List<String> {
    val array = optJSONArray(key) ?: return emptyList()
    return (0 until array.length()).mapNotNull { index ->
        array.optString(index).trim().takeUnless { it in setOf("", "-", "null", "0 kg", "0 lb", "0 cm", "0.0") }
    }
}

internal fun JSONObject.toDetails(): CharacterDetails {
    val images = getJSONObject("images")
    val bio = getJSONObject("biography")
    val look = getJSONObject("appearance")
    val work = getJSONObject("work")
    val connections = getJSONObject("connections")
    val powers = getJSONObject("powerstats")
    return CharacterDetails(
        summary = CharacterSummary(getInt("id"), requireNotNull(text("name")), images.text("sm")),
        portrait = images.text("lg") ?: images.text("md") ?: images.text("sm"),
        stats = PowerStat.entries.associateWith { stat ->
            powers.text(stat.name.lowercase())?.toIntOrNull()?.takeIf { it in 0..100 }
        },
        biography = Biography(bio.text("fullName"), bio.values("aliases"), bio.text("alterEgos"),
            bio.text("placeOfBirth"), bio.text("firstAppearance"), bio.text("publisher"), bio.text("alignment")),
        appearance = Appearance(look.text("gender"), look.text("race"), look.values("height"),
            look.values("weight"), look.text("eyeColor"), look.text("hairColor")),
        occupation = work.text("occupation"), base = work.text("base"),
        affiliations = connections.text("groupAffiliation"), relatives = connections.text("relatives")
    )
}

internal fun decodeCatalog(body: String): List<StoredCharacter> {
    val array = JSONArray(body)
    val rows = buildList {
        for (index in 0 until array.length()) {
            val record = array.getJSONObject(index)
            if (record.getJSONObject("biography").text("publisher") != "Marvel Comics") continue
            val hero = record.toDetails().summary
            add(StoredCharacter(hero.id, hero.name, hero.thumbnail, record.toString()))
        }
    }
    require(rows.isNotEmpty()) { "Empty Marvel catalog" }
    return rows
}
