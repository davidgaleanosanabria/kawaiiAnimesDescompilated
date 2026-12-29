package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qt3 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ rt3 E;

    public /* synthetic */ qt3(rt3 rt3Var, byte b) {
        this.D = b;
        this.E = rt3Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        rt3 rt3Var = this.E;
        lz9 lz9Var = (lz9) obj;
        switch (b) {
            case 0:
                return rt3.a(rt3Var, lz9Var);
            case 1:
                return rt3.b(rt3Var, lz9Var);
            case 2:
                lz9Var.getClass();
                am amVar = (am) lz9Var;
                ek8 ek8VarE = amVar.e();
                ArrayList arrayList = new ArrayList();
                rt3 rt3Var2 = this.E;
                if (!((Boolean) ek8VarE.b).booleanValue()) {
                    return new ek8(arrayList);
                }
                arrayList.add(rt3Var2.getMapper().invoke(lz9Var));
                while (((Boolean) amVar.e().b).booleanValue()) {
                    arrayList.add(rt3Var2.getMapper().invoke(lz9Var));
                }
                return new ek8(arrayList);
            default:
                lz9Var.getClass();
                am amVar2 = (am) lz9Var;
                ek8 ek8VarE2 = amVar2.e();
                rt3 rt3Var3 = this.E;
                if (!((Boolean) ek8VarE2.b).booleanValue()) {
                    return new ek8(null);
                }
                Object objInvoke = rt3Var3.getMapper().invoke(lz9Var);
                if (!((Boolean) amVar2.e().b).booleanValue()) {
                    return new ek8(objInvoke);
                }
                rj6.m(rt3Var3, "ResultSet returned more than 1 row for ");
                return null;
        }
    }
}
