package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ita implements Runnable {
    public static final Object J = new Object();
    public static Boolean K;
    public static Boolean L;
    public final /* synthetic */ byte D;
    public final long E;
    public final Object F;
    public final Object G;
    public final Object H;
    public final Object I;

    public ita(gta gtaVar, Context context, cv6 cv6Var, long j) {
        this.D = (byte) 0;
        this.I = gtaVar;
        this.F = context;
        this.E = j;
        this.G = cv6Var;
        this.H = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    public static boolean a(Context context) {
        boolean zBooleanValue;
        synchronized (J) {
            Boolean bool = L;
            if (bool == null && bool == null) {
                zBooleanValue = context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0;
                if (!zBooleanValue) {
                    Log.isLoggable("FirebaseMessaging", 3);
                }
            } else {
                zBooleanValue = bool.booleanValue();
            }
            L = Boolean.valueOf(zBooleanValue);
        }
        return zBooleanValue;
    }

    public static boolean b(Context context) {
        boolean zBooleanValue;
        synchronized (J) {
            Boolean bool = K;
            if (bool == null && bool == null) {
                zBooleanValue = context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0;
                if (!zBooleanValue) {
                    Log.isLoggable("FirebaseMessaging", 3);
                }
            } else {
                zBooleanValue = bool.booleanValue();
            }
            K = Boolean.valueOf(zBooleanValue);
        }
        return zBooleanValue;
    }

    public final synchronized boolean c() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) ((Context) this.F).getSystemService("connectivity");
        activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zB;
        ghc ghcVarG1;
        byte b = this.D;
        Object obj = this.H;
        Object obj2 = this.G;
        Object obj3 = this.F;
        Object obj4 = this.I;
        switch (b) {
            case 0:
                gta gtaVar = (gta) obj4;
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) obj;
                Context context = (Context) obj3;
                if (b(context)) {
                    wakeLock.acquire(180000L);
                }
                try {
                    gtaVar.d(true);
                    if (!((cv6) obj2).d()) {
                        gtaVar.d(false);
                        if (!zB) {
                            return;
                        }
                    } else if (!a(context) || c()) {
                        if (gtaVar.f()) {
                            gtaVar.d(false);
                        } else {
                            gtaVar.g(this.E);
                        }
                        if (!zB) {
                            return;
                        }
                    } else {
                        hta htaVar = new hta();
                        htaVar.a = this;
                        Log.isLoggable("FirebaseMessaging", 3);
                        context.registerReceiver(htaVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        if (!zB) {
                            return;
                        }
                    }
                } catch (IOException e) {
                    e.getMessage();
                    gtaVar.d(false);
                    if (!zB) {
                        return;
                    }
                } finally {
                    if (b(context)) {
                        try {
                            wakeLock.release();
                        } catch (RuntimeException unused) {
                        }
                    }
                }
                try {
                    return;
                } catch (RuntimeException unused2) {
                    return;
                }
            case 1:
                dic dicVar = (dic) obj4;
                Bundle bundle = (Bundle) obj3;
                uhc uhcVar = (uhc) obj2;
                uhc uhcVar2 = (uhc) obj;
                dicVar.getClass();
                bundle.remove("screen_name");
                bundle.remove("screen_class");
                pkc pkcVar = (pkc) dicVar.D;
                eac eacVar = pkcVar.G;
                vnc vncVar = pkcVar.P;
                vhc vhcVar = yhc.S0;
                if (eacVar.p1(null, vhcVar)) {
                    pkc.g(vncVar);
                    ghcVarG1 = vncVar.G1();
                } else {
                    ghcVarG1 = ghc.C;
                }
                ghc ghcVar = ghcVarG1;
                crc crcVar = pkcVar.L;
                pkc.f(crcVar);
                Bundle bundleS1 = crcVar.s1(null, "screen_view", bundle, null, false, ghcVar);
                if (pkcVar.G.p1(null, vhcVar)) {
                    pkc.g(vncVar);
                    vncVar.G1().g();
                }
                dicVar.n1(uhcVar, uhcVar2, this.E, true, bundleS1);
                return;
            case 2:
                String str = (String) obj2;
                oqc oqcVar = ((tlc) obj4).b;
                String str2 = (String) obj3;
                if (str2 == null) {
                    oqcVar.W().U0();
                    String str3 = oqcVar.k0;
                    if (str3 == null || str3.equals(str)) {
                        oqcVar.k0 = str;
                        oqcVar.j0 = null;
                        return;
                    }
                    return;
                }
                uhc uhcVar3 = new uhc((String) obj, str2, this.E, false, 0L, 0L);
                oqcVar.W().U0();
                String str4 = oqcVar.k0;
                if (str4 != null) {
                    str4.equals(str);
                }
                oqcVar.k0 = str;
                oqcVar.j0 = uhcVar3;
                return;
            default:
                Object obj5 = this.H;
                ((vnc) obj4).u1(this.E, obj5, (String) obj3, (String) obj2);
                return;
        }
    }

    public ita(dic dicVar, Bundle bundle, uhc uhcVar, uhc uhcVar2, long j) {
        this.D = (byte) 1;
        this.F = bundle;
        this.G = uhcVar;
        this.H = uhcVar2;
        this.E = j;
        Objects.requireNonNull(dicVar);
        this.I = dicVar;
    }

    public /* synthetic */ ita(Object obj, String str, String str2, Object obj2, long j, byte b) {
        this.D = b;
        this.F = str;
        this.G = str2;
        this.H = obj2;
        this.E = j;
        this.I = obj;
    }
}
