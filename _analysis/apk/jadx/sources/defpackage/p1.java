package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p1 implements fb6 {
    public static final Object G = new Object();
    public static final boolean H;
    public static final po2 I;
    public volatile Object D;
    public volatile y0 E;
    public volatile o1 F;

    static {
        boolean z;
        po2 l1Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        H = z;
        String property = System.getProperty("java.runtime.name", "");
        if (property == null || property.contains("Android")) {
            try {
                l1Var = new n1();
            } catch (Error | Exception unused2) {
                l1Var = new l1();
            }
        } else {
            l1Var = new l1();
        }
        I = l1Var;
    }

    public final Object a() throws InterruptedException {
        Object obj;
        o1 o1Var = o1.c;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.D;
        if (obj2 != null) {
            return j1.h(obj2);
        }
        o1 o1Var2 = this.F;
        if (o1Var2 != o1Var) {
            o1 o1Var3 = new o1();
            do {
                po2 po2Var = I;
                po2Var.V(o1Var3, o1Var2);
                if (po2Var.f(this, o1Var2, o1Var3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            c(o1Var3);
                            throw new InterruptedException();
                        }
                        obj = this.D;
                    } while (obj == null);
                    return j1.h(obj);
                }
                o1Var2 = this.F;
            } while (o1Var2 != o1Var);
        }
        Object obj3 = this.D;
        Objects.requireNonNull(obj3);
        return j1.h(obj3);
    }

    public final Object b(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        o1 o1Var = o1.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.D;
        if (obj != null) {
            return j1.h(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            o1 o1Var2 = this.F;
            if (o1Var2 != o1Var) {
                o1 o1Var3 = new o1();
                while (true) {
                    po2 po2Var = I;
                    po2Var.V(o1Var3, o1Var2);
                    boolean zF = po2Var.f(this, o1Var2, o1Var3);
                    j2 = j3;
                    if (zF) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                c(o1Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.D;
                            if (obj2 != null) {
                                return j1.h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        c(o1Var3);
                        break;
                    }
                    o1Var2 = this.F;
                    if (o1Var2 != o1Var) {
                        j3 = j2;
                    }
                }
            }
            Object obj3 = this.D;
            Objects.requireNonNull(obj3);
            return j1.h(obj3);
        }
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.D;
            if (obj4 != null) {
                return j1.h(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbR = ll7.r(j, "Waited ", " ");
        sbR.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbR.toString();
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j4 = -nanos;
            long jConvert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
            long nanos2 = j4 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == j2 || nanos2 > 1000;
            if (jConvert > j2) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z) {
                strConcat = ll7.j(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(dl4.n(string3, " for ", string));
    }

    public final void c(o1 o1Var) {
        o1Var.a = null;
        while (true) {
            o1 o1Var2 = this.F;
            if (o1Var2 != o1.c) {
                o1 o1Var3 = null;
                while (o1Var2 != null) {
                    o1 o1Var4 = o1Var2.b;
                    if (o1Var2.a != null) {
                        o1Var3 = o1Var2;
                    } else if (o1Var3 != null) {
                        o1Var3.b = o1Var4;
                        if (o1Var3.a == null) {
                        }
                    } else if (I.f(this, o1Var2, o1Var4)) {
                    }
                    o1Var2 = o1Var4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return a();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return b(j, timeUnit);
    }
}
