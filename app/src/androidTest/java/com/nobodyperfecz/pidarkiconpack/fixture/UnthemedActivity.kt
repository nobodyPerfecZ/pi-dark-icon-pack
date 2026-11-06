/*
 * Copyright (c) 2026 nobodyPerfecZ
 * Licensed under CC BY-NC-SA 4.0, see the LICENSE and NOTICE files.
 * SPDX-License-Identifier: CC-BY-NC-SA-4.0
 */

package com.nobodyperfecz.pidarkiconpack.fixture

import android.app.Activity

/** See the androidTest manifest. It only has to exist; nothing ever starts it. */
class UnthemedActivity : Activity() {
    companion object {
        const val LABEL = "Zz Unthemed Fixture"
        const val PACKAGE = "com.nobodyperfecz.pidarkiconpack.test"
        const val COMPONENT = "$PACKAGE/com.nobodyperfecz.pidarkiconpack.fixture.UnthemedActivity"
    }
}
