package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pk6 {
    public static void a(Object obj, Object obj2) {
        lk6 lk6Var = (lk6) obj;
        if (obj2 != null) {
            rj6.h();
            return;
        }
        if (lk6Var.isEmpty()) {
            return;
        }
        Iterator it = lk6Var.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw null;
        }
    }

    public static lk6 b(Object obj, Object obj2) {
        lk6 lk6VarC = (lk6) obj;
        lk6 lk6Var = (lk6) obj2;
        if (!lk6Var.isEmpty()) {
            if (!lk6VarC.D) {
                lk6VarC = lk6VarC.c();
            }
            lk6VarC.b();
            if (!lk6Var.isEmpty()) {
                lk6VarC.putAll(lk6Var);
            }
        }
        return lk6VarC;
    }
}
