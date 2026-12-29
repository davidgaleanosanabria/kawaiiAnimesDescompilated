package defpackage;

import android.util.Log;
import androidx.work.impl.model.WorkSpec;
import com.darkdeveloper.kawaiianimes.TvActivity;
import com.google.android.gms.tasks.Task;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.File;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nb9 implements nj2, twa, a82, m6, job, pe4 {
    public final /* synthetic */ byte D;

    public static /* synthetic */ void e() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void f(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    public static /* synthetic */ void g(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new UnsupportedOperationException(str + obj);
    }

    public static /* synthetic */ void i(String str) {
        throw new NoSuchElementException(str);
    }

    public static /* synthetic */ void j(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void n(StringBuilder sb, int i) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void o(Throwable th) {
        throw new IllegalStateException(th);
    }

    public static /* synthetic */ void p() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void q(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void r() {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void s() {
        throw new AssertionError();
    }

    @Override // defpackage.job
    public final kva a(n90 n90Var) {
        return new kva(n90Var, bh7.a);
    }

    @Override // defpackage.pe4
    public final Object apply(Object obj) {
        return WorkSpec.WORK_INFO_MAPPER$lambda$0((List) obj);
    }

    @Override // defpackage.m6
    public final void b(Object obj) {
        ((Boolean) obj).getClass();
        int i = TvActivity.b0;
    }

    public final ad9 d(ll0 ll0Var) {
        zc9 zc9VarL;
        zc9 zc9Var;
        zc9 zc9Var2;
        byte b = this.D;
        boolean z = true;
        vo2 vo2Var = vo2.D;
        switch (b) {
            case 2:
                lv1 lv1Var = (lv1) ll0Var.G;
                return new ad9(lv1Var.c(lv1Var.E), lv1Var.c(lv1Var.F), ll0Var.n() == vo2Var);
            case 3:
                lv1 lv1Var2 = (lv1) ll0Var.G;
                return sbc.q(new ad9(lv1Var2.c(lv1Var2.E), lv1Var2.c(lv1Var2.F), ll0Var.n() == vo2Var), ll0Var);
            case 4:
                return sbc.b(ll0Var, j03.I);
            case 5:
                return sbc.b(ll0Var, x52.I);
            default:
                ad9 ad9Var = (ad9) ll0Var.F;
                lv1 lv1Var3 = (lv1) ll0Var.G;
                if (ad9Var == null) {
                    return sbc.b(ll0Var, j03.I);
                }
                zc9 zc9Var3 = ad9Var.b;
                zc9 zc9Var4 = ad9Var.a;
                if (ll0Var.E) {
                    zc9VarL = sbc.L(ll0Var, lv1Var3, zc9Var4);
                    zc9Var2 = zc9Var3;
                    zc9Var3 = zc9Var4;
                    zc9Var = zc9VarL;
                } else {
                    zc9VarL = sbc.L(ll0Var, lv1Var3, zc9Var3);
                    zc9Var = zc9Var4;
                    zc9Var2 = zc9VarL;
                }
                if (vc5.c(zc9VarL, zc9Var3)) {
                    return ad9Var;
                }
                if (ll0Var.n() != vo2Var && (ll0Var.n() != vo2.F || zc9Var.b <= zc9Var2.b)) {
                    z = false;
                }
                return sbc.q(new ad9(zc9Var, zc9Var2, z), ll0Var);
        }
    }

    @Override // defpackage.nj2
    public final Object k(Task task) {
        boolean z;
        if (task.i()) {
            ut0 ut0Var = (ut0) task.g();
            String str = ut0Var.b;
            Log.isLoggable("FirebaseCrashlytics", 3);
            File file = ut0Var.c;
            if (file.delete()) {
                file.getPath();
                Log.isLoggable("FirebaseCrashlytics", 3);
            } else {
                file.getPath();
            }
            z = true;
        } else {
            task.f();
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.a82
    public final Object l(fk0 fk0Var) {
        switch (this.D) {
            case 16:
                return TransportRegistrar.lambda$getComponents$0(fk0Var);
            case 17:
                return TransportRegistrar.lambda$getComponents$1(fk0Var);
            default:
                return TransportRegistrar.lambda$getComponents$2(fk0Var);
        }
    }

    public /* synthetic */ nb9(byte b) {
        this.D = b;
    }

    @Override // defpackage.twa
    public final void c(Exception exc) {
    }
}
