package com.spicycorp.phonemanage.ui;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.atakmap.android.dropdown.DropDown;
import com.atakmap.android.dropdown.DropDownReceiver;
import com.atakmap.android.maps.MapView;

import com.spicycorp.phonemanage.core.TakServerStatus;
import com.spicycorp.phonemanage.plugin.R;

/**
 * OSS reference build of the operator pane.
 *
 * Renders the same tab strip + cards layout as the closed-source build,
 * but with no business logic wired up. Tapping any action button toasts
 * "Not implemented in OSS build". The phones list is empty (the registry
 * is stubbed); only the Provisioning tab shows live data — the TAK
 * Server connection card uses the public ATAK SDK
 * {@link com.atakmap.comms.TAKServerListener} via {@link TakServerStatus}.
 *
 * Deleted from the OSS build:
 *  - All BroadcastReceivers for REGISTRY_CHANGED, CHAT_THREAD_CHANGED,
 *    AUDIT_CHANGED, RFSURVEY_*, LAUNCH_PLAYER, CLOSE_PLAYER, SHOW_PHONE_DETAIL,
 *    CAPTURE_STATE_CHANGED.
 *  - Debounce / refresh runnables.
 *  - Phone detail view binding (no detail wiring; list is empty so it
 *    isn't reachable).
 *  - Chat compose/send, RF audit dialog, capture session timeouts,
 *    mock-spawn dev gestures.
 */
public class OperatorPaneDropDownReceiver extends DropDownReceiver
        implements DropDown.OnStateListener {

    private static final String TAG = "OperatorPaneDropDown";

    private final Context pluginContext;
    private final MapView mapView;
    private final View dropDownView;

    public OperatorPaneDropDownReceiver(MapView mapView, Context pluginContext) {
        super(mapView);
        this.mapView = mapView;
        this.pluginContext = pluginContext;
        this.dropDownView = LayoutInflater.from(pluginContext)
                .inflate(R.layout.operator_pane, null);

        wireTabs();
        wireProvisioningForm();
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        Log.d(TAG, "Showing Operator Pane (action=" + action + ")");
        showDropDown(dropDownView, HALF_WIDTH, FULL_HEIGHT, FULL_WIDTH, HALF_HEIGHT, this);
        switchTab("phones");
    }

    public void disposeImpl() {
        // no-op
    }

    // ---- Tab switching ----

    private void wireTabs() {
        TextView phonesTab = dropDownView.findViewById(R.id.tab_phones);
        TextView provTab = dropDownView.findViewById(R.id.tab_provisioning);

        phonesTab.setOnClickListener(v -> switchTab("phones"));
        provTab.setOnClickListener(v -> switchTab("provisioning"));
    }

    private void switchTab(String which) {
        View phonesListView = dropDownView.findViewById(R.id.phones_list_view);
        View phoneDetailView = dropDownView.findViewById(R.id.phone_detail_view);
        View provView = dropDownView.findViewById(R.id.provisioning_view);
        TextView phonesTab = dropDownView.findViewById(R.id.tab_phones);
        TextView provTab = dropDownView.findViewById(R.id.tab_provisioning);

        boolean phonesActive = "phones".equals(which);
        boolean provActive = "provisioning".equals(which);

        phonesListView.setVisibility(phonesActive ? View.VISIBLE : View.GONE);
        phoneDetailView.setVisibility(View.GONE); // never reachable in OSS — registry is empty
        provView.setVisibility(provActive ? View.VISIBLE : View.GONE);

        int activeColor = pluginContext.getResources().getColor(R.color.pm_tab_active, null);
        int inactiveColor = pluginContext.getResources().getColor(R.color.pm_tab_inactive, null);
        phonesTab.setTextColor(phonesActive ? activeColor : inactiveColor);
        provTab.setTextColor(provActive ? activeColor : inactiveColor);

        if (phonesActive) {
            bindPhonesList();
        } else if (provActive) {
            bindProvisioning();
        }
    }

    // ---- Phones list (always empty in OSS) ----

    private void bindPhonesList() {
        TextView count = dropDownView.findViewById(R.id.phones_count);
        View emptyState = dropDownView.findViewById(R.id.phones_empty_state);
        View container = dropDownView.findViewById(R.id.phones_list_container);

        count.setText(pluginContext.getString(R.string.pm_phones_count_template, 0));
        if (container instanceof android.view.ViewGroup) {
            ((android.view.ViewGroup) container).removeAllViews();
        }
        emptyState.setVisibility(View.VISIBLE);
    }

    // ---- Provisioning ----

    private void bindProvisioning() {
        bindServerStatus();
        bindTailscaleStatus();
        wireServerActions();
        wireProvisioningTools();
    }

    private void wireProvisioningForm() {
        // Wired once on inflation; per-tab refresh happens in bindProvisioning.
    }

    private void bindServerStatus() {
        TextView statusText = dropDownView.findViewById(R.id.server_status_text);
        TextView subtitle = dropDownView.findViewById(R.id.server_status_subtitle);
        if (statusText == null) return;

        TakServerStatus tss = TakServerStatus.getInstance();
        if (!tss.isApiAvailable()) {
            statusText.setText(R.string.pm_server_status_unavailable);
            if (subtitle != null) subtitle.setVisibility(View.GONE);
            return;
        }
        if (tss.isConnected()) {
            String host = tss.getServerHost();
            int port = tss.getServerPort();
            String s = port > 0
                    ? pluginContext.getString(R.string.pm_server_connected_fmt, host, port)
                    : pluginContext.getString(R.string.pm_server_connected_no_port_fmt, host);
            statusText.setText(s);
        } else {
            statusText.setText(R.string.pm_server_disconnected);
        }
        if (subtitle != null) subtitle.setVisibility(View.GONE);
    }

    private void bindTailscaleStatus() {
        TextView statusLabel = dropDownView.findViewById(R.id.ts_token_status);
        EditText tokenInput = dropDownView.findViewById(R.id.ts_token_input);
        Button saveBtn = dropDownView.findViewById(R.id.ts_token_save);
        if (statusLabel != null) {
            statusLabel.setText(R.string.pm_tailscale_not_set);
        }
        if (saveBtn != null) {
            saveBtn.setOnClickListener(v -> notImplementedToast());
        }
    }

    private void wireServerActions() {
        Button wipe = dropDownView.findViewById(R.id.btn_wipe_server);
        if (wipe != null) wipe.setOnClickListener(v -> notImplementedToast());
    }

    private void wireProvisioningTools() {
        Button installPlugin = dropDownView.findViewById(R.id.btn_install_plugin);
        Button installOs = dropDownView.findViewById(R.id.btn_install_os);
        if (installPlugin != null) installPlugin.setOnClickListener(v -> notImplementedToast());
        if (installOs != null) installOs.setOnClickListener(v -> notImplementedToast());
    }

    // ---- DropDown.OnStateListener ----

    @Override
    public void onDropDownSelectionRemoved() { }

    @Override
    public void onDropDownVisible(boolean v) { }

    @Override
    public void onDropDownSizeChanged(double width, double height) { }

    @Override
    public void onDropDownClose() { }

    // ---- Helpers ----

    private void notImplementedToast() {
        Toast.makeText(pluginContext, R.string.pm_oss_not_implemented, Toast.LENGTH_SHORT).show();
    }
}
