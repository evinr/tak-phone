package com.spicycorp.phonemanage.core;

/**
 * Stubbed in the OSS reference build.
 *
 * The closed-source store tracks active capture sessions per phone and
 * broadcasts ACTION_CAPTURE_STATE_CHANGED on transitions. The data class
 * is preserved (declarative shape only); all methods are no-op or
 * return null.
 */
public final class CaptureSessionStore {

    public static final String ACTION_CAPTURE_STATE_CHANGED =
            "com.spicycorp.phonemanage.CAPTURE_STATE_CHANGED";
    public static final String EXTRA_PHONE_UID = "phoneUid";

    public static final class CaptureSession {
        public final String phoneUid;
        public final String sessionId;
        public final String kind;
        public final String rtspUrl;
        public final TakPhoneRegistry.Lens lens;
        public final long startedEpochMs;
        public final String requestedByUid;

        public CaptureSession(String phoneUid, String sessionId, String kind,
                              String rtspUrl, TakPhoneRegistry.Lens lens,
                              long startedEpochMs, String requestedByUid) {
            this.phoneUid = phoneUid;
            this.sessionId = sessionId;
            this.kind = kind;
            this.rtspUrl = rtspUrl;
            this.lens = lens;
            this.startedEpochMs = startedEpochMs;
            this.requestedByUid = requestedByUid;
        }
    }

    private static final CaptureSessionStore INSTANCE = new CaptureSessionStore();

    public static CaptureSessionStore getInstance() {
        return INSTANCE;
    }

    private CaptureSessionStore() { }

    public void setActive(String phoneUid, CaptureSession session) {
        // no-op (stubbed in OSS build)
    }

    public CaptureSession getActive(String phoneUid) {
        return null;
    }

    public void clearActive(String phoneUid) {
        // no-op (stubbed in OSS build)
    }

    public void clearAll() {
        // no-op (stubbed in OSS build)
    }
}
