package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yfc {
    public static volatile yfc h;
    public final ExecutorService a;
    public final AppMeasurementSdk b;
    public final ArrayList c;
    public int d;
    public boolean e;
    public volatile ydc f;
    public volatile long g;

    public yfc(Context context, Bundle bundle) {
        tfc tfcVar = new tfc(this);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), tfcVar);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.a = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.b = new AppMeasurementSdk(this);
        this.c = new ArrayList();
        byte b = 0;
        try {
            if (t6b.Q(context, ka9.J(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, yfc.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.e = true;
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        a(new gfc(this, context, bundle, b));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new x8(this, (byte) 3));
    }

    public static yfc c(Context context, Bundle bundle) {
        c6c.l(context);
        if (h == null) {
            synchronized (yfc.class) {
                if (h == null) {
                    h = new yfc(context, bundle == null ? new Bundle() : new Bundle(bundle));
                }
            }
        }
        return h;
    }

    public final void a(vfc vfcVar) {
        this.a.execute(vfcVar);
    }

    public final void b(Throwable th, boolean z, boolean z2) {
        this.e |= z;
        if (z || !z2) {
            return;
        }
        a(new dfc(this, th));
    }

    public final long d() {
        udc udcVar = new udc();
        a(new ifc(this, udcVar, (byte) 2));
        Long l = (Long) udc.d(udcVar.b(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ System.currentTimeMillis()).nextLong();
        int i = this.d + 1;
        this.d = i;
        return jNextLong + ((long) i);
    }
}
