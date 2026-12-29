package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nd7 extends l3 {
    public static final Parcelable.Creator<nd7> CREATOR = new unc(16);
    public final String D;
    public final int E;
    public final String F;

    public nd7(int i, String str, String str2) {
        this.D = str;
        this.E = i;
        this.F = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.Z(parcel, 2, this.D);
        od7.S(parcel, 3, this.E);
        od7.Z(parcel, 4, this.F);
        od7.h0(parcel, iD0);
    }
}
