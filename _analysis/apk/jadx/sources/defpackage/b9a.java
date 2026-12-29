package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface b9a extends Closeable {
    String getDatabaseName();

    w8a getReadableDatabase();

    w8a getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z);
}
