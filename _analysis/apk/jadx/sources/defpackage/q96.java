package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class q96 implements dtb {
    public final dtb a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public q96(dtb dtbVar, int i) {
        this.a = dtbVar;
        this.b = i;
    }

    @Override // defpackage.dtb
    public final int a(q03 q03Var) {
        if ((this.b & 16) != 0) {
            return this.a.a(q03Var);
        }
        return 0;
    }

    @Override // defpackage.dtb
    public final int b(q03 q03Var, ny5 ny5Var) {
        if ((this.b & (ny5Var == ny5.D ? (byte) 4 : (byte) 1)) != 0) {
            return this.a.b(q03Var, ny5Var);
        }
        return 0;
    }

    @Override // defpackage.dtb
    public final int c(q03 q03Var) {
        if ((this.b & 32) != 0) {
            return this.a.c(q03Var);
        }
        return 0;
    }

    @Override // defpackage.dtb
    public final int d(q03 q03Var, ny5 ny5Var) {
        if ((this.b & (ny5Var == ny5.D ? (byte) 8 : (byte) 2)) != 0) {
            return this.a.d(q03Var, ny5Var);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q96)) {
            return false;
        }
        q96 q96Var = (q96) obj;
        return vc5.c(this.a, q96Var.a) && this.b == q96Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        byte b = this.b;
        if ((b & 9) == 9) {
            t6b.P(sb, "Start");
        }
        if ((b & 10) == 10) {
            t6b.P(sb, "Left");
        }
        if ((b & 16) == 16) {
            t6b.P(sb, "Top");
        }
        if ((b & 6) == 6) {
            t6b.P(sb, "End");
        }
        if ((b & 5) == 5) {
            t6b.P(sb, "Right");
        }
        if ((b & 32) == 32) {
            t6b.P(sb, "Bottom");
        }
        return "(" + this.a + " only " + dl4.n("WindowInsetsSides(", sb.toString(), ")") + ")";
    }
}
