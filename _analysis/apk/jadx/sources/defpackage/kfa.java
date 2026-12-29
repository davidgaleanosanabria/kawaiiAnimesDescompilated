package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kfa extends wea {
    public final String b;
    public final int c;
    public final vd4 d;

    public kfa(Object obj, String str, int i, vd4 vd4Var) {
        super(obj);
        this.b = str;
        this.c = i;
        this.d = vd4Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuItem(key=");
        sb.append(this.a);
        sb.append(", label=\"");
        sb.append(this.b);
        sb.append("\", leadingIcon=");
        return rz1.l(sb, this.c, ")");
    }
}
