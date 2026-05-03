package com.spicycorp.phonemanage.core;

import com.atakmap.android.cot.detail.CotDetailHandler;
import com.atakmap.android.maps.MapItem;
import com.atakmap.comms.CommsMapComponent;
import com.atakmap.coremap.cot.event.CotDetail;
import com.atakmap.coremap.cot.event.CotEvent;

/**
 * Stubbed in the OSS reference build.
 *
 * The closed-source implementation parses inbound RF survey response
 * events from TAK Phones (cell/WiFi/BLE samples) and posts them to
 * {@link RfSurveyStore} for the operator pane to render.
 */
public class RfSurveyCotHandler extends CotDetailHandler {

    public static final String DETAIL_NAME = "rfsurvey";

    public RfSurveyCotHandler() {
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
