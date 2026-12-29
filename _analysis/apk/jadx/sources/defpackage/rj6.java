package defpackage;

import android.os.Build;
import com.darkdeveloper.kawaiianimes.MainActivity;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rj6 implements m6, do6, go6, pva, i15, wy2, ya3, eh2 {
    public final /* synthetic */ byte D;

    public /* synthetic */ rj6(byte b) {
        this.D = b;
    }

    public static /* synthetic */ void h() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void i(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j(int i, Object obj, String str) {
        throw new IllegalArgumentException(str + obj + ((char) i));
    }

    public static /* synthetic */ void k(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    public static /* synthetic */ void l(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void m(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void n(String str) {
        throw new u15(str);
    }

    public static /* synthetic */ void o(String str, Object obj, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void p(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3).toString());
    }

    public static /* synthetic */ void q(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void r(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    public static /* synthetic */ void s(StringBuilder sb, Object obj) {
        sb.append(", ");
        sb.append(obj);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static /* synthetic */ void t(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void u(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void v(String str, Object obj, Object obj2) throws GeneralSecurityException {
        throw new GeneralSecurityException(str + obj + obj2);
    }

    public static /* synthetic */ void w(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void x(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void y(String str, Object obj, Object obj2) {
        throw new b72(str + obj + obj2, (byte) 1);
    }

    @Override // defpackage.eh2
    public final void accept(Object obj) {
        ((g39) obj).b.getClass();
    }

    @Override // defpackage.pva
    public final Object apply(Object obj) {
        yu6 yu6Var = (yu6) obj;
        s88 s88Var = kh8.a;
        s88Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            s88Var.a(yu6Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // defpackage.m6
    public final void b(Object obj) {
        ((Boolean) obj).getClass();
        int i = MainActivity.d0;
    }

    @Override // defpackage.go6
    public final int c(Object obj) {
        zn6 zn6Var = (zn6) obj;
        switch (this.D) {
            case 4:
                return (zn6Var.h ? 2 : 0) + (!zn6Var.i ? 1 : 0);
            default:
                String str = zn6Var.a;
                if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                    return 1;
                }
                return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
        }
    }

    @Override // defpackage.wy2
    public final void d(gi8 gi8Var) {
        switch (this.D) {
            case 14:
                return;
            default:
                gi8Var.get().getClass();
                throw new ClassCastException();
        }
    }

    @Override // defpackage.i15
    public final boolean e(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // defpackage.do6
    public final List f(String str, boolean z, boolean z2) {
        switch (this.D) {
            case 2:
                return ho6.e(str, z, z2);
            default:
                ArrayList arrayList = new ArrayList(ho6.e(str, z, z2));
                Collections.sort(arrayList, new u12(new rj6((byte) 4), (byte) 3));
                return g45.x(arrayList);
        }
    }

    private final void a(gi8 gi8Var) {
    }

    @Override // defpackage.ya3
    public final double g(double d) {
        return d;
    }
}
