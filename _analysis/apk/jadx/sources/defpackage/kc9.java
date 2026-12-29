package defpackage;

import java.io.Closeable;
import java.nio.channels.SelectableChannel;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kc9 implements Closeable, w83 {
    public static final /* synthetic */ long F = tj0.a.objectFieldOffset(kc9.class.getDeclaredField("_interestedOps"));
    public final AtomicBoolean D = new AtomicBoolean(false);
    public final ib5 E = new ib5();
    private volatile /* synthetic */ int _interestedOps = 0;

    public abstract SelectableChannel e();

    public final int n() {
        return this._interestedOps;
    }

    public final void q(ic9 ic9Var, boolean z) {
        byte b = ic9Var.D;
        while (true) {
            int i = this._interestedOps;
            kc9 kc9Var = this;
            if (tj0.a.compareAndSwapInt(kc9Var, F, i, z ? i | b : (~b) & i)) {
                return;
            } else {
                this = kc9Var;
            }
        }
    }
}
