package tw.nekomimi.nekogram.utils

import android.app.Application
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import org.telegram.messenger.ApplicationLoader
import org.telegram.messenger.BuildVars
import org.telegram.ui.Components.FragmentContextViewPlayerTest
import tw.nekomimi.nekogram.NekoConfig

@RunWith(RobolectricTestRunner::class)
@Config(application = Application::class, shadows = [FragmentContextViewPlayerTest.Strings::class])
class DnsFactoryTest {
    @Test
    fun systemResolverReturnsLoopback() {
        ApplicationLoader.applicationContext = RuntimeEnvironment.getApplication()
        val previous = NekoConfig.useSystemDNS.value
        val logging = BuildVars.LOGS_ENABLED
        try {
            BuildVars.LOGS_ENABLED = false
            NekoConfig.useSystemDNS.value = true
            assertTrue(DnsFactory.lookup("localhost").any { it.isLoopbackAddress })
        } finally {
            NekoConfig.useSystemDNS.value = previous
            BuildVars.LOGS_ENABLED = logging
        }
    }
}
