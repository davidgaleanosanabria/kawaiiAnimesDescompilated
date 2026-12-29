package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lh9 {
    public static final wf6 b = new wf6("Session", null);
    public final hbc a;

    public lh9(Context context, String str, String str2) {
        hbc hbcVarJ;
        try {
            hbcVarJ = pbc.b(context).J(str, str2, new lcc(this));
        } catch (RemoteException | px6 unused) {
            pbc.a.b("Unable to call %s on %s.", "newSessionImpl", dcc.class.getSimpleName());
            hbcVarJ = null;
        }
        this.a = hbcVarJ;
    }

    public final boolean a() {
        c6c.h();
        hbc hbcVar = this.a;
        if (hbcVar != null) {
            try {
                bbc bbcVar = (bbc) hbcVar;
                Parcel parcelF = bbcVar.F(bbcVar.E(), 5);
                int i = odc.a;
                boolean z = parcelF.readInt() != 0;
                parcelF.recycle();
                return z;
            } catch (RemoteException unused) {
                b.b("Unable to call %s on %s.", "isConnected", hbc.class.getSimpleName());
            }
        }
        return false;
    }

    public final void b(int i) {
        hbc hbcVar = this.a;
        if (hbcVar == null) {
            return;
        }
        try {
            bbc bbcVar = (bbc) hbcVar;
            Parcel parcelE = bbcVar.E();
            parcelE.writeInt(i);
            bbcVar.G(parcelE, 13);
        } catch (RemoteException unused) {
            b.b("Unable to call %s on %s.", "notifySessionEnded", hbc.class.getSimpleName());
        }
    }

    public final int c() {
        c6c.h();
        hbc hbcVar = this.a;
        if (hbcVar != null) {
            try {
                bbc bbcVar = (bbc) hbcVar;
                Parcel parcelF = bbcVar.F(bbcVar.E(), 17);
                int i = parcelF.readInt();
                parcelF.recycle();
                if (i >= 211100000) {
                    bbc bbcVar2 = (bbc) hbcVar;
                    Parcel parcelF2 = bbcVar2.F(bbcVar2.E(), 18);
                    int i2 = parcelF2.readInt();
                    parcelF2.recycle();
                    return i2;
                }
            } catch (RemoteException unused) {
                b.b("Unable to call %s on %s.", "getSessionStartType", hbc.class.getSimpleName());
            }
        }
        return 0;
    }

    public final g05 d() {
        hbc hbcVar = this.a;
        if (hbcVar != null) {
            try {
                bbc bbcVar = (bbc) hbcVar;
                Parcel parcelF = bbcVar.F(bbcVar.E(), 1);
                g05 g05VarF = vf7.F(parcelF.readStrongBinder());
                parcelF.recycle();
                return g05VarF;
            } catch (RemoteException unused) {
                b.b("Unable to call %s on %s.", "getWrappedObject", hbc.class.getSimpleName());
            }
        }
        return null;
    }
}
