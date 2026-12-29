package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dj0 implements Iterator, mm5 {
    public int D;
    public int E;
    public boolean F;
    public final /* synthetic */ byte G;
    public final /* synthetic */ Object H;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dj0(ij0 ij0Var, byte b) {
        this(ij0Var.F);
        this.G = b;
        switch (b) {
            case 1:
                this.H = ij0Var;
                this(ij0Var.F);
                break;
            default:
                this.H = ij0Var;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.E < this.D;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objE;
        if (!hasNext()) {
            l24.f();
            return null;
        }
        int i = this.E;
        byte b = this.G;
        Object obj = this.H;
        switch (b) {
            case 0:
                objE = ((ij0) obj).e(i);
                break;
            case 1:
                objE = ((ij0) obj).h(i);
                break;
            default:
                objE = ((mj0) obj).E[i];
                break;
        }
        this.E++;
        this.F = true;
        return objE;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.F) {
            fi3.n("Call next() before removing an element.");
            return;
        }
        int i = this.E - 1;
        this.E = i;
        byte b = this.G;
        Object obj = this.H;
        switch (b) {
            case 0:
                ((ij0) obj).f(i);
                break;
            case 1:
                ((ij0) obj).f(i);
                break;
            default:
                ((mj0) obj).e(i);
                break;
        }
        this.D--;
        this.F = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dj0(mj0 mj0Var) {
        this(mj0Var.F);
        this.G = (byte) 2;
        this.H = mj0Var;
    }

    public dj0(int i) {
        this.D = i;
    }
}
