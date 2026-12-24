package com.hahsoft.simpan.feature.chat

import com.hahsoft.simpan.core.domain.chat.ChatRepository
import com.hahsoft.simpan.core.navigation.NavigationActions
import org.junit.Test
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.koinApplication
import org.koin.test.KoinTest
import org.koin.test.verify.verify

@OptIn(KoinExperimentalAPI::class)
class ChatModuleTest : KoinTest {
    @Test
    fun moduleIsValid() {
        val application = koinApplication { modules(chatModule) }
        try {
            chatModule.verify(extraTypes = listOf(ChatRepository::class, NavigationActions::class))
        } finally {
            application.close()
        }
    }
}
