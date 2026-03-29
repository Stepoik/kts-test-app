package ru.stepan.stepik

import android.app.Application
import dev.lokksmith.SingletonLokksmithProvider
import dev.lokksmith.createLokksmith
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import ru.stepan.stepik.log.FirebaseAntilog
import ru.stepan.reddit.umbrella.umbrellaModule

class StepikApp : Application() {
    override fun onCreate() {
        super.onCreate()

        if (BuildConfig.DEBUG) {
            Napier.base(DebugAntilog(defaultTag = "Stepik"))
            Napier.base(FirebaseAntilog())
        } else {
            Napier.base(FirebaseAntilog())
        }

        SingletonLokksmithProvider.set(createLokksmith(this))

        startKoin {
            androidContext(this@StepikApp)
            modules(umbrellaModule)
        }
    }
}