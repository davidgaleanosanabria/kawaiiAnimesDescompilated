package defpackage;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fv7 implements dv7 {
    public static final fv7 a = new fv7();

    @Override // defpackage.dv7
    public final boolean a() {
        return false;
    }

    @Override // defpackage.dv7
    public final cv7 b(View view, boolean z, long j, float f, float f2, boolean z2, q03 q03Var, float f3) {
        return new ev7(new Magnifier(view));
    }
}
