package com.spicycorp.phonemanage.core;

import java.util.Collections;
import java.util.List;

/**
 * Stubbed in the OSS reference build.
 *
 * The closed-source store records each capture session start/stop for
 * auditability. The data class is preserved (declarative shape only);
 * all methods are no-op or return empty.
 */
public final class CaptureAuditStore {

    public static final String ACTION_AUDIT_CHANGED =
            "com.spicycorp.phonemanage.AUDIT_CHANGED";
    public static final String EXTRA_PHONE_UID = "phoneUid";

    public static final class AuditEntry {
        public final String phoneUid;
        public final String sessionId;
        public final String kind;
        public final String requestedByUid;
        public final long startedEpochMs;
        public long endedEpochMs;
        public final String rtspUrl;

        public AuditEntry(String phoneUid, String sessionId, String kind,
                          String requestedByUid, long startedEpochMs,
                          long endedEpochMs, String rtspUrl) {
            this.phoneUid = phoneUid;
            this.sessionId = sessionId;
            this.kind = kind;
            this.requestedByUid = requestedByUid;
            this.startedEpochMs = startedEpochMs;
            this.endedEpochMs = endedEpochMs;
            this.rtspUrl = rtspUrl;
        }
    }

    private static final CaptureAuditStore INSTANCE = new CaptureAuditStore();

    public static CaptureAuditStore getInstance() {
        return INSTANCE;
    }

    private CaptureAuditStore() { }

    public void append(AuditEntry entry) {
        // no-op (stubbed in OSS build)
    }

    public void close(String phoneUid, String sessionId, long endedEpochMs) {
        // no-op (stubbed in OSS build)
    }

    public List<AuditEntry> listFor(String phoneUid) {
        return Collections.emptyList();
    }

    public void clearAll() {
        // no-op (stubbed in OSS build)
    }
}
