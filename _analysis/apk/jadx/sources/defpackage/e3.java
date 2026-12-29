package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class e3 {
    public static final e3 c;
    public static final e3 d;
    public final boolean a;
    public final CancellationException b;

    static {
        if (k3.G) {
            d = null;
            c = null;
        } else {
            d = new e3(false, null);
            c = new e3(true, null);
        }
    }

    public e3(boolean z, CancellationException cancellationException) {
        this.a = z;
        this.b = cancellationException;
    }
}
