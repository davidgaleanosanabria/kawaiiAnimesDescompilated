/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0004H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J-\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bH\u00d6\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0004H\u00d6\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\r\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DeleteRequest;", "", "ids", "", "", "title", "all", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Z)V", "getIds", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "getAll", "()Z", "heading", "getHeading", "detail", "getDetail", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class DeleteRequest {
    private final List<String> ids;
    private final String title;
    private final boolean all;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public DeleteRequest(List<String> ids, String title, boolean all) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(ids, (String)"ids");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        this.ids = var1_1;
        this.title = var2_2;
        this.all = var3_3;
    }

    public /* synthetic */ DeleteRequest(List list, String string2, boolean bl, int n) {
        this(list, string2, false);
    }

    public final List<String> getIds() {
        return this.ids;
    }

    public final String getTitle() {
        return this.title;
    }

    private boolean getAll() {
        return this.all;
    }

    public final String getHeading() {
        if (this.all) {
            return "\u00bfEliminar todas las descargas?";
        }
        if (this.ids.size() == 1) {
            return "\u00bfEliminar esta descarga?";
        }
        return "\u00bfEliminar " + this.ids.size() + " descargas?";
    }

    public final String getDetail() {
        if (this.all) {
            return "Se borrar\u00e1n " + this.ids.size() + " cap\u00edtulos del dispositivo y no se pueden recuperar";
        }
        return "Se borrar\u00e1 del dispositivo y no se puede recuperar";
    }

    private List<String> component1() {
        return this.ids;
    }

    private String component2() {
        return this.title;
    }

    private boolean component3() {
        return this.all;
    }

    /*
     * WARNING - void declaration
     */
    private static DeleteRequest copy(List<String> ids, String title, boolean all) {
        void var2_2;
        void var1_1;
        List<String> list;
        Intrinsics.checkNotNullParameter(ids, (String)"ids");
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        return new DeleteRequest(list, (String)var1_1, (boolean)var2_2);
    }

    private static /* synthetic */ DeleteRequest copy$default$5cc56bf5(DeleteRequest object, List object2, String string2, boolean bl, int n) {
        if ((n & 1) != 0) {
            object2 = ((DeleteRequest)object).ids;
        }
        if ((n & 2) != 0) {
            string2 = ((DeleteRequest)object).title;
        }
        if ((n & 4) != 0) {
            bl = ((DeleteRequest)object).all;
        }
        List<String> list = object2;
        boolean bl2 = bl;
        object2 = string2;
        object = list;
        Intrinsics.checkNotNullParameter(list, (String)"ids");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"title");
        return new DeleteRequest((List<String>)object, (String)object2, bl2);
    }

    public final String toString() {
        return "DeleteRequest(ids=" + this.ids + ", title=" + this.title + ", all=" + this.all + ")";
    }

    public final int hashCode() {
        int n = ((Object)this.ids).hashCode();
        n = n * 31 + this.title.hashCode();
        n = n * 31 + Boolean.hashCode(this.all);
        return n;
    }

    public final boolean equals(Object other) {
        DeleteRequest deleteRequest;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteRequest)) {
            return false;
        }
        deleteRequest = deleteRequest;
        if (!Intrinsics.areEqual(this.ids, deleteRequest.ids)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.title, (Object)deleteRequest.title)) {
            return false;
        }
        return this.all == deleteRequest.all;
    }
}

