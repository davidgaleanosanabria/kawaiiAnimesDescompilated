package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadsOverlays.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DeleteRequest.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J-\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rÊ\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DeleteRequest;", "", "ids", "", "", "title", "all", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Z)V", "getIds", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "getAll", "()Z", "heading", "getHeading", "detail", "getDetail", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DeleteRequest {
    private final List<String> ids;
    private final String title;
    private final boolean all;

    @JvmField
    public static final int $stable = 8;

    private List<String> component1() {
        return this.ids;
    }

    private String component2() {
        return this.title;
    }

    private boolean component3() {
        return this.all;
    }

    private static DeleteRequest copy(List<String> ids, String title, boolean all) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(title, "title");
        return new DeleteRequest(ids, title, all);
    }

    public final String toString() {
        return "DeleteRequest(ids=" + this.ids + ", title=" + this.title + ", all=" + this.all + ")";
    }

    public final int hashCode() {
        return (((this.ids.hashCode() * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.all);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteRequest)) {
            return false;
        }
        DeleteRequest deleteRequest = (DeleteRequest) other;
        return Intrinsics.areEqual(this.ids, deleteRequest.ids) && Intrinsics.areEqual(this.title, deleteRequest.title) && this.all == deleteRequest.all;
    }

    public DeleteRequest(List<String> list, String title, boolean all) {
        Intrinsics.checkNotNullParameter(list, "ids");
        Intrinsics.checkNotNullParameter(title, "title");
        this.ids = list;
        this.title = title;
        this.all = all;
    }

    public /* synthetic */ DeleteRequest(List list, String str, boolean z, int i) {
        this(list, str, false);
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
            return "¿Eliminar todas las descargas?";
        }
        return this.ids.size() == 1 ? "¿Eliminar esta descarga?" : "¿Eliminar " + this.ids.size() + " descargas?";
    }

    public final String getDetail() {
        return this.all ? "Se borrarán " + this.ids.size() + " capítulos del dispositivo y no se pueden recuperar" : "Se borrará del dispositivo y no se puede recuperar";
    }

    private static /* synthetic */ DeleteRequest copy$default$5cc56bf5(DeleteRequest deleteRequest, List list, String str, boolean z, int i) {
        if ((i & 1) != 0) {
            list = deleteRequest.ids;
        }
        if ((i & 2) != 0) {
            str = deleteRequest.title;
        }
        if ((i & 4) != 0) {
            z = deleteRequest.all;
        }
        List list2 = list;
        String str2 = str;
        Intrinsics.checkNotNullParameter(list2, "ids");
        Intrinsics.checkNotNullParameter(str2, "title");
        return new DeleteRequest(list2, str2, z);
    }
}
