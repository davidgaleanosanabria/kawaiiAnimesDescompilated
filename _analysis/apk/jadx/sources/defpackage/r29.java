package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class r29 implements mj2, jl2 {
    public static final AtomicReferenceFieldUpdater E = AtomicReferenceFieldUpdater.newUpdater(r29.class, Object.class, "result");
    public final mj2 D;
    private volatile Object result;

    public r29(mj2 mj2Var, Object obj) {
        this.D = mj2Var;
        this.result = obj;
    }

    public final Object b() throws Throwable {
        Object obj = this.result;
        il2 il2Var = il2.E;
        if (obj == il2Var) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = E;
            il2 il2Var2 = il2.D;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, il2Var, il2Var2)) {
                if (atomicReferenceFieldUpdater.get(this) != il2Var) {
                    obj = this.result;
                }
            }
            return il2.D;
        }
        if (obj == il2.F) {
            return il2.D;
        }
        if (obj instanceof tw8) {
            throw ((tw8) obj).D;
        }
        return obj;
    }

    @Override // defpackage.jl2
    public final jl2 getCallerFrame() {
        mj2 mj2Var = this.D;
        if (mj2Var instanceof jl2) {
            return (jl2) mj2Var;
        }
        return null;
    }

    @Override // defpackage.mj2
    public final xk2 getContext() {
        return this.D.getContext();
    }

    @Override // defpackage.mj2
    public final void resumeWith(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = E;
        while (true) {
            Object obj2 = this.result;
            il2 il2Var = il2.E;
            if (obj2 == il2Var) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, il2Var, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != il2Var) {
                    }
                }
                return;
            }
            il2 il2Var2 = il2.D;
            if (obj2 != il2Var2) {
                fi3.n("Already resumed");
                return;
            }
            il2 il2Var3 = il2.F;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, il2Var2, il2Var3)) {
                    this.D.resumeWith(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == il2Var2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.D;
    }
}
