package defpackage;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f0a {
    public static final dc4 A;
    public static final dc4 B;
    public static final dc4 C;
    public static final dc4 D;
    public static final dc4 E;
    public static final dc4 F;
    public static final dc4 G;
    public static final dc4 H;
    public static final dc4 I;
    public static final dc4 J;
    public static final dc4 K;
    public static final dc4 L;
    public static final dc4 M;
    public static final dc4 N;
    public static final dc4 O;
    public static final dc4 P;
    public static final ec4 Q;
    public static final xv1 R;
    public static final xv1 S;
    public static final xv1 T;
    public static final xv1 U;
    public static final xv1 V;
    public static final dc4 W;
    public static final dc4 X;
    public static final dc4 Y;
    public static final dc4 Z;
    public static final dc4 a0;
    public static final dc4 b0;
    public static final dc4 c0;
    public static final ec4 d;
    public static final HashSet d0;
    public static final ec4 e;
    public static final HashSet e0;
    public static final ec4 f;
    public static final HashMap f0;
    public static final ec4 g;
    public static final HashMap g0;
    public static final ec4 h;
    public static final ec4 i;
    public static final ec4 j;
    public static final dc4 k;
    public static final dc4 l;
    public static final dc4 m;
    public static final dc4 n;
    public static final dc4 o;
    public static final dc4 p;
    public static final dc4 q;
    public static final dc4 r;
    public static final dc4 s;
    public static final dc4 t;
    public static final dc4 u;
    public static final dc4 v;
    public static final dc4 w;
    public static final dc4 x;
    public static final dc4 y;
    public static final dc4 z;
    public static final ec4 a = d("Any").a;
    public static final ec4 b = d("Nothing").a;
    public static final ec4 c = d("Cloneable").a;

    static {
        d("Suppress");
        d = d("Unit").a;
        e = d("CharSequence").a;
        f = d("String").a;
        g = d("Array").a;
        h = d("Boolean").a;
        d("Char");
        d("Byte");
        d("Short");
        d("Int");
        d("Long");
        d("Float");
        d("Double");
        i = d("Number").a;
        j = d("Enum").a;
        d("Function");
        k = d("Throwable");
        l = d("Comparable");
        dc4 dc4Var = g0a.n;
        dc4Var.a(p47.e("IntRange"));
        dc4Var.a(p47.e("LongRange"));
        m = d("Deprecated");
        d("DeprecatedSinceKotlin");
        n = d("DeprecationLevel");
        o = d("ReplaceWith");
        p = d("ExtensionFunctionType");
        q = d("ContextFunctionTypeParams");
        dc4 dc4VarD = d("ParameterName");
        r = dc4VarD;
        kp7.S(dc4VarD);
        s = d("Annotation");
        dc4 dc4VarA = a("Target");
        t = dc4VarA;
        kp7.S(dc4VarA);
        u = a("AnnotationTarget");
        v = a("AnnotationRetention");
        dc4 dc4VarA2 = a("Retention");
        w = dc4VarA2;
        kp7.S(dc4VarA2);
        kp7.S(a("Repeatable"));
        x = a("MustBeDocumented");
        y = d("UnsafeVariance");
        d("PublishedApi");
        g0a.o.a(p47.e("AccessibleLateinitPropertyLiteral"));
        dc4 dc4Var2 = new dc4("kotlin.internal.PlatformDependent");
        z = dc4Var2;
        kp7.S(dc4Var2);
        d("IntroducedAt");
        A = b("Iterator");
        B = b("Iterable");
        C = b("Collection");
        D = b("List");
        E = b("ListIterator");
        F = b("Set");
        dc4 dc4VarB = b("Map");
        G = dc4VarB;
        H = dc4VarB.a(p47.e("Entry"));
        I = b("MutableIterator");
        J = b("MutableIterable");
        K = b("MutableCollection");
        L = b("MutableList");
        M = b("MutableListIterator");
        N = b("MutableSet");
        dc4 dc4VarB2 = b("MutableMap");
        O = dc4VarB2;
        P = dc4VarB2.a(p47.e("MutableEntry"));
        Q = e("KClass");
        e("KType");
        e("KCallable");
        e("KProperty0");
        e("KProperty1");
        e("KProperty2");
        e("KMutableProperty0");
        e("KMutableProperty1");
        e("KMutableProperty2");
        ec4 ec4VarE = e("KProperty");
        e("KMutableProperty");
        R = kp7.S(ec4VarE.i());
        e("KDeclarationContainer");
        e("findAssociatedObject");
        dc4 dc4VarD2 = d("UByte");
        dc4 dc4VarD3 = d("UShort");
        dc4 dc4VarD4 = d("UInt");
        dc4 dc4VarD5 = d("ULong");
        S = kp7.S(dc4VarD2);
        T = kp7.S(dc4VarD3);
        U = kp7.S(dc4VarD4);
        V = kp7.S(dc4VarD5);
        W = d("UByteArray");
        X = d("UShortArray");
        Y = d("UIntArray");
        Z = d("ULongArray");
        c("AtomicInt");
        c("AtomicLong");
        c("AtomicBoolean");
        c("AtomicReference");
        a0 = c("AtomicIntArray");
        b0 = c("AtomicLongArray");
        c0 = c("AtomicArray");
        int length = z88.values().length;
        HashSet hashSet = new HashSet(length < 3 ? 3 : (length / 3) + length + 1);
        for (z88 z88Var : z88.values()) {
            hashSet.add(z88Var.D);
        }
        d0 = hashSet;
        int length2 = z88.values().length;
        HashSet hashSet2 = new HashSet(length2 < 3 ? 3 : (length2 / 3) + length2 + 1);
        for (z88 z88Var2 : z88.values()) {
            hashSet2.add(z88Var2.E);
        }
        e0 = hashSet2;
        int length3 = z88.values().length;
        HashMap map = new HashMap(length3 < 3 ? 3 : (length3 / 3) + length3 + 1);
        for (z88 z88Var3 : z88.values()) {
            String strB = z88Var3.D.b();
            strB.getClass();
            map.put(d(strB).a, z88Var3);
        }
        f0 = map;
        int length4 = z88.values().length;
        HashMap map2 = new HashMap(length4 >= 3 ? (length4 / 3) + length4 + 1 : 3);
        for (z88 z88Var4 : z88.values()) {
            String strB2 = z88Var4.E.b();
            strB2.getClass();
            map2.put(d(strB2).a, z88Var4);
        }
        g0 = map2;
    }

    public static dc4 a(String str) {
        return g0a.l.a(p47.e(str));
    }

    public static dc4 b(String str) {
        return g0a.m.a(p47.e(str));
    }

    public static dc4 c(String str) {
        return g0a.p.a(p47.e(str));
    }

    public static dc4 d(String str) {
        return g0a.k.a(p47.e(str));
    }

    public static final ec4 e(String str) {
        return g0a.i.a(p47.e(str)).a;
    }
}
