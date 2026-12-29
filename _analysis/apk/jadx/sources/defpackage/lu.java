package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class lu implements vf1 {
    public final t32 a;
    public final c42 b;

    public lu(t32 t32Var, c42 c42Var) {
        t32Var.getClass();
        c42Var.getClass();
        this.a = t32Var;
        this.b = c42Var;
    }

    @Override // defpackage.vf1
    public final Object a(File file, String str, String str2, Integer num, int i, ie4 ie4Var, mj2 mj2Var) {
        this.a.getClass();
        File fileA = t32.a(file, str);
        boolean zExists = fileA.exists();
        mg1 mg1Var = mg1.D;
        if (zExists) {
            String name = fileA.getName();
            name.getClass();
            if (!y5a.t0(name, ".part", false)) {
                String strA = (str2 == null || str2.length() == 0) ? null : this.b.a(str2);
                return new gg1(new ah1(str2 == null ? "" : str2, str, fileA, strA == null ? "" : strA, fileA.length(), "", num != null ? num.intValue() : Integer.MAX_VALUE), mg1Var);
            }
        }
        return new fg1(ag1.E, mg1Var, 4);
    }
}
