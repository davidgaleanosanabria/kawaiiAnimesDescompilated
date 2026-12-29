package defpackage;

import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yp3 implements mp3 {
    public final KawaiiDatabase a;

    public yp3(KawaiiDatabase kawaiiDatabase) {
        this.a = kawaiiDatabase;
    }

    public final Object a(int i, int i2, oj2 oj2Var) {
        ex2 ex2Var = q73.a;
        return q61.e0(xv2.D, new pp3(this, i, i2, null, (byte) 0), oj2Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(int i, oj2 oj2Var) {
        wp3 wp3Var;
        if (oj2Var instanceof wp3) {
            wp3Var = (wp3) oj2Var;
            int i2 = wp3Var.F;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wp3Var.F = i2 - Integer.MIN_VALUE;
            } else {
                wp3Var = new wp3(this, oj2Var);
            }
        } else {
            wp3Var = new wp3(this, oj2Var);
        }
        Object obj = wp3Var.D;
        int i3 = wp3Var.F;
        mj2 mj2Var = null;
        byte b = 1;
        if (i3 == 0) {
            jy0.F(obj);
            ex2 ex2Var = q73.a;
            xv2 xv2Var = xv2.D;
            vp3 vp3Var = new vp3(this, i, mj2Var, b);
            wp3Var.F = 1;
            Object objE0 = q61.e0(xv2Var, vp3Var, wp3Var);
            il2 il2Var = il2.D;
            if (objE0 == il2Var) {
                return il2Var;
            }
        } else {
            if (i3 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj);
        }
        return oab.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(int i, oj2 oj2Var) {
        xp3 xp3Var;
        if (oj2Var instanceof xp3) {
            xp3Var = (xp3) oj2Var;
            int i2 = xp3Var.F;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xp3Var.F = i2 - Integer.MIN_VALUE;
            } else {
                xp3Var = new xp3(this, oj2Var);
            }
        } else {
            xp3Var = new xp3(this, oj2Var);
        }
        Object obj = xp3Var.D;
        int i3 = xp3Var.F;
        mj2 mj2Var = null;
        if (i3 == 0) {
            jy0.F(obj);
            ex2 ex2Var = q73.a;
            xv2 xv2Var = xv2.D;
            vp3 vp3Var = new vp3(this, i, mj2Var, (byte) 2);
            xp3Var.F = 1;
            Object objE0 = q61.e0(xv2Var, vp3Var, xp3Var);
            il2 il2Var = il2.D;
            if (objE0 == il2Var) {
                return il2Var;
            }
        } else {
            if (i3 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj);
        }
        return oab.a;
    }
}
