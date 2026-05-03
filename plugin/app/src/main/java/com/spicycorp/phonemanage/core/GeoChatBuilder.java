package com.spicycorp.phonemanage.core;

import com.atakmap.coremap.cot.event.CotEvent;

/**
 * Stubbed in the OSS reference build.
 *
 * The closed-source implementation builds an ATAK GeoChat CoT event
 * (type b-t-f) directed at a single peer, with chat/chatgrp/remarks/
 * marti details following the ATAK GeoChat wire format.
 */
public final class GeoChatBuilder {

    private GeoChatBuilder() { }

    public static CotEvent buildDirectedGeoChat(
            String fromUid, String fromCallsign,
            String toUid, String toCallsign,
            String messageText, boolean emergency) {
        throw new UnsupportedOperationException(
                "GeoChatBuilder is stubbed in the OSS reference build.");
    }
}
