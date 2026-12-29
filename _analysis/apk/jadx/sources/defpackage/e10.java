package defpackage;

import android.util.LruCache;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class e10 extends LruCache {
    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        g10 g10Var = (g10) obj2;
        g10Var.getClass();
        if (z) {
            g10Var.close();
        }
    }
}
