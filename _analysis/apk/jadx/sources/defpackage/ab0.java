package defpackage;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ab0 implements ViewTranslationCallback {
    public static final ab0 a = new ab0();

    public final boolean onClearTranslation(View view) {
        sd4 sd4Var;
        view.getClass();
        ul contentCaptureManager$androidx_compose_ui_ui = ((fl) view).getContentCaptureManager$androidx_compose_ui_ui();
        contentCaptureManager$androidx_compose_ui_ui.getClass();
        contentCaptureManager$androidx_compose_ui_ui.H = ql.D;
        ca5 ca5VarC = contentCaptureManager$androidx_compose_ui_ui.c();
        Object[] objArr = ca5VarC.c;
        long[] jArr = ca5VarC.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        z27 z27Var = ((jb) objArr[(i << 3) + i3]).a.d.D;
                        Object objG = z27Var.g(ce9.F);
                        if (objG == null) {
                            objG = null;
                        }
                        if (objG != null) {
                            Object objG2 = z27Var.g(sd9.n);
                            t4 t4Var = (t4) (objG2 != null ? objG2 : null);
                            if (t4Var != null && (sd4Var = (sd4) t4Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onHideTranslation(View view) {
        vd4 vd4Var;
        view.getClass();
        ul contentCaptureManager$androidx_compose_ui_ui = ((fl) view).getContentCaptureManager$androidx_compose_ui_ui();
        contentCaptureManager$androidx_compose_ui_ui.getClass();
        contentCaptureManager$androidx_compose_ui_ui.H = ql.D;
        ca5 ca5VarC = contentCaptureManager$androidx_compose_ui_ui.c();
        Object[] objArr = ca5VarC.c;
        long[] jArr = ca5VarC.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        z27 z27Var = ((jb) objArr[(i << 3) + i3]).a.d.D;
                        Object objG = z27Var.g(ce9.F);
                        if (objG == null) {
                            objG = null;
                        }
                        if (vc5.c(objG, Boolean.TRUE)) {
                            Object objG2 = z27Var.g(sd9.m);
                            t4 t4Var = (t4) (objG2 != null ? objG2 : null);
                            if (t4Var != null && (vd4Var = (vd4) t4Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onShowTranslation(View view) {
        vd4 vd4Var;
        view.getClass();
        ul contentCaptureManager$androidx_compose_ui_ui = ((fl) view).getContentCaptureManager$androidx_compose_ui_ui();
        contentCaptureManager$androidx_compose_ui_ui.getClass();
        contentCaptureManager$androidx_compose_ui_ui.H = ql.E;
        ca5 ca5VarC = contentCaptureManager$androidx_compose_ui_ui.c();
        Object[] objArr = ca5VarC.c;
        long[] jArr = ca5VarC.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        z27 z27Var = ((jb) objArr[(i << 3) + i3]).a.d.D;
                        Object objG = z27Var.g(ce9.F);
                        if (objG == null) {
                            objG = null;
                        }
                        if (vc5.c(objG, Boolean.FALSE)) {
                            Object objG2 = z27Var.g(sd9.m);
                            t4 t4Var = (t4) (objG2 != null ? objG2 : null);
                            if (t4Var != null && (vd4Var = (vd4) t4Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
