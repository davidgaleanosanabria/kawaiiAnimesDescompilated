package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class n03 implements Iterator, mm5 {
    public int D = -1;
    public int E;
    public int F;
    public ha5 G;
    public int H;
    public final /* synthetic */ o03 I;

    public n03(o03 o03Var) {
        this.I = o03Var;
        int iK = uc5.k(0, 0, o03Var.a.length());
        this.E = iK;
        this.F = iK;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    public final void a() {
        no7 no7Var;
        o03 o03Var = this.I;
        CharSequence charSequence = o03Var.a;
        int i = this.F;
        if (i < 0) {
            this.D = 0;
            this.G = null;
            return;
        }
        int i2 = o03Var.b;
        if (i2 > 0) {
            int i3 = this.H + 1;
            this.H = i3;
            if (i3 >= i2) {
                this.G = new ha5(this.E, r5a.N0(charSequence), 1);
                this.F = -1;
            } else if (i > charSequence.length() && (no7Var = (no7) o03Var.c.invoke(charSequence, Integer.valueOf(this.F))) != null) {
                int iIntValue = ((Number) no7Var.D).intValue();
                int iIntValue2 = ((Number) no7Var.E).intValue();
                this.G = uc5.X(this.E, iIntValue);
                int i4 = iIntValue + iIntValue2;
                this.E = i4;
                this.F = i4 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.G = new ha5(this.E, r5a.N0(charSequence), 1);
                this.F = -1;
            }
        } else if (i > charSequence.length()) {
            this.G = new ha5(this.E, r5a.N0(charSequence), 1);
            this.F = -1;
        } else {
            int iIntValue3 = ((Number) no7Var.D).intValue();
            int iIntValue4 = ((Number) no7Var.E).intValue();
            this.G = uc5.X(this.E, iIntValue3);
            int i5 = iIntValue3 + iIntValue4;
            this.E = i5;
            this.F = i5 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.D = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.D == -1) {
            a();
        }
        return this.D == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.D == -1) {
            a();
        }
        if (this.D == 0) {
            l24.f();
            return null;
        }
        ha5 ha5Var = this.G;
        ha5Var.getClass();
        this.G = null;
        this.D = -1;
        return ha5Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
