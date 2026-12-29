package androidx.room.driver;

import defpackage.b9a;
import defpackage.f29;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/room/driver/SupportSQLiteDriver;", "Lf29;", "Lb9a;", "openHelper", "<init>", "(Lb9a;)V", "", "fileName", "Landroidx/room/driver/SupportSQLiteConnection;", "open", "(Ljava/lang/String;)Landroidx/room/driver/SupportSQLiteConnection;", "Lb9a;", "getOpenHelper", "()Lb9a;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SupportSQLiteDriver implements f29 {
    private final b9a openHelper;

    public SupportSQLiteDriver(b9a b9aVar) {
        b9aVar.getClass();
        this.openHelper = b9aVar;
    }

    public final b9a getOpenHelper() {
        return this.openHelper;
    }

    public /* bridge */ /* synthetic */ boolean hasConnectionPool() {
        return false;
    }

    @Override // defpackage.f29
    public SupportSQLiteConnection open(String fileName) {
        fileName.getClass();
        return new SupportSQLiteConnection(this.openHelper.getWritableDatabase());
    }
}
