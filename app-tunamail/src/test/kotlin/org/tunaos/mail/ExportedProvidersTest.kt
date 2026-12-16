package org.tunaos.mail

import android.content.Context
import android.content.pm.PackageManager
import androidx.test.core.app.ApplicationProvider
import assertk.assertThat
import assertk.assertions.isEmpty
import kotlin.test.Test
import net.thunderbird.core.android.testing.RobolectricTest

/**
 * Tuna Mail ships no content provider another app can talk to.
 *
 * Upstream's K-9 Mail / Thunderbird migration provider ([app.k9mail.feature.migration.provider.
 * SettingsProvider]) is exported and hands every account's settings, server passwords included, to
 * builds signed with one of upstream's certificates. Tuna Mail has no migration app, so it is
 * removed in `app-tunamail/src/main/AndroidManifest.xml`. This test fails as soon as an exported
 * provider reaches the merged manifest again.
 */
class ExportedProvidersTest : RobolectricTest() {
    @Test
    fun `no content provider is exported`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val providers = context.packageManager.getPackageInfo(
            context.packageName,
            PackageManager.GET_PROVIDERS,
        ).providers.orEmpty()

        assertThat(providers.filter { it.exported }.map { it.name }).isEmpty()
    }
}