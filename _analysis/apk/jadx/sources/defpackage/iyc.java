package defpackage;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class iyc extends z3c {
    public static final Unsafe i;
    public static final long j;
    public static final long k;
    public static final long l;
    public static final long m;
    public static final long n;

    static {
        Unsafe unsafeB0;
        try {
            try {
                unsafeB0 = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    unsafeB0 = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, g1.b);
                } catch (Exception unused2) {
                    unsafeB0 = b0();
                }
            }
            try {
                k = unsafeB0.objectFieldOffset(kyc.class.getDeclaredField("F"));
                j = unsafeB0.objectFieldOffset(kyc.class.getDeclaredField("E"));
                l = unsafeB0.objectFieldOffset(kyc.class.getDeclaredField("D"));
                m = unsafeB0.objectFieldOffset(jyc.class.getDeclaredField("a"));
                n = unsafeB0.objectFieldOffset(jyc.class.getDeclaredField("b"));
                i = unsafeB0;
            } catch (NoSuchFieldException e) {
                l24.p(e);
            }
        } catch (Exception e2) {
            l24.o("Could not initialize intrinsics", e2);
        }
    }

    public static /* synthetic */ Unsafe b0() throws IllegalAccessException {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // defpackage.z3c
    public final void U(jyc jycVar, Thread thread) {
        i.putObject(jycVar, m, thread);
    }

    @Override // defpackage.z3c
    public final void V(jyc jycVar, jyc jycVar2) {
        i.putObject(jycVar, n, jycVar2);
    }

    @Override // defpackage.z3c
    public final boolean W(kyc kycVar, jyc jycVar, jyc jycVar2) {
        while (true) {
            Unsafe unsafe = i;
            long j2 = k;
            kyc kycVar2 = kycVar;
            jyc jycVar3 = jycVar;
            jyc jycVar4 = jycVar2;
            if (unsafe.compareAndSwapObject(kycVar2, j2, jycVar3, jycVar4)) {
                return true;
            }
            if (unsafe.getObject(kycVar2, j2) != jycVar3) {
                return false;
            }
            kycVar = kycVar2;
            jycVar = jycVar3;
            jycVar2 = jycVar4;
        }
    }

    @Override // defpackage.z3c
    public final boolean X(kyc kycVar, fyc fycVar, fyc fycVar2) {
        while (true) {
            Unsafe unsafe = i;
            long j2 = j;
            kyc kycVar2 = kycVar;
            fyc fycVar3 = fycVar;
            fyc fycVar4 = fycVar2;
            if (unsafe.compareAndSwapObject(kycVar2, j2, fycVar3, fycVar4)) {
                return true;
            }
            if (unsafe.getObject(kycVar2, j2) != fycVar3) {
                return false;
            }
            kycVar = kycVar2;
            fycVar = fycVar3;
            fycVar2 = fycVar4;
        }
    }

    @Override // defpackage.z3c
    public final jyc Y(kyc kycVar) {
        jyc jycVar;
        jyc jycVar2 = jyc.c;
        do {
            jycVar = kycVar.F;
            if (jycVar2 == jycVar) {
                break;
            }
        } while (!W(kycVar, jycVar, jycVar2));
        return jycVar;
    }

    @Override // defpackage.z3c
    public final fyc Z(kyc kycVar) {
        fyc fycVar;
        fyc fycVar2 = fyc.d;
        do {
            fycVar = kycVar.E;
            if (fycVar2 == fycVar) {
                break;
            }
        } while (!X(kycVar, fycVar, fycVar2));
        return fycVar;
    }

    @Override // defpackage.z3c
    public final boolean a0(kyc kycVar, Object obj, Object obj2) {
        while (true) {
            Unsafe unsafe = i;
            long j2 = l;
            kyc kycVar2 = kycVar;
            Object obj3 = obj;
            Object obj4 = obj2;
            if (unsafe.compareAndSwapObject(kycVar2, j2, obj3, obj4)) {
                return true;
            }
            if (unsafe.getObject(kycVar2, j2) != obj3) {
                return false;
            }
            kycVar = kycVar2;
            obj = obj3;
            obj2 = obj4;
        }
    }
}
