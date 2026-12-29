package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hec extends fzb implements iec {
    public hec(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy", (byte) 3);
    }

    @Override // defpackage.iec
    public final void c(String str, String str2, Bundle bundle, long j) {
        Parcel parcelE = E();
        parcelE.writeString(str);
        parcelE.writeString(str2);
        tcc.b(parcelE, bundle);
        parcelE.writeLong(j);
        G(parcelE, 1);
    }

    @Override // defpackage.iec
    public final int e() {
        Parcel parcelD = d(E(), 2);
        int i = parcelD.readInt();
        parcelD.recycle();
        return i;
    }
}
