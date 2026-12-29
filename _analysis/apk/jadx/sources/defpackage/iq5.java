package defpackage;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class iq5 extends yw6 implements hq5 {
    public vd4 R;
    public vd4 S;

    @Override // defpackage.hq5
    public final boolean K(KeyEvent keyEvent) {
        vd4 vd4Var = this.R;
        if (vd4Var != null) {
            return ((Boolean) vd4Var.invoke(new eq5(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // defpackage.hq5
    public final boolean n(KeyEvent keyEvent) {
        vd4 vd4Var = this.S;
        if (vd4Var != null) {
            return ((Boolean) vd4Var.invoke(new eq5(keyEvent))).booleanValue();
        }
        return false;
    }
}
