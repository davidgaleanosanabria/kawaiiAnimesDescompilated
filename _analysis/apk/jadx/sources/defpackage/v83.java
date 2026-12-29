package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class v83 implements w83 {
    public final ScheduledFuture D;

    public v83(ScheduledFuture scheduledFuture) {
        this.D = scheduledFuture;
    }

    @Override // defpackage.w83
    public final void a() {
        this.D.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.D + s1.END_LIST;
    }
}
