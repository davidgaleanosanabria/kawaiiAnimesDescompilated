package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class uec extends pzb {
    public j01 c;
    public final int d;

    public uec(j01 j01Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 2);
        this.c = j01Var;
        this.d = i;
    }

    @Override // defpackage.pzb
    public final boolean E(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int i2 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) fdc.a(parcel, Bundle.CREATOR);
            fdc.c(parcel);
            c6c.m(this.c, "onPostInitComplete can be called only once per call to getRemoteService");
            this.c.t(i2, strongBinder, bundle, this.d);
            this.c = null;
        } else if (i == 2) {
            parcel.readInt();
            fdc.c(parcel);
        } else {
            if (i != 3) {
                return false;
            }
            int i3 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            klc klcVar = (klc) fdc.a(parcel, klc.CREATOR);
            fdc.c(parcel);
            j01 j01Var = this.c;
            c6c.m(j01Var, "onPostInitCompleteWithConnectionInfo can be called only once per call to getRemoteService");
            c6c.l(klcVar);
            j01Var.w = klcVar;
            if (j01Var.v()) {
                fg2 fg2Var = klcVar.G;
                lz8 lz8VarI = lz8.i();
                mz8 mz8Var = fg2Var == null ? null : fg2Var.D;
                synchronized (lz8VarI) {
                    try {
                        if (mz8Var == null) {
                            mz8Var = lz8.G;
                        } else {
                            mz8 mz8Var2 = (mz8) lz8VarI.E;
                            if (mz8Var2 == null || mz8Var2.D < mz8Var.D) {
                            }
                        }
                        lz8VarI.E = mz8Var;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = klcVar.D;
            c6c.m(this.c, "onPostInitComplete can be called only once per call to getRemoteService");
            this.c.t(i3, strongBinder2, bundle2, this.d);
            this.c = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
