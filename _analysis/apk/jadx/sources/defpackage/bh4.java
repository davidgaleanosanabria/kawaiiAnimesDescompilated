package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bh4 {
    public final Map b;
    public final boolean e;
    public boolean d = false;
    public final String a = d();
    public final HashMap c = new HashMap();

    public bh4(Map map, boolean z) {
        this.e = z;
        this.b = map;
        a();
    }

    public final void a() {
        Class<?> cls;
        boolean z = this.e;
        String str = this.a;
        boolean z2 = true;
        for (Map.Entry entry : this.b.entrySet()) {
            Class[] clsArr = (Class[]) entry.getValue();
            try {
                try {
                    cls = Class.forName(str);
                } catch (ClassNotFoundException e) {
                    if (z) {
                        e53.b("ERROR: Could not find Class %s %s", str, e.getLocalizedMessage());
                    }
                    cls = null;
                }
                Method methodE = e(cls, (String) entry.getKey(), clsArr);
                if (methodE != null) {
                    this.c.put((String) entry.getKey(), methodE);
                }
            } catch (Exception unused) {
                if (z) {
                    e53.b("ERROR: Could not find %s class with method %s and parameters : %s", str, entry.getKey(), clsArr);
                }
                z2 = false;
            }
        }
        this.d = z2;
    }

    public final Object b(String str, Object obj, Object... objArr) {
        Method method = (Method) this.c.get(str);
        boolean z = this.e;
        if (method != null) {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                if (z) {
                    e53.b("ERROR: Could not invoke method %s : %s", str, e.getLocalizedMessage());
                }
            }
        } else if (z) {
            e53.b("ERROR: Could not find method %s", str);
            return null;
        }
        return null;
    }

    public final void c(String str, Object obj, Object... objArr) {
        Method method = (Method) this.c.get(str);
        if (method == null) {
            e53.b("ERROR: Could not find method %s", str);
            return;
        }
        try {
            method.invoke(obj, objArr);
        } catch (Exception e) {
            e53.b("ERROR: Could not invoke method %s : %s", str, e.getLocalizedMessage());
        }
    }

    public String d() {
        return "com.applovin.communicator.AppLovinCommunicator";
    }

    public final Method e(Class cls, String str, Class... clsArr) {
        try {
            return cls.getDeclaredMethod(str, clsArr);
        } catch (Exception e) {
            if (this.e) {
                e53.b("ERROR: Could not find method %s in %s", str, cls.getName() + " " + e.getLocalizedMessage());
            }
            e53.b("ERROR: Method not found in %s", this.a);
            return null;
        }
    }
}
