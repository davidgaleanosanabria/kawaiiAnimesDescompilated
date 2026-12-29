package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dw1 extends ClassLoader {
    public final /* synthetic */ byte a = 1;

    public dw1() {
    }

    public final ArrayList a() {
        Package[] packages = getPackages();
        packages.getClass();
        ArrayList arrayList = new ArrayList(packages.length);
        for (Package r0 : packages) {
            arrayList.add(r0.getName());
        }
        return arrayList;
    }

    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z) {
        switch (this.a) {
            case 1:
                if (!Objects.equals(str, "com.google.android.gms.iid.MessengerCompat")) {
                    return super.loadClass(str, z);
                }
                Log.isLoggable("CloudMessengerCompat", 3);
                return sec.class;
            default:
                return super.loadClass(str, z);
        }
    }

    public dw1(ClassLoader classLoader) {
        super(classLoader);
    }
}
