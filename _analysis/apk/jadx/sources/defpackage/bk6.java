package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class bk6 extends dk6 implements Iterator, mm5 {
    public final /* synthetic */ byte H;

    public bk6(ek6 ek6Var, byte b) {
        this.H = b;
        ek6Var.getClass();
        this.G = ek6Var;
        this.E = -1;
        this.F = ek6Var.K;
        c();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.H) {
            case 0:
                b();
                int i = this.D;
                ek6 ek6Var = (ek6) this.G;
                if (i >= ek6Var.I) {
                    l24.f();
                    return null;
                }
                this.D = i + 1;
                this.E = i;
                ck6 ck6Var = new ck6(ek6Var, i);
                c();
                return ck6Var;
            case 1:
                b();
                int i2 = this.D;
                ek6 ek6Var2 = (ek6) this.G;
                if (i2 >= ek6Var2.I) {
                    l24.f();
                    return null;
                }
                this.D = i2 + 1;
                this.E = i2;
                Object obj = ek6Var2.D[i2];
                c();
                return obj;
            default:
                b();
                int i3 = this.D;
                ek6 ek6Var3 = (ek6) this.G;
                if (i3 >= ek6Var3.I) {
                    l24.f();
                    return null;
                }
                this.D = i3 + 1;
                this.E = i3;
                Object[] objArr = ek6Var3.E;
                objArr.getClass();
                Object obj2 = objArr[this.E];
                c();
                return obj2;
        }
    }
}
