package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class asc extends fzb {
    public final g05 J(vf7 vf7Var, String str, int i, vf7 vf7Var2) {
        Parcel parcelE = E();
        fdc.b(parcelE, vf7Var);
        parcelE.writeString(str);
        parcelE.writeInt(i);
        fdc.b(parcelE, vf7Var2);
        Parcel parcelB = b(parcelE, 2);
        g05 g05VarF = vf7.F(parcelB.readStrongBinder());
        parcelB.recycle();
        return g05VarF;
    }

    public final g05 K(vf7 vf7Var, String str, int i, vf7 vf7Var2) {
        Parcel parcelE = E();
        fdc.b(parcelE, vf7Var);
        parcelE.writeString(str);
        parcelE.writeInt(i);
        fdc.b(parcelE, vf7Var2);
        Parcel parcelB = b(parcelE, 3);
        g05 g05VarF = vf7.F(parcelB.readStrongBinder());
        parcelB.recycle();
        return g05VarF;
    }
}
