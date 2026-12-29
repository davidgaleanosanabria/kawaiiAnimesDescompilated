package defpackage;

import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class de7 {
    public final KawaiiDatabase a;
    public final uq2 b;
    public final c47 c = new c47();
    public final zf6 d = new zf6(zf6.c.a, "NotificationInbox");
    public final zq8 e = new zq8("¡Nuevo capítulo en (?:Subtitulado|Latino|Castellano)!");
    public final zq8 f = new zq8("(.+) - Episodio ([0-9]+)");

    public de7(KawaiiDatabase kawaiiDatabase, uq2 uq2Var) {
        this.a = kawaiiDatabase;
        this.b = uq2Var;
    }

    public static p58 b(long j, String str) {
        return new p58(ll7.n(c(j), str));
    }

    public static String c(long j) {
        return ll7.j(j, "notification_poster_", "_");
    }

    public static p58 d(long j, String str) {
        return new p58(ll7.n(e(j), str));
    }

    public static String e(long j) {
        return ll7.j(j, "notification_video_", "_");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final Object a(vd4 vd4Var, oj2 oj2Var) {
        zd7 zd7Var;
        if (oj2Var instanceof zd7) {
            zd7Var = (zd7) oj2Var;
            int i = zd7Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                zd7Var.F = i - Integer.MIN_VALUE;
            } else {
                zd7Var = new zd7(this, oj2Var);
            }
        } else {
            zd7Var = new zd7(this, oj2Var);
        }
        Object obj = zd7Var.D;
        il2 il2Var = il2.D;
        int i2 = zd7Var.F;
        mj2 mj2Var = null;
        byte b = 1;
        try {
            if (i2 == 0) {
                jy0.F(obj);
                uq2 uq2Var = this.b;
                qe5 qe5Var = new qe5(vd4Var, mj2Var, b);
                zd7Var.F = 1;
                Object objR = npc.r(uq2Var, qe5Var, zd7Var);
                this = objR;
                if (objR == il2Var) {
                    return il2Var;
                }
            } else {
                if (i2 != 1) {
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj);
                this = this;
            }
        } catch (IOException e) {
            zf6 zf6Var = this.d;
            String str = zf6Var.b;
            tk9 tk9Var = tk9.G;
            if (zf6Var.a.a.compareTo(tk9Var) <= 0) {
                zf6Var.b(tk9Var, str, "No se pudieron actualizar los detalles de la notificación", e);
            }
        }
        return oab.a;
    }
}
