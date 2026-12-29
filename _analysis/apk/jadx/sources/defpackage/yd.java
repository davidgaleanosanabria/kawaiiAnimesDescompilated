package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yd extends dc {
    public final int e;
    public final int f;
    public final int g;
    public final xd h;

    public yd(int i, int i2, int i3, xd xdVar) {
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = xdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yd)) {
            return false;
        }
        yd ydVar = (yd) obj;
        return ydVar.e == this.e && ydVar.f == this.f && ydVar.g == this.g && ydVar.h == this.h;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesGcm Parameters (variant: ");
        sb.append(this.h);
        sb.append(", ");
        sb.append(this.f);
        sb.append("-byte IV, ");
        sb.append(this.g);
        sb.append("-byte tag, and ");
        return rz1.l(sb, this.e, "-byte key)");
    }
}
