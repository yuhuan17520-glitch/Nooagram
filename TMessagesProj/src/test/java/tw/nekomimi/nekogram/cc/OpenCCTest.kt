package tw.nekomimi.nekogram.cc

import android.app.Application
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import org.telegram.messenger.ApplicationLoader

@RunWith(RobolectricTestRunner::class)
@Config(application = Application::class)
class OpenCCTest {
    @Test
    fun convertsTextWithoutOverwritingTranslations() {
        ApplicationLoader.applicationContext = RuntimeEnvironment.getApplication()
        val converter = CCConverter.get(CCTarget.TT)
        assertEquals("<string>漢字 %1\$s</string>", converter.convert("<string>汉字 %1\$s</string>"))
    }
}
