package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class o67 {
    public final Object a;
    public final Object b;
    public final Map c;
    public final h82 d;

    public o67(Object obj, Object obj2, Map map, h82 h82Var) {
        this.a = obj;
        this.b = obj2;
        this.c = map;
        this.d = h82Var;
    }

    public final void Content(ae2 ae2Var, int i) {
        int i2;
        yf4 yf4Var = (yf4) ae2Var;
        yf4Var.o0(295512821);
        if ((i & 6) == 0) {
            i2 = (yf4Var.h(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (yf4Var.c0(i2 & 1, (i2 & 3) != 2)) {
            ((o82) this.d).invoke(this.a, yf4Var, 0);
        } else {
            yf4Var.f0();
        }
        yn8 yn8VarY = yf4Var.y();
        if (yn8VarY != null) {
            yn8VarY.d = new sd2(this, i, (byte) 9);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o67.class != obj.getClass()) {
            return false;
        }
        o67 o67Var = (o67) obj;
        return vc5.c(this.a, o67Var.a) && vc5.c(this.b, o67Var.b) && vc5.c(this.c, o67Var.c) && this.d == o67Var.d;
    }

    public final int hashCode() {
        return (this.d.hashCode() * 31) + (this.c.hashCode() * 31) + (this.b.hashCode() * 31) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NavEntry(key=" + this.a + ", contentKey=" + this.b + ", metadata=" + this.c + ", content=" + this.d + ")";
    }

    public o67(o67 o67Var, h82 h82Var) {
        this(o67Var.a, o67Var.b, o67Var.c, h82Var);
    }
}
