package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static final o D;
    public static final o E;
    public static final o F;
    public static final /* synthetic */ o[] G;

    static {
        o oVar = new o("PROPERTY", 0);
        D = oVar;
        o oVar2 = new o("BACKING_FIELD", 1);
        E = oVar2;
        o oVar3 = new o("DELEGATE_FIELD", 2);
        F = oVar3;
        G = new o[]{oVar, oVar2, oVar3};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) G.clone();
    }
}
