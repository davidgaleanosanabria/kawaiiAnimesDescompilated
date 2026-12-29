package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n7 implements Executor {
    public final /* synthetic */ byte D;

    public /* synthetic */ n7(byte b) {
        this.D = b;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.D) {
            case 0:
                ex2 ex2Var = q73.a;
                xv2 xv2Var = xv2.D;
                runnable.getClass();
                xv2Var.dispatch(fm3.D, runnable);
                break;
            case 1:
                oi0.S().g.h.execute(runnable);
                break;
            case 2:
                break;
            case 3:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }

    private final void a(Runnable runnable) {
    }
}
