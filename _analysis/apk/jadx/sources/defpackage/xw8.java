package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class xw8 implements Parcelable {
    public static final Parcelable.Creator<xw8> CREATOR = new m1c(23);
    public i05 D;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            i05 ww8Var = this.D;
            if (ww8Var == null) {
                ww8Var = new ww8(this);
                this.D = ww8Var;
            }
            parcel.writeStrongBinder(ww8Var.asBinder());
        }
    }

    public void a(int i, Bundle bundle) {
    }
}
