package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class hx6 {
    public final List a;

    public hx6(zg8 zg8Var) {
        zg8Var.getClass();
        List list = zg8Var.F;
        if ((zg8Var.E & 1) == 1) {
            int i = zg8Var.G;
            list.getClass();
            ArrayList arrayList = new ArrayList(f02.a0(list, 10));
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    vec.V();
                    throw null;
                }
                tg8 tg8VarG = (tg8) obj;
                if (i2 >= i) {
                    tg8VarG.getClass();
                    sg8 sg8VarR = tg8.r(tg8VarG);
                    sg8VarR.G |= 2;
                    sg8VarR.I = true;
                    tg8VarG = sg8VarR.g();
                    if (!tg8VarG.a()) {
                        throw new b72();
                    }
                }
                arrayList.add(tg8VarG);
                i2 = i3;
            }
            list = arrayList;
        }
        list.getClass();
        this.a = list;
    }

    public final tg8 a(int i) {
        return (tg8) this.a.get(i);
    }

    public hx6(List list) {
        this.a = list;
    }
}
