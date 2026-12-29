package defpackage;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class km5 implements mv1 {
    public static final zq8 D = new zq8("<v#(\\d+)>");

    public static Method K(Class cls, String str, Class[] clsArr, Class cls2, boolean z) {
        Method methodK;
        if (z) {
            clsArr[0] = cls;
        }
        Method methodL = L(cls, str, clsArr, cls2);
        if (methodL != null) {
            return methodL;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodK = K(superclass, str, clsArr, cls2, z)) != null) {
            return methodK;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        interfaces.getClass();
        int length = interfaces.length;
        int i = 0;
        while (true) {
            Class<?> cls3 = null;
            if (i >= length) {
                return null;
            }
            Class<?> cls4 = interfaces[i];
            cls4.getClass();
            Method methodK2 = K(cls4, str, clsArr, cls2, z);
            if (methodK2 != null) {
                return methodK2;
            }
            if (z) {
                try {
                    cls3 = Class.forName(cls4.getName().concat("$DefaultImpls"), false, cp8.d(cls4));
                } catch (ClassNotFoundException unused) {
                }
                if (cls3 != null) {
                    clsArr[0] = cls4;
                    Method methodL2 = L(cls3, str, clsArr, cls2);
                    if (methodL2 != null) {
                        return methodL2;
                    }
                } else {
                    continue;
                }
            }
            i++;
        }
    }

    public static Method L(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (vc5.c(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            declaredMethods.getClass();
            for (Method method : declaredMethods) {
                if (vc5.c(method.getName(), str) && vc5.c(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static void z(ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2) {
        boolean zC = vc5.c(e02.C0(arrayList2), fu2.class);
        List listSubList = arrayList2;
        if (zC) {
            listSubList = arrayList2.subList(0, arrayList2.size() - 1);
        }
        int size = z2 ? listSubList.size() - 1 : listSubList.size();
        arrayList.addAll(listSubList);
        int i = (size + 31) / 32;
        for (int i2 = 0; i2 < i; i2++) {
            Class cls = Integer.TYPE;
            cls.getClass();
            arrayList.add(cls);
        }
        arrayList.add(z ? fu2.class : Object.class);
    }

    public final sv5 A(int i, String str) {
        str.getClass();
        zs5 zs5VarH = H(i);
        if (zs5VarH == null) {
            return null;
        }
        if (zs5VarH.f == null) {
            return qm0.q.I(qm0.a[36], zs5VarH) ? new bv5(this, str, null, zs5VarH) : new sv5(this, str, null, zs5VarH);
        }
        throw new ll2(rz1.o(new StringBuilder("Local property "), zs5VarH.b, " is an extension, which is not yet supported"));
    }

    public final Method B(String str, String str2, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        if (str.equals("<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(v());
        }
        b85 b85VarL = kib.l(cp8.d(v()), str2, true);
        z(arrayList, (ArrayList) b85VarL.E, false, z2);
        Class clsI = I();
        String strConcat = str.concat("$default");
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class cls = (Class) b85VarL.F;
        cls.getClass();
        return K(clsI, strConcat, clsArr, cls, z);
    }

    public final Method C(String str, String str2) {
        Method methodK;
        str.getClass();
        str2.getClass();
        if (str.equals("<init>")) {
            return null;
        }
        b85 b85VarL = kib.l(cp8.d(v()), str2, true);
        Class[] clsArr = (Class[]) ((ArrayList) b85VarL.E).toArray(new Class[0]);
        Class cls = (Class) b85VarL.F;
        cls.getClass();
        Method methodK2 = K(I(), str, clsArr, cls, false);
        if (methodK2 != null) {
            return methodK2;
        }
        if (!I().isInterface() || (methodK = K(Object.class, str, clsArr, cls, false)) == null) {
            return null;
        }
        return methodK;
    }

    public final zs5 D(String str, String str2) {
        str.getClass();
        str2.getClass();
        List list = (List) ((an5) ((bn5) this).F.getValue()).c.getValue();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j02.e0(arrayList, ((ys5) it.next()).b);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            zs5 zs5Var = (zs5) obj;
            if (vc5.c(zs5Var.b, str) && vc5.c(kp7.f(zs5Var, this), str2)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            StringBuilder sbS = rz1.s("Property '", str, "' (JVM signature: ", str2, ") not resolved in ");
            sbS.append(this);
            throw new ll2(sbS.toString());
        }
        if (arrayList2.size() <= 1) {
            return (zs5) e02.N0(arrayList2);
        }
        StringBuilder sbS2 = rz1.s("Property '", str, "' (JVM signature: ", str2, ") resolved in several methods in ");
        sbS2.append(this);
        throw new ll2(sbS2.toString());
    }

    public Collection E() {
        dm3.M();
        throw null;
    }

    public Collection F(p47 p47Var) {
        dm3.M();
        throw null;
    }

    public oe8 G(int i) {
        return null;
    }

    public zs5 H(int i) {
        return null;
    }

    public Class I() {
        Class clsV = v();
        List list = cp8.a;
        clsV.getClass();
        Class cls = (Class) cp8.c.get(clsV);
        return cls == null ? v() : cls;
    }

    public Collection J(p47 p47Var) {
        dm3.M();
        throw null;
    }
}
