package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class k7b implements vd4 {
    public static final k7b E = new k7b(1);
    public final /* synthetic */ byte D;

    public /* synthetic */ k7b(byte b) {
        this.D = b;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        Class<?> declaringClass;
        switch (this.D) {
            case 0:
                dc4 dc4Var = (dc4) obj;
                if (dc4Var != null) {
                    return Boolean.valueOf(!dc4Var.equals(f0a.y));
                }
                fi3.j("Argument for @NotNull parameter 'name' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null");
                return null;
            default:
                ql5 ql5Var = (ql5) obj;
                ql5Var.getClass();
                if (!ql5Var.g() || (declaringClass = d3b.u(ql5Var).getDeclaringClass()) == null) {
                    return null;
                }
                return pq8.a.b(declaringClass);
        }
    }
}
