package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lat4;", "Ldx6;", "Lbt4;", "androidx.compose.foundation:foundation-layout"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class at4 extends dx6 {
    public final e31 D;

    public at4(e31 e31Var) {
        this.D = e31Var;
    }

    @Override // defpackage.dx6
    public final yw6 a() {
        bt4 bt4Var = new bt4();
        bt4Var.R = this.D;
        return bt4Var;
    }

    @Override // defpackage.dx6
    public final void b(yw6 yw6Var) {
        ((bt4) yw6Var).R = this.D;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        at4 at4Var = obj instanceof at4 ? (at4) obj : null;
        if (at4Var == null) {
            return false;
        }
        return this.D.equals(at4Var.D);
    }

    public final int hashCode() {
        return Float.hashCode(this.D.a);
    }
}
