package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yzb {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public yzb(int i) {
        this.a = i;
    }

    public static Status h(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract qy3[] a(szb szbVar);

    public abstract boolean b(szb szbVar);

    public abstract int c(szb szbVar);

    public abstract void d(Status status);

    public abstract void e(RuntimeException runtimeException);

    public abstract void f(f8b f8bVar, boolean z);

    public abstract void g(szb szbVar);
}
