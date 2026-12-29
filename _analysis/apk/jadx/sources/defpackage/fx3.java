package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fx3 {
    public static kn4 a(zub zubVar, FoldingFeature foldingFeature) {
        pc pcVar;
        ja4 ja4Var;
        zubVar.getClass();
        foldingFeature.getClass();
        int type = foldingFeature.getType();
        if (type == 1) {
            pcVar = pc.M;
        } else {
            if (type != 2) {
                return null;
            }
            pcVar = pc.N;
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            ja4Var = ja4.F;
        } else {
            if (state != 2) {
                return null;
            }
            ja4Var = ja4.G;
        }
        Rect bounds = foldingFeature.getBounds();
        bounds.getClass();
        r61 r61Var = new r61(bounds);
        Rect rectC = zubVar.a.c();
        if (r61Var.a() == 0 && r61Var.b() == 0) {
            return null;
        }
        if (r61Var.b() != rectC.width() && r61Var.a() != rectC.height()) {
            return null;
        }
        if (r61Var.b() < rectC.width() && r61Var.a() < rectC.height()) {
            return null;
        }
        if (r61Var.b() == rectC.width() && r61Var.a() == rectC.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        bounds2.getClass();
        return new kn4(new r61(bounds2), pcVar, ja4Var);
    }

    public static yub b(zub zubVar, WindowLayoutInfo windowLayoutInfo) {
        zubVar.getClass();
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        displayFeatures.getClass();
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            kn4 kn4VarA = foldingFeature instanceof FoldingFeature ? a(zubVar, foldingFeature) : null;
            if (kn4VarA != null) {
                arrayList.add(kn4VarA);
            }
        }
        return new yub(arrayList);
    }

    public static yub c(Context context, WindowLayoutInfo windowLayoutInfo) {
        dvb dvbVar = ni4.P;
        w61 w61Var = w61.E;
        s03 s03Var = s03.E;
        context.getClass();
        int i = Build.VERSION.SDK_INT;
        r03 r03Var = i >= 34 ? s03.D : ui4.F;
        vec.b(1, 2, 4, 8, 16, 32, 64, 128);
        if (i >= 30) {
            if (i >= 34) {
                dvbVar = s03Var;
            } else if (i >= 30) {
                dvbVar = w61Var;
            }
            return b(dvbVar.f(context, r03Var), windowLayoutInfo);
        }
        if (i < 29 || !(context instanceof Activity)) {
            rj6.u("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
            return null;
        }
        Activity activity = (Activity) context;
        if (i >= 34) {
            dvbVar = s03Var;
        } else if (i >= 30) {
            dvbVar = w61Var;
        }
        return b(dvbVar.c(activity, r03Var), windowLayoutInfo);
    }
}
