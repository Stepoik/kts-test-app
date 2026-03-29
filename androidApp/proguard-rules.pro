-dontwarn org.slf4j.**
-dontwarn java.lang.invoke.StringConcatFactory
-dontwarn androidx.room.RoomOpenDelegate
-dontwarn androidx.sqlite.db.SupportSQLiteDatabase

-keep class androidx.sqlite.db.framework.** { *; }
-keep class androidx.sqlite.db.** { *; }
-keep class androidx.sqlite.db.framework.FrameworkSQLiteDatabase { *; }

-keep class androidx.sqlite.driver.** { *; }
-keep class androidx.sqlite.driver.bundled.** { *; }

-keep class androidx.sqlite.driver.bundled.BundledSQLiteDriver$NativeLibraryObject { *; }