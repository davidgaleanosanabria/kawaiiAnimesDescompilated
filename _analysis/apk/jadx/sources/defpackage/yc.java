package defpackage;

import android.os.Looper;
import android.view.Choreographer;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;
import java.util.WeakHashMap;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yc extends ThreadLocal {
    public final /* synthetic */ byte a;

    public /* synthetic */ yc(byte b) {
        this.a = b;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                try {
                    return (Cipher) gn3.b.a.x("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e) {
                    nb9.o(e);
                    return null;
                }
            case 1:
                try {
                    return (Cipher) gn3.b.a.x("AES/ECB/NOPADDING");
                } catch (GeneralSecurityException e2) {
                    nb9.o(e2);
                    return null;
                }
            case 2:
                try {
                    return (Cipher) gn3.b.a.x("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e3) {
                    nb9.o(e3);
                    return null;
                }
            case 3:
                try {
                    return (Cipher) gn3.b.a.x("AES/GCM-SIV/NoPadding");
                } catch (GeneralSecurityException e4) {
                    nb9.o(e4);
                    return null;
                }
            case 4:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    r20 r20Var = new r20(choreographer, m61.i(looperMyLooper));
                    return r20Var.plus(r20Var.M);
                }
                fi3.n("no Looper on this thread");
                return null;
            case 5:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(myb.a);
                return simpleDateFormat;
            case 6:
                return new Random();
            case 7:
                try {
                    return (Cipher) gn3.b.a.x("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e5) {
                    nb9.o(e5);
                    return null;
                }
            case 8:
                SecureRandom secureRandom = new SecureRandom();
                secureRandom.nextLong();
                return secureRandom;
            case 9:
                return Boolean.FALSE;
            case 10:
                return new Random();
            case 11:
                y4c y4cVar = new y4c();
                y4cVar.D = 0;
                return y4cVar;
            case 12:
                return 0L;
            default:
                c6c.U(Thread.currentThread());
                pzc pzcVar = new pzc();
                pzcVar.a = false;
                pzcVar.b = null;
                Thread threadCurrentThread = Thread.currentThread();
                WeakHashMap weakHashMap = azc.c;
                synchronized (weakHashMap) {
                    weakHashMap.put(threadCurrentThread, pzcVar);
                    break;
                }
                return pzcVar;
        }
    }
}
