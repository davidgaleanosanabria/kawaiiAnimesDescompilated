/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u000bH\u00c6\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0014\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010!\u001a\u00020\"H\u00d6\u0081\u0004J\n\u0010#\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016\u00ca\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006$"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;", "", "id", "", "owner_id", "", "title", "body", "sent_at", "received_at", "is_read", "", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JJZ)V", "getId", "()Ljava/lang/String;", "getOwner_id", "()J", "getTitle", "getBody", "getSent_at", "getReceived_at", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class NotificationEntry {
    private final String id;
    private final long owner_id;
    private final String title;
    private final String body;
    private final long sent_at;
    private final long received_at;
    private final boolean is_read;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public NotificationEntry(String id, long owner_id, String title, String body, long sent_at, long received_at, boolean is_read) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)body, (String)"body");
        this.id = var1_1;
        this.owner_id = var2_2;
        this.title = title;
        this.body = body;
        this.sent_at = sent_at;
        this.received_at = received_at;
        this.is_read = is_read;
    }

    public final String getId() {
        return this.id;
    }

    public final long getOwner_id() {
        return this.owner_id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBody() {
        return this.body;
    }

    public final long getSent_at() {
        return this.sent_at;
    }

    private long getReceived_at() {
        return this.received_at;
    }

    public final boolean is_read() {
        return this.is_read;
    }

    private String component1() {
        return this.id;
    }

    private long component2() {
        return this.owner_id;
    }

    private String component3() {
        return this.title;
    }

    private String component4() {
        return this.body;
    }

    private long component5() {
        return this.sent_at;
    }

    private long component6() {
        return this.received_at;
    }

    private boolean component7() {
        return this.is_read;
    }

    /*
     * WARNING - void declaration
     */
    private static NotificationEntry copy(String id, long owner_id, String title, String body, long sent_at, long received_at, boolean is_read) {
        void var3_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)body, (String)"body");
        return new NotificationEntry(string2, (long)var1_1, (String)var3_2, body, sent_at, received_at, is_read);
    }

    private static /* synthetic */ NotificationEntry copy$default$32d7de82(NotificationEntry object, String string2, long l, String string3, String string4, long l2, long l3, boolean bl, int n) {
        if ((n & 1) != 0) {
            string2 = ((NotificationEntry)object).id;
        }
        if ((n & 2) != 0) {
            l = ((NotificationEntry)object).owner_id;
        }
        if ((n & 4) != 0) {
            string3 = ((NotificationEntry)object).title;
        }
        if ((n & 8) != 0) {
            string4 = ((NotificationEntry)object).body;
        }
        if ((n & 0x10) != 0) {
            l2 = ((NotificationEntry)object).sent_at;
        }
        if ((n & 0x20) != 0) {
            l3 = ((NotificationEntry)object).received_at;
        }
        if ((n & 0x40) != 0) {
            bl = ((NotificationEntry)object).is_read;
        }
        String string5 = string2;
        boolean bl2 = bl;
        long l4 = l3;
        long l5 = l2;
        String string6 = string4;
        string2 = string3;
        long l6 = l;
        object = string5;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"id");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"title");
        Intrinsics.checkNotNullParameter((Object)string6, (String)"body");
        return new NotificationEntry((String)object, l6, string2, string6, l5, l4, bl2);
    }

    public final String toString() {
        return "NotificationEntry(id=" + this.id + ", owner_id=" + this.owner_id + ", title=" + this.title + ", body=" + this.body + ", sent_at=" + this.sent_at + ", received_at=" + this.received_at + ", is_read=" + this.is_read + ")";
    }

    public final int hashCode() {
        int n = this.id.hashCode();
        n = n * 31 + Long.hashCode(this.owner_id);
        n = n * 31 + this.title.hashCode();
        n = n * 31 + this.body.hashCode();
        n = n * 31 + Long.hashCode(this.sent_at);
        n = n * 31 + Long.hashCode(this.received_at);
        n = n * 31 + Boolean.hashCode(this.is_read);
        return n;
    }

    public final boolean equals(Object other) {
        NotificationEntry notificationEntry;
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationEntry)) {
            return false;
        }
        notificationEntry = notificationEntry;
        if (!Intrinsics.areEqual((Object)this.id, (Object)notificationEntry.id)) {
            return false;
        }
        if (this.owner_id != notificationEntry.owner_id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.title, (Object)notificationEntry.title)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.body, (Object)notificationEntry.body)) {
            return false;
        }
        if (this.sent_at != notificationEntry.sent_at) {
            return false;
        }
        if (this.received_at != notificationEntry.received_at) {
            return false;
        }
        return this.is_read == notificationEntry.is_read;
    }
}

