package com.strokedot.extradim;

import android.content.Context;
import android.content.SharedPreferences;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=35)
public class UpdateDownloadTest {
    @Test public void reusesOnlyTheDownloadMatchingTheLatestVersionAndHash() {
        SharedPreferences saved = RuntimeEnvironment.getApplication()
                .getSharedPreferences("updates", Context.MODE_PRIVATE);
        String previousHash = "11df7529485bd4d8c0e1b70e63ac9250116fc7c05fda2f86c6bf0a45b2c7ec18";
        String replacementHash = "e3307a9a3b1f41fbb2fcb3217a5bf07f2b4044231a1ece436438b012de879f9a";
        saved.edit().putInt("download_code", 29).putString("download_sha", previousHash).apply();

        assertTrue(UpdateActivity.matchesSavedDownload(saved, 29, previousHash));
        assertFalse(UpdateActivity.matchesSavedDownload(saved, 29, replacementHash));
        assertFalse(UpdateActivity.matchesSavedDownload(saved, 30, previousHash));
    }
}
