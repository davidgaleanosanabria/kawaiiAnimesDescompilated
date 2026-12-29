package defpackage;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e82 implements gi8 {
    public final /* synthetic */ byte a;

    public /* synthetic */ e82(byte b) {
        this.a = b;
    }

    @Override // defpackage.gi8
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                zz5 zz5Var = ExecutorsRegistrar.a;
                StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                builderDetectNetwork.detectResourceMismatches();
                if (Build.VERSION.SDK_INT >= 26) {
                    builderDetectNetwork.detectUnbufferedIo();
                }
                return new uz2(Executors.newFixedThreadPool(4, new rp2("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 2:
                zz5 zz5Var2 = ExecutorsRegistrar.a;
                return new uz2(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new rp2("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                zz5 zz5Var3 = ExecutorsRegistrar.a;
                return new uz2(Executors.newCachedThreadPool(new rp2("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                zz5 zz5Var4 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new rp2("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
