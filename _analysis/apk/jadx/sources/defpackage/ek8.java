package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ek8 implements fk8 {
    public final Object b;

    @Override // defpackage.fk8
    public final Object a(oj2 oj2Var) {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ek8) {
            return vc5.c(this.b, ((ek8) obj).b);
        }
        return false;
    }

    @Override // defpackage.fk8
    public final Object getValue() {
        return this.b;
    }

    public final int hashCode() {
        Object obj = this.b;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "Value(value=" + this.b + ')';
    }
}
