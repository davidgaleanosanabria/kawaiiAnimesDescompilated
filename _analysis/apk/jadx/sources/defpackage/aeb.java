package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class aeb {
    public final tq0 a;

    public aeb(tq0 tq0Var) {
        this.a = tq0Var;
    }

    public static /* synthetic */ Object b(aeb aebVar, String str, String str2, String str3, String str4, String str5, jaa jaaVar, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        return aebVar.a(str, str2, str3, str4, str5, jaaVar);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, String str2, String str3, String str4, String str5, oj2 oj2Var) {
        zdb zdbVar;
        if (oj2Var instanceof zdb) {
            zdbVar = (zdb) oj2Var;
            int i = zdbVar.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                zdbVar.F = i - Integer.MIN_VALUE;
            } else {
                zdbVar = new zdb(this, oj2Var);
            }
        } else {
            zdbVar = new zdb(this, oj2Var);
        }
        zdb zdbVar2 = zdbVar;
        Object obj = zdbVar2.D;
        int i2 = zdbVar2.F;
        if (i2 != 0) {
            if (i2 == 1) {
                jy0.F(obj);
                return ((uw8) obj).D;
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        zdbVar2.F = 1;
        Object objO = this.a.O(str, str2, str3, str4, str5, zdbVar2);
        il2 il2Var = il2.D;
        return objO == il2Var ? il2Var : objO;
    }
}
