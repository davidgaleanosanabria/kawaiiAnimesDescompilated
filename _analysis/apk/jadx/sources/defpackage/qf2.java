package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qf2 implements Executor {
    public final /* synthetic */ byte D;
    public final /* synthetic */ Object E;

    public /* synthetic */ qf2(Object obj, byte b) {
        this.D = b;
        this.E = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.D;
        Object obj = this.E;
        switch (b) {
            case 0:
                ((Handler) obj).post(runnable);
                break;
            default:
                ((eca) obj).d(runnable);
                break;
        }
    }
}
