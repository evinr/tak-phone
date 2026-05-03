package com.spicycorp.phonemanage.core;

import android.content.Context;
import android.util.Log;

import com.atakmap.android.maps.MapView;

/**
 * Stubbed in the OSS reference build.
 *
 * The closed-source implementation injects synthetic TAK Phone PLI events
 * onto the local map via the internal CoT dispatcher to support demo
 * walkthroughs without live hardware. The wire format mirrors the real
 * TAK Phone PLI contract.
 */
public final class MockPhoneSpawner {
    private static final String TAG = "MockPhoneSpawner";

    private MockPhoneSpawner() { }

    public static void spawn(Context pluginContext, MapView mapView) {
        Log.i(TAG, "spawn() stubbed in OSS build");
    }

    public static void clear(Context pluginContext, MapView mapView) {
        Log.i(TAG, "clear() stubbed in OSS build");
    }

    public static void scheduleMockReply(
            Context pluginContext, MapView mapView,
            TakPhoneRegistry.TakPhoneRecord fromMockPhone,
            String operatorUid, String operatorCallsign,
            String operatorMessage, boolean wasEmergency) {
        // no-op
    }
}
