package org.example.project.di

import org.example.project.NotesViewModel
import org.example.project.ProfileViewModel
import org.example.project.SettingsViewModel
import org.example.project.data.DatabaseDriverFactory
import org.example.project.data.NoteRepository
import org.example.project.data.SettingsRepository
import org.example.project.db.NotesDatabase
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val commonModule = module {

    single { NotesDatabase(get<DatabaseDriverFactory>().createDriver()) }

    single { NoteRepository(get()) }
    single { SettingsRepository(get()) }

    viewModelOf(::NotesViewModel)
    viewModelOf(::SettingsViewModel)
    viewModelOf(::ProfileViewModel)
}

