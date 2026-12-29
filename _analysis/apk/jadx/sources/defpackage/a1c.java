package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class a1c implements Executor {
    public static volatile a1c E;
    public static Context F;
    public static final a1c G = new a1c(1);
    public static final /* synthetic */ a1c H = new a1c(2);
    public static final /* synthetic */ a1c I = new a1c(3);
    public static final /* synthetic */ a1c J = new a1c(4);
    public final /* synthetic */ byte D;

    public /* synthetic */ a1c(byte b) {
        this.D = b;
    }

    public static a1c a(Context context) {
        a1c a1cVar;
        a1c a1cVar2 = E;
        if (a1cVar2 != null) {
            return a1cVar2;
        }
        synchronized (a1c.class) {
            a1cVar = E;
            if (a1cVar == null) {
                Context applicationContext = context.getApplicationContext();
                c6c.l(applicationContext);
                F = applicationContext;
                a1cVar = new a1c((byte) 0);
                E = a1cVar;
            }
        }
        return a1cVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.D) {
            case 0:
                y0c.a.post(runnable);
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                runnable.run();
                break;
            case 3:
                runnable.run();
                break;
            case 4:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
