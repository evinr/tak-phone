package com.spicycorp.phonemanage.core;

import com.atakmap.android.cot.detail.CotDetailHandler;
import com.atakmap.android.maps.MapItem;
import com.atakmap.comms.CommsMapComponent;
import com.atakmap.coremap.cot.event.CotDetail;
import com.atakmap.coremap.cot.event.CotEvent;

/**
 * Stubbed in the OSS reference build.
 *
 * The closed-source implementation parses the TAK Phone PLI detail block
 * (proprietary wire format) and populates {@link TakPhoneRegistry}.
 * Sibling details (group, contact, status, takv, sensor, precisionlocation)
 * follow the public ATAK CoT contract; the phone-specific element is the
 * IP-bearing portion that this handler is registered against.
 */
public class TakPhoneCotHandler extends CotDetailHandler {

    public static final String DETAIL_NAME = "takphone";

    public TakPhoneCotHandler() {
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
