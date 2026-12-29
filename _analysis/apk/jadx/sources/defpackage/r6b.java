package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r6b {
    public static final p6b D;
    public static final n6b E;
    public static final q6b F;
    public static final o6b G;
    public static final /* synthetic */ r6b[] H;

    static {
        p6b p6bVar = new p6b();
        D = p6bVar;
        n6b n6bVar = new n6b();
        E = n6bVar;
        q6b q6bVar = new q6b();
        F = q6bVar;
        o6b o6bVar = new o6b();
        G = o6bVar;
        H = new r6b[]{p6bVar, n6bVar, q6bVar, o6bVar};
    }

    public static r6b b(idb idbVar) {
        idbVar.getClass();
        if (idbVar.Z()) {
            return E;
        }
        return nn0.p(py4.H.P(), no2.B(idbVar), z5b.R) ? G : F;
    }

    public static r6b valueOf(String str) {
        return (r6b) Enum.valueOf(r6b.class, str);
    }

    public static r6b[] values() {
        return (r6b[]) H.clone();
    }

    public r6b a(idb idbVar) {
        idbVar.getClass();
        return b(idbVar);
    }
}
