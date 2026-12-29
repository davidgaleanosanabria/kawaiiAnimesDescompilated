package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fq8 implements eq8 {
    public final mq8 D = gyb.q(null, new jc8(0, this, ql6.class, "computeAbsentArguments", "computeAbsentArguments(Lkotlin/reflect/jvm/internal/ReflectKCallable;)[Ljava/lang/Object;", 1, 5));

    @Override // defpackage.nl5
    public final Object call(Object... objArr) throws oh0 {
        objArr.getClass();
        try {
            return f().call(objArr);
        } catch (IllegalAccessException e) {
            throw new oh0(e, (byte) 6);
        }
    }

    @Override // defpackage.nl5
    public final Object callBy(Map map) throws oh0 {
        Object objU;
        map.getClass();
        if (!ql6.Q(this)) {
            return ql6.n(this, map, null);
        }
        List<hq8> parameters = getParameters();
        ArrayList arrayList = new ArrayList(f02.a0(parameters, 10));
        for (hq8 hq8Var : parameters) {
            if (map.containsKey(hq8Var)) {
                objU = map.get(hq8Var);
                if (objU == null) {
                    rj6.j(41, hq8Var, "Annotation argument value cannot be null (");
                    return null;
                }
            } else if (hq8Var.z()) {
                objU = null;
            } else {
                if (!hq8Var.A()) {
                    nb9.q(hq8Var, "No argument provided for a required parameter: ");
                    return null;
                }
                objU = ql6.u(hq8Var.w());
            }
            arrayList.add(objU);
        }
        ji1 ji1VarJ = j();
        if (ji1VarJ == null) {
            l24.u(this, "This callable does not support a default call: ");
            return null;
        }
        try {
            return ji1VarJ.call(arrayList.toArray(new Object[0]));
        } catch (IllegalAccessException e) {
            throw new oh0(e, (byte) 6);
        }
    }

    public final Object[] n() {
        return (Object[]) ((Object[]) this.D.invoke()).clone();
    }
}
