package defpackage;

import androidx.room.support.AutoClosingRoomOpenHelper;
import androidx.work.impl.model.WorkSpecDao_Impl;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pr0 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ int E;

    public /* synthetic */ pr0(int i, byte b) {
        this.D = b;
        this.E = i;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        int i = this.E;
        switch (b) {
            case 0:
                return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.setMaxSqlCacheSize$lambda$11(i, (w8a) obj);
            case 1:
                return AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase._set_version_$lambda$1(i, (w8a) obj);
            case 2:
                return Boolean.valueOf(AutoClosingRoomOpenHelper.AutoClosingSupportSQLiteDatabase.needUpgrade$lambda$9(i, (w8a) obj));
            case 3:
                ((Integer) obj).intValue();
                throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + i + '.');
            case 4:
                nc3 nc3Var = (nc3) obj;
                nc3Var.getClass();
                return Boolean.valueOf(nc3Var.c == i);
            case 5:
                return Boolean.valueOf(((ea4) obj).n1(i));
            case 6:
                return WorkSpecDao_Impl.getAllEligibleWorkSpecsForScheduling$lambda$0("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", i, (e29) obj);
            default:
                return WorkSpecDao_Impl.getEligibleWorkForScheduling$lambda$0("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", i, (e29) obj);
        }
    }
}
