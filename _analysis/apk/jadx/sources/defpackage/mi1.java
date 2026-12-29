package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class mi1 extends pi1 implements o61 {
    public final Object e;

    public mi1(Field field, Object obj) {
        super(field, false);
        this.e = obj;
    }

    @Override // defpackage.pi1, defpackage.ji1
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        return ((Field) this.a).get(this.e);
    }
}
