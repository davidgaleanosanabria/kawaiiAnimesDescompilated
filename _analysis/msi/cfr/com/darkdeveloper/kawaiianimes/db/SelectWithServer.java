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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010!\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\"\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010\u00ca\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006#"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/SelectWithServer;", "", "id", "", "link", "", "language", "server_id", "episode_id", "updated_at", "server_name", "<init>", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getLink", "()Ljava/lang/String;", "getLanguage", "getServer_id", "getEpisode_id", "getUpdated_at", "getServer_name", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SelectWithServer {
    private final int id;
    private final String link;
    private final String language;
    private final int server_id;
    private final int episode_id;
    private final String updated_at;
    private final String server_name;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SelectWithServer(int id, String link, String language, int server_id, int episode_id, String updated_at, String server_name) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)server_name, (String)"server_name");
        this.id = var1_1;
        this.link = var2_2;
        this.language = var3_3;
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

    /*
     * WARNING - void declaration
     */
    private static SelectWithServer copy(int id, String link, String language, int server_id, int episode_id, String updated_at, String server_name) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)server_name, (String)"server_name");
        return new SelectWithServer(n, (String)var1_1, (String)var2_2, (int)var3_3, episode_id, updated_at, server_name);
    }

    private static /* synthetic */ SelectWithServer copy$default$47406ab3(SelectWithServer selectWithServer2, int n, String string2, String string3, int n2, int n3, String string4, String string5, int n4) {
        if ((n4 & 1) != 0) {
            n = selectWithServer2.id;
        }
        if ((n4 & 2) != 0) {
            string2 = selectWithServer2.link;
        }
        if ((n4 & 4) != 0) {
            string3 = selectWithServer2.language;
        }
        if ((n4 & 8) != 0) {
            n2 = selectWithServer2.server_id;
        }
        if ((n4 & 0x10) != 0) {
            n3 = selectWithServer2.episode_id;
        }
        if ((n4 & 0x20) != 0) {
            string4 = selectWithServer2.updated_at;
        }
        if ((n4 & 0x40) != 0) {
            string5 = selectWithServer2.server_name;
        }
        String string6 = string2;
        int n5 = n2;
        String string7 = string4;
        string4 = string5;
        String string8 = string7;
        n2 = n3;
        int n6 = n5;
        string2 = string3;
        String string9 = string6;
        int n7 = n;
        Intrinsics.checkNotNullParameter((Object)string9, (String)"link");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"language");
        Intrinsics.checkNotNullParameter((Object)string8, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"server_name");
        return new SelectWithServer(n7, string9, string2, n6, n2, string8, string4);
    }

    public final String toString() {
        return "SelectWithServer(id=" + this.id + ", link=" + this.link + ", language=" + this.language + ", server_id=" + this.server_id + ", episode_id=" + this.episode_id + ", updated_at=" + this.updated_at + ", server_name=" + this.server_name + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.link.hashCode();
        n = n * 31 + this.language.hashCode();
        n = n * 31 + Integer.hashCode(this.server_id);
        n = n * 31 + Integer.hashCode(this.episode_id);
        n = n * 31 + this.updated_at.hashCode();
        n = n * 31 + this.server_name.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        SelectWithServer selectWithServer2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectWithServer)) {
            return false;
        }
        selectWithServer2 = selectWithServer2;
        if (this.id != selectWithServer2.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.link, (Object)selectWithServer2.link)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.language, (Object)selectWithServer2.language)) {
            return false;
        }
        if (this.server_id != selectWithServer2.server_id) {
            return false;
        }
        if (this.episode_id != selectWithServer2.episode_id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updated_at, (Object)selectWithServer2.updated_at)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.server_name, (Object)selectWithServer2.server_name);
    }
}

