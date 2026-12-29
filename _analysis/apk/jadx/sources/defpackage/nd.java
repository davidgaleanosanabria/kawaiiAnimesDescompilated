package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nd extends dc {
    public final int e;
    public final int f;
    public final int g;
    public final md h;

    public nd(int i, int i2, int i3, md mdVar) {
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = mdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nd)) {
            return false;
        }
        nd ndVar = (nd) obj;
        return ndVar.e == this.e && ndVar.f == this.f && ndVar.g == this.g && ndVar.h == this.h;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AesEax Parameters (variant: ");
        sb.append(this.h);
        sb.append(", ");
        sb.append(this.f);
        sb.append("-byte IV, ");
        sb.append(this.g);
        sb.append("-byte tag, and ");
        return rz1.l(sb, this.e, "-byte key)");
    }
}
