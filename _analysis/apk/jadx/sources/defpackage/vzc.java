package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vzc extends vyc {
    private static final ConcurrentMap zzd = new ConcurrentHashMap();
    private int zzb;
    protected w2c zzc;

    public vzc() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = w2c.e;
    }

    public static vzc e(Class cls) {
        ConcurrentMap concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                obj = concurrentMap.get(cls);
            } catch (ClassNotFoundException e) {
                l24.t("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (obj == null) {
            try {
                obj = (vzc) ((vzc) z2c.a.allocateInstance(cls)).h(6, null);
                if (obj == null) {
                    nb9.p();
                    return null;
                }
                concurrentMap.put(cls, obj);
            } catch (InstantiationException e2) {
                nb9.o(e2);
                return null;
            }
        }
        if (obj instanceof vzc) {
            return (vzc) obj;
        }
        rj6.h();
        return null;
    }

    public static void f(Class cls, vzc vzcVar) {
        vzcVar.j();
        zzd.put(cls, vzcVar);
    }

    public static Object g(Method method, vzc vzcVar, Object... objArr) {
        try {
            return method.invoke(vzcVar, objArr);
        } catch (IllegalAccessException e) {
            l24.o("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            l24.o("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    @Override // defpackage.vyc
    public final int a(l2c l2cVar) {
        int iC;
        int iC2;
        if (i()) {
            if (l2cVar == null) {
                iC2 = f2c.b.a(getClass()).c(this);
            } else {
                iC2 = l2cVar.c(this);
            }
            if (iC2 >= 0) {
                return iC2;
            }
            fi3.n(rz1.n(new StringBuilder(String.valueOf(iC2).length() + 42), "serialized size must be non-negative, was ", iC2));
            return 0;
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        if (l2cVar == null) {
            iC = f2c.b.a(getClass()).c(this);
        } else {
            iC = l2cVar.c(this);
        }
        d(iC);
        return iC;
    }

    public final uzc c() {
        return (uzc) h(5, null);
    }

    public final void d(int i) {
        if (i >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | i;
        } else {
            fi3.n(rz1.n(new StringBuilder(String.valueOf(i).length() + 42), "serialized size must be non-negative, was ", i));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return f2c.b.a(getClass()).e(this, (vzc) obj);
    }

    public abstract Object h(int i, vzc vzcVar);

    public final int hashCode() {
        if (i()) {
            return f2c.b.a(getClass()).d(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iD = f2c.b.a(getClass()).d(this);
        this.zza = iD;
        return iD;
    }

    public final boolean i() {
        return this.zzb < 0;
    }

    public final void j() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = z1c.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        z1c.b(this, sb, 0);
        return sb.toString();
    }
}
