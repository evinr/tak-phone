package com.spicycorp.phonemanage.core;

import java.util.Collection;
import java.util.Collections;

/**
 * Stubbed in the OSS reference build.
 *
 * The data class {@link TakPhoneRecord} is preserved (declarative shape only).
 * The closed-source registry is populated by {@link TakPhoneCotHandler} from
 * inbound TAK Phone PLI events and broadcasts ACTION_REGISTRY_CHANGED to
 * trigger UI rebinds. In OSS, all mutation is no-op and queries return
 * empty/null.
 */
public final class TakPhoneRegistry {

    public static final String ACTION_REGISTRY_CHANGED =
            "com.spicycorp.phonemanage.REGISTRY_CHANGED";

    public enum Lens { REAR, FRONT }

    public static final class TakPhoneRecord {
        public final String uid;
        public final String callsign;
        public final String group;
        public final String role;
        public final String positionSrc;
        public final int battery;
        public final int captureBitmap;
        public final String meshState;
        public final long lastPliEpochMs;
        public final double lat;
        public final double lon;
        public Lens selectedLens = Lens.REAR;
        public String rtspHost;
        public Integer rtspPort;
        public Float azimuth;

        public TakPhoneRecord(String uid, String callsign, String group, String role,
                              String positionSrc, int battery, int captureBitmap,
                              String meshState, long lastPliEpochMs,
                              double lat, double lon) {
            this.uid = uid;
            this.callsign = callsign;
            this.group = group;
            this.role = role;
            this.positionSrc = positionSrc;
            this.battery = battery;
            this.captureBitmap = captureBitmap;
            this.meshState = meshState;
            this.lastPliEpochMs = lastPliEpochMs;
            this.lat = lat;
            this.lon = lon;
        }
    }

    private static final TakPhoneRegistry INSTANCE = new TakPhoneRegistry();

    public static TakPhoneRegistry getInstance() {
        return INSTANCE;
    }

    private TakPhoneRegistry() { }

    public void update(TakPhoneRecord rec) {
        // no-op (stubbed in OSS build)
    }

    public TakPhoneRecord get(String uid) {
        return null;
    }

    public Collection<TakPhoneRecord> all() {
        return Collections.emptyList();
    }

    public void remove(String uid) {
        // no-op (stubbed in OSS build)
    }

    public void clear() {
        // no-op (stubbed in OSS build)
    }
}
