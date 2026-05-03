package com.spicycorp.phonemanage.core;

import com.atakmap.coremap.cot.event.CotEvent;

/**
 * Stubbed in the OSS reference build.
 *
 * The closed-source implementation builds an RF survey request CoT event
 * (type t-x-takphone-rfsurvey-req) targeted at a single phone with
 * configurable top-N and target categories.
 */
public final class RfSurveyRequestBuilder {

    private RfSurveyRequestBuilder() { }

    public static CotEvent buildRfSurveyRequest(
            String operatorUid, String operatorCallsign,
            String phoneUid, String reqId,
            int topN, String targets) {
        throw new UnsupportedOperationException(
                "RfSurveyRequestBuilder is stubbed in the OSS reference build.");
    }
}
