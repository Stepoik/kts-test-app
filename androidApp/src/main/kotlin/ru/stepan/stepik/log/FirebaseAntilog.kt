package ru.stepan.stepik.log

import com.google.firebase.crashlytics.FirebaseCrashlytics
import io.github.aakira.napier.Antilog
import io.github.aakira.napier.LogLevel

class FirebaseAntilog : Antilog() {
    override fun performLog(
        priority: LogLevel,
        tag: String?,
        throwable: Throwable?,
        message: String?
    ) {
        if (throwable != null) {
            val crashlytics = FirebaseCrashlytics.getInstance()
            crashlytics.recordException(throwable)
        }
    }
}