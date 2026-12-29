package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xg4 extends t2 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static final Map<Class<?>, xg4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected ybb unknownFields;

    public xg4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ybb.f;
    }

    public static xg4 c(Class cls) {
        Map<Class<?>, xg4> map = defaultInstanceMap;
        xg4 xg4Var = map.get(cls);
        if (xg4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                xg4Var = map.get(cls);
            } catch (ClassNotFoundException e) {
                l24.t("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (xg4Var != null) {
            return xg4Var;
        }
        try {
            xg4 xg4Var2 = (xg4) ((xg4) ycb.a.allocateInstance(cls)).b(6);
            if (xg4Var2 != null) {
                map.put(cls, xg4Var2);
                return xg4Var2;
            }
            nb9.p();
            return null;
        } catch (InstantiationException e2) {
            nb9.o(e2);
            return null;
        }
    }

    public static Object d(Method method, xg4 xg4Var, Object... objArr) {
        try {
            return method.invoke(xg4Var, objArr);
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

    public static final boolean e(xg4 xg4Var, boolean z) {
        byte bByteValue = ((Byte) xg4Var.b(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        vh8 vh8Var = vh8.b;
        vh8Var.getClass();
        boolean zC = vh8Var.a(xg4Var.getClass()).c(xg4Var);
        if (z) {
            xg4Var.b(2);
        }
        return zC;
    }

    public static void i(Class cls, xg4 xg4Var) {
        xg4Var.g();
        defaultInstanceMap.put(cls, xg4Var);
    }

    @Override // defpackage.t2
    public final int a(m69 m69Var) {
        int iH;
        int iH2;
        if (f()) {
            if (m69Var == null) {
                vh8 vh8Var = vh8.b;
                vh8Var.getClass();
                iH2 = vh8Var.a(getClass()).h(this);
            } else {
                iH2 = m69Var.h(this);
            }
            if (iH2 >= 0) {
                return iH2;
            }
            fi3.n(dl4.g(iH2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (m69Var == null) {
            vh8 vh8Var2 = vh8.b;
            vh8Var2.getClass();
            iH = vh8Var2.a(getClass()).h(this);
        } else {
            iH = m69Var.h(this);
        }
        j(iH);
        return iH;
    }

    public abstract Object b(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        vh8 vh8Var = vh8.b;
        vh8Var.getClass();
        return vh8Var.a(getClass()).f(this, (xg4) obj);
    }

    public final boolean f() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void g() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final xg4 h() {
        return (xg4) b(4);
    }

    public final int hashCode() {
        if (f()) {
            vh8 vh8Var = vh8.b;
            vh8Var.getClass();
            return vh8Var.a(getClass()).g(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        vh8 vh8Var2 = vh8.b;
        vh8Var2.getClass();
        int iG = vh8Var2.a(getClass()).g(this);
        this.memoizedHashCode = iG;
        return iG;
    }

    public final void j(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) | (i & Integer.MAX_VALUE);
        } else {
            fi3.n(dl4.g(i, "serialized size must be non-negative, was "));
        }
    }

    public final void k(a30 a30Var) {
        vh8 vh8Var = vh8.b;
        vh8Var.getClass();
        m69 m69VarA = vh8Var.a(getClass());
        cdc cdcVar = (cdc) a30Var.c;
        if (cdcVar == null) {
            cdcVar = new cdc(a30Var);
        }
        m69VarA.e(this, cdcVar);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = nu6.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        nu6.c(this, sb, 0);
        return sb.toString();
    }
}
