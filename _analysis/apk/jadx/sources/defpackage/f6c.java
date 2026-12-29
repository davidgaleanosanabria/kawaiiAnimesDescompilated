package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f6c extends j5c {
    private static final ConcurrentMap zzd = new ConcurrentHashMap();
    private int zzb;
    protected n7c zzc;

    public f6c() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = n7c.f;
    }

    public static f6c d(f6c f6cVar, qz1 qz1Var, z5c z5cVar) throws s6c {
        f6c f6cVarI = f6cVar.i();
        try {
            i7c i7cVarA = f7c.b.a(f6cVarI.getClass());
            lv1 lv1Var = (lv1) qz1Var.c;
            if (lv1Var == null) {
                lv1Var = new lv1(qz1Var, (byte) 0);
            }
            i7cVarA.d(f6cVarI, lv1Var, z5cVar);
            i7cVarA.g(f6cVarI);
            return f6cVarI;
        } catch (s6c e) {
            if (e.D) {
                throw new s6c(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof s6c) {
                throw ((s6c) e2.getCause());
            }
            throw new s6c(e2.getMessage(), e2);
        } catch (m7c e3) {
            vwb.h(e3.getMessage());
            return null;
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof s6c) {
                throw ((s6c) e4.getCause());
            }
            throw e4;
        }
    }

    public static f6c e(f6c f6cVar, byte[] bArr, z5c z5cVar) throws s6c {
        int length = bArr.length;
        if (length != 0) {
            f6c f6cVarI = f6cVar.i();
            try {
                i7c i7cVarA = f7c.b.a(f6cVarI.getClass());
                i7cVarA.h(f6cVarI, bArr, 0, length, new yi0(z5cVar));
                i7cVarA.g(f6cVarI);
                f6cVar = f6cVarI;
            } catch (IndexOutOfBoundsException unused) {
                vwb.h("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (m7c e) {
                vwb.h(e.getMessage());
                return null;
            } catch (s6c e2) {
                if (e2.D) {
                    throw new s6c(e2.getMessage(), e2);
                }
                throw e2;
            } catch (IOException e3) {
                if (e3.getCause() instanceof s6c) {
                    throw ((s6c) e3.getCause());
                }
                throw new s6c(e3.getMessage(), e3);
            }
        }
        r(f6cVar);
        return f6cVar;
    }

    public static e6c m(Class cls) {
        ConcurrentMap concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            n(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            fi3.n("Default instance cannot be null.");
            return null;
        }
        if (obj instanceof e6c) {
            return (e6c) obj;
        }
        e6c e6cVar = new e6c((f6c) obj);
        return concurrentMap.replace(cls, obj, e6cVar) ? e6cVar : (e6c) concurrentMap.get(cls);
    }

    public static f6c n(Class cls) {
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
                obj = (f6c) ((f6c) s7c.a.allocateInstance(cls)).s(6);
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
        return obj instanceof f6c ? (f6c) obj : ((e6c) obj).a;
    }

    public static void o(Class cls, f6c f6cVar) {
        f6cVar.h();
        zzd.put(cls, f6cVar);
    }

    public static Object p(Method method, f6c f6cVar, Object... objArr) {
        try {
            return method.invoke(f6cVar, objArr);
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

    public static final boolean q(f6c f6cVar, boolean z) {
        Object objS = f6cVar.s(1);
        if (objS != null) {
            if (objS instanceof Byte) {
                byte bByteValue = ((Byte) objS).byteValue();
                if (bByteValue != 1) {
                    if (bByteValue == 0) {
                        return false;
                    }
                }
            }
            boolean zE = f7c.b.a(f6cVar.getClass()).e(f6cVar);
            if (z) {
                f6cVar.s(2);
            }
            return zE;
        }
        return true;
    }

    public static void r(f6c f6cVar) throws s6c {
        if (f6cVar == null || q(f6cVar, true)) {
            return;
        }
        vwb.h(new m7c().getMessage());
    }

    @Override // defpackage.j5c
    public final int c(i7c i7cVar) {
        int i;
        int i2;
        if (g()) {
            if (i7cVar == null) {
                i2 = f7c.b.a(getClass()).i(this);
            } else {
                i2 = i7cVar.i(this);
            }
            if (i2 >= 0) {
                return i2;
            }
            fi3.n(rz1.n(new StringBuilder(String.valueOf(i2).length() + 42), "serialized size must be non-negative, was ", i2));
            return 0;
        }
        int i3 = this.zzb & Integer.MAX_VALUE;
        if (i3 != Integer.MAX_VALUE) {
            return i3;
        }
        if (i7cVar == null) {
            i = f7c.b.a(getClass()).i(this);
        } else {
            i = i7cVar.i(this);
        }
        l(i);
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return f7c.b.a(getClass()).f(this, (f6c) obj);
    }

    public final void f(y5c y5cVar) {
        i7c i7cVarA = f7c.b.a(getClass());
        p69 p69Var = (p69) y5cVar.D;
        if (p69Var == null) {
            p69Var = new p69(y5cVar);
        }
        i7cVarA.j(this, p69Var);
    }

    public final boolean g() {
        return this.zzb < 0;
    }

    public final void h() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            return f7c.b.a(getClass()).c(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iC = f7c.b.a(getClass()).c(this);
        this.zza = iC;
        return iC;
    }

    public final f6c i() {
        return (f6c) s(4);
    }

    public final d6c j() {
        return (d6c) s(5);
    }

    public final d6c k() {
        d6c d6cVar = (d6c) s(5);
        d6cVar.f(this);
        return d6cVar;
    }

    public final void l(int i) {
        if (i >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | i;
        } else {
            fi3.n(rz1.n(new StringBuilder(String.valueOf(i).length() + 42), "serialized size must be non-negative, was ", i));
        }
    }

    public abstract Object s(int i);

    public final String toString() {
        String string = super.toString();
        char[] cArr = b7c.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        b7c.b(this, sb, 0);
        return sb.toString();
    }
}
