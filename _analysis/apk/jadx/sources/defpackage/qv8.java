package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import com.darkdeveloper.kawaiianimes.R;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qv8 {
    public static qv8 d;
    public final WeakHashMap a = new WeakHashMap(0);
    public TypedValue b;
    public boolean c;

    static {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        new LinkedHashMap(0, 0.75f, true);
    }

    public final Drawable a(Context context, int i) {
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        TypedValue typedValue = this.b;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.b = typedValue;
        }
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            di6 di6Var = (di6) this.a.get(context);
            if (di6Var != null && (weakReference = (WeakReference) di6Var.b(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    di6Var.e(j);
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        return null;
    }

    public final synchronized Drawable b(Context context, int i) {
        return c(context, i);
    }

    public final synchronized Drawable c(Context context, int i) {
        Drawable drawableA;
        if (!this.c) {
            this.c = true;
            Drawable drawableB = b(context, R.drawable.abc_vector_test);
            if (drawableB == null || !"android.graphics.drawable.VectorDrawable".equals(drawableB.getClass().getName())) {
                this.c = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        drawableA = a(context, i);
        if (drawableA == null) {
            drawableA = context.getDrawable(i);
        }
        if (drawableA != null) {
            synchronized (this) {
            }
        }
        if (drawableA != null) {
            int[] iArr = nh3.a;
            String name = drawableA.getClass().getName();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29 && i2 < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
                int[] state = drawableA.getState();
                if (state == null || state.length == 0) {
                    drawableA.setState(nh3.a);
                } else {
                    drawableA.setState(nh3.b);
                }
                drawableA.setState(state);
            }
        }
        return drawableA;
    }
}
