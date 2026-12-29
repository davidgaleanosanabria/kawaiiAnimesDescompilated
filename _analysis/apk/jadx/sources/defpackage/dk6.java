package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dk6 {
    public int D;
    public int E;
    public int F;
    public Object G;

    public dk6() {
        if (mdb.O == null) {
            mdb.O = new mdb((byte) 17);
        }
    }

    public final int a(int i) {
        if (i < this.F) {
            return ((ByteBuffer) this.G).getShort(this.E + i);
        }
        return 0;
    }

    public final void b() {
        if (((ek6) this.G).K == this.F) {
            return;
        }
        fi3.e();
    }

    public final void c() {
        while (true) {
            int i = this.D;
            ek6 ek6Var = (ek6) this.G;
            if (i >= ek6Var.I || ek6Var.F[i] >= 0) {
                return;
            } else {
                this.D = i + 1;
            }
        }
    }

    public final boolean hasNext() {
        return this.D < ((ek6) this.G).I;
    }

    public final void remove() {
        ek6 ek6Var = (ek6) this.G;
        b();
        if (this.E == -1) {
            fi3.n("Call next() before removing element from the iterator.");
            return;
        }
        ek6Var.c();
        ek6Var.l(this.E);
        this.E = -1;
        this.F = ek6Var.K;
    }
}
