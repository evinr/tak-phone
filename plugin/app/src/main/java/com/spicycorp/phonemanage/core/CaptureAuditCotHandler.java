package com.spicycorp.phonemanage.core;

import com.atakmap.android.cot.detail.CotDetailHandler;
import com.atakmap.android.maps.MapItem;
import com.atakmap.comms.CommsMapComponent;
import com.atakmap.coremap.cot.event.CotDetail;
import com.atakmap.coremap.cot.event.CotEvent;

/**
 * Stubbed in the OSS reference build.
 *
 * The closed-source implementation parses TAK Phone capture lifecycle
 * events (start/stop) and routes them to the audit store + video player
 * launch broadcast. Action constants remain declared for source
 * readers; the handler body is gutted.
 */
public class CaptureAuditCotHandler extends CotDetailHandler {

    public static final String DETAIL_NAME = "takphoneCapture";

    public static final String ACTION_LAUNCH_PLAYER =
            "com.spicycorp.phonemanage.LAUNCH_PLAYER";
    public static final String ACTION_CLOSE_PLAYER =
            "com.spicycorp.phonemanage.CLOSE_PLAYER";
    public static final String EXTRA_PHONE_UID = "phoneUid";
    public static final String EXTRA_SESSION_ID = "sessionId";
    public static final String EXTRA_RTSP_URL = "rtspUrl";
    public static final String EXTRA_KIND = "kind";

    public CaptureAuditCotHandler() {
        super(DETAIL_NAME);
    }

    @Override
    public CommsMapComponent.ImportResult toItemMetadata(MapItem item, CotEvent event, CotDetail detail) {
        return CommsMapComponent.ImportResult.IGNORE;
    }

    @Override
    public boolean toCotDetail(MapItem item, CotEvent event, CotDetail detail) {
        return false;
    }
}
