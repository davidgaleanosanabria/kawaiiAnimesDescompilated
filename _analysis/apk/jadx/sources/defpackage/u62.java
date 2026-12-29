package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u62 {
    public static final s62 a = new s62();
    public static final t62 b = new t62(-1);
    public static final t62 c = new t62(1);

    public u62 a(int i, int i2) {
        return s62.f(Integer.compare(i, i2));
    }

    public u62 b(Object obj, Object obj2, Comparator comparator) {
        return s62.f(comparator.compare(obj, obj2));
    }

    public u62 c(boolean z, boolean z2) {
        return s62.f(Boolean.compare(z, z2));
    }

    public u62 d(boolean z, boolean z2) {
        return s62.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}
