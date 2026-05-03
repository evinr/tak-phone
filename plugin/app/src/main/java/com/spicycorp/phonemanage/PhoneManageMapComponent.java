package com.spicycorp.phonemanage;

import android.content.Context;
import android.content.Intent;
import android.util.Log;

import com.atakmap.android.ipc.AtakBroadcast;
import com.atakmap.android.ipc.AtakBroadcast.DocumentedIntentFilter;
import com.atakmap.android.maps.AbstractMapComponent;
import com.atakmap.android.maps.MapView;

import com.spicycorp.phonemanage.ui.OperatorPaneDropDownReceiver;

public class PhoneManageMapComponent extends AbstractMapComponent {
    private static final String TAG = "PhoneManageMapComponent";

    public static final String SHOW_OPERATOR_PANE = "com.spicycorp.phonemanage.SHOW_OPERATOR_PANE";
    public static final String SHOW_PHONE_DETAIL = "com.spicycorp.phonemanage.SHOW_PHONE_DETAIL";
    public static final String EXTRA_PHONE_UID = "phoneUid";

    private OperatorPaneDropDownReceiver dropDown;

    @Override
    public void onCreate(Context context, Intent intent, MapView mapView) {
        Log.d(TAG, "onCreate: Initializing TAK Phone Manager (OSS reference build)");

        dropDown = new OperatorPaneDropDownReceiver(mapView, context);

        DocumentedIntentFilter filter = new DocumentedIntentFilter();
        filter.addAction(SHOW_OPERATOR_PANE);
        filter.addAction(SHOW_PHONE_DETAIL);
        AtakBroadcast.getInstance().registerReceiver(dropDown, filter);

        // Wire pipeline registrations omitted in OSS reference build:
        //   - CotDetailHandler registrations for <takphone>, <__chat>,
        //     <takphoneCapture>, <rfsurvey>
        //   - MapEvent.ITEM_CLICK listener for TAK Phone marker taps
        // The closed-source build registers these to populate the registry,
        // chat threads, capture audit, and RF survey stores from inbound CoT.

        Log.d(TAG, "TAK Phone Manager initialized (OSS reference build)");
    }

    @Override
    protected void onDestroyImpl(Context context, MapView view) {
        Log.d(TAG, "onDestroyImpl: Cleaning up TAK Phone Manager (OSS)");
        if (dropDown != null) {
            AtakBroadcast.getInstance().unregisterReceiver(dropDown);
            dropDown.disposeImpl();
            dropDown = null;
        }
    }
}
