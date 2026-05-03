package com.spicycorp.phonemanage.core;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;

/**
 * Stubbed in the OSS reference build.
 *
 * The closed-source implementation builds an ATAK ConnectionEntry from
 * an RTSP URL and dispatches the DISPLAY broadcast that ATAK's video
 * drop-down listens for. See ATAK SDK helloworld sample for the public
 * shape of that integration.
 */
public final class AtakVideoLauncher {
    private static final String TAG = "AtakVideoLauncher";

    private AtakVideoLauncher() { }

    public static void launch(Context ctx, String phoneUid, String callsign,
                              String sessionId, String rtspUrl) {
        Log.i(TAG, "launch() stubbed: would launch ATAK Video Player against rtspUrl=" + rtspUrl);
        if (ctx != null) {
            Toast.makeText(ctx, "Video launcher stubbed in OSS build", Toast.LENGTH_SHORT).show();
        }
    }

    public static void close(String phoneUid) {
        // no-op
    }
}
