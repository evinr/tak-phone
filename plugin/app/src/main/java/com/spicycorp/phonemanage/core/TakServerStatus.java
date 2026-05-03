package com.spicycorp.phonemanage.core;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.atakmap.comms.NetConnectString;
import com.atakmap.comms.TAKServer;
import com.atakmap.comms.TAKServerListener;

import java.util.ArrayList;
import java.util.List;

/**
 * Wraps {@link TAKServerListener} for the operator pane's "TAK Server"
 * connection card. Polls every 5s while at least one listener is registered;
 * idle otherwise.
 */
public final class TakServerStatus {
    private static final String TAG = "TakServerStatus";

    private static final long POLL_INTERVAL_MS = 5_000L;

    public interface Listener {
        void onStatusChanged();
    }

    private static final TakServerStatus INSTANCE = new TakServerStatus();

    public static TakServerStatus getInstance() {
        return INSTANCE;
    }

    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final List<Listener> listeners = new ArrayList<>();

    private boolean apiAvailable = true;
    private boolean lastConnected = false;
    private String lastHost;
    private int lastPort = -1;
    private String lastLabel;

    private final Runnable pollRunnable = new Runnable() {
        @Override
        public void run() {
            refresh();
            synchronized (listeners) {
                if (!listeners.isEmpty()) {
                    mainHandler.postDelayed(this, POLL_INTERVAL_MS);
                }
            }
        }
    };

    private TakServerStatus() {
        refresh();
    }

    public boolean isConnected() {
        refresh();
        return lastConnected;
    }

    public String getServerHost() {
        return lastHost;
    }

    public int getServerPort() {
        return lastPort;
    }

    public String getServerLabel() {
        return lastLabel != null ? lastLabel : lastHost;
    }

    public boolean isApiAvailable() {
        return apiAvailable;
    }

    public void registerListener(Listener l) {
        if (l == null) return;
        synchronized (listeners) {
            if (!listeners.contains(l)) listeners.add(l);
            if (listeners.size() == 1) {
                mainHandler.removeCallbacks(pollRunnable);
                mainHandler.postDelayed(pollRunnable, POLL_INTERVAL_MS);
            }
        }
    }

    public void unregisterListener(Listener l) {
        if (l == null) return;
        synchronized (listeners) {
            listeners.remove(l);
            if (listeners.isEmpty()) {
                mainHandler.removeCallbacks(pollRunnable);
            }
        }
    }

    /** Recompute connection state. Cheap; safe to call from main thread. */
    public synchronized void refresh() {
        boolean prevConnected = lastConnected;
        String prevHost = lastHost;
        int prevPort = lastPort;

        boolean connected = false;
        String host = null;
        int port = -1;
        String label = null;

        try {
            TAKServerListener tsl = TAKServerListener.getInstance();
            apiAvailable = tsl != null;
            if (tsl != null) {
                TAKServer[] servers = tsl.getConnectedServers();
                if (servers != null && servers.length > 0) {
                    TAKServer s = servers[0];
                    String cs = s.getConnectString();
                    if (cs != null && !cs.isEmpty()) {
                        NetConnectString ncs = NetConnectString.fromString(cs);
                        if (ncs != null) {
                            host = ncs.getHost();
                            port = ncs.getPort();
                        }
                    }
                    if (host == null) {
                        // Fall back to URL form if connect-string parsing failed.
                        host = s.getURL(false);
                    }
                    label = host;
                    connected = host != null && !host.isEmpty();
                }
            }
        } catch (Throwable t) {
            apiAvailable = false;
            Log.w(TAG, "TAKServerListener access failed: " + t.getMessage());
        }

        lastConnected = connected;
        lastHost = host;
        lastPort = port;
        lastLabel = label;

        boolean changed = (prevConnected != connected)
                || !objEquals(prevHost, host)
                || prevPort != port;
        if (changed) {
            notifyListeners();
        }
    }

    private void notifyListeners() {
        List<Listener> snapshot;
        synchronized (listeners) {
            snapshot = new ArrayList<>(listeners);
        }
        for (Listener l : snapshot) {
            try { l.onStatusChanged(); } catch (Throwable ignored) { }
        }
    }

    private static boolean objEquals(Object a, Object b) {
        return a == null ? b == null : a.equals(b);
    }
}
