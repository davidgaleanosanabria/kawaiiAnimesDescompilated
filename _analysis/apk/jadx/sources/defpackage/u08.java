package defpackage;

import android.content.Context;
import android.view.TextureView;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u08 extends df4 implements vd4 {
    public static final u08 D = new u08(1, TextureView.class, "<init>", "<init>(Landroid/content/Context;)V", 0);

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        Context context = (Context) obj;
        context.getClass();
        return new TextureView(context);
    }
}
