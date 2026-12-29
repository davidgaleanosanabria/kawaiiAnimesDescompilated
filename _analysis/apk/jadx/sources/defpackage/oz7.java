package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class oz7 implements u54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ u54 E;
    public final /* synthetic */ uz7 F;

    public /* synthetic */ oz7(u54 u54Var, uz7 uz7Var, byte b) {
        this.D = b;
        this.E = u54Var;
        this.F = uz7Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.u54
    public final Object emit(Object obj, mj2 mj2Var) {
        nz7 nz7Var;
        rz7 rz7Var;
        byte b = this.D;
        oab oabVar = oab.a;
        uz7 uz7Var = this.F;
        u54 u54Var = this.E;
        il2 il2Var = il2.D;
        switch (b) {
            case 0:
                if (mj2Var instanceof nz7) {
                    nz7Var = (nz7) mj2Var;
                    int i = nz7Var.E;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        nz7Var.E = i - Integer.MIN_VALUE;
                    } else {
                        nz7Var = new nz7(this, mj2Var);
                    }
                } else {
                    nz7Var = new nz7(this, mj2Var);
                }
                Object obj2 = nz7Var.D;
                int i2 = nz7Var.E;
                if (i2 != 0) {
                    if (i2 == 1) {
                        jy0.F(obj2);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj2);
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : (List) obj) {
                    String str = ((pg9) obj3).b;
                    boolean zE = uz7Var.b.e();
                    boolean zA = ((u68) uz7Var.c).a();
                    if (ll7.v(str, str, "Gamma", true) || kg2.u(str, zE, zA)) {
                        arrayList.add(obj3);
                    }
                }
                List listR0 = e02.R0(arrayList, new jh4((byte) 10));
                nz7Var.E = 1;
                return u54Var.emit(listR0, nz7Var) == il2Var ? il2Var : oabVar;
            default:
                if (mj2Var instanceof rz7) {
                    rz7Var = (rz7) mj2Var;
                    int i3 = rz7Var.E;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        rz7Var.E = i3 - Integer.MIN_VALUE;
                    } else {
                        rz7Var = new rz7(this, mj2Var);
                    }
                } else {
                    rz7Var = new rz7(this, mj2Var);
                }
                Object obj4 = rz7Var.D;
                int i4 = rz7Var.E;
                if (i4 != 0) {
                    if (i4 == 1) {
                        jy0.F(obj4);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj4);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj5 : (List) obj) {
                    String str2 = ((pg9) obj5).b;
                    boolean zE2 = uz7Var.b.e();
                    boolean zA2 = ((u68) uz7Var.c).a();
                    if (!ll7.v(str2, str2, "Gamma", true) && (!y5a.v0(r5a.y1(str2).toString(), "Gamma", true) || (zE2 && zA2))) {
                        arrayList2.add(obj5);
                    }
                }
                rz7Var.E = 1;
                return u54Var.emit(arrayList2, rz7Var) == il2Var ? il2Var : oabVar;
        }
    }
}
