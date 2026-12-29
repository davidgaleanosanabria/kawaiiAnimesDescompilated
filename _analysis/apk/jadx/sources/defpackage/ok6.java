package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ok6 {
    public static mk6 a(Object obj, Object obj2) {
        mk6 mk6VarC = (mk6) obj;
        mk6 mk6Var = (mk6) obj2;
        if (!mk6Var.isEmpty()) {
            if (!mk6VarC.D) {
                mk6VarC = mk6VarC.c();
            }
            mk6VarC.b();
            if (!mk6Var.isEmpty()) {
                mk6VarC.putAll(mk6Var);
            }
        }
        return mk6VarC;
    }
}
