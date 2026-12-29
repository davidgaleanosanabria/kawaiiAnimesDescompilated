package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class vr5 extends ds5 {
    public final boolean a;

    public vr5(boolean z) {
        this.a = z;
    }

    @Override // defpackage.ds5
    public final Object a() {
        return Boolean.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof vr5) && this.a == ((vr5) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }
}
