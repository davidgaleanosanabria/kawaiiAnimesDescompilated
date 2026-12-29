package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class v24 {
    public boolean c;
    public int e;
    public long h;
    public final t24 i;
    public u24 a = new u24();
    public u24 b = new u24();
    public long d = -9223372036854775807L;
    public float f = -1.0f;
    public float g = -1.0f;

    public v24(t24 t24Var) {
        this.i = t24Var;
    }

    public final long a() {
        if (!this.a.a()) {
            return -9223372036854775807L;
        }
        u24 u24Var = this.a;
        long j = u24Var.e;
        if (j == 0) {
            return 0L;
        }
        return u24Var.f / j;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    public final void b(long j) {
        if (j == this.d) {
            return;
        }
        this.h++;
        this.a.b(j);
        if (this.a.a()) {
            this.c = false;
        } else if (this.d != -9223372036854775807L) {
            if (this.c) {
                u24 u24Var = this.b;
                long j2 = u24Var.d;
                if (j2 == 0 ? false : u24Var.g[(int) ((j2 - 1) % 15)]) {
                    this.b.c();
                    this.b.b(this.d);
                }
            } else {
                this.b.c();
                this.b.b(this.d);
            }
            this.c = true;
            this.b.b(j);
        }
        if (this.c && this.b.a()) {
            u24 u24Var2 = this.a;
            this.a = this.b;
            this.b = u24Var2;
            this.c = false;
        }
        this.d = j;
        this.e = this.a.a() ? 0 : this.e + 1;
        c();
    }

    public final void c() {
        float f;
        boolean zA = this.a.a();
        if (zA) {
            u24 u24Var = this.a;
            long j = u24Var.e;
            f = (float) (1.0E9d / (j != 0 ? u24Var.f / j : 0L));
        } else {
            f = this.f;
        }
        float f2 = this.g;
        if (f != f2) {
            if (f != -1.0f) {
                if (f2 != -1.0f) {
                    if (Math.abs(f - f2) < ((!zA || this.a.f < 5000000000L) ? 1.0f : 0.1f)) {
                        return;
                    }
                }
            } else if (this.e < 30) {
                return;
            }
            this.g = f;
            this.i.e(f);
        }
    }
}
