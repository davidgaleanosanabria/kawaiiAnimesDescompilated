package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class de5 extends ecb {
    public int E;
    public Object F;
    public final /* synthetic */ byte G;
    public final Iterator H;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public de5(tj9 tj9Var) {
        this();
        this.G = (byte) 1;
        this.I = tj9Var;
        this.H = tj9Var.D.iterator();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        i6c.z(this.E != 4);
        int iZ = hb6.z(this.E);
        if (iZ == 0) {
            return true;
        }
        if (iZ != 2) {
            this.E = 4;
            byte b = this.G;
            Object obj = null;
            Object obj2 = this.I;
            Iterator it = this.H;
            switch (b) {
                case 0:
                    while (true) {
                        if (!it.hasNext()) {
                            this.E = 3;
                            break;
                        } else {
                            next = it.next();
                            if (((c58) obj2).apply(next)) {
                                obj = next;
                                break;
                            }
                        }
                    }
                    break;
                default:
                    while (true) {
                        if (!it.hasNext()) {
                            this.E = 3;
                            break;
                        } else {
                            next = it.next();
                            if (((tj9) obj2).E.contains(next)) {
                                obj = next;
                                break;
                            }
                        }
                    }
                    break;
            }
            this.F = obj;
            if (this.E != 3) {
                this.E = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            l24.f();
            return null;
        }
        this.E = 2;
        Object obj = this.F;
        this.F = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public de5(Iterator it, c58 c58Var) {
        this();
        this.G = (byte) 0;
        this.H = it;
        this.I = c58Var;
    }

    public de5() {
        super((byte) 0);
        this.E = 2;
    }
}
