package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ys3 implements Runnable, Comparable, w83 {
    public long D;
    public int E = -1;
    private volatile Object _heap;

    public ys3(long j) {
        this.D = j;
    }

    @Override // defpackage.w83
    public final void a() {
        synchronized (this) {
            Object obj = this._heap;
            pc pcVar = ol.b;
            if (obj != pcVar) {
                zs3 zs3Var = obj instanceof zs3 ? (zs3) obj : null;
                if (zs3Var != null) {
                    synchronized (zs3Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof oma ? (oma) obj2 : null) != null) {
                            zs3Var.c(this.E);
                        }
                    }
                }
                this._heap = pcVar;
            }
        }
    }

    public final int b(long j, zs3 zs3Var, at3 at3Var) {
        synchronized (this) {
            if (this._heap == ol.b) {
                return 2;
            }
            synchronized (zs3Var) {
                ys3[] ys3VarArr = zs3Var.a;
                ys3 ys3Var = ys3VarArr != null ? ys3VarArr[0] : null;
                int i = at3.K;
                if (tj0.a.getIntVolatile(at3Var, at3.I) == 1) {
                    return 1;
                }
                if (ys3Var == null) {
                    zs3Var.c = j;
                } else {
                    long j2 = ys3Var.D;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = zs3Var.c;
                    if (j - j3 > 0) {
                        zs3Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.D - j < 0) {
                    this.D = j;
                }
                zs3Var.a(this);
                return 0;
            }
        }
    }

    public final void c(zs3 zs3Var) {
        if (this._heap != ol.b) {
            this._heap = zs3Var;
        } else {
            fi3.j("Failed requirement.");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.D - ((ys3) obj).D;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public String toString() {
        return "Delayed[nanos=" + this.D + s1.END_LIST;
    }
}
