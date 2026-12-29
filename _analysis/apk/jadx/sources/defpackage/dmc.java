package defpackage;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dmc extends f6c {
    private static final dmc zzl;
    private int zzb;
    private p6c zzd = g7c.H;
    private String zze = "";
    private long zzf;
    private long zzg;
    private int zzh;
    private long zzi;
    private long zzj;
    private long zzk;

    static {
        dmc dmcVar = new dmc();
        zzl = dmcVar;
        f6c.o(dmc.class, dmcVar);
    }

    public static bmc J() {
        return (bmc) zzl.j();
    }

    public final long A() {
        return this.zzf;
    }

    public final boolean B() {
        return (this.zzb & 4) != 0;
    }

    public final long C() {
        return this.zzg;
    }

    public final boolean D() {
        return (this.zzb & 8) != 0;
    }

    public final int E() {
        return this.zzh;
    }

    public final boolean F() {
        return (this.zzb & 32) != 0;
    }

    public final long G() {
        return this.zzj;
    }

    public final boolean H() {
        return (this.zzb & 64) != 0;
    }

    public final long I() {
        return this.zzk;
    }

    public final /* synthetic */ void K(int i, jmc jmcVar) {
        u();
        this.zzd.set(i, jmcVar);
    }

    public final /* synthetic */ void L(jmc jmcVar) {
        Objects.requireNonNull(jmcVar);
        u();
        this.zzd.add(jmcVar);
    }

    public final void M(Iterable iterable) {
        u();
        d6c.b(iterable, this.zzd);
    }

    public final void N() {
        this.zzd = g7c.H;
    }

    public final /* synthetic */ void O(int i) {
        u();
        this.zzd.remove(i);
    }

    public final /* synthetic */ void P(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void Q(long j) {
        this.zzb |= 2;
        this.zzf = j;
    }

    public final /* synthetic */ void R(long j) {
        this.zzb |= 4;
        this.zzg = j;
    }

    public final /* synthetic */ void S(long j) {
        this.zzb |= 16;
        this.zzi = j;
    }

    public final /* synthetic */ void T(long j) {
        this.zzb |= 32;
        this.zzj = j;
    }

    @Override // defpackage.f6c
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new h7c(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003\u0006ဂ\u0004\u0007ဂ\u0005\bဂ\u0006", new Object[]{"zzb", "zzd", jmc.class, "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new dmc();
        }
        if (i2 == 4) {
            return new bmc(zzl);
        }
        if (i2 == 5) {
            return zzl;
        }
        if (i2 != 6) {
            return null;
        }
        return f6c.m(dmc.class);
    }

    public final /* synthetic */ void t(long j) {
        this.zzb |= 64;
        this.zzk = j;
    }

    public final void u() {
        p6c p6cVar = this.zzd;
        if (((k5c) p6cVar).D) {
            return;
        }
        this.zzd = p6cVar.v(p6cVar.size() << 1);
    }

    public final List v() {
        return this.zzd;
    }

    public final int w() {
        return this.zzd.size();
    }

    public final jmc x(int i) {
        return (jmc) this.zzd.get(i);
    }

    public final String y() {
        return this.zze;
    }

    public final boolean z() {
        return (this.zzb & 2) != 0;
    }
}
