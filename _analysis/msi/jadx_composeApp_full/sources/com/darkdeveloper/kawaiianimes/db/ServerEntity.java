package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServerEntity.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/ServerEntity.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001 B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012JD\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012Ê\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002¨\u0006!"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/ServerEntity;", "", "id", "", "name", "", "position", "embed", "status", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getPosition", "getEmbed", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/db/ServerEntity;", "equals", "", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ServerEntity {
    private final int id;
    private final String name;
    private final int position;
    private final String embed;
    private final Integer status;

    @JvmField
    private static int $stable;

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

    private static ServerEntity copy(int id, String name, int position, String embed, Integer status) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ServerEntity(id, name, position, embed, status);
    }

    public final String toString() {
        return "ServerEntity(id=" + this.id + ", name=" + this.name + ", position=" + this.position + ", embed=" + this.embed + ", status=" + this.status + ")";
    }

    public final int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.position)) * 31) + (this.embed == null ? 0 : this.embed.hashCode())) * 31) + (this.status == null ? 0 : this.status.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServerEntity)) {
            return false;
        }
        ServerEntity serverEntity = (ServerEntity) other;
        return this.id == serverEntity.id && Intrinsics.areEqual(this.name, serverEntity.name) && this.position == serverEntity.position && Intrinsics.areEqual(this.embed, serverEntity.embed) && Intrinsics.areEqual(this.status, serverEntity.status);
    }

    public ServerEntity(int id, String name, int position, String embed, Integer status) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id;
        this.name = name;
        this.position = position;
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

    /* JADX INFO: compiled from: ServerEntity.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bÊ\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/ServerEntity$Adapter;", "", "idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "positionAdapter", "statusAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getIdAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getPositionAdapter", "getStatusAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> idAdapter;
        private final ColumnAdapter<Integer, Long> positionAdapter;
        private final ColumnAdapter<Integer, Long> statusAdapter;

        @JvmField
        private static int $stable;

        public Adapter(ColumnAdapter<Integer, Long> columnAdapter, ColumnAdapter<Integer, Long> columnAdapter2, ColumnAdapter<Integer, Long> columnAdapter3) {
            Intrinsics.checkNotNullParameter(columnAdapter, "idAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter2, "positionAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter3, "statusAdapter");
            this.idAdapter = columnAdapter;
            this.positionAdapter = columnAdapter2;
            this.statusAdapter = columnAdapter3;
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

    private static /* synthetic */ ServerEntity copy$default$3b814ab9(ServerEntity serverEntity, int i, String str, int i2, String str2, Integer num, int i3) {
        if ((i3 & 1) != 0) {
            i = serverEntity.id;
        }
        if ((i3 & 2) != 0) {
            str = serverEntity.name;
        }
        if ((i3 & 4) != 0) {
            i2 = serverEntity.position;
        }
        if ((i3 & 8) != 0) {
            str2 = serverEntity.embed;
        }
        if ((i3 & 16) != 0) {
            num = serverEntity.status;
        }
        String str3 = str;
        Intrinsics.checkNotNullParameter(str3, "name");
        return new ServerEntity(i, str3, i2, str2, num);
    }
}
