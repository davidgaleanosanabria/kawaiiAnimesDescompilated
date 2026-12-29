package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ds8 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final float[] f;
    public final yw6 g;

    public ds8(long j, long j2, long j3, long j4, long j5, float[] fArr, yw6 yw6Var) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = fArr;
        this.g = yw6Var;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && ds8.class == obj.getClass()) {
                ds8 ds8Var = (ds8) obj;
                if (this.a == ds8Var.a && this.b == ds8Var.b && this.e == ds8Var.e && ea5.a(this.c, ds8Var.c) && ea5.a(this.d, ds8Var.d)) {
                    float[] fArr = ds8Var.f;
                    float[] fArr2 = this.f;
                    if (fArr2 == null) {
                        if (fArr == null) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (fArr == null) {
                        zEquals = false;
                    } else {
                        zEquals = fArr2.equals(fArr);
                    }
                    if (!zEquals || !this.g.equals(ds8Var.g)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iD = dl4.d(dl4.d(dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.b, 31), this.e, 31), this.c, 31), this.d, 31);
        float[] fArr = this.f;
        return this.g.hashCode() + ((iD + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31);
    }
}
