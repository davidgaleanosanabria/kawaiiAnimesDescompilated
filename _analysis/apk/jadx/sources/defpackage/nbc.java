package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nbc extends pzb {
    public static final wf6 e = new wf6("AppVisibilityProxy", null);
    public static final boolean f = true;
    public final Set c;
    public byte d;

    public nbc() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 1);
        this.c = Collections.synchronizedSet(new HashSet());
        this.d = f ? (byte) 1 : (byte) 0;
    }

    @Override // defpackage.pzb
    public final boolean E(int i, Parcel parcel, Parcel parcel2) {
        byte b = 1;
        if (i == 1) {
            vf7 vf7Var = new vf7(this);
            parcel2.writeNoException();
            odc.c(parcel2, vf7Var);
            return true;
        }
        Set set = this.c;
        wf6 wf6Var = e;
        if (i == 2) {
            wf6Var.c("onAppEnteredForeground", new Object[0]);
            this.d = (byte) 1;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((ucc) it.next()).a.i();
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            if (i != 4) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(12451000);
            return true;
        }
        wf6Var.c("onAppEnteredBackground", new Object[0]);
        this.d = (byte) 2;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            wcc wccVar = ((ucc) it2.next()).a;
            wcc.f.a("Stopping RouteDiscovery.", new Object[0]);
            wccVar.c.clear();
            if (Looper.myLooper() == Looper.getMainLooper()) {
                aca acaVar = wccVar.e;
                vq6 vq6VarD = (vq6) acaVar.F;
                if (vq6VarD == null) {
                    vq6VarD = vq6.d((Context) acaVar.E);
                    acaVar.F = vq6VarD;
                }
                vq6VarD.e(wccVar);
            } else {
                new kr8(Looper.getMainLooper(), (byte) 4).post(new vcc(wccVar, b));
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
