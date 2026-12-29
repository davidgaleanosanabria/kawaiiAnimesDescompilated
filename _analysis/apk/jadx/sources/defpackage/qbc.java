package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qbc extends l3 implements Iterable {
    public static final Parcelable.Creator<qbc> CREATOR = new zzb(21);
    public final Bundle D;

    public qbc(Bundle bundle) {
        this.D = bundle;
    }

    public final Object f(String str) {
        return this.D.get(str);
    }

    public final Double h() {
        return Double.valueOf(this.D.getDouble("value"));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new gcb(this);
    }

    public final String j() {
        return this.D.getString(InAppPurchaseMetaData.KEY_CURRENCY);
    }

    public final Bundle l() {
        return new Bundle(this.D);
    }

    public final String toString() {
        return this.D.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.N(parcel, 2, l());
        od7.h0(parcel, iD0);
    }
}
