package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class gl6 extends WeakReference implements wk6 {
    public final int a;

    public gl6(ReferenceQueue referenceQueue, Object obj, int i) {
        super(obj, referenceQueue);
        this.a = i;
    }

    public wk6 a() {
        return null;
    }

    @Override // defpackage.wk6
    public final int b() {
        return this.a;
    }

    @Override // defpackage.wk6
    public final Object getKey() {
        return get();
    }
}
