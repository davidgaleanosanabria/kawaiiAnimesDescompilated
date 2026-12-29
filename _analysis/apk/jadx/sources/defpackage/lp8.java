package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lp8 extends df4 implements vd4 {
    public static final lp8 D = new lp8(1, sp8.class, "<init>", "<init>(Ljava/lang/reflect/Field;)V", 0);

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        Field field = (Field) obj;
        field.getClass();
        return new sp8(field);
    }
}
