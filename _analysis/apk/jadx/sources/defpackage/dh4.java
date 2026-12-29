package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dh4 implements InvocationHandler {
    public abstract Class a();

    public final Object b() {
        return Proxy.newProxyInstance(a().getClassLoader(), new Class[]{a()}, this);
    }
}
