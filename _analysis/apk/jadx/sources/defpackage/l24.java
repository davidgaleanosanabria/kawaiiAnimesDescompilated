package defpackage;

import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l24 implements a82, m6, nj2, n88, mq5, i15, jo9, eh2 {
    public final /* synthetic */ byte D;

    public /* synthetic */ l24(fk0 fk0Var) {
        this.D = (byte) 6;
    }

    public static /* synthetic */ void f() {
        throw new NoSuchElementException();
    }

    public static void g(int i) {
        throw new vbb(dl4.g(i, "An unknown field for index "));
    }

    public static /* synthetic */ void h(int i, int i2) {
        throw new IndexOutOfBoundsException("position=" + i + ((Object) ", limit=") + i2);
    }

    public static /* synthetic */ void i(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void j(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2) {
        throw new AssertionError(str + obj + obj2);
    }

    public static /* synthetic */ void n(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + '\'').toString());
    }

    public static /* synthetic */ void o(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void p(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void q(Object obj, String str) {
        throw new ll2(str + obj);
    }

    public static /* synthetic */ void r(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void s(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void t(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static /* synthetic */ void u(Object obj, String str) {
        throw new ll2(str + obj);
    }

    public static /* synthetic */ void v(String str) throws GeneralSecurityException {
        throw new GeneralSecurityException(str);
    }

    public static /* synthetic */ void w(Object obj, String str) throws GeneralSecurityException {
        throw new GeneralSecurityException(str + obj);
    }

    public static /* synthetic */ void x(Object obj, String str) {
        throw new AssertionError(str + obj);
    }

    @Override // defpackage.jo9
    public final boolean a() {
        return false;
    }

    @Override // defpackage.eh2
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // defpackage.m6
    public final void b(Object obj) {
        int i = FullScreenWebViewDisplay.h0;
    }

    @Override // defpackage.mq5
    public final pe0 c(rf9 rf9Var) throws GeneralSecurityException {
        ph8 ph8Var = (ph8) rf9Var;
        if (!ph8Var.a.equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            fi3.j("Wrong type URL in call to HmacProtoSerialization.parseKey");
            return null;
        }
        try {
            mr4 mr4VarC = mr4.C(ph8Var.c, ow3.a());
            if (mr4VarC.A() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            rh0 rh0Var = new rh0((byte) 9);
            rh0Var.E = null;
            rh0Var.F = null;
            rh0Var.G = null;
            rh0Var.H = xd.k;
            rh0Var.E = Integer.valueOf(mr4VarC.y().size());
            rh0Var.F = Integer.valueOf(mr4VarC.z().z());
            rh0Var.G = tr4.a(mr4VarC.z().y());
            rh0Var.H = tr4.b(ph8Var.e);
            qr4 qr4VarB = rh0Var.B();
            jr6 jr6Var = new jr6((byte) 20, false);
            jr6Var.F = null;
            jr6Var.G = null;
            jr6Var.E = qr4VarB;
            jr6Var.F = new qo6((Object) ae1.a(mr4VarC.y().l()), (byte) 10);
            jr6Var.G = ph8Var.f;
            return jr6Var.k();
        } catch (hd5 | IllegalArgumentException unused) {
            v("Parsing HmacKey failed");
            return null;
        }
    }

    @Override // defpackage.n88
    public final Object d(pe0 pe0Var) throws GeneralSecurityException {
        bv1 bv1Var = new bv1();
        if (ll7.b(2)) {
            return bv1Var;
        }
        v("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        return null;
    }

    @Override // defpackage.i15
    public final boolean e(int i, int i2, int i3, int i4, int i5) {
        switch (this.D) {
            case 13:
                return false;
            default:
                return i != 2 ? !(i2 == 65 && i3 == 80 && i4 == 73 && i5 == 67) : !(i2 == 80 && i3 == 73 && i4 == 67);
        }
    }

    @Override // defpackage.nj2
    public final Object k(Task task) throws IOException {
        Object obj;
        qxc qxcVar = (qxc) task;
        synchronized (qxcVar.a) {
            c6c.n("Task is not yet complete", qxcVar.c);
            if (qxcVar.d) {
                throw new CancellationException("Task is already canceled.");
            }
            boolean zIsInstance = IOException.class.isInstance(qxcVar.f);
            Exception exc = qxcVar.f;
            if (zIsInstance) {
                throw ((Throwable) IOException.class.cast(exc));
            }
            if (exc != null) {
                throw new x19(exc);
            }
            obj = qxcVar.e;
        }
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            j("SERVICE_NOT_AVAILABLE");
            return null;
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            j("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            j(string3);
            return null;
        }
        bundle.toString();
        j("SERVICE_NOT_AVAILABLE");
        return null;
    }

    @Override // defpackage.a82
    public final Object l(fk0 fk0Var) {
        switch (this.D) {
            case 1:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(fk0Var);
            default:
                return FirebaseSessionsRegistrar.getComponents$lambda$1(fk0Var);
        }
    }

    public /* synthetic */ l24(byte b) {
        this.D = b;
    }
}
