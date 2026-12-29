package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ui1 extends ti1 implements o61 {
    public final Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui1(Method method, Object obj) {
        super(method, false, 4);
        method.getClass();
        this.g = obj;
    }

    @Override // defpackage.ti1, defpackage.ji1
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        return f(this.g, objArr);
    }
}
