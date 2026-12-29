package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lqy5;", "Ldx6;", "Lry5;", "androidx.compose.ui:ui"}, k = 1, mv = {2, 2, 0}, xi = 48)
final /* data */ class qy5 extends dx6 {
    public final Object D;

    public qy5(Object obj) {
        this.D = obj;
    }

    @Override // defpackage.dx6
    public final yw6 a() {
        ry5 ry5Var = new ry5();
        ry5Var.R = this.D;
        return ry5Var;
    }

    @Override // defpackage.dx6
    public final void b(yw6 yw6Var) {
        ((ry5) yw6Var).R = this.D;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof qy5) && this.D.equals(((qy5) obj).D);
        }
        return true;
    }

    public final int hashCode() {
        return this.D.hashCode();
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.D + ")";
    }
}
