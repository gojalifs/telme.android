package com.hahsoft.simpan.core.data

import org.junit.Test
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.koinApplication
import org.koin.test.KoinTest
import org.koin.test.verify.verify

@OptIn(KoinExperimentalAPI::class)
class DataModuleTest : KoinTest {
    @Test
    fun moduleIsValid() {
        val application = koinApplication { modules(dataModule) }
        try {
            dataModule.verify()
        } finally {
            application.close()
        }
    }
}
