package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lwz5;", "Ldx6;", "Lxz5;", "androidx.compose.foundation:foundation-layout"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class wz5 extends dx6 {
    public final float D;
    public final boolean E;

    public wz5(float f, boolean z) {
        this.D = f;
        this.E = z;
    }

    @Override // defpackage.dx6
    public final yw6 a() {
        xz5 xz5Var = new xz5();
        xz5Var.R = this.D;
        xz5Var.S = this.E;
        return xz5Var;
    }

    @Override // defpackage.dx6
    public final void b(yw6 yw6Var) {
        xz5 xz5Var = (xz5) yw6Var;
        xz5Var.R = this.D;
        xz5Var.S = this.E;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        wz5 wz5Var = obj instanceof wz5 ? (wz5) obj : null;
        return wz5Var != null && this.D == wz5Var.D && this.E == wz5Var.E;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.E) + (Float.hashCode(this.D) * 31);
    }
}
