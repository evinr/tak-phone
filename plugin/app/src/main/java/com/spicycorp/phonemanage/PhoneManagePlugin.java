package com.spicycorp.phonemanage;

import android.content.Context;
import android.content.Intent;

import com.atak.plugins.impl.PluginContextProvider;
import com.atakmap.android.ipc.AtakBroadcast;
import com.atakmap.android.maps.MapView;

import gov.tak.api.plugin.IPlugin;
import gov.tak.api.plugin.IServiceController;
import gov.tak.api.ui.IHostUIService;
import gov.tak.api.ui.ToolbarItem;
import gov.tak.api.ui.ToolbarItemAdapter;
import gov.tak.platform.marshal.MarshalManager;

import com.spicycorp.phonemanage.plugin.R;

public class PhoneManagePlugin implements IPlugin {

    private IServiceController serviceController;
    private Context pluginContext;
    private IHostUIService uiService;
    private ToolbarItem toolbarItem;
    private PhoneManageMapComponent mapComponent;

    public PhoneManagePlugin(IServiceController serviceController) {
        this.serviceController = serviceController;

        final PluginContextProvider ctxProvider = serviceController.getService(PluginContextProvider.class);
        if (ctxProvider != null) {
            pluginContext = ctxProvider.getPluginContext();
            pluginContext.setTheme(R.style.ATAKPluginTheme);
        }

        uiService = serviceController.getService(IHostUIService.class);

        toolbarItem = new ToolbarItem.Builder(
                pluginContext.getString(R.string.toolbar_label),
                MarshalManager.marshal(
                        pluginContext.getResources().getDrawable(R.drawable.ic_launcher),
                        android.graphics.drawable.Drawable.class,
                        gov.tak.api.commons.graphics.Bitmap.class))
                .setListener(new ToolbarItemAdapter() {
                    @Override
                    public void onClick(ToolbarItem item) {
                        AtakBroadcast.getInstance().sendBroadcast(
                            new Intent(PhoneManageMapComponent.SHOW_OPERATOR_PANE));
                    }
                })
                .setIdentifier(pluginContext.getPackageName())
                .build();
    }

    @Override
    public void onStart() {
        if (uiService != null) {
            uiService.addToolbarItem(toolbarItem);
        }

        MapView mapView = MapView.getMapView();
        if (mapView != null && pluginContext != null) {
            mapComponent = new PhoneManageMapComponent();
            mapComponent.onCreate(pluginContext, null, mapView);
        }
    }

    @Override
    public void onStop() {
        if (uiService != null) {
            uiService.removeToolbarItem(toolbarItem);
        }

        if (mapComponent != null) {
            MapView mapView = MapView.getMapView();
            if (mapView != null) {
                mapComponent.onDestroyImpl(pluginContext, mapView);
            }
        }
    }
}
