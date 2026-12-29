package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zub {
    public final r61 a;
    public final float b;

    public zub(Rect rect, float f) {
        this.a = new r61(rect);
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!zub.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        zub zubVar = (zub) obj;
        return vc5.c(this.a, zubVar.a) && this.b == zubVar.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics(_bounds=" + this.a + ", density=" + this.b + ')';
    }

    public zub(r61 r61Var, float f) {
        this.a = r61Var;
        this.b = f;
    }
}
