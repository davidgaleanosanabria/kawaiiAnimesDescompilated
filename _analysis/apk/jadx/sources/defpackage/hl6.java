package defpackage;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hl6 extends yk6 {
    public final ReferenceQueue J;

    public hl6(jl6 jl6Var, int i) {
        super(jl6Var, i);
        this.J = new ReferenceQueue();
    }

    @Override // defpackage.yk6
    public final void c() {
        while (this.J.poll() != null) {
        }
    }

    @Override // defpackage.yk6
    public final void d() {
        ReferenceQueue referenceQueue = this.J;
        int i = 0;
        do {
            Object objPoll = referenceQueue.poll();
            if (objPoll == null) {
                return;
            }
            wk6 wk6Var = (wk6) objPoll;
            jl6 jl6Var = this.D;
            jl6Var.getClass();
            int iB = wk6Var.b();
            yk6 yk6VarB = jl6Var.b(iB);
            yk6VarB.lock();
            try {
                AtomicReferenceArray atomicReferenceArray = yk6VarB.H;
                int length = iB & (atomicReferenceArray.length() - 1);
                wk6 wk6Var2 = (wk6) atomicReferenceArray.get(length);
                for (wk6 wk6VarA = wk6Var2; wk6VarA != null; wk6VarA = wk6VarA.a()) {
                    if (wk6VarA == wk6Var) {
                        yk6VarB.F++;
                        wk6 wk6VarG = yk6VarB.g(wk6Var2, wk6VarA);
                        int i2 = yk6VarB.E - 1;
                        atomicReferenceArray.set(length, wk6VarG);
                        yk6VarB.E = i2;
                        break;
                    }
                }
                yk6VarB.unlock();
                i++;
            } catch (Throwable th) {
                yk6VarB.unlock();
                throw th;
            }
        } while (i != 16);
    }

    @Override // defpackage.yk6
    public final yk6 i() {
        return this;
    }
}
