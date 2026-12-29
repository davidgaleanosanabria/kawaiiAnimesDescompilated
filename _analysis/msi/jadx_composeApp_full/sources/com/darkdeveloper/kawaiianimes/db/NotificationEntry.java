package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationEntry.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/NotificationEntry.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002¨\u0006$"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;", "", "id", "", "owner_id", "", "title", "body", "sent_at", "received_at", "is_read", "", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JJZ)V", "getId", "()Ljava/lang/String;", "getOwner_id", "()J", "getTitle", "getBody", "getSent_at", "getReceived_at", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class NotificationEntry {
    private final String id;
    private final long owner_id;
    private final String title;
    private final String body;
    private final long sent_at;
    private final long received_at;
    private final boolean is_read;

    @JvmField
    public static final int $stable = 0;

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

    private static NotificationEntry copy(String id, long owner_id, String title, String body, long sent_at, long received_at, boolean is_read) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        return new NotificationEntry(id, owner_id, title, body, sent_at, received_at, is_read);
    }

    public final String toString() {
        String str = this.id;
        long j = this.owner_id;
        String str2 = this.title;
        String str3 = this.body;
        long j2 = this.sent_at;
        long j3 = this.received_at;
        boolean z = this.is_read;
        return "NotificationEntry(id=" + str + ", owner_id=" + j + ", title=" + str + ", body=" + str2 + ", sent_at=" + str3 + ", received_at=" + j2 + ", is_read=" + str + ")";
    }

    public final int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + Long.hashCode(this.owner_id)) * 31) + this.title.hashCode()) * 31) + this.body.hashCode()) * 31) + Long.hashCode(this.sent_at)) * 31) + Long.hashCode(this.received_at)) * 31) + Boolean.hashCode(this.is_read);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationEntry)) {
            return false;
        }
        NotificationEntry notificationEntry = (NotificationEntry) other;
        return Intrinsics.areEqual(this.id, notificationEntry.id) && this.owner_id == notificationEntry.owner_id && Intrinsics.areEqual(this.title, notificationEntry.title) && Intrinsics.areEqual(this.body, notificationEntry.body) && this.sent_at == notificationEntry.sent_at && this.received_at == notificationEntry.received_at && this.is_read == notificationEntry.is_read;
    }

    public NotificationEntry(String id, long owner_id, String title, String body, long sent_at, long received_at, boolean is_read) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        this.id = id;
        this.owner_id = owner_id;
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

    private static /* synthetic */ NotificationEntry copy$default$32d7de82(NotificationEntry notificationEntry, String str, long j, String str2, String str3, long j2, long j3, boolean z, int i) {
        if ((i & 1) != 0) {
            str = notificationEntry.id;
        }
        if ((i & 2) != 0) {
            j = notificationEntry.owner_id;
        }
        if ((i & 4) != 0) {
            str2 = notificationEntry.title;
        }
        if ((i & 8) != 0) {
            str3 = notificationEntry.body;
        }
        if ((i & 16) != 0) {
            j2 = notificationEntry.sent_at;
        }
        if ((i & 32) != 0) {
            j3 = notificationEntry.received_at;
        }
        if ((i & 64) != 0) {
            z = notificationEntry.is_read;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        Intrinsics.checkNotNullParameter(str4, "id");
        Intrinsics.checkNotNullParameter(str5, "title");
        Intrinsics.checkNotNullParameter(str6, "body");
        return new NotificationEntry(str4, j, str5, str6, j2, j3, z);
    }
}
