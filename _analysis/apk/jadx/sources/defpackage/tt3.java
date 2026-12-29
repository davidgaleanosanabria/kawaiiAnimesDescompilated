package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tt3 implements Executor {
    public final /* synthetic */ byte D;
    public final Object E;

    public tt3() {
        this.D = (byte) 4;
        kr8 kr8Var = new kr8(Looper.getMainLooper());
        Looper.getMainLooper();
        this.E = kr8Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.D;
        Object obj = this.E;
        switch (b) {
            case 0:
                Handler handler = (Handler) obj;
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 1:
                ((kr8) obj).post(runnable);
                return;
            case 2:
                ((ExecutorService) obj).execute(new x29(runnable, (byte) 0));
                return;
            case 3:
                ((kr8) obj).post(runnable);
                return;
            default:
                ((kr8) obj).post(runnable);
                return;
        }
    }

    public /* synthetic */ tt3(Object obj, byte b) {
        this.D = b;
        this.E = obj;
    }

    public tt3(Looper looper) {
        this.D = (byte) 1;
        this.E = new kr8(looper, (byte) 5);
    }
}
