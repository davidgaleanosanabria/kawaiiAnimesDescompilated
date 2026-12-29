package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wfc extends rcc implements iec {
    public final zlc b;

    public wfc(zlc zlcVar) {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
        this.b = zlcVar;
    }

    @Override // defpackage.rcc
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            int iIdentityHashCode = System.identityHashCode(this.b);
            parcel2.writeNoException();
            parcel2.writeInt(iIdentityHashCode);
            return true;
        }
        String string = parcel.readString();
        String string2 = parcel.readString();
        Bundle bundle = (Bundle) tcc.a(parcel, Bundle.CREATOR);
        long j = parcel.readLong();
        tcc.d(parcel);
        c(string, string2, bundle, j);
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.iec
    public final void c(String str, String str2, Bundle bundle, long j) {
        this.b.a(str, str2, bundle, j);
    }

    @Override // defpackage.iec
    public final int e() {
        return System.identityHashCode(this.b);
    }
}
