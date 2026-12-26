package com.example.palace

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class Store(context: Context) {
    private val prefs = context.getSharedPreferences("palace", Context.MODE_PRIVATE)

    fun load(): List<Locus> {
        val a = JSONArray(prefs.getString("loci", "[]"))
        return List(a.length()) { i ->
            val o = a.getJSONObject(i)
            Locus(o.getDouble("x").toFloat(), o.getDouble("y").toFloat(),
                o.getString("cue"), o.getString("answer"), o.getInt("box"), o.getLong("due"))
        }
    }

    fun save(loci: List<Locus>) {
        val a = JSONArray()
        loci.forEach {
            a.put(JSONObject().put("x", it.x.toDouble()).put("y", it.y.toDouble())
                .put("cue", it.cue).put("answer", it.answer).put("box", it.box).put("due", it.due))
        }
        prefs.edit().putString("loci", a.toString()).apply()
    }
}