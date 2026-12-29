package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class u4 extends ClickableSpan {
    public final int D;
    public final o5 E;
    public final int F;

    public u4(int i, o5 o5Var, int i2) {
        this.D = i;
        this.E = o5Var;
        this.F = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.D);
        this.E.a.performAction(this.F, bundle);
    }
}
