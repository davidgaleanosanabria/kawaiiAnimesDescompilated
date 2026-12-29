package defpackage;

import android.os.Build;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x34 {
    public static final ConcurrentHashMap a;
    public static final CopyOnWriteArraySet b;

    static {
        int i = Build.VERSION.SDK_INT;
        a = i >= 36 ? new ConcurrentHashMap() : null;
        b = i >= 36 ? new CopyOnWriteArraySet() : null;
    }
}
