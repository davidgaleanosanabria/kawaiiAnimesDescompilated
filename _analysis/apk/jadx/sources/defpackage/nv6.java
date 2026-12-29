package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class nv6 extends t31 {
    public static final nv6 g;
    public static final nv6 h;
    public final boolean f;

    static {
        nv6 nv6Var = new nv6(false, new int[]{2, 3, 0});
        g = nv6Var;
        int i = nv6Var.c;
        int i2 = nv6Var.b;
        h = (i2 == 1 && i == 9) ? new nv6(false, new int[]{2, 0, 0}) : new nv6(false, new int[]{i2, i + 1, 0});
        new nv6(false, new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv6(boolean z, int[] iArr) {
        super(Arrays.copyOf(iArr, iArr.length));
        iArr.getClass();
        this.f = z;
    }
}
