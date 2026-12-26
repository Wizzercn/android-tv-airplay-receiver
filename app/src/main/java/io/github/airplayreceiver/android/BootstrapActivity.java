package io.github.airplayreceiver.android;

import android.app.Activity;
import android.os.Bundle;

/** For ADB provisioning after a force-stop. Never show a window or create a launcher tile. */
public final class BootstrapActivity extends Activity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        try {
            if (new ReceiverSettings(this).startOnBoot()) ReceiverService.start(this);
        } finally {
            finish();
        }
    }
}
