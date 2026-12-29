package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mp8 extends df4 implements vd4 {
    public static final mp8 D = new mp8(1, vp8.class, "<init>", "<init>(Ljava/lang/reflect/Method;)V", 0);

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        Method method = (Method) obj;
        method.getClass();
        return new vp8(method);
    }
}
