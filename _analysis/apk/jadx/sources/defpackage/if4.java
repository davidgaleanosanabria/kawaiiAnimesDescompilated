package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class if4 {
    public final dc4 a;
    public final String b;
    public final int c;

    public if4(dc4 dc4Var, String str, int i) {
        dc4Var.getClass();
        this.a = dc4Var;
        this.b = str;
        this.c = i;
    }

    public final p47 a(int i) {
        return p47.e(this.b + i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('.');
        return hb6.l(sb, this.b, 'N');
    }
}
