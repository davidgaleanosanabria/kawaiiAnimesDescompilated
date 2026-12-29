package defpackage;

import androidx.work.impl.WorkerWrapper;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ywb implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WorkerWrapper b;

    public /* synthetic */ ywb(WorkerWrapper workerWrapper, byte b) {
        this.a = b;
        this.b = workerWrapper;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        WorkerWrapper workerWrapper = this.b;
        switch (b) {
            case 0:
                return WorkerWrapper.runWorker$lambda$0(workerWrapper);
            default:
                return WorkerWrapper.trySetRunning$lambda$0(workerWrapper);
        }
    }
}
