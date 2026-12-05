package com.itera.pam.p11.latihan

import com.itera.pam.p11.ClockProvider
import com.itera.pam.p11.Counter
import com.itera.pam.p11.SessionLogger
import com.itera.pam.p11.di.appModule
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.test.KoinTest
import org.koin.test.get
import org.koin.test.inject
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertNotNull
import kotlin.test.assertSame

class KoinModuleTest : KoinTest {

    private val counter: Counter by inject()
    private val sessionLogger: SessionLogger by inject()

    @BeforeTest
    fun setup() {
        startKoin { modules(appModule) }
    }

    @AfterTest
    fun tearDown() {
        stopKoin()
    }

    @Test
    fun semuaDependencyDiAppModuleBerhasilDiResolve() {
        assertNotNull(counter)
        assertNotNull(sessionLogger)
    }

    @Test
    fun counterAdalahSingle() {
        assertSame(get<Counter>(), get<Counter>())
        assertNotNull(get<ClockProvider>())
    }
}
