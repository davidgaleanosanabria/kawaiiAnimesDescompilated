package defpackage;

import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kq5 {
    public static final Logger b = Logger.getLogger(kq5.class.getName());
    public final ConcurrentHashMap a;

    public kq5(kq5 kq5Var) {
        this.a = new ConcurrentHashMap(kq5Var.a);
    }

    public final synchronized jq5 a(String str) {
        if (!this.a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (jq5) this.a.get(str);
    }

    public final synchronized void b(k kVar) {
        int iC = kVar.c();
        if (!(iC != 1 ? ll7.b(iC) : ll7.a(iC))) {
            throw new GeneralSecurityException("failed to register key manager " + kVar.getClass() + " as it is not FIPS compatible.");
        }
        c(new jq5(kVar));
    }

    public final synchronized void c(jq5 jq5Var) {
        k kVar = jq5Var.a;
        Class cls = (Class) kVar.G;
        if (!((Map) kVar.F).keySet().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException("Given internalKeyMananger " + kVar.toString() + " does not support primitive class " + cls.getName());
        }
        String strD = kVar.d();
        jq5 jq5Var2 = (jq5) this.a.get(strD);
        if (jq5Var2 != null && !jq5Var2.a.getClass().equals(jq5Var.a.getClass())) {
            b.warning("Attempted overwrite of a registered key manager for key type ".concat(strD));
            throw new GeneralSecurityException("typeUrl (" + strD + ") is already registered with " + jq5Var2.a.getClass().getName() + ", cannot be re-registered with " + jq5Var.a.getClass().getName());
        }
        this.a.putIfAbsent(strD, jq5Var);
    }

    public kq5() {
        this.a = new ConcurrentHashMap();
    }
}
