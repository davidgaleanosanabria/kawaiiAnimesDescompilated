package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class hs5 extends ds5 {
    public final byte a;

    public hs5(byte b) {
        this.a = b;
    }

    @Override // defpackage.ds5
    public final Object a() {
        return new u8b(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hs5) && this.a == ((hs5) obj).a;
    }

    public final int hashCode() {
        return Byte.hashCode(this.a);
    }
}
