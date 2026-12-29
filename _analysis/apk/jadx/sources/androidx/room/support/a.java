package androidx.room.support;

import defpackage.e9a;
import defpackage.vd4;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements vd4 {
    public final /* synthetic */ byte D;

    public /* synthetic */ a(byte b) {
        this.D = b;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        e9a e9aVar = (e9a) obj;
        switch (this.D) {
            case 0:
                return Long.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteStatement.simpleQueryForLong$lambda$3(e9aVar));
            case 1:
                return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteStatement.simpleQueryForString$lambda$4(e9aVar);
            case 2:
                return Integer.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteStatement.executeUpdateDelete$lambda$1(e9aVar));
            case 3:
                return Long.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteStatement.executeInsert$lambda$2(e9aVar));
            default:
                return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteStatement.execute$lambda$0(e9aVar);
        }
    }
}
