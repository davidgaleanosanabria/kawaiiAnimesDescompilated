package androidx.room.migration;

import defpackage.vd4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "startVersion", "endVersion", "Lkotlin/Function1;", "Lw8a;", "Loab;", "migrate", "Landroidx/room/migration/Migration;", "Migration", "(IILvd4;)Landroidx/room/migration/Migration;", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class MigrationKt {
    public static final Migration Migration(int i, int i2, vd4 vd4Var) {
        vd4Var.getClass();
        return new MigrationImpl(i, i2, vd4Var);
    }
}
