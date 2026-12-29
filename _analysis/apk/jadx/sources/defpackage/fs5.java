package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class fs5 extends ds5 {
    public final short a;

    public fs5(short s) {
        this.a = s;
    }

    @Override // defpackage.ds5
    public final Object a() {
        return Short.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fs5) && this.a == ((fs5) obj).a;
    }

    public final int hashCode() {
        return Short.hashCode(this.a);
    }
}
