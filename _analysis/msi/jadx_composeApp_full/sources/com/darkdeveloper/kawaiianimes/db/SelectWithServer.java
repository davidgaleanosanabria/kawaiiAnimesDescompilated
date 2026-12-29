package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectWithServer.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SelectWithServer.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010Ê\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0002¨\u0006#"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SelectWithServer;", "", "id", "", "link", "", "language", "server_id", "episode_id", "updated_at", "server_name", "<init>", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getLink", "()Ljava/lang/String;", "getLanguage", "getServer_id", "getEpisode_id", "getUpdated_at", "getServer_name", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SelectWithServer {
    private final int id;
    private final String link;
    private final String language;
    private final int server_id;
    private final int episode_id;
    private final String updated_at;
    private final String server_name;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.link;
    }

    private String component3() {
        return this.language;
    }

    private int component4() {
        return this.server_id;
    }

    private int component5() {
        return this.episode_id;
    }

    private String component6() {
        return this.updated_at;
    }

    private String component7() {
        return this.server_name;
    }

    private static SelectWithServer copy(int id, String link, String language, int server_id, int episode_id, String updated_at, String server_name) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        Intrinsics.checkNotNullParameter(server_name, "server_name");
        return new SelectWithServer(id, link, language, server_id, episode_id, updated_at, server_name);
    }

    public final String toString() {
        return "SelectWithServer(id=" + this.id + ", link=" + this.link + ", language=" + this.language + ", server_id=" + this.server_id + ", episode_id=" + this.episode_id + ", updated_at=" + this.updated_at + ", server_name=" + this.server_name + ")";
    }

    public final int hashCode() {
        return (((((((((((Integer.hashCode(this.id) * 31) + this.link.hashCode()) * 31) + this.language.hashCode()) * 31) + Integer.hashCode(this.server_id)) * 31) + Integer.hashCode(this.episode_id)) * 31) + this.updated_at.hashCode()) * 31) + this.server_name.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectWithServer)) {
            return false;
        }
        SelectWithServer selectWithServer = (SelectWithServer) other;
        return this.id == selectWithServer.id && Intrinsics.areEqual(this.link, selectWithServer.link) && Intrinsics.areEqual(this.language, selectWithServer.language) && this.server_id == selectWithServer.server_id && this.episode_id == selectWithServer.episode_id && Intrinsics.areEqual(this.updated_at, selectWithServer.updated_at) && Intrinsics.areEqual(this.server_name, selectWithServer.server_name);
    }

    public SelectWithServer(int id, String link, String language, int server_id, int episode_id, String updated_at, String server_name) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        Intrinsics.checkNotNullParameter(server_name, "server_name");
        this.id = id;
        this.link = link;
        this.language = language;
        this.server_id = server_id;
        this.episode_id = episode_id;
        this.updated_at = updated_at;
        this.server_name = server_name;
    }

    private int getId() {
        return this.id;
    }

    private String getLink() {
        return this.link;
    }

    private String getLanguage() {
        return this.language;
    }

    private int getServer_id() {
        return this.server_id;
    }

    private int getEpisode_id() {
        return this.episode_id;
    }

    private String getUpdated_at() {
        return this.updated_at;
    }

    private String getServer_name() {
        return this.server_name;
    }

    private static /* synthetic */ SelectWithServer copy$default$47406ab3(SelectWithServer selectWithServer, int i, String str, String str2, int i2, int i3, String str3, String str4, int i4) {
        if ((i4 & 1) != 0) {
            i = selectWithServer.id;
        }
        if ((i4 & 2) != 0) {
            str = selectWithServer.link;
        }
        if ((i4 & 4) != 0) {
            str2 = selectWithServer.language;
        }
        if ((i4 & 8) != 0) {
            i2 = selectWithServer.server_id;
        }
        if ((i4 & 16) != 0) {
            i3 = selectWithServer.episode_id;
        }
        if ((i4 & 32) != 0) {
            str3 = selectWithServer.updated_at;
        }
        if ((i4 & 64) != 0) {
            str4 = selectWithServer.server_name;
        }
        String str5 = str;
        String str6 = str2;
        String str7 = str3;
        String str8 = str4;
        Intrinsics.checkNotNullParameter(str5, "link");
        Intrinsics.checkNotNullParameter(str6, "language");
        Intrinsics.checkNotNullParameter(str7, "updated_at");
        Intrinsics.checkNotNullParameter(str8, "server_name");
        return new SelectWithServer(i, str5, str6, i2, i3, str7, str8);
    }
}
