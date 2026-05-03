package com.spicycorp.phonemanage.core;

import java.util.ArrayList;
import java.util.List;

/**
 * Stubbed in the OSS reference build.
 *
 * The closed-source store tracks the most recent RF survey response per
 * phone plus an in-flight request status. Data classes are preserved
 * (declarative shape only); all methods are no-op or return null/empty.
 */
public final class RfSurveyStore {

    public static final String ACTION_RFSURVEY_CHANGED =
            "com.spicycorp.phonemanage.RFSURVEY_CHANGED";
    public static final String ACTION_RFSURVEY_STATE_CHANGED =
            "com.spicycorp.phonemanage.RFSURVEY_STATE_CHANGED";
    public static final String EXTRA_PHONE_UID = "phoneUid";

    public enum RequestState { IDLE, REQUESTING, COMPLETE, TIMEOUT, ERROR }

    public static final class RequestStatus {
        public String phoneUid;
        public String reqId;
        public RequestState state = RequestState.IDLE;
        public long requestedAtEpochMs;
        public String errorMessage;
    }

    public static final class CellEntry {
        public String type;
        public String mcc;
        public String mnc;
        public String ci;
        public String tac;
        public String pci;
        public String arfcn;
        public Integer rsrp;
        public Integer rsrq;
        public boolean registered;
    }

    public static final class WifiEntry {
        public String ssid;
        public String bssid;
        public String capabilities;
        public Integer freq;
        public Integer rssi;
        public boolean connected;
    }

    public static final class BleEntry {
        public String addr;
        public String name;
        public String serviceUuids;
        public Integer rssi;
        public Integer txPower;
    }

    public static final class RfSurveyRecord {
        public String phoneUid;
        public long receivedEpochMs;
        public long surveyTimestampMs;
        public int topN;
        public final List<CellEntry> cells = new ArrayList<>();
        public final List<WifiEntry> wifi = new ArrayList<>();
        public final List<BleEntry> ble = new ArrayList<>();
    }

    private static final RfSurveyStore INSTANCE = new RfSurveyStore();

    public static RfSurveyStore getInstance() {
        return INSTANCE;
    }

    private RfSurveyStore() { }

    public void update(String phoneUid, RfSurveyRecord rec) {
        // no-op (stubbed in OSS build)
    }

    public void markRequesting(String phoneUid, String reqId) {
        // no-op (stubbed in OSS build)
    }

    public void markComplete(String phoneUid) {
        // no-op (stubbed in OSS build)
    }

    public void markTimeout(String phoneUid) {
        // no-op (stubbed in OSS build)
    }

    public void markError(String phoneUid, String message) {
        // no-op (stubbed in OSS build)
    }

    public RequestStatus getRequestStatus(String phoneUid) {
        return null;
    }

    public RfSurveyRecord get(String phoneUid) {
        return null;
    }

    public void clear(String phoneUid) {
        // no-op (stubbed in OSS build)
    }
}
