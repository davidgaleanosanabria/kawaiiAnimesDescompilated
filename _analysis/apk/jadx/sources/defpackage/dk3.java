package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dk3 extends View {
    public final /* synthetic */ ck3 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk3(ck3 ck3Var, Context context) {
        super(context);
        this.D = ck3Var;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        this.D.run();
    }
}
