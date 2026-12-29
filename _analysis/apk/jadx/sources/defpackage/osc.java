package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class osc extends vzc {
    private static final osc zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        osc oscVar = new osc();
        zzf = oscVar;
        vzc.f(osc.class, oscVar);
    }

    public static msc k() {
        return (msc) zzf.c();
    }

    @Override // defpackage.vzc
    public final Object h(int i, vzc vzcVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new j2c(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new osc();
        }
        if (i2 == 4) {
            return new msc(zzf);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final /* synthetic */ void l(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void m(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 2;
        this.zze = str;
    }
}
