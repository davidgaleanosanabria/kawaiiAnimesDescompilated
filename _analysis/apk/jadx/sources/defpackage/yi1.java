package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yi1 implements ji1 {
    public final Member a;
    public final Type b;
    public final Class c;
    public final List d;

    public yi1(Member member, Type type, Class cls, Type[] typeArr) {
        List listF0;
        this.a = member;
        this.b = type;
        this.c = cls;
        if (cls != null) {
            ss5 ss5Var = new ss5(2);
            ArrayList arrayList = ss5Var.a;
            ss5Var.a(cls);
            ss5Var.b(typeArr);
            listF0 = vec.H(arrayList.toArray(new Type[arrayList.size()]));
        } else {
            listF0 = oj0.F0(typeArr);
        }
        this.d = listF0;
    }

    @Override // defpackage.ji1
    public final List a() {
        return this.d;
    }

    @Override // defpackage.ji1
    public final Member b() {
        return this.a;
    }

    @Override // defpackage.ji1
    public final boolean c() {
        return false;
    }

    public void d(Object[] objArr) {
        objArr.getClass();
        List list = this.d;
        if (list.size() == objArr.length) {
            return;
        }
        StringBuilder sb = new StringBuilder("Callable expects ");
        sb.append(list.size());
        sb.append(" arguments, but ");
        fi3.j(rz1.l(sb, objArr.length, " were provided."));
    }

    public final void e(Object obj) {
        if (obj == null || !this.a.getDeclaringClass().isInstance(obj)) {
            fi3.j("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // defpackage.ji1
    public final Type getReturnType() {
        return this.b;
    }
}
