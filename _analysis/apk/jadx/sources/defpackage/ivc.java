package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ivc {
    public static final wf6 a = new wf6("MediaSessionUtils", null);

    public static ArrayList a(pfc pfcVar) {
        try {
            Parcel parcelF = pfcVar.F(pfcVar.E(), 3);
            ArrayList arrayListCreateTypedArrayList = parcelF.createTypedArrayList(nd7.CREATOR);
            parcelF.recycle();
            return arrayListCreateTypedArrayList;
        } catch (RemoteException unused) {
            a.c("Unable to call %s on %s.", "getNotificationActions", pfc.class.getSimpleName());
            return null;
        }
    }

    public static int[] b(pfc pfcVar) {
        try {
            Parcel parcelF = pfcVar.F(pfcVar.E(), 4);
            int[] iArrCreateIntArray = parcelF.createIntArray();
            parcelF.recycle();
            return iArrCreateIntArray;
        } catch (RemoteException unused) {
            a.c("Unable to call %s on %s.", "getCompactViewActionIndices", pfc.class.getSimpleName());
            return null;
        }
    }
}
