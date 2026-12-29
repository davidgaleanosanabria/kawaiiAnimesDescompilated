package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class wr5 extends ds5 {
    public final byte a;

    public wr5(byte b) {
        this.a = b;
    }

    @Override // defpackage.ds5
    public final Object a() {
        return Byte.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wr5) && this.a == ((wr5) obj).a;
    }

    public final int hashCode() {
        return Byte.hashCode(this.a);
    }
}
