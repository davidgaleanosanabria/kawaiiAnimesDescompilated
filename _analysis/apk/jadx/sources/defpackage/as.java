package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class as {
    public final nm a;
    public final dj9 b;
    public final su c;

    public as(nm nmVar, dj9 dj9Var, su suVar) {
        nmVar.getClass();
        dj9Var.getClass();
        suVar.getClass();
        this.a = nmVar;
        this.b = dj9Var;
        this.c = suVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(mj2 mj2Var) {
        zr zrVar;
        hvc hvcVar;
        hvc hvcVar2;
        hvc hvcVar3;
        if (mj2Var instanceof zr) {
            zrVar = (zr) mj2Var;
            int i = zrVar.I;
            if ((i & Integer.MIN_VALUE) != 0) {
                zrVar.I = i - Integer.MIN_VALUE;
            } else {
                zrVar = new zr(this, mj2Var);
            }
        } else {
            zrVar = new zr(this, mj2Var);
        }
        Object objD = zrVar.G;
        int i2 = zrVar.I;
        dj9 dj9Var = this.b;
        if (i2 == 0) {
            jy0.F(objD);
            gbb gbbVarY = hbb.y();
            gbbVarY.getClass();
            hvcVar = new hvc(gbbVarY);
            qd1 qd1Var = (qd1) ((u00) dj9Var).l.getValue();
            qd1Var.getClass();
            gbbVarY.d();
            ((hbb) gbbVarY.E).K(qd1Var);
            nm nmVar = this.a;
            l10 l10Var = nmVar.a;
            l10 l10Var2 = nmVar.a;
            l10Var.getClass();
            String str = Build.MANUFACTURER;
            if (str == null) {
                str = "";
            }
            gbbVarY.d();
            ((hbb) gbbVarY.E).A(str);
            l10Var2.getClass();
            String str2 = Build.MODEL;
            if (str2 == null) {
                str2 = "";
            }
            gbbVarY.d();
            ((hbb) gbbVarY.E).B(str2);
            l10Var2.getClass();
            String str3 = Build.VERSION.RELEASE;
            String str4 = str3 != null ? str3 : "";
            gbbVarY.d();
            ((hbb) gbbVarY.E).G(str4);
            zrVar.D = hvcVar;
            zrVar.E = hvcVar;
            zrVar.F = hvcVar;
            zrVar.I = 1;
            objD = l10Var2.d(zrVar);
            il2 il2Var = il2.D;
            if (objD == il2Var) {
                return il2Var;
            }
            hvcVar2 = hvcVar;
            hvcVar3 = hvcVar2;
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hvcVar = zrVar.F;
            hvcVar3 = zrVar.E;
            hvcVar2 = zrVar.D;
            jy0.F(objD);
        }
        String str5 = (String) objD;
        hvcVar.getClass();
        str5.getClass();
        gbb gbbVar = (gbb) hvcVar.D;
        gbbVar.d();
        ((hbb) gbbVar.E).D(str5);
        gbb gbbVar2 = (gbb) hvcVar3.D;
        gbbVar2.d();
        ((hbb) gbbVar2.E).I();
        gbbVar2.d();
        ((hbb) gbbVar2.E).J();
        String strB = ((u00) dj9Var).b();
        if (strB != null) {
            gbbVar2.d();
            ((hbb) gbbVar2.E).C(strB);
        }
        gbbVar2.d();
        ((hbb) gbbVar2.E).H();
        su suVar = this.c;
        suVar.getClass();
        t42 t42Var = suVar.b;
        String strA = suVar.a();
        t42Var.getClass();
        ux1 ux1VarA = t42.a(strA);
        gbbVar2.d();
        ((hbb) gbbVar2.E).E(ux1VarA);
        String strA2 = suVar.a();
        if (strA2 != null && ((hbb) gbbVar2.E).x() == ux1.MEDIATION_PROVIDER_CUSTOM) {
            gbbVar2.d();
            ((hbb) gbbVar2.E).z(strA2);
        }
        String strB2 = suVar.b();
        if (strB2 != null) {
            gbbVar2.d();
            ((hbb) gbbVar2.E).F(strB2);
        }
        return (hbb) ((gbb) hvcVar2.D).b();
    }
}
