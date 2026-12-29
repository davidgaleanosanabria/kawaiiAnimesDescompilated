package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class z5c {
    public static volatile z5c a;
    public static final z5c b;

    static {
        z5c z5cVar = new z5c();
        Map map = Collections.EMPTY_MAP;
        b = z5cVar;
    }

    public static z5c a() {
        z5c z5cVar = a;
        if (z5cVar != null) {
            return z5cVar;
        }
        synchronized (z5c.class) {
            z5c z5cVar2 = a;
            if (z5cVar2 != null) {
                return z5cVar2;
            }
            int i = l5c.a;
            z5c z5cVarX = c6c.X();
            a = z5cVarX;
            return z5cVarX;
        }
    }
}
