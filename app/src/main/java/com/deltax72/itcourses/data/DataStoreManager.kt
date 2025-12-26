package com.deltax72.itcourses.data

import android.content.Context
import androidx.datastore.dataStore
import com.deltax72.itcourses.AppSettingsSerializer

private val Context.dataStore by dataStore("data.json", AppSettingsSerializer)

class DataStoreManager(private val context: Context) {

}