/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.ColumnAdapter
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001 B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012JD\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012\u00ca\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006!"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/ServerEntity;", "", "id", "", "name", "", "position", "embed", "status", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getPosition", "getEmbed", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/db/ServerEntity;", "equals", "", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ServerEntity {
    private final int id;
    private final String name;
    private final int position;
    private final String embed;
    private final Integer status;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ServerEntity(int id, String name, int position, String embed, Integer status) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.id = var1_1;
        this.name = var2_2;
        this.position = var3_3;
        this.embed = embed;
        this.status = status;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getEmbed() {
        return this.embed;
    }

    public final Integer getStatus() {
        return this.status;
    }

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private int component3() {
        return this.position;
    }

    private String component4() {
        return this.embed;
    }

    private Integer component5() {
        return this.status;
    }

    /*
     * WARNING - void declaration
     */
    private static ServerEntity copy(int id, String name, int position, String embed, Integer status) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return new ServerEntity(n, (String)var1_1, (int)var2_2, (String)var3_3, status);
    }

    private static /* synthetic */ ServerEntity copy$default$3b814ab9(ServerEntity serverEntity, int n, String string2, int n2, String object, Integer n3, int n4) {
        if ((n4 & 1) != 0) {
            n = serverEntity.id;
        }
        if ((n4 & 2) != 0) {
            string2 = serverEntity.name;
        }
        if ((n4 & 4) != 0) {
            n2 = serverEntity.position;
        }
        if ((n4 & 8) != 0) {
            object = serverEntity.embed;
        }
        if ((n4 & 0x10) != 0) {
            n3 = serverEntity.status;
        }
        String string3 = object;
        object = n3;
        String string4 = string3;
        int n5 = n2;
        String string5 = string2;
        int n6 = n;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"name");
        return new ServerEntity(n6, string5, n5, string4, (Integer)object);
    }

    public final String toString() {
        return "ServerEntity(id=" + this.id + ", name=" + this.name + ", position=" + this.position + ", embed=" + this.embed + ", status=" + this.status + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.name.hashCode();
        n = n * 31 + Integer.hashCode(this.position);
        n = n * 31 + (this.embed == null ? 0 : this.embed.hashCode());
        n = n * 31 + (this.status == null ? 0 : ((Object)this.status).hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        ServerEntity serverEntity;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServerEntity)) {
            return false;
        }
        serverEntity = serverEntity;
        if (this.id != serverEntity.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)serverEntity.name)) {
            return false;
        }
        if (this.position != serverEntity.position) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.embed, (Object)serverEntity.embed)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.status, (Object)serverEntity.status);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b\u00ca\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000e"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;", "", "idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "positionAdapter", "statusAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getIdAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getPositionAdapter", "getStatusAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> idAdapter;
        private final ColumnAdapter<Integer, Long> positionAdapter;
        private final ColumnAdapter<Integer, Long> statusAdapter;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Adapter(ColumnAdapter<Integer, Long> idAdapter, ColumnAdapter<Integer, Long> positionAdapter, ColumnAdapter<Integer, Long> statusAdapter) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(idAdapter, (String)"idAdapter");
            Intrinsics.checkNotNullParameter(positionAdapter, (String)"positionAdapter");
            Intrinsics.checkNotNullParameter(statusAdapter, (String)"statusAdapter");
            this.idAdapter = var1_1;
            this.positionAdapter = var2_2;
            this.statusAdapter = var3_3;
        }

        public final ColumnAdapter<Integer, Long> getIdAdapter() {
            return this.idAdapter;
        }

        public final ColumnAdapter<Integer, Long> getPositionAdapter() {
            return this.positionAdapter;
        }

        public final ColumnAdapter<Integer, Long> getStatusAdapter() {
            return this.statusAdapter;
        }
    }
}

