package com.example.todoapplication

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Base Application class.
 * Annotated with @HiltAndroidApp so Hilt can generate
 * the dependency graph when the app launches.
 */
@HiltAndroidApp
class TodoApplication : Application()
