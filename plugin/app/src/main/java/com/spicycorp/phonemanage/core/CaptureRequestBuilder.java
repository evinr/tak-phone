package com.spicycorp.phonemanage.core;

import com.atakmap.coremap.cot.event.CotEvent;

/**
 * Stubbed in the OSS reference build.
 *
 * The closed-source implementation constructs a TAK Phone capture-request
 * CoT event (type t-x-takphone-capture-req) carrying the takphoneCaptureReq
 * detail, marti dest, and operator contact. The exact wire schema is part
 * of the proprietary TAK Phone integration contract.
 */
public final class CaptureRequestBuilder {

    private CaptureRequestBuilder() { }

    public static CotEvent buildCaptureRequest(
            String operatorUid, String operatorCallsign,
            String phoneUid,
            String op,
            String kind,
            String sessionId,
            int durationSec) {
        throw new UnsupportedOperationException(
                "CaptureRequestBuilder is stubbed in the OSS reference build.");
    }
}
