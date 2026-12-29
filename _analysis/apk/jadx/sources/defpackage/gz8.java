package defpackage;

import androidx.room.DatabaseConfiguration;
import androidx.room.RoomDatabase;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gz8 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ RoomDatabase E;

    public /* synthetic */ gz8(RoomDatabase roomDatabase, byte b) {
        this.D = b;
        this.E = roomDatabase;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        RoomDatabase roomDatabase = this.E;
        switch (b) {
            case 0:
                return RoomDatabase.endTransaction$lambda$9(roomDatabase, (w8a) obj);
            case 1:
                return RoomDatabase.createConnectionManager$lambda$1(roomDatabase, (DatabaseConfiguration) obj);
            default:
                return RoomDatabase.beginTransaction$lambda$8(roomDatabase, (w8a) obj);
        }
    }
}
