package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i58 implements c58 {
    public static final e58 D;
    public static final /* synthetic */ i58[] E;

    static {
        e58 e58Var = new e58();
        D = e58Var;
        E = new i58[]{e58Var, new i58() { // from class: f58
            @Override // defpackage.c58
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new i58() { // from class: g58
            @Override // defpackage.c58
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new i58() { // from class: h58
            @Override // defpackage.c58
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static i58 valueOf(String str) {
        return (i58) Enum.valueOf(i58.class, str);
    }

    public static i58[] values() {
        return (i58[]) E.clone();
    }
}
