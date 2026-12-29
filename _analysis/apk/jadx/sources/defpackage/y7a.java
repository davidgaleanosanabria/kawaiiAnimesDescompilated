package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class y7a implements b05 {
    public volatile boolean a = false;
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final LinkedBlockingQueue c = new LinkedBlockingQueue();

    @Override // defpackage.b05
    public final synchronized yf6 a(String str) {
        x7a x7aVar;
        x7aVar = (x7a) this.b.get(str);
        if (x7aVar == null) {
            x7aVar = new x7a(str, this.c, this.a);
            this.b.put(str, x7aVar);
        }
        return x7aVar;
    }
}
