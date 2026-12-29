package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kx1 {
    public final float a;

    public kx1(float f) {
        this.a = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && kx1.class == obj.getClass() && this.a == ((kx1) obj).a;
    }

    public final int hashCode() {
        return ((((((Float.hashCode(this.a) - 1333788672) * 31) + 1065353216) * 31) + 1065353216) * 31) + 1065353216;
    }

    public final String toString() {
        return "ClickableSurfaceScale(scale=1.0, focusedScale=" + this.a + ",pressedScale=1.0, disabledScale=1.0, focusedDisabledScale=1.0)";
    }
}
