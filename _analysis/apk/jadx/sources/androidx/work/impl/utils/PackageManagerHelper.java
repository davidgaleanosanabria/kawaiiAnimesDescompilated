package androidx.work.impl.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import androidx.work.Logger;
import defpackage.df4;
import defpackage.ge4;
import defpackage.ie4;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a)\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\b\u001a=\u0010\u000f\u001a\u00020\u0006*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\u0004*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\u0004*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0012\u001a>\u0010\u000e\u001a\u00020\u0004*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2 \u0010\u0017\u001a\u001c\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0014H\u0082\b¢\u0006\u0004\b\u000e\u0010\u0018\u001a\u000f\u0010\u0019\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\"0\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u001ej\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0004`\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroid/content/Context;", "context", "Ljava/lang/Class;", "klazz", "", "enabled", "Loab;", "setServiceEnabled", "(Landroid/content/Context;Ljava/lang/Class;Z)V", "setReceiverEnabled", "Landroid/content/pm/PackageManager;", "Landroid/content/ComponentName;", "componentName", "Lkotlin/Function2;", "isComponentEnabled", "setComponentEnabled", "(Landroid/content/pm/PackageManager;Landroid/content/ComponentName;ZLge4;)V", "isServiceEnabled", "(Landroid/content/pm/PackageManager;Landroid/content/ComponentName;)Z", "isReceiverEnabled", "Lkotlin/Function3;", "", "Landroid/content/pm/ComponentInfo;", "getInfo", "(Landroid/content/pm/PackageManager;Landroid/content/ComponentName;Lie4;)Z", "clearManifestDefaultCache", "()V", "", "TAG", "Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "manifestDefaultCache", "Ljava/util/HashMap;", "work-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PackageManagerHelper {
    private static final String TAG;
    private static final HashMap<ComponentName, Boolean> manifestDefaultCache;

    /* JADX INFO: renamed from: androidx.work.impl.utils.PackageManagerHelper$setReceiverEnabled$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends df4 implements ge4 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2, PackageManagerHelper.class, "isReceiverEnabled", "isReceiverEnabled(Landroid/content/pm/PackageManager;Landroid/content/ComponentName;)Z", 1);
        }

        @Override // defpackage.ge4
        public final Boolean invoke(PackageManager packageManager, ComponentName componentName) {
            packageManager.getClass();
            componentName.getClass();
            return Boolean.valueOf(PackageManagerHelper.isReceiverEnabled(packageManager, componentName));
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.PackageManagerHelper$setServiceEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class C00361 extends df4 implements ge4 {
        public static final C00361 INSTANCE = new C00361();

        public C00361() {
            super(2, PackageManagerHelper.class, "isServiceEnabled", "isServiceEnabled(Landroid/content/pm/PackageManager;Landroid/content/ComponentName;)Z", 1);
        }

        @Override // defpackage.ge4
        public final Boolean invoke(PackageManager packageManager, ComponentName componentName) {
            packageManager.getClass();
            componentName.getClass();
            return Boolean.valueOf(PackageManagerHelper.isServiceEnabled(packageManager, componentName));
        }
    }

    static {
        String strTagWithPrefix = Logger.tagWithPrefix("PackageManagerHelper");
        strTagWithPrefix.getClass();
        TAG = strTagWithPrefix;
        manifestDefaultCache = new HashMap<>();
    }

    public static final void clearManifestDefaultCache() {
        HashMap<ComponentName, Boolean> map = manifestDefaultCache;
        synchronized (map) {
            map.clear();
        }
    }

    private static final boolean isComponentEnabled(PackageManager packageManager, ComponentName componentName, ie4 ie4Var) {
        int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
        boolean z = false;
        if (componentEnabledSetting != 0) {
            return componentEnabledSetting == 1;
        }
        HashMap<ComponentName, Boolean> map = manifestDefaultCache;
        synchronized (map) {
            Boolean bool = map.get(componentName);
            if (bool != null) {
                return bool.booleanValue();
            }
            try {
                ComponentInfo componentInfo = (ComponentInfo) ie4Var.invoke(packageManager, componentName, 512);
                if (componentInfo != null) {
                    z = componentInfo.enabled;
                }
            } catch (PackageManager.NameNotFoundException e) {
                Logger.get().warning(TAG, componentName.getClassName() + " could not be found in manifest", e);
            }
            HashMap<ComponentName, Boolean> map2 = manifestDefaultCache;
            synchronized (map2) {
                map2.put(componentName, Boolean.valueOf(z));
            }
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isReceiverEnabled(PackageManager packageManager, ComponentName componentName) {
        int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
        boolean z = false;
        if (componentEnabledSetting != 0) {
            return componentEnabledSetting == 1;
        }
        HashMap<ComponentName, Boolean> map = manifestDefaultCache;
        synchronized (map) {
            Boolean bool = map.get(componentName);
            if (bool != null) {
                return bool.booleanValue();
            }
            try {
                ActivityInfo receiverInfo = packageManager.getReceiverInfo(componentName, 512);
                if (receiverInfo != null) {
                    z = ((ComponentInfo) receiverInfo).enabled;
                }
            } catch (PackageManager.NameNotFoundException e) {
                Logger.get().warning(TAG, componentName.getClassName() + " could not be found in manifest", e);
            }
            HashMap<ComponentName, Boolean> map2 = manifestDefaultCache;
            synchronized (map2) {
                map2.put(componentName, Boolean.valueOf(z));
            }
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isServiceEnabled(PackageManager packageManager, ComponentName componentName) {
        int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
        boolean z = false;
        if (componentEnabledSetting != 0) {
            return componentEnabledSetting == 1;
        }
        HashMap<ComponentName, Boolean> map = manifestDefaultCache;
        synchronized (map) {
            Boolean bool = map.get(componentName);
            if (bool != null) {
                return bool.booleanValue();
            }
            try {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(componentName, 512);
                if (serviceInfo != null) {
                    z = ((ComponentInfo) serviceInfo).enabled;
                }
            } catch (PackageManager.NameNotFoundException e) {
                Logger.get().warning(TAG, componentName.getClassName() + " could not be found in manifest", e);
            }
            HashMap<ComponentName, Boolean> map2 = manifestDefaultCache;
            synchronized (map2) {
                map2.put(componentName, Boolean.valueOf(z));
            }
            return z;
        }
    }

    private static final void setComponentEnabled(PackageManager packageManager, ComponentName componentName, boolean z, ge4 ge4Var) {
        try {
            if (z == ((Boolean) ge4Var.invoke(packageManager, componentName)).booleanValue()) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, z ? 1 : 2, 1);
            Logger.get().debug(TAG, componentName.getClassName() + " " + (z ? "enabled" : "disabled"));
        } catch (Exception e) {
            Logger.get().debug(TAG, componentName.getClassName() + " could not be " + (z ? "enabled" : "disabled"), e);
        }
    }

    public static final void setReceiverEnabled(Context context, Class<?> cls, boolean z) {
        context.getClass();
        cls.getClass();
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        setComponentEnabled(packageManager, new ComponentName(context, cls), z, AnonymousClass1.INSTANCE);
    }

    public static final void setServiceEnabled(Context context, Class<?> cls, boolean z) {
        context.getClass();
        cls.getClass();
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        setComponentEnabled(packageManager, new ComponentName(context, cls), z, C00361.INSTANCE);
    }
}
