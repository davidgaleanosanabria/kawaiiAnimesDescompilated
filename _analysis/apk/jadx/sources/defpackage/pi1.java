package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pi1 extends yi1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public pi1(Field field, boolean z) {
        Type genericType = field.getGenericType();
        genericType.getClass();
        super(field, genericType, z ? field.getDeclaringClass() : null, new Type[0]);
    }

    @Override // defpackage.ji1
    public Object call(Object[] objArr) {
        objArr.getClass();
        d(objArr);
        return ((Field) this.a).get(this.c != null ? oj0.h0(objArr) : null);
    }
}
