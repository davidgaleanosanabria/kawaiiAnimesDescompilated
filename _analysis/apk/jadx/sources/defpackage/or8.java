package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class or8 extends mq6 implements ServiceConnection {
    public static final /* synthetic */ int T = 0;
    public final ComponentName L;
    public final kr8 M;
    public final ArrayList N;
    public boolean O;
    public boolean P;
    public ir8 Q;
    public boolean R;
    public mk4 S;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public or8(Context context, ComponentName componentName) {
        super(context, new lz8((Object) componentName, (byte) 27));
        this.N = new ArrayList();
        this.L = componentName;
        this.M = new kr8();
    }

    @Override // defpackage.mq6
    public final jq6 a(String str, lq6 lq6Var) {
        if (str == null) {
            fi3.j("initialMemberRouteId cannot be null.");
            return null;
        }
        nb4 nb4Var = this.J;
        if (nb4Var != null) {
            List list = nb4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((fq6) list.get(i)).d().equals(str)) {
                    mr8 mr8Var = new mr8(this, str, lq6Var);
                    this.N.add(mr8Var);
                    if (this.R) {
                        mr8Var.b(this.Q);
                    }
                    l();
                    return mr8Var;
                }
            }
        }
        return null;
    }

    @Override // defpackage.mq6
    public final kq6 c(String str, lq6 lq6Var) {
        if (str != null) {
            return i(str, null, lq6Var);
        }
        fi3.j("routeId cannot be null");
        return null;
    }

    @Override // defpackage.mq6
    public final kq6 d(String str, String str2) {
        if (str == null) {
            fi3.j("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return i(str, str2, lq6.b);
        }
        fi3.j("routeGroupId cannot be null");
        return null;
    }

    @Override // defpackage.mq6
    public final void e(gq6 gq6Var) {
        if (this.R) {
            ir8 ir8Var = this.Q;
            int i = ir8Var.d;
            ir8Var.d = i + 1;
            ir8Var.b(10, i, 0, gq6Var != null ? gq6Var.a : null, null);
        }
        l();
    }

    public final void h() {
        if (this.P) {
            return;
        }
        Intent intent = new Intent("android.media.MediaRouteProviderService");
        intent.setComponent(this.L);
        try {
            this.P = this.D.bindService(intent, this, Build.VERSION.SDK_INT >= 29 ? 4097 : 1);
        } catch (SecurityException unused) {
        }
    }

    public final nr8 i(String str, String str2, lq6 lq6Var) {
        nb4 nb4Var = this.J;
        if (nb4Var == null) {
            return null;
        }
        List list = nb4Var.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((fq6) list.get(i)).d().equals(str)) {
                nr8 nr8Var = new nr8(this, str, str2, lq6Var);
                this.N.add(nr8Var);
                if (this.R) {
                    nr8Var.b(this.Q);
                }
                l();
                return nr8Var;
            }
        }
        return null;
    }

    public final void j() {
        if (this.Q != null) {
            f(null);
            this.R = false;
            ArrayList arrayList = this.N;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((jr8) arrayList.get(i)).c();
            }
            ir8 ir8Var = this.Q;
            ir8Var.b(2, 0, 0, null, null);
            ((WeakReference) ir8Var.b.b).clear();
            ir8Var.a.getBinder().unlinkToDeath(ir8Var, 0);
            ir8Var.i.M.post(new hr8(ir8Var, (byte) 0));
            this.Q = null;
        }
    }

    public final void k() {
        if (this.P) {
            this.P = false;
            j();
            try {
                this.D.unbindService(this);
            } catch (IllegalArgumentException unused) {
                toString();
            }
        }
    }

    public final void l() {
        boolean zIsEmpty;
        if (this.O) {
            zIsEmpty = true;
            if (this.H == null) {
                zIsEmpty = true ^ this.N.isEmpty();
            }
        } else {
            zIsEmpty = false;
        }
        if (zIsEmpty) {
            h();
        } else {
            k();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.P) {
            j();
            Messenger messenger = iBinder != null ? new Messenger(iBinder) : null;
            if (messenger != null) {
                try {
                    if (messenger.getBinder() != null) {
                        ir8 ir8Var = new ir8(this, messenger);
                        int i = ir8Var.d;
                        ir8Var.d = i + 1;
                        ir8Var.g = i;
                        if (ir8Var.b(1, i, 4, null, null)) {
                            try {
                                ir8Var.a.getBinder().linkToDeath(ir8Var, 0);
                                this.Q = ir8Var;
                                return;
                            } catch (RemoteException unused) {
                                ir8Var.binderDied();
                                return;
                            }
                        }
                        return;
                    }
                } catch (NullPointerException unused2) {
                }
            }
            toString();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        j();
    }

    public final String toString() {
        return "Service connection " + this.L.flattenToShortString();
    }
}
