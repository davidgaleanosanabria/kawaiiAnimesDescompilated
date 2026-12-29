package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.view.SurfaceView;
import android.window.SurfaceSyncGroup;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class x08 extends SurfaceView {
    public final /* synthetic */ h37 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x08(Context context, h37 h37Var) {
        super(context);
        this.D = h37Var;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        super.dispatchDraw(canvas);
        if (Build.VERSION.SDK_INT == 34) {
            h37 h37Var = this.D;
            SurfaceSyncGroup surfaceSyncGroupK = en4.k(h37Var.getValue());
            if (surfaceSyncGroupK != null) {
                surfaceSyncGroupK.markSyncReady();
            }
            h37Var.setValue(null);
        }
    }
}
