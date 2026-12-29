package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fyc {
    public static final fyc d = new fyc();
    public final Runnable a;
    public final Executor b;
    public fyc c;

    public fyc() {
        this.a = null;
        this.b = null;
    }

    public fyc(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
