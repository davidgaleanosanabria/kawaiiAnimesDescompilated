package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ki1 extends yi1 implements o61 {
    public final /* synthetic */ byte e;
    public final Object f;

    /* JADX WARN: Illegal instructions before constructor call */
    public ki1(Constructor constructor, Object obj, byte b) {
        this.e = b;
        switch (b) {
            case 1:
                Class declaringClass = constructor.getDeclaringClass();
                declaringClass.getClass();
                Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                genericParameterTypes.getClass();
                super(constructor, declaringClass, null, genericParameterTypes);
                this.f = obj;
                break;
            default:
                Class declaringClass2 = constructor.getDeclaringClass();
                declaringClass2.getClass();
                Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
                genericParameterTypes2.getClass();
                super(constructor, declaringClass2, null, (Type[]) (genericParameterTypes2.length <= 2 ? new Type[0] : oj0.b0(genericParameterTypes2, 1, genericParameterTypes2.length - 1)));
                this.f = obj;
                break;
        }
    }

    @Override // defpackage.ji1
    public final Object call(Object[] objArr) {
        byte b = this.e;
        Object obj = this.f;
        Member member = this.a;
        objArr.getClass();
        switch (b) {
            case 0:
                d(objArr);
                ss5 ss5Var = new ss5(3);
                ss5Var.a(obj);
                ss5Var.b(objArr);
                ss5Var.a(null);
                ArrayList arrayList = ss5Var.a;
                return ((Constructor) member).newInstance(arrayList.toArray(new Object[arrayList.size()]));
            default:
                d(objArr);
                ss5 ss5Var2 = new ss5(2);
                ss5Var2.a(obj);
                ss5Var2.b(objArr);
                ArrayList arrayList2 = ss5Var2.a;
                return ((Constructor) member).newInstance(arrayList2.toArray(new Object[arrayList2.size()]));
        }
    }
}
