package com.spicycorp.phonemanage.core;

import java.util.Collections;
import java.util.List;

/**
 * Stubbed in the OSS reference build.
 *
 * The closed-source store accumulates chat messages per phone (both
 * outgoing-from-operator and incoming GeoChat from the phone) and
 * broadcasts ACTION_CHAT_THREAD_CHANGED on append. The data class is
 * preserved (declarative shape only); all methods are no-op or return
 * empty.
 */
public final class ChatThreadStore {

    public static final String ACTION_CHAT_THREAD_CHANGED =
            "com.spicycorp.phonemanage.CHAT_THREAD_CHANGED";
    public static final String EXTRA_PHONE_UID = "phoneUid";

    public static final class ChatMessage {
        public enum Direction { OUTGOING, INCOMING }

        public final Direction direction;
        public final String text;
        public final long timestampMs;
        public final boolean emergency;
        public final boolean delivered;

        public ChatMessage(Direction direction, String text, long timestampMs,
                           boolean emergency, boolean delivered) {
            this.direction = direction;
            this.text = text;
            this.timestampMs = timestampMs;
            this.emergency = emergency;
            this.delivered = delivered;
        }
    }

    private static final ChatThreadStore INSTANCE = new ChatThreadStore();

    public static ChatThreadStore getInstance() {
        return INSTANCE;
    }

    private ChatThreadStore() { }

    public void append(String phoneUid, ChatMessage msg) {
        // no-op (stubbed in OSS build)
    }

    public List<ChatMessage> threadFor(String phoneUid) {
        return Collections.emptyList();
    }

    public void clearThread(String phoneUid) {
        // no-op (stubbed in OSS build)
    }

    public void clearAll() {
        // no-op (stubbed in OSS build)
    }
}
