package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dic extends zfc {
    public volatile uhc F;
    public volatile uhc G;
    public uhc H;
    public final ConcurrentHashMap I;
    public bfc J;
    public volatile boolean K;
    public volatile uhc L;
    public uhc M;
    public boolean N;
    public final Object O;

    public dic(pkc pkcVar) {
        super(pkcVar);
        this.O = new Object();
        this.I = new ConcurrentHashMap();
    }

    @Override // defpackage.zfc
    public final boolean i1() {
        return false;
    }

    public final void j1(String str, uhc uhcVar, boolean z) {
        uhc uhcVar2;
        uhc uhcVar3 = this.F == null ? this.G : this.F;
        if (uhcVar.b == null) {
            uhcVar2 = new uhc(uhcVar.a, str != null ? o1(str) : null, uhcVar.c, uhcVar.e, uhcVar.f, uhcVar.g);
        } else {
            uhcVar2 = uhcVar;
        }
        this.G = this.F;
        this.F = uhcVar2;
        pkc pkcVar = (pkc) this.D;
        pkcVar.N.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ohc ohcVar = pkcVar.J;
        pkc.h(ohcVar);
        ohcVar.p1(new whc(this, uhcVar2, uhcVar3, jElapsedRealtime, z));
    }

    public final void k1(uhc uhcVar, boolean z, long j) {
        pkc pkcVar = (pkc) this.D;
        nec necVar = pkcVar.Q;
        pkc.e(necVar);
        pkcVar.N.getClass();
        necVar.i1(SystemClock.elapsedRealtime());
        boolean z2 = uhcVar != null && uhcVar.d;
        hic hicVar = pkcVar.K;
        pkc.g(hicVar);
        if (!hicVar.I.g1(j, z2, z) || uhcVar == null) {
            return;
        }
        uhcVar.d = false;
    }

    public final uhc l1(bfc bfcVar) {
        c6c.l(bfcVar);
        Integer numValueOf = Integer.valueOf(bfcVar.D);
        ConcurrentHashMap concurrentHashMap = this.I;
        uhc uhcVar = (uhc) concurrentHashMap.get(numValueOf);
        if (uhcVar == null) {
            String str = bfcVar.E;
            String strO1 = str == null ? "Activity" : o1(str);
            crc crcVar = ((pkc) this.D).L;
            pkc.f(crcVar);
            uhcVar = new uhc(null, strO1, crcVar.i2(), false, 0L, 0L);
            concurrentHashMap.put(numValueOf, uhcVar);
        }
        return this.L != null ? this.L : uhcVar;
    }

    public final uhc m1(boolean z) {
        g1();
        U0();
        uhc uhcVar = this.H;
        return (z && uhcVar == null) ? this.M : uhcVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    public final void n1(uhc uhcVar, uhc uhcVar2, long j, boolean z, Bundle bundle) {
        boolean z2;
        pkc pkcVar = (pkc) this.D;
        U0();
        boolean z3 = false;
        if (uhcVar2 != null) {
            if (uhcVar2.c == uhcVar.c && Objects.equals(uhcVar2.b, uhcVar.b) && Objects.equals(uhcVar2.a, uhcVar.a)) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = true;
        }
        if (z && this.H != null) {
            z3 = true;
        }
        if (z2) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            crc.h2(uhcVar, bundle2, true);
            if (uhcVar2 != null) {
                String str = uhcVar2.a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = uhcVar2.b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", uhcVar2.c);
            }
            if (z3) {
                hic hicVar = pkcVar.K;
                pkc.g(hicVar);
                shc shcVar = hicVar.I;
                long j2 = j - shcVar.F;
                shcVar.F = j;
                if (j2 > 0) {
                    crc crcVar = pkcVar.L;
                    pkc.f(crcVar);
                    crcVar.U1(bundle2, j2);
                }
            }
            eac eacVar = pkcVar.G;
            j03 j03Var = pkcVar.N;
            if (!eacVar.t1()) {
                bundle2.putLong("_mst", 1L);
            }
            boolean z4 = uhcVar.e;
            String str3 = true != z4 ? "auto" : "app";
            j03Var.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z4) {
                long j3 = uhcVar.f;
                if (j3 != 0) {
                    jCurrentTimeMillis = j3;
                }
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (z4) {
                long j4 = uhcVar.g;
                if (j4 != 0) {
                    jElapsedRealtime = j4;
                }
            }
            vnc vncVar = pkcVar.P;
            pkc.g(vncVar);
            vncVar.r1(jCurrentTimeMillis, jElapsedRealtime, bundle2, str3, "_vs");
        }
        if (z3) {
            k1(this.H, true, j);
        }
        this.H = uhcVar;
        if (uhcVar.e) {
            this.M = uhcVar;
        }
        apc apcVarJ = pkcVar.j();
        apcVarJ.U0();
        apcVarJ.g1();
        apcVarJ.u1(new roc(apcVarJ, uhcVar));
    }

    public final String o1(String str) {
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : "";
        pkc pkcVar = (pkc) this.D;
        int length2 = str2.length();
        pkcVar.G.getClass();
        if (length2 <= 500) {
            return str2;
        }
        pkcVar.G.getClass();
        return str2.substring(0, 500);
    }

    public final void p1(bfc bfcVar, Bundle bundle) {
        Bundle bundle2;
        if (!((pkc) this.D).G.t1() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.I.put(Integer.valueOf(bfcVar.D), new uhc(bundle2.getString(MediationMetaData.KEY_NAME), bundle2.getString("referrer_name"), bundle2.getLong("id"), false, 0L, 0L));
    }
}
