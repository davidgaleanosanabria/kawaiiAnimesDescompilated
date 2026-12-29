package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bu8 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, u76 u76Var) {
        u76Var.getClass();
        if (activity instanceof b96) {
            w76 lifecycle = ((b96) activity).getLifecycle();
            if (lifecycle instanceof e96) {
                ((e96) lifecycle).e(u76Var);
            }
        }
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            du8.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new du8.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new du8(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
