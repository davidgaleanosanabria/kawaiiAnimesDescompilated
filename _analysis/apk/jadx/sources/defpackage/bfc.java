package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bfc extends l3 {
    public static final Parcelable.Creator<bfc> CREATOR = new adc(14);
    public final int D;
    public final String E;
    public final Intent F;

    public bfc(int i, String str, Intent intent) {
        this.D = i;
        this.E = str;
        this.F = intent;
    }

    public static bfc f(Activity activity) {
        return new bfc(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bfc)) {
            return false;
        }
        bfc bfcVar = (bfc) obj;
        return this.D == bfcVar.D && Objects.equals(this.E, bfcVar.E) && Objects.equals(this.F, bfcVar.F);
    }

    public final int hashCode() {
        return this.D;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.S(parcel, 1, this.D);
        od7.Z(parcel, 2, this.E);
        od7.Y(parcel, 3, this.F, i);
        od7.h0(parcel, iD0);
    }
}
