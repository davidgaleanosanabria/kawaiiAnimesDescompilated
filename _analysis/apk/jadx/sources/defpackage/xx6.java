package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class xx6 implements Executor {
    public final /* synthetic */ byte D;
    public final /* synthetic */ Executor E;
    public final /* synthetic */ Object F;

    public /* synthetic */ xx6(Executor executor, Object obj, byte b) {
        this.D = b;
        this.E = executor;
        this.F = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.D;
        Executor executor = this.E;
        switch (b) {
            case 0:
                try {
                    executor.execute(runnable);
                } catch (RejectedExecutionException e) {
                    ((j84) this.F).l(e);
                    return;
                }
                break;
            default:
                ((ExecutorService) executor).execute(runnable);
                break;
        }
    }
}
