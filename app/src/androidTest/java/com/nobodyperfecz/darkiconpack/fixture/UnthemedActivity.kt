package com.nobodyperfecz.darkiconpack.fixture

import android.app.Activity

/** See the androidTest manifest. It only has to exist; nothing ever starts it. */
class UnthemedActivity : Activity() {
    companion object {
        const val LABEL = "Zz Unthemed Fixture"
        const val PACKAGE = "com.nobodyperfecz.darkiconpack.test"
        const val COMPONENT = "$PACKAGE/com.nobodyperfecz.darkiconpack.fixture.UnthemedActivity"
    }
}
