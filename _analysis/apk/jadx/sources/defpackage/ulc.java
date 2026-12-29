package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ulc extends y5c {
    public boolean E;

    public ulc(pkc pkcVar) {
        super(pkcVar);
        ((pkc) this.D).e0++;
    }

    public boolean g1() {
        return false;
    }

    public final void h1() {
        if (this.E) {
            return;
        }
        fi3.n("Not initialized");
    }

    public final void i1() {
        if (this.E) {
            fi3.n("Can't initialize twice");
        } else {
            if (g1()) {
                return;
            }
            ((pkc) this.D).g0.incrementAndGet();
            this.E = true;
        }
    }
}
