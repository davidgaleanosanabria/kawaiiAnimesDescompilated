package defpackage;

import java.net.ConnectException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class yf2 extends ConnectException {
    public final Throwable D;

    public yf2(String str, Throwable th) {
        super(str);
        this.D = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.D;
    }
}
