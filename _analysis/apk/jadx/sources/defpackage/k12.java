package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class k12 implements u54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ int E;
    public final /* synthetic */ Object F;

    public /* synthetic */ k12(Object obj, int i, byte b) {
        this.D = b;
        this.F = obj;
        this.E = i;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.u54
    public final Object emit(Object obj, mj2 mj2Var) {
        j12 j12Var;
        a28 a28Var;
        byte b = this.D;
        oab oabVar = oab.a;
        int i = this.E;
        Object obj2 = this.F;
        il2 il2Var = il2.D;
        switch (b) {
            case 0:
                if (mj2Var instanceof j12) {
                    j12Var = (j12) mj2Var;
                    int i2 = j12Var.F;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        j12Var.F = i2 - Integer.MIN_VALUE;
                    } else {
                        j12Var = new j12(this, mj2Var);
                    }
                } else {
                    j12Var = new j12(this, mj2Var);
                }
                Object obj3 = j12Var.D;
                int i3 = j12Var.F;
                if (i3 == 0) {
                    jy0.F(obj3);
                    c55 c55Var = new c55(i, obj);
                    j12Var.F = 1;
                    if (((y81) obj2).c(j12Var, c55Var) != il2Var) {
                    }
                    return il2Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        jy0.F(obj3);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj3);
                j12Var.F = 2;
                if (i6c.Z(j12Var) != il2Var) {
                    return oabVar;
                }
                return il2Var;
            default:
                if (mj2Var instanceof a28) {
                    a28Var = (a28) mj2Var;
                    int i4 = a28Var.E;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        a28Var.E = i4 - Integer.MIN_VALUE;
                    } else {
                        a28Var = new a28(this, mj2Var);
                    }
                } else {
                    a28Var = new a28(this, mj2Var);
                }
                Object obj4 = a28Var.D;
                int i5 = a28Var.E;
                if (i5 != 0) {
                    if (i5 == 1) {
                        jy0.F(obj4);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj4);
                u54 u54Var = (u54) obj2;
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : (List) obj) {
                    nc3 nc3Var = (nc3) obj5;
                    if (nc3Var.f == i && nc3Var.k == mc3.COMPLETED) {
                        arrayList.add(obj5);
                    }
                }
                a28Var.E = 1;
                return u54Var.emit(arrayList, a28Var) == il2Var ? il2Var : oabVar;
        }
    }
}
