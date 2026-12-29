package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class s34 extends t34 {
    public final kb5[] d;

    /* JADX WARN: Illegal instructions before constructor call */
    public s34(int i, kb5[] kb5VarArr) {
        if (kb5VarArr == null) {
            fi3.j("Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null");
            throw null;
        }
        int i2 = 1;
        int length = kb5VarArr.length - 1;
        if (length != 0) {
            for (int i3 = 31; i3 >= 0; i3--) {
                if (((1 << i3) & length) != 0) {
                    i2 = 1 + i3;
                }
            }
            rj6.x(kb5VarArr.getClass(), "Empty enum: ");
            throw null;
        }
        super(i, i2, (byte) 0);
        this.d = kb5VarArr;
    }

    public final Object f(int i) {
        int i2 = (1 << this.c) - 1;
        int i3 = this.b;
        int i4 = (i & (i2 << i3)) >> i3;
        for (kb5 kb5Var : this.d) {
            if (kb5Var.a() == i4) {
                return kb5Var;
            }
        }
        return null;
    }
}
