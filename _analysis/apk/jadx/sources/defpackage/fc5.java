package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fc5 implements ji1 {
    public final Method a;
    public final List b;
    public final Class c;

    public fc5(Method method, List list) {
        this.a = method;
        this.b = list;
        Class<?> returnType = method.getReturnType();
        returnType.getClass();
        this.c = returnType;
    }

    @Override // defpackage.ji1
    public final List a() {
        return this.b;
    }

    @Override // defpackage.ji1
    public final Member b() {
        return null;
    }

    @Override // defpackage.ji1
    public final boolean c() {
        return false;
    }

    public final void d(Object[] objArr) {
        objArr.getClass();
        List list = this.b;
        if (list.size() == objArr.length) {
            return;
        }
        StringBuilder sb = new StringBuilder("Callable expects ");
        sb.append(list.size());
        sb.append(" arguments, but ");
        fi3.j(rz1.l(sb, objArr.length, " were provided."));
    }

    @Override // defpackage.ji1
    public final Type getReturnType() {
        return this.c;
    }
}
