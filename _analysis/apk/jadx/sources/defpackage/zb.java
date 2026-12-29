package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.common.a;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zb {
    public wb a;
    public cgc b;
    public boolean c;
    public final Object d = new Object();
    public zbc e;
    public final Context f;
    public final long g;

    public zb(Context context) {
        c6c.l(context);
        Context applicationContext = context.getApplicationContext();
        this.f = applicationContext != null ? applicationContext : context;
        this.c = false;
        this.g = -1L;
    }

    public static yb a(Context context) {
        zb zbVar = new zb(context);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            zbVar.c();
            yb ybVarE = zbVar.e();
            d(ybVarE, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            zbVar.b();
            return ybVarE;
        } catch (Throwable th) {
            try {
                d(null, -1L, th);
                throw th;
            } catch (Throwable th2) {
                zbVar.b();
                throw th2;
            }
        }
    }

    public static void d(yb ybVar, long j, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap map = new HashMap();
            map.put("app_context", "1");
            if (ybVar != null) {
                map.put("limit_ad_tracking", true != ybVar.c ? "0" : "1");
                String str = ybVar.b;
                if (str != null) {
                    map.put("ad_id_size", Integer.toString(str.length()));
                }
            }
            if (th != null) {
                map.put("error", th.getClass().getName());
            }
            map.put("tag", "AdvertisingIdClient");
            map.put("time_spent", Long.toString(j));
            new zp9(map).start();
        }
    }

    public final void b() {
        c6c.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f == null || this.a == null) {
                return;
            }
            try {
                if (this.c) {
                    y47.F().M(this.f, this.a);
                }
            } catch (Throwable unused) {
            }
            this.c = false;
            this.b = null;
            this.a = null;
        }
    }

    public final void c() {
        c6c.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.c) {
                b();
            }
            Context context = this.f;
            try {
                context.getPackageManager().getPackageInfo("com.android.vending", 0);
                int iB = a.c.b(context, 12451000);
                if (iB != 0 && iB != 2) {
                    throw new IOException("Google Play services not available");
                }
                wb wbVar = new wb((byte) 1);
                Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                intent.setPackage("com.google.android.gms");
                try {
                    if (!y47.F().z(context, intent, wbVar, 1)) {
                        throw new IOException("Connection failure");
                    }
                    this.a = wbVar;
                    try {
                        try {
                            IBinder iBinderB = wbVar.b();
                            int i = lfc.b;
                            IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.b = iInterfaceQueryLocalInterface instanceof cgc ? (cgc) iInterfaceQueryLocalInterface : new kec(iBinderB);
                            this.c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        }
                    } catch (Throwable th) {
                        throw new IOException(th);
                    }
                } catch (Throwable th2) {
                    throw new IOException(th2);
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new zk4();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    public final yb e() {
        yb ybVar;
        c6c.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.c) {
                c6c.l(this.a);
                c6c.l(this.b);
                kec kecVar = (kec) this.b;
                kecVar.getClass();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                Parcel parcelA = kecVar.a(parcelObtain, 1);
                String string = parcelA.readString();
                parcelA.recycle();
                kec kecVar2 = (kec) this.b;
                kecVar2.getClass();
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                int i = ndc.a;
                parcelObtain2.writeInt(1);
                Parcel parcelA2 = kecVar2.a(parcelObtain2, 2);
                if (parcelA2.readInt() != 0) {
                }
                parcelA2.recycle();
                ybVar = new yb((byte) 0, string, z);
            } else {
                synchronized (this.d) {
                    try {
                        zbc zbcVar = this.e;
                        if (zbcVar == null || !zbcVar.G) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    c();
                    if (!this.c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                    c6c.l(this.a);
                    c6c.l(this.b);
                    try {
                        kec kecVar3 = (kec) this.b;
                        kecVar3.getClass();
                        Parcel parcelObtain3 = Parcel.obtain();
                        parcelObtain3.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        Parcel parcelA3 = kecVar3.a(parcelObtain3, 1);
                        String string2 = parcelA3.readString();
                        parcelA3.recycle();
                        kec kecVar4 = (kec) this.b;
                        kecVar4.getClass();
                        Parcel parcelObtain4 = Parcel.obtain();
                        parcelObtain4.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        int i2 = ndc.a;
                        parcelObtain4.writeInt(1);
                        Parcel parcelA4 = kecVar4.a(parcelObtain4, 2);
                        boolean z = parcelA4.readInt() != 0;
                        parcelA4.recycle();
                        ybVar = new yb((byte) 0, string2, z);
                    } catch (RemoteException unused) {
                        throw new IOException("Remote exception");
                    }
                } catch (Exception e) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                }
            }
            throw th;
        }
        synchronized (this.d) {
            zbc zbcVar2 = this.e;
            if (zbcVar2 != null) {
                zbcVar2.F.countDown();
                try {
                    this.e.join();
                } catch (InterruptedException unused2) {
                }
            }
            long j = this.g;
            if (j > 0) {
                this.e = new zbc(this, j);
            }
        }
        return ybVar;
    }

    public final void finalize() throws Throwable {
        b();
        super.finalize();
    }
}
