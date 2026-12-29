package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ti1 extends yi1 {
    public final /* synthetic */ byte e = 0;
    public final boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    public ti1(Field field, boolean z, boolean z2) {
        Class cls = Void.TYPE;
        cls.getClass();
        Class<?> declaringClass = z2 ? field.getDeclaringClass() : null;
        Type genericType = field.getGenericType();
        genericType.getClass();
        super(field, cls, declaringClass, new Type[]{genericType});
        this.f = z;
    }

    @Override // defpackage.ji1
    public Object call(Object[] objArr) throws IllegalAccessException {
        objArr.getClass();
        d(objArr);
        ((Field) this.a).set(this.c != null ? oj0.h0(objArr) : null, oj0.s0(objArr));
        return oab.a;
    }

    @Override // defpackage.yi1
    public void d(Object[] objArr) {
        switch (this.e) {
            case 0:
                objArr.getClass();
                super.d(objArr);
                if (this.f && oj0.s0(objArr) == null) {
                    fi3.j("null is not allowed as a value for this property.");
                    break;
                }
                break;
            default:
                super.d(objArr);
                break;
        }
    }

    public final Object f(Object obj, Object[] objArr) {
        objArr.getClass();
        return this.f ? oab.a : ((Method) this.a).invoke(obj, Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ti1(Method method, boolean z, Type[] typeArr) {
        Type genericReturnType = method.getGenericReturnType();
        genericReturnType.getClass();
        super(method, genericReturnType, z ? method.getDeclaringClass() : null, typeArr);
        this.f = genericReturnType.equals(Void.TYPE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ti1(Method method, boolean z, int i) {
        z = (i & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        genericParameterTypes.getClass();
        this(method, z, genericParameterTypes);
    }
}
