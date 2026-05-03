package com.spicycorp.phonemanage.core;

import com.atakmap.android.cot.detail.CotDetailHandler;
import com.atakmap.android.maps.MapItem;
import com.atakmap.comms.CommsMapComponent;
import com.atakmap.coremap.cot.event.CotDetail;
import com.atakmap.coremap.cot.event.CotEvent;

/**
 * Stubbed in the OSS reference build.
 *
 * The closed-source implementation parses inbound ATAK GeoChat events
 * (b-t-f) directed at the operator from a tracked TAK Phone and posts
 * them to {@link ChatThreadStore} for the operator pane to render.
 */
public class GeoChatCotHandler extends CotDetailHandler {

    public static final String DETAIL_NAME = "__chat";

    public GeoChatCotHandler() {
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
