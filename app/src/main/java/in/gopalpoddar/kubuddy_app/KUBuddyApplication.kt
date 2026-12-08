package `in`.gopalpoddar.kubuddy_app

import android.app.Application
import `in`.gopalpoddar.kubuddy_app.di.AppContainer

class KUBuddyApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
