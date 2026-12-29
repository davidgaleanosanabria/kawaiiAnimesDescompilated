package defpackage;

import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.darkdeveloper.kawaiianimes.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pmb {
    public static final /* synthetic */ int a = 0;

    public static boolean a(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = omb.d;
            omb ombVar = (omb) view.getTag(R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            if (ombVar == null) {
                ombVar = new omb();
                ombVar.a = null;
                ombVar.b = null;
                ombVar.c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, ombVar);
            }
            WeakReference weakReference2 = ombVar.c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                ombVar.c = new WeakReference(keyEvent);
                SparseArray sparseArray = ombVar.b;
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    ombVar.b = sparseArray;
                }
                if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
                    sparseArray.removeAt(iIndexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    rj6.h();
                    return false;
                }
            }
        }
        return false;
    }

    public static void b(ViewGroup viewGroup, w4 w4Var) {
        if (viewGroup.getImportantForAccessibility() == 0) {
            viewGroup.setImportantForAccessibility(1);
        }
        viewGroup.setAccessibilityDelegate(w4Var.E);
    }
}
