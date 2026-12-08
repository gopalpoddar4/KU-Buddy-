package `in`.gopalpoddar.kubuddy_app.data.local.datastore

import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object PreferencesKeys {
    val SEM = stringPreferencesKey("semester")
    val NOTICE = stringPreferencesKey("notice")
    val NOTICE_TIME = longPreferencesKey("notice_time")
    val STUDY_MATERIAL_TIME = longPreferencesKey("study_material_time")
}
