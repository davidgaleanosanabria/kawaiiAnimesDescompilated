package defpackage;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.darkdeveloper.kawaiianimes.R;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ntb {
    public mtb a;

    public ntb(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new ltb(yi9.i(i, interpolator, j));
        } else {
            this.a = new itb(i, interpolator, j);
        }
    }

    public static void a(View view, oz1 oz1Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(oz1Var != null ? new ktb(oz1Var) : null);
            return;
        }
        PathInterpolator pathInterpolator = itb.e;
        View.OnApplyWindowInsetsListener htbVar = oz1Var != null ? new htb(view, oz1Var) : null;
        view.setTag(R.id.tag_window_insets_animation_callback, htbVar);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(htbVar);
        }
    }
}
