package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class aec extends fzb implements dec {
    public aec(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver", (byte) 3);
    }

    @Override // defpackage.dec
    public final void s(Bundle bundle) {
        Parcel parcelE = E();
        tcc.b(parcelE, bundle);
        G(parcelE, 1);
    }
}
