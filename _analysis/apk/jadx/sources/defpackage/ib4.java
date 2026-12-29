package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ib4 implements hb4 {
    public final float a;

    public ib4(float f) {
        this.a = f;
    }

    @Override // defpackage.hb4
    public final float a() {
        return this.a;
    }

    @Override // defpackage.hb4
    public final String b() {
        return "ital";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ib4) && this.a == ((ib4) obj).a;
    }

    public final int hashCode() {
        return Float.hashCode(this.a) + 100522026;
    }

    public final String toString() {
        return "FontVariation.Setting(axisName='ital', value=" + this.a + ")";
    }
}
