package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eqc implements Handler.Callback {
    public final /* synthetic */ byte D;
    public final /* synthetic */ Object E;

    public /* synthetic */ eqc(Object obj, byte b) {
        this.D = b;
        this.E = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        ArrayList arrayList;
        ComponentName componentName;
        ftc ftcVar = null;
        switch (this.D) {
            case 0:
                int i2 = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    new StringBuilder(String.valueOf(i2).length() + 30);
                }
                jrc jrcVar = (jrc) this.E;
                synchronized (jrcVar) {
                    SparseArray sparseArray = jrcVar.H;
                    dtc dtcVar = (dtc) sparseArray.get(i2);
                    if (dtcVar != null) {
                        sparseArray.remove(i2);
                        jrcVar.d();
                        Bundle data = message.getData();
                        if (!data.getBoolean("unsupported", false)) {
                            switch (dtcVar.e) {
                                case 0:
                                    if (data.getBoolean("ack", false)) {
                                        dtcVar.b(null);
                                    } else {
                                        dtcVar.c(new oh0("Invalid response to one way request", null, (byte) 23));
                                    }
                                    break;
                                default:
                                    Bundle bundle = data.getBundle("data");
                                    if (bundle == null) {
                                        bundle = Bundle.EMPTY;
                                    }
                                    dtcVar.b(bundle);
                                    break;
                            }
                        } else {
                            dtcVar.c(new oh0("Not supported by GmsCore", null, (byte) 23));
                        }
                    } else {
                        new StringBuilder(String.valueOf(i2).length() + 39);
                    }
                }
                return true;
            default:
                int i3 = message.what;
                if (i3 == 0) {
                    jvc jvcVar = (jvc) this.E;
                    synchronized (jvcVar.a) {
                        gqc gqcVar = (gqc) message.obj;
                        ftc ftcVar2 = (ftc) jvcVar.a.get(gqcVar);
                        if (ftcVar2 != null && ftcVar2.D.isEmpty()) {
                            if (ftcVar2.G) {
                                ftcVar2.b();
                            }
                            jvcVar.a.remove(gqcVar);
                        }
                        break;
                    }
                    return true;
                }
                if (i3 != 1) {
                    return false;
                }
                jvc jvcVar2 = (jvc) this.E;
                synchronized (jvcVar2.a) {
                    krc krcVar = (krc) message.obj;
                    gqc gqcVar2 = krcVar.a;
                    ftc ftcVar3 = (ftc) jvcVar2.a.get(gqcVar2);
                    i = -1;
                    if (ftcVar3 != null && ftcVar3 == krcVar.b && ftcVar3.F == 3) {
                        new StringBuilder(gqcVar2.toString().length() + 47);
                        componentName = ftcVar3.J;
                        if (componentName == null) {
                            componentName = null;
                        }
                        if (componentName == null) {
                            componentName = new ComponentName("com.google.android.gms", "unknown");
                        }
                        jvcVar2.e(ftcVar3);
                        ftcVar3.H = null;
                        ftcVar3.J = componentName;
                        ftcVar3.F = (byte) 2;
                        i = ftcVar3.E + 1;
                        ftcVar3.E = i;
                        ArrayList arrayList2 = new ArrayList(ftcVar3.D.size());
                        for (Map.Entry entry : ftcVar3.D.entrySet()) {
                            arrayList2.add(new AbstractMap.SimpleImmutableEntry((ServiceConnection) entry.getKey(), (ServiceConnection) entry.getValue()));
                        }
                        arrayList = arrayList2;
                        ftcVar = ftcVar3;
                    } else {
                        arrayList = null;
                        componentName = null;
                    }
                    break;
                }
                if (ftcVar == null) {
                    return true;
                }
                ftcVar.c(arrayList, i, componentName);
                return true;
        }
    }
}
