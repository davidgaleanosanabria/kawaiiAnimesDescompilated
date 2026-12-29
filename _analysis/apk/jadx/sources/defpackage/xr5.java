package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class xr5 extends ds5 {
    public final char a;

    public xr5(char c) {
        this.a = c;
    }

    @Override // defpackage.ds5
    public final Object a() {
        return Character.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xr5) && this.a == ((xr5) obj).a;
    }

    public final int hashCode() {
        return Character.hashCode(this.a);
    }
}
