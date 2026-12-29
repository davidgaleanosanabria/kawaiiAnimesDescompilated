package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class ew4 implements hl2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater G;
    public static final wl0 H;
    public final bw4 D;
    public hy4 E;
    public uy4 F;
    private volatile /* synthetic */ int received = 0;

    static {
        ln5 ln5VarC;
        ql5 ql5VarB = pq8.a.b(Object.class);
        try {
            ln5VarC = pq8.c(Object.class);
        } catch (Throwable unused) {
            ln5VarC = null;
        }
        H = new wl0("CustomResponse", new l6b(ql5VarB, false, ln5VarC));
        G = AtomicIntegerFieldUpdater.newUpdater(ew4.class, "received");
    }

    public ew4(bw4 bw4Var) {
        this.D = bw4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009f, code lost:
    
        if (r8 == r5) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.l6b r7, defpackage.mj2 r8) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew4.a(l6b, mj2):java.lang.Object");
    }

    public boolean c() {
        return false;
    }

    public final hy4 e() {
        hy4 hy4Var = this.E;
        if (hy4Var != null) {
            return hy4Var;
        }
        vc5.b0("request");
        throw null;
    }

    public final uy4 f() {
        uy4 uy4Var = this.F;
        if (uy4Var != null) {
            return uy4Var;
        }
        vc5.b0("response");
        throw null;
    }

    public final tf2 getAttributes() {
        return e().getAttributes();
    }

    @Override // defpackage.hl2
    public final xk2 k() {
        return f().k();
    }

    public final String toString() {
        return "HttpClientCall[" + e().getUrl() + ", " + f().g() + s1.END_LIST;
    }
}
