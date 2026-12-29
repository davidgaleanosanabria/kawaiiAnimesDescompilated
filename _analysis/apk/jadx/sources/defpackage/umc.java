package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class umc extends f6c {
    private static final umc zzh;
    private int zzb;
    private p6c zzd = g7c.H;
    private String zze = "";
    private String zzf = "";
    private int zzg;

    static {
        umc umcVar = new umc();
        zzh = umcVar;
        f6c.o(umc.class, umcVar);
    }

    public static tmc A() {
        return (tmc) zzh.j();
    }

    public static tmc B(umc umcVar) {
        d6c d6cVarJ = zzh.j();
        d6cVarJ.f(umcVar);
        return (tmc) d6cVarJ;
    }

    public final /* synthetic */ void C(int i, xmc xmcVar) {
        I();
        this.zzd.set(i, xmcVar);
    }

    public final /* synthetic */ void D(xmc xmcVar) {
        I();
        this.zzd.add(xmcVar);
    }

    public final void E(ArrayList arrayList) {
        I();
        d6c.b(arrayList, this.zzd);
    }

    public final void F() {
        this.zzd = g7c.H;
    }

    public final /* synthetic */ void G(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void H(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 2;
        this.zzf = str;
    }

    public final void I() {
        p6c p6cVar = this.zzd;
        if (((k5c) p6cVar).D) {
            return;
        }
        this.zzd = p6cVar.v(p6cVar.size() << 1);
    }

    @Override // defpackage.f6c
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new h7c(zzh, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzb", "zzd", xmc.class, "zze", "zzf", "zzg", c5c.k});
        }
        if (i2 == 3) {
            return new umc();
        }
        if (i2 == 4) {
            return new tmc(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            return null;
        }
        return f6c.m(umc.class);
    }

    public final List t() {
        return this.zzd;
    }

    public final int u() {
        return this.zzd.size();
    }

    public final xmc v(int i) {
        return (xmc) this.zzd.get(i);
    }

    public final boolean w() {
        return (this.zzb & 1) != 0;
    }

    public final String x() {
        return this.zze;
    }

    public final boolean y() {
        return (this.zzb & 2) != 0;
    }

    public final String z() {
        return this.zzf;
    }
}
