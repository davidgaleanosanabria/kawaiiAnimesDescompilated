package defpackage;

import androidx.work.ListenableFutureKt;
import androidx.work.WorkerKt;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jb6 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ AtomicBoolean E;
    public final /* synthetic */ fi1 F;
    public final /* synthetic */ sd4 G;

    public /* synthetic */ jb6(AtomicBoolean atomicBoolean, fi1 fi1Var, sd4 sd4Var, byte b) {
        this.D = b;
        this.E = atomicBoolean;
        this.F = fi1Var;
        this.G = sd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        sd4 sd4Var = this.G;
        fi1 fi1Var = this.F;
        AtomicBoolean atomicBoolean = this.E;
        switch (b) {
            case 0:
                ListenableFutureKt.executeAsync$lambda$0$1(atomicBoolean, fi1Var, sd4Var);
                break;
            default:
                WorkerKt.future$lambda$0$1(atomicBoolean, fi1Var, sd4Var);
                break;
        }
    }
}
