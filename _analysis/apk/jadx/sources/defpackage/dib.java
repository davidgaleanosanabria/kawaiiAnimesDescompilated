package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class dib implements yb5 {
    private final jr1 reader;

    public dib(InputStream inputStream) {
        inputStream.getClass();
        this.reader = new jr1(inputStream, kr1.a);
    }

    @Override // defpackage.yb5
    public int read(char[] cArr, int i, int i2) {
        cArr.getClass();
        return this.reader.read(cArr, i, i2);
    }

    public final void release() {
        this.reader.release();
    }
}
