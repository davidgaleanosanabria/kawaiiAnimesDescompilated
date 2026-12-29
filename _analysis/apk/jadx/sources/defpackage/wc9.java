package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wc9 {
    public static final wc9 c = new wc9(1.0f, 1.0f);
    public final float a;
    public final float b;

    public wc9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wc9.class != obj.getClass()) {
            return false;
        }
        wc9 wc9Var = (wc9) obj;
        return this.a == wc9Var.a && this.b == wc9Var.b;
    }

    public final int hashCode() {
        return ((((((((Float.hashCode(this.b) + ((((((((Float.hashCode(this.a) - 1333788672) * 31) + 1065353216) * 31) + 1065353216) * 31) + 1065353216) * 31)) * 31) + 1065353216) * 31) + 1065353216) * 31) + 1065353216) * 31) + 1065353216;
    }

    public final String toString() {
        return "SelectableSurfaceScale(scale=1.0, focusedScale=" + this.a + ",pressedScale=1.0, selectedScale=1.0,disabledScale=1.0, focusedSelectedScale=" + this.b + ", focusedDisabledScale=1.0,pressedSelectedScale=1.0, selectedDisabledScale=1.0, focusedSelectedDisabledScale=1.0)";
    }
}
