package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ug4 extends q2 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, ug4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected wbb unknownFields;

    public ug4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = wbb.f;
    }

    public static void h(ug4 ug4Var) throws hd5 {
        if (!n(ug4Var, true)) {
            throw new hd5(new iab().getMessage());
        }
    }

    public static ug4 k(Class cls) {
        ug4 ug4Var = defaultInstanceMap.get(cls);
        if (ug4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ug4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                l24.t("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (ug4Var != null) {
            return ug4Var;
        }
        try {
            ug4 ug4VarB = ((ug4) wcb.a.allocateInstance(cls)).b();
            if (ug4VarB != null) {
                defaultInstanceMap.put(cls, ug4VarB);
                return ug4VarB;
            }
            nb9.p();
            return null;
        } catch (InstantiationException e2) {
            nb9.o(e2);
            return null;
        }
    }

    public static Object m(Method method, ug4 ug4Var, Object... objArr) {
        try {
            return method.invoke(ug4Var, objArr);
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

    public static final boolean n(ug4 ug4Var, boolean z) {
        byte bByteValue = ((Byte) ug4Var.j(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        sh8 sh8Var = sh8.c;
        sh8Var.getClass();
        boolean zC = sh8Var.a(ug4Var.getClass()).c(ug4Var);
        if (z) {
            ug4Var.j(2);
        }
        return zC;
    }

    public static ug4 s(ug4 ug4Var, ud1 ud1Var, ow3 ow3Var) throws hd5 {
        md1 md1Var = (md1) ud1Var;
        byte[] bArr = md1Var.G;
        int iN = md1Var.n();
        int size = md1Var.size();
        iz1 iz1Var = new iz1(bArr, iN, size, true);
        try {
            iz1Var.n(size);
            ug4 ug4VarT = t(ug4Var, iz1Var, ow3Var);
            iz1Var.a(0);
            h(ug4VarT);
            return ug4VarT;
        } catch (hd5 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static ug4 t(ug4 ug4Var, oz1 oz1Var, ow3 ow3Var) throws hd5 {
        ug4 ug4VarR = ug4Var.r();
        try {
            sh8 sh8Var = sh8.c;
            sh8Var.getClass();
            k69 k69VarA = sh8Var.a(ug4VarR.getClass());
            lv1 lv1Var = (lv1) oz1Var.E;
            if (lv1Var == null) {
                lv1Var = new lv1(oz1Var);
            }
            k69VarA.g(ug4VarR, lv1Var, ow3Var);
            k69VarA.b(ug4VarR);
            return ug4VarR;
        } catch (hd5 e) {
            if (e.D) {
                throw new hd5(e.getMessage(), e);
            }
            throw e;
        } catch (iab e2) {
            throw new hd5(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof hd5) {
                throw ((hd5) e3.getCause());
            }
            throw new hd5(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof hd5) {
                throw ((hd5) e4.getCause());
            }
            throw e4;
        }
    }

    public static void u(Class cls, ug4 ug4Var) {
        ug4Var.p();
        defaultInstanceMap.put(cls, ug4Var);
    }

    @Override // defpackage.q2
    public final int a(k69 k69Var) {
        int iE;
        int iE2;
        if (o()) {
            if (k69Var == null) {
                sh8 sh8Var = sh8.c;
                sh8Var.getClass();
                iE2 = sh8Var.a(getClass()).e(this);
            } else {
                iE2 = k69Var.e(this);
            }
            if (iE2 >= 0) {
                return iE2;
            }
            fi3.n(dl4.g(iE2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (k69Var == null) {
            sh8 sh8Var2 = sh8.c;
            sh8Var2.getClass();
            iE = sh8Var2.a(getClass()).e(this);
        } else {
            iE = k69Var.e(this);
        }
        v(iE);
        return iE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        sh8 sh8Var = sh8.c;
        sh8Var.getClass();
        return sh8Var.a(getClass()).j(this, (ug4) obj);
    }

    @Override // defpackage.q2
    public final void g(tz1 tz1Var) {
        sh8 sh8Var = sh8.c;
        sh8Var.getClass();
        k69 k69VarA = sh8Var.a(getClass());
        y47 y47Var = tz1Var.a;
        if (y47Var == null) {
            y47Var = new y47(tz1Var);
        }
        k69VarA.h(this, y47Var);
    }

    public final int hashCode() {
        if (o()) {
            sh8 sh8Var = sh8.c;
            sh8Var.getClass();
            return sh8Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        sh8 sh8Var2 = sh8.c;
        sh8Var2.getClass();
        int iF = sh8Var2.a(getClass()).f(this);
        this.memoizedHashCode = iF;
        return iF;
    }

    public final jg4 i() {
        return (jg4) j(5);
    }

    public abstract Object j(int i);

    @Override // defpackage.ku6
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final ug4 b() {
        return (ug4) j(6);
    }

    public final boolean o() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void p() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // defpackage.q2
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final jg4 d() {
        return (jg4) j(5);
    }

    public final ug4 r() {
        return (ug4) j(4);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = lu6.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        lu6.c(this, sb, 0);
        return sb.toString();
    }

    public final void v(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) | (i & Integer.MAX_VALUE);
        } else {
            fi3.n(dl4.g(i, "serialized size must be non-negative, was "));
        }
    }

    public final jg4 w() {
        jg4 jg4Var = (jg4) j(5);
        if (!jg4Var.D.equals(this)) {
            jg4Var.e();
            jg4.f(jg4Var.E, this);
        }
        return jg4Var;
    }
}
