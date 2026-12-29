package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wpc extends l3 {
    public static final Parcelable.Creator<wpc> CREATOR = new unc(13);
    public final ArrayList D;

    public wpc(ArrayList arrayList) {
        this.D = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.c0(parcel, 1, this.D);
        od7.h0(parcel, iD0);
    }
}
