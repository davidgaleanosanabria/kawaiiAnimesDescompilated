package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ka0 implements ia0 {
    public final /* synthetic */ byte D;
    public final Object E;

    public ka0(ia0[] ia0VarArr) {
        this.D = (byte) 1;
        this.E = oj0.F0(ia0VarArr);
    }

    @Override // defpackage.ia0
    public final boolean i(dc4 dc4Var) {
        switch (this.D) {
            case 0:
                return ol.J(this, dc4Var);
            case 1:
                dc4Var.getClass();
                Iterator it = ((List) this.E).iterator();
                while (it.hasNext()) {
                    if (((ia0) it.next()).i(dc4Var)) {
                        return true;
                    }
                }
                return false;
            default:
                return ol.J(this, dc4Var);
        }
    }

    @Override // defpackage.ia0
    public final boolean isEmpty() {
        byte b = this.D;
        Object obj = this.E;
        switch (b) {
            case 0:
                return ((List) obj).isEmpty();
            case 1:
                List list = (List) obj;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!((ia0) it.next()).isEmpty()) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                return false;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.D;
        Object obj = this.E;
        switch (b) {
            case 0:
                return ((List) obj).iterator();
            case 1:
                return new z34(new a44(new rj0((List) obj, (byte) 1), hk1.L, gf9.D));
            default:
                return hm3.D;
        }
    }

    @Override // defpackage.ia0
    public final w90 m(dc4 dc4Var) {
        byte b = this.D;
        Object obj = this.E;
        switch (b) {
            case 0:
                return ol.w(this, dc4Var);
            case 1:
                dc4Var.getClass();
                return (w90) cf9.R(new n14(new qva(new rj0((List) obj, (byte) 1), new he2(dc4Var, (byte) 0)), false, new m59((byte) 28)));
            default:
                dc4Var.getClass();
                if (dc4Var.equals((dc4) obj)) {
                    return rn3.a;
                }
                return null;
        }
    }

    public final String toString() {
        switch (this.D) {
            case 0:
                return ((List) this.E).toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ka0(Object obj, byte b) {
        this.D = b;
        this.E = obj;
    }
}
