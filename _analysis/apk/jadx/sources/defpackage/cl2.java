package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class cl2 extends o0 {
    public static final x52 E = new x52((byte) 11);
    public final String D;

    public cl2(String str) {
        super(E);
        this.D = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof cl2) && this.D.equals(((cl2) obj).D);
        }
        return true;
    }

    public final int hashCode() {
        return this.D.hashCode();
    }

    public final String toString() {
        return hb6.l(new StringBuilder("CoroutineName("), this.D, ')');
    }
}
