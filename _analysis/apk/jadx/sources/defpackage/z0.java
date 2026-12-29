package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {
    public static final z0 d = new z0();
    public final Runnable a;
    public final Executor b;
    public z0 c;

    public z0() {
        this.a = null;
        this.b = null;
    }

    public z0(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
