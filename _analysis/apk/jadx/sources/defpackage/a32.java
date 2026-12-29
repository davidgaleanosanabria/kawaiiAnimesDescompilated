package defpackage;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class a32 implements gw3 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ d9 E;

    public /* synthetic */ a32(d9 d9Var, byte b) {
        this.D = b;
        this.E = d9Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Object[] objArr, mj2 mj2Var) throws Throwable {
        b32 b32Var;
        if (mj2Var instanceof b32) {
            b32Var = (b32) mj2Var;
            int i = b32Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                b32Var.F = i - Integer.MIN_VALUE;
            } else {
                b32Var = new b32(this, mj2Var);
            }
        } else {
            b32Var = new b32(this, mj2Var);
        }
        Object obj = b32Var.D;
        int i2 = b32Var.F;
        if (i2 == 0) {
            jy0.F(obj);
            Object obj2 = objArr[0];
            obj2.getClass();
            int iIntValue = ((Integer) obj2).intValue();
            xl9 xl9Var = uq.r;
            qd1 qd1Var = this.E.b;
            qd1Var.getClass();
            a83 a83Var = new a83(qd1Var.q(tb5.a), iIntValue);
            b32Var.F = 1;
            Object objEmit = xl9Var.emit(a83Var, b32Var);
            il2 il2Var = il2.D;
            if (objEmit == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj);
        }
        return oab.a;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        d9 d9Var = this.E;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj)[0];
                obj3.getClass();
                int iIntValue = ((Integer) obj3).intValue();
                i37 i37Var = d9Var.l;
                mj4 mj4Var = ri3.E;
                ((b1a) i37Var).l(null, new ri3(po2.f0(iIntValue, vi3.SECONDS)));
                return oabVar;
            case 1:
                return a((Object[]) obj, (mj2) obj2);
            default:
                Object obj4 = ((Object[]) obj)[0];
                obj4.getClass();
                String strOptString = ((JSONObject) obj4).optString("trackingToken");
                if (strOptString != null && strOptString.length() != 0) {
                    d9Var.d = kg2.p(strOptString);
                }
                return oabVar;
        }
    }
}
