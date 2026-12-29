package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ne9 extends qb9 {
    public final /* synthetic */ AtomicReferenceArray J;

    public ne9(long j, ne9 ne9Var, int i) {
        super(j, ne9Var, i);
        this.J = new AtomicReferenceArray(me9.f);
    }

    @Override // defpackage.qb9
    public final int g() {
        return me9.f;
    }

    @Override // defpackage.qb9
    public final void h(int i, xk2 xk2Var) {
        this.J.set(i, me9.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.G + ", hashCode=" + hashCode() + s1.END_LIST;
    }
}
