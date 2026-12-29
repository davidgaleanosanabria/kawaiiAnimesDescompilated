package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ov6 extends l3 {
    public static final Parcelable.Creator<ov6> CREATOR = new zzb(7);
    public final int D;
    public final int E;
    public final int F;
    public final long G;
    public final long H;
    public final String I;
    public final String J;
    public final int K;
    public final int L;

    public ov6(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.D = i;
        this.E = i2;
        this.F = i3;
        this.G = j;
        this.H = j2;
        this.I = str;
        this.J = str2;
        this.K = i4;
        this.L = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.S(parcel, 1, this.D);
        od7.S(parcel, 2, this.E);
        od7.S(parcel, 3, this.F);
        od7.W(parcel, 4, this.G);
        od7.W(parcel, 5, this.H);
        od7.Z(parcel, 6, this.I);
        od7.Z(parcel, 7, this.J);
        od7.S(parcel, 8, this.K);
        od7.S(parcel, 9, this.L);
        od7.h0(parcel, iD0);
    }
}
