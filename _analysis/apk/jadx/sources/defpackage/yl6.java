package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yl6 extends bc4 {
    public static final Object e = new Object();
    public final Object c;
    public final Object d;

    public yl6(qna qnaVar, Object obj, Object obj2) {
        super(qnaVar);
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.bc4, defpackage.qna
    public final int b(Object obj) {
        Object obj2;
        if (e == obj && (obj2 = this.d) != null) {
            obj = obj2;
        }
        return this.b.b(obj);
    }

    @Override // defpackage.bc4, defpackage.qna
    public final ona f(int i, ona onaVar, boolean z) {
        this.b.f(i, onaVar, z);
        if (Objects.equals(onaVar.b, this.d) && z) {
            onaVar.b = e;
        }
        return onaVar;
    }

    @Override // defpackage.bc4, defpackage.qna
    public final Object l(int i) {
        Object objL = this.b.l(i);
        return Objects.equals(objL, this.d) ? e : objL;
    }

    @Override // defpackage.bc4, defpackage.qna
    public final pna m(int i, pna pnaVar, long j) {
        this.b.m(i, pnaVar, j);
        if (Objects.equals(pnaVar.a, this.c)) {
            pnaVar.a = pna.p;
        }
        return pnaVar;
    }
}
