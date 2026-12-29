package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xy7 {
    public final c18 a;
    public final float b;

    public xy7(c18 c18Var, float f) {
        c18Var.getClass();
        this.a = c18Var;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xy7)) {
            return false;
        }
        xy7 xy7Var = (xy7) obj;
        return this.a == xy7Var.a && Float.compare(this.b, xy7Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PlayerGestureIndicator(gesture=" + this.a + ", value=" + this.b + ")";
    }
}
