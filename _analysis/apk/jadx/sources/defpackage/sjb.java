package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class sjb extends ujb implements wo7 {
    public final int I;
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final bw5 M;
    public final sjb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sjb(vh1 vh1Var, sjb sjbVar, int i, ia0 ia0Var, p47 p47Var, bw5 bw5Var, boolean z, boolean z2, boolean z3, bw5 bw5Var2, mx9 mx9Var) {
        super(vh1Var, ia0Var, p47Var, bw5Var, mx9Var);
        vh1Var.getClass();
        ia0Var.getClass();
        p47Var.getClass();
        bw5Var.getClass();
        mx9Var.getClass();
        this.I = i;
        this.J = z;
        this.K = z2;
        this.L = z3;
        this.M = bw5Var2;
        this.N = sjbVar == null ? this : sjbVar;
    }

    @Override // defpackage.qs2
    public final Object B(us2 us2Var, Object obj) {
        return us2Var.d(this, obj);
    }

    @Override // defpackage.tjb
    public final boolean K() {
        return false;
    }

    @Override // defpackage.w7a
    public final ss2 b(m7b m7bVar) {
        m7bVar.getClass();
        if (m7bVar.a.e()) {
            return this;
        }
        nb9.r();
        return null;
    }

    @Override // defpackage.vs2
    public final l33 getVisibility() {
        l33 l33Var = m33.f;
        l33Var.getClass();
        return l33Var;
    }

    @Override // defpackage.vh1
    public final Collection i() {
        Collection collectionI = h().i();
        collectionI.getClass();
        Collection collection = collectionI;
        ArrayList arrayList = new ArrayList(f02.a0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((sjb) ((vh1) it.next()).D().get(this.I));
        }
        return arrayList;
    }

    public sjb i1(af4 af4Var, p47 p47Var, int i) {
        ia0 annotations = getAnnotations();
        annotations.getClass();
        bw5 type = getType();
        type.getClass();
        return new sjb(af4Var, null, i, annotations, p47Var, type, j1(), this.K, this.L, this.M, mx9.n);
    }

    public final boolean j1() {
        return this.J && ((xh1) h()).getKind() != 2;
    }

    @Override // defpackage.ts2, defpackage.qs2
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public final vh1 h() {
        qs2 qs2VarH = super.h();
        qs2VarH.getClass();
        return (vh1) qs2VarH;
    }

    @Override // defpackage.ts2
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public final sjb h1() {
        sjb sjbVar = this.N;
        return sjbVar == this ? this : sjbVar.h1();
    }

    @Override // defpackage.tjb
    public final vg2 z() {
        return null;
    }
}
