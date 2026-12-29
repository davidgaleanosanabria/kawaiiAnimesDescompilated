package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i72 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final a82 f;
    public final Set g;

    /* JADX WARN: Multi-variable type inference failed */
    public i72(String str, Set set, Set set2, int i, int i2, a82 a82Var, Set set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = a82Var;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static h72 a(vj8 vj8Var) {
        return new h72(vj8Var, new vj8[0]);
    }

    public static h72 b(Class cls) {
        return new h72(cls, new Class[0]);
    }

    public static i72 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(vj8.a(cls));
        for (Class cls2 : clsArr) {
            sbc.l(cls2, "Null interface");
            hashSet.add(vj8.a(cls2));
        }
        return new i72(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new g72(obj, (byte) 1), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
