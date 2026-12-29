package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hmb {
    public static final hmb d = new hmb(0, 0);
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = iib.a;
    }

    public hmb(float f, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hmb) {
            hmb hmbVar = (hmb) obj;
            if (this.a == hmbVar.a && this.b == hmbVar.b && this.c == hmbVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((217 + this.a) * 31) + this.b) * 31);
    }

    public hmb(int i, int i2) {
        this(1.0f, i, i2);
    }
}
