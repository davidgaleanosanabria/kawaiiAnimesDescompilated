package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class ue6 {
    public static final String d;
    public static final me6 e;
    public final fq9 a;
    public final yf7 b;
    public final String c;

    static {
        String canonicalName = ue6.class.getCanonicalName();
        canonicalName.getClass();
        int iW0 = r5a.W0(canonicalName, ".", 0, 6);
        d = iW0 == -1 ? "" : canonicalName.substring(0, iW0);
        e = new me6("NO_LOCKS", eh6.F);
    }

    public ue6(String str) {
        this(str, new lz8((Object) new ReentrantLock(), (byte) 13));
    }

    public static void e(AssertionError assertionError) {
        StackTraceElement[] stackTrace = assertionError.getStackTrace();
        int length = stackTrace.length;
        int i = 0;
        while (i < length) {
            if (!stackTrace[i].getClassName().startsWith(d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i, length);
                assertionError.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
            }
            i++;
        }
        i = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i, length);
        assertionError.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
    }

    public final se6 a(sd4 sd4Var) {
        return new se6(this, sd4Var);
    }

    public final pe6 b(vd4 vd4Var) {
        return new pe6(this, new ConcurrentHashMap(3, 1.0f, 2), vd4Var, (byte) 1);
    }

    public final ze3 c(vd4 vd4Var) {
        return new ze3(this, new ConcurrentHashMap(3, 1.0f, 2), vd4Var, (byte) 1);
    }

    public st3 d(Object obj, String str) {
        StringBuilder sb = new StringBuilder("Recursion detected ");
        sb.append(str);
        sb.append(obj == null ? "" : ll7.l(obj, "on input: "));
        sb.append(" under ");
        sb.append(this);
        AssertionError assertionError = new AssertionError(sb.toString());
        e(assertionError);
        throw assertionError;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(" (");
        return rz1.o(sb, this.c, ")");
    }

    public ue6(String str, fq9 fq9Var) {
        yf7 yf7Var = yf7.G;
        this.a = fq9Var;
        this.b = yf7Var;
        this.c = str;
    }
}
