package defpackage;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class g22 implements gw3 {
    public final /* synthetic */ dj9 D;
    public final /* synthetic */ k32 E;
    public final /* synthetic */ d9 F;

    public g22(dj9 dj9Var, k32 k32Var, d9 d9Var) {
        this.D = dj9Var;
        this.E = k32Var;
        this.F = d9Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.ge4
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Object[] objArr, mj2 mj2Var) throws JSONException {
        f22 f22Var;
        boolean z;
        String str;
        if (mj2Var instanceof f22) {
            f22Var = (f22) mj2Var;
            int i = f22Var.H;
            if ((i & Integer.MIN_VALUE) != 0) {
                f22Var.H = i - Integer.MIN_VALUE;
            } else {
                f22Var = new f22(this, mj2Var);
            }
        } else {
            f22Var = new f22(this, mj2Var);
        }
        f22 f22Var2 = f22Var;
        Object objP = f22Var2.F;
        int i2 = f22Var2.H;
        if (i2 == 0) {
            jy0.F(objP);
            Object obj = objArr[0];
            obj.getClass();
            JSONObject jSONObject = (JSONObject) obj;
            String string = jSONObject.getString("url");
            JSONArray jSONArray = (JSONArray) oj0.n0(2, objArr);
            int iOptInt = jSONObject.optInt("priority", 0);
            boolean zC = ((u00) this.D).a().C();
            string.getClass();
            f22Var2.D = string;
            f22Var2.E = zC;
            f22Var2.H = 1;
            objP = ql6.P(this.E, string, this.F, jSONArray, iOptInt, 0, null, null, f22Var2, 112);
            il2 il2Var = il2.D;
            if (objP == il2Var) {
                return il2Var;
            }
            z = zC;
            str = string;
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = f22Var2.E;
            str = f22Var2.D;
            jy0.F(objP);
        }
        hg1 hg1Var = (hg1) objP;
        if (!(hg1Var instanceof gg1)) {
            if (hg1Var instanceof fg1) {
                throw new IllegalStateException(((fg1) hg1Var).a.name().toString());
            }
            z02.a();
            return null;
        }
        if (z) {
            return str;
        }
        return "unity-ads-cache://unity.ads.cache/" + ((gg1) hg1Var).a.b;
    }
}
