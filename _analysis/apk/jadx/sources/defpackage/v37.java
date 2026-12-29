package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class v37 {
    public final AtomicReference a = new AtomicReference(null);
    public final c47 b = new c47();

    public final void a(s37 s37Var) {
        while (true) {
            AtomicReference atomicReference = this.a;
            s37 s37Var2 = (s37) atomicReference.get();
            if (s37Var2 != null && s37Var.a.compareTo(s37Var2.a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            do {
                if (atomicReference.compareAndSet(s37Var2, s37Var)) {
                    if (s37Var2 != null) {
                        s37Var2.b.m(new j44("Mutation interrupted", (byte) 0));
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == s37Var2);
        }
    }
}
