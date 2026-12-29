package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class j45 extends t35 {
    @Override // defpackage.t35
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public j45 a(Object obj) {
        obj.getClass();
        b(obj);
        return this;
    }

    public k45 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = k45.F;
            return as8.M;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            k45 k45VarU = k45.u(i, objArr);
            this.b = k45VarU.size();
            this.c = true;
            return k45VarU;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = k45.F;
        return new er9(obj);
    }
}
