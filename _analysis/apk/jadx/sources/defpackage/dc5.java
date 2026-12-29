package defpackage;

import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class dc5 extends fc5 implements o61 {
    public final Object d;

    public dc5(Method method, Object obj) {
        super(method, im3.D);
        this.d = obj;
    }

    @Override // defpackage.ji1
    public final Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        return this.a.invoke(this.d, Arrays.copyOf(objArr, objArr.length));
    }
}
