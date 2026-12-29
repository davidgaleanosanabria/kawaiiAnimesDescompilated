package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jk8 {
    public static final jk8 d;
    public final /* synthetic */ byte a;
    public int b;
    public int c;

    static {
        int i = 0;
        d = new jk8(i, i, (byte) 0);
    }

    public jk8() {
        this.a = (byte) 4;
        this.b = 0;
        this.c = 0;
    }

    public final int a() {
        int i = this.c;
        if (i == 2) {
            return 10;
        }
        if (i == 5) {
            return 11;
        }
        if (i == 29) {
            return 12;
        }
        if (i == 42) {
            return 16;
        }
        if (i != 22) {
            return i != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder(jk8.class.getSimpleName());
                sb.append("[position = ");
                sb.append(this.b);
                sb.append(", length = ");
                return rz1.l(sb, this.c, "]");
            case 4:
                StringBuilder sb2 = new StringBuilder("MutableRange(start=");
                sb2.append(this.b);
                sb2.append(", end=");
                return dl4.q(sb2, this.c, ')');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ jk8(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }
}
