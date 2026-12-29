package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class dk8 implements fk8 {
    public final vd4 b;

    @Override // defpackage.fk8
    public final Object a(oj2 oj2Var) {
        return this.b.invoke(oj2Var);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dk8) {
            return this.b.equals(((dk8) obj).b);
        }
        return false;
    }

    @Override // defpackage.fk8
    public final Object getValue() {
        throw new IllegalStateException("The driver used with SQLDelight is asynchronous, so SQLDelight should be configured for\nasynchronous usage:\n\nsqldelight {\n  databases {\n    MyDatabase {\n      generateAsync = true\n    }\n  }\n}");
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "AsyncValue(getter=" + this.b + ')';
    }
}
