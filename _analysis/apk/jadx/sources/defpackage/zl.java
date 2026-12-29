package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zl implements Application.ActivityLifecycleCallbacks {
    public final ph0 D;
    public volatile WeakReference E;
    public final AtomicBoolean F;

    public zl(ph0 ph0Var) {
        ph0Var.getClass();
        this.D = ph0Var;
        this.F = new AtomicBoolean(false);
        b();
    }

    public final Activity a() {
        b();
        WeakReference weakReference = this.E;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public final void b() {
        AtomicBoolean atomicBoolean = this.F;
        if (atomicBoolean.get()) {
            return;
        }
        this.D.getClass();
        Context context = by1.b;
        Application application = context instanceof Application ? (Application) context : null;
        if (application == null || !atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        WeakReference weakReference = this.E;
        if ((weakReference != null ? (Activity) weakReference.get() : null) == activity) {
            this.E = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        this.E = new WeakReference(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        WeakReference weakReference = this.E;
        if ((weakReference != null ? (Activity) weakReference.get() : null) == activity) {
            this.E = null;
        }
    }
}
