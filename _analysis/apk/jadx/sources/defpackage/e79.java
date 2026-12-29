package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class e79 {
    public final sd4 a;
    public final sd4 b;
    public final boolean c;

    public e79(sd4 sd4Var, sd4 sd4Var2, boolean z) {
        this.a = sd4Var;
        this.b = sd4Var2;
        this.c = z;
    }

    public final String toString() {
        Object objInvoke = this.a.invoke();
        Object objInvoke2 = this.b.invoke();
        StringBuilder sb = new StringBuilder("ScrollAxisRange(value=");
        sb.append(objInvoke);
        sb.append(", maxValue=");
        sb.append(objInvoke2);
        sb.append(", reverseScrolling=");
        return ll7.p(")", sb, this.c);
    }
}
