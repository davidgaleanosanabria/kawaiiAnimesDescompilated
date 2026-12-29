package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nuc extends vzc {
    private static final nuc zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        nuc nucVar = new nuc();
        zzf = nucVar;
        vzc.f(nuc.class, nucVar);
    }

    public static luc k() {
        return (luc) zzf.c();
    }

    @Override // defpackage.vzc
    public final Object h(int i, vzc vzcVar) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new j2c(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new nuc();
        }
        if (i2 == 4) {
            return new luc(zzf);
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
}
