package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yb {
    public final /* synthetic */ byte a;
    public final String b;
    public final boolean c;

    public /* synthetic */ yb(byte b, String str, boolean z) {
        this.a = b;
        this.b = str;
        this.c = z;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                String str = this.b;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
                sb.append("{");
                sb.append(str);
                sb.append("}");
                sb.append(this.c);
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
