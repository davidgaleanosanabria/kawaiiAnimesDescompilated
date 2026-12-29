package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface k29 extends AutoCloseable {
    /* JADX INFO: renamed from: bindBlob */
    void mo17bindBlob(int i, byte[] bArr);

    default void bindBoolean(int i, boolean z) {
        mo19bindLong(i, z ? 1L : 0L);
    }

    /* JADX INFO: renamed from: bindDouble */
    void mo18bindDouble(int i, double d);

    void bindFloat(int i, float f);

    void bindInt(int i, int i2);

    /* JADX INFO: renamed from: bindLong */
    void mo19bindLong(int i, long j);

    /* JADX INFO: renamed from: bindNull */
    void mo20bindNull(int i);

    /* JADX INFO: renamed from: bindText */
    void mo21bindText(int i, String str);

    /* JADX INFO: renamed from: clearBindings */
    void mo22clearBindings();

    byte[] getBlob(int i);

    default boolean getBoolean(int i) {
        return getLong(i) != 0;
    }

    int getColumnCount();

    String getColumnName(int i);

    default List getColumnNames() {
        int columnCount = getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i = 0; i < columnCount; i++) {
            arrayList.add(getColumnName(i));
        }
        return arrayList;
    }

    int getColumnType(int i);

    double getDouble(int i);

    float getFloat(int i);

    int getInt(int i);

    long getLong(int i);

    String getText(int i);

    boolean isNull(int i);

    void reset();

    boolean step();
}
