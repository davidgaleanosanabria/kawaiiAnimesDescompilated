package defpackage;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public interface gr9 extends Closeable, Flushable {
    void H(long j, o81 o81Var);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    tna h();
}
