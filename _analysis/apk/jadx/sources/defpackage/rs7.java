package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rs7 implements Iterator, mm5 {
    public final fxa[] D;
    public int E;
    public boolean F = true;

    public rs7(exa exaVar, fxa[] fxaVarArr) {
        this.D = fxaVarArr;
        fxaVarArr[0].a(exaVar.d, Integer.bitCount(exaVar.a) << 1, 0);
        this.E = 0;
        a();
    }

    public final void a() {
        int i = this.E;
        fxa[] fxaVarArr = this.D;
        fxa fxaVar = fxaVarArr[i];
        if (fxaVar.F < fxaVar.E) {
            return;
        }
        while (-1 < i) {
            int iB = b(i);
            if (iB == -1) {
                fxa fxaVar2 = fxaVarArr[i];
                int i2 = fxaVar2.F;
                Object[] objArr = fxaVar2.D;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    fxaVar2.F = i2 + 1;
                    iB = b(i);
                }
            }
            if (iB != -1) {
                this.E = iB;
                return;
            }
            if (i > 0) {
                fxa fxaVar3 = fxaVarArr[i - 1];
                int i3 = fxaVar3.F;
                int length2 = fxaVar3.D.length;
                fxaVar3.F = i3 + 1;
            }
            fxaVarArr[i].a(exa.e.d, 0, 0);
            i--;
        }
        this.F = false;
    }

    public final int b(int i) {
        fxa[] fxaVarArr = this.D;
        fxa fxaVar = fxaVarArr[i];
        int i2 = fxaVar.F;
        if (i2 < fxaVar.E) {
            return i;
        }
        Object[] objArr = fxaVar.D;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        exa exaVar = (exa) obj;
        if (i == 6) {
            fxa fxaVar2 = fxaVarArr[i + 1];
            Object[] objArr2 = exaVar.d;
            fxaVar2.a(objArr2, objArr2.length, 0);
        } else {
            fxaVarArr[i + 1].a(exaVar.d, Integer.bitCount(exaVar.a) << 1, 0);
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.F;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.F) {
            l24.f();
            return null;
        }
        Object next = this.D[this.E].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
