package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class li1 extends yi1 {
    public final /* synthetic */ byte e;

    /* JADX WARN: Illegal instructions before constructor call */
    public li1(Constructor constructor, byte b) {
        this.e = b;
        Class<?> cls = null;
        switch (b) {
            case 1:
                Class declaringClass = constructor.getDeclaringClass();
                declaringClass.getClass();
                Class declaringClass2 = constructor.getDeclaringClass();
                Class<?> declaringClass3 = declaringClass2.getDeclaringClass();
                if (declaringClass3 != null && !Modifier.isStatic(declaringClass2.getModifiers())) {
                    cls = declaringClass3;
                }
                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                genericParameterTypes.getClass();
                super(constructor, declaringClass, cls, genericParameterTypes);
                break;
            default:
                Class declaringClass4 = constructor.getDeclaringClass();
                declaringClass4.getClass();
                Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
                genericParameterTypes2.getClass();
                super(constructor, declaringClass4, null, (Type[]) (genericParameterTypes2.length <= 1 ? new Type[0] : oj0.b0(genericParameterTypes2, 0, genericParameterTypes2.length - 1)));
                break;
        }
    }

    @Override // defpackage.ji1
    public final Object call(Object[] objArr) {
        byte b = this.e;
        Member member = this.a;
        objArr.getClass();
        switch (b) {
            case 0:
                d(objArr);
                ss5 ss5Var = new ss5(2);
                ss5Var.b(objArr);
                ss5Var.a(null);
                ArrayList arrayList = ss5Var.a;
                return ((Constructor) member).newInstance(arrayList.toArray(new Object[arrayList.size()]));
            default:
                d(objArr);
                return ((Constructor) member).newInstance(Arrays.copyOf(objArr, objArr.length));
        }
    }
}
