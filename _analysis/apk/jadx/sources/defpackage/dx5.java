package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dx5 {
    public static final boolean a;
    public static final AtomicBoolean b;

    static {
        boolean z;
        try {
            Class.forName("android.os.Build");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        a = z;
        b = new AtomicBoolean(false);
    }

    public static final yf6 a(String str) {
        if (!a) {
            return bg6.b().b().a(str);
        }
        if (b.compareAndSet(false, true)) {
            Thread thread = new Thread(new te((byte) 2), "ktor-slf4j-init");
            thread.setDaemon(true);
            thread.start();
        }
        return new cx5(str);
    }
}
