package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z02 implements ya3, pva, qb6 {
    public final /* synthetic */ byte D;

    public static /* synthetic */ void a() {
        throw new b72((byte) 5);
    }

    public static /* synthetic */ void b(String str, Object obj, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void c(String str, Object obj, Object obj2, Object obj3) {
        throw new ll2(str + obj + obj2 + obj3 + ')');
    }

    public static /* synthetic */ void d(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    @Override // defpackage.pva
    public final Object apply(Object obj) {
        yr2.b.getClass();
        return on2.a.g((mn2) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // defpackage.ya3
    public final double g(double d) {
        switch (this.D) {
            case 0:
                float[] fArr = a12.a;
                return a12.b(a12.c, d);
            case 1:
                float[] fArr2 = a12.a;
                return a12.a(a12.c, d);
            case 2:
                float[] fArr3 = a12.a;
                return a12.d(a12.d, d);
            default:
                float[] fArr4 = a12.a;
                return a12.c(a12.d, d);
        }
    }

    @Override // defpackage.qb6
    public final void invoke(Object obj) {
        kg kgVar = (kg) obj;
        switch (this.D) {
            case 15:
                kgVar.getClass();
                break;
            case 16:
                kgVar.getClass();
                break;
            case 17:
                kgVar.getClass();
                break;
            case 18:
                kgVar.getClass();
                break;
            case 19:
                kgVar.getClass();
                break;
            case 20:
                kgVar.getClass();
                break;
            case 21:
                kgVar.getClass();
                break;
            case 22:
                kgVar.getClass();
                break;
            case 23:
                kgVar.getClass();
                break;
            case 24:
                kgVar.getClass();
                break;
            case 25:
                kgVar.getClass();
                break;
            case 26:
                kgVar.getClass();
                break;
            case 27:
                kgVar.getClass();
                break;
            case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                kgVar.getClass();
                break;
            default:
                kgVar.getClass();
                break;
        }
    }

    public /* synthetic */ z02(byte b) {
        this.D = b;
    }

    public /* synthetic */ z02(jg jgVar, tr8 tr8Var) {
        this.D = (byte) 24;
    }
}
