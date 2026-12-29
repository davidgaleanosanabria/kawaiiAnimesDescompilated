package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import com.unity3d.coherence.f;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qu7 implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    public final f D;
    public final Set E = Collections.newSetFromMap(new IdentityHashMap());
    public boolean F;

    public qu7(f fVar) {
        this.D = fVar;
    }

    public final void a(int i, Activity activity) {
        int i2 = activity.isChangingConfigurations() ? 8 : 0;
        int i3 = activity.isFinishing() ? 16 : 0;
        this.D.a(i, i2 | i3, activity.getClass().getName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        a(16, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        a(21, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        a(19, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        a(18, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        a(17, activity);
        this.E.add(activity);
        if (this.F) {
            return;
        }
        this.F = true;
        this.D.a(2, 0, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        a(20, activity);
        Set set = this.E;
        set.remove(activity);
        if (set.isEmpty() && !activity.isChangingConfigurations() && this.F) {
            this.F = false;
            this.D.a(3, 0, null);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.D.a(7, 0, null);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if ((i < 15 || i >= 20) && i < 80) {
            return;
        }
        this.D.a(7, 0, null);
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
