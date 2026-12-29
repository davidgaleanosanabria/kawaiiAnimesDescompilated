package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.darkdeveloper.kawaiianimes.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class itb extends mtb {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final iy3 f = new iy3();
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void f(ntb ntbVar, View view) {
        oz1 oz1VarJ = j(view);
        if (oz1VarJ != null) {
            oz1VarJ.i(ntbVar);
            if (oz1VarJ.D == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(ntbVar, viewGroup.getChildAt(i));
            }
        }
    }

    public static void g(View view, ntb ntbVar, iub iubVar, boolean z) {
        oz1 oz1VarJ = j(view);
        if (oz1VarJ != null) {
            oz1VarJ.E = iubVar;
            if (!z) {
                oz1VarJ.j(ntbVar);
                z = oz1VarJ.D == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), ntbVar, iubVar, z);
            }
        }
    }

    public static void h(View view, iub iubVar, List list) {
        oz1 oz1VarJ = j(view);
        if (oz1VarJ != null) {
            iubVar = oz1VarJ.k(iubVar, list);
            if (oz1VarJ.D == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), iubVar, list);
            }
        }
    }

    public static void i(View view, ntb ntbVar, f8b f8bVar) {
        oz1 oz1VarJ = j(view);
        if (oz1VarJ != null) {
            oz1VarJ.l(ntbVar, f8bVar);
            if (oz1VarJ.D == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                i(viewGroup.getChildAt(i), ntbVar, f8bVar);
            }
        }
    }

    public static oz1 j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof htb) {
            return ((htb) tag).a;
        }
        return null;
    }
}
