package defpackage;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gb7 {
    public static gb7 f;
    public final Executor a;
    public final CopyOnWriteArrayList b;
    public final Object c;
    public byte d;
    public boolean e;

    public gb7(Context context) {
        Executor executorL = jy0.l();
        this.a = executorL;
        this.b = new CopyOnWriteArrayList();
        this.c = new Object();
        this.d = (byte) 0;
        executorL.execute(new kc5(this, context, (byte) 3));
    }

    public static synchronized gb7 a(Context context) {
        gb7 gb7Var;
        gb7Var = f;
        if (gb7Var == null) {
            gb7Var = new gb7(context);
            f = gb7Var;
        }
        return gb7Var;
    }

    public final int b() {
        byte b;
        synchronized (this.c) {
            b = this.d;
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        CopyOnWriteArrayList<fb7> copyOnWriteArrayList = this.b;
        for (fb7 fb7Var : copyOnWriteArrayList) {
            if (fb7Var.a.get() == null) {
                copyOnWriteArrayList.remove(fb7Var);
            }
        }
        synchronized (this.c) {
            if (this.e && this.d == i) {
                return;
            }
            this.e = true;
            this.d = i;
            for (fb7 fb7Var2 : this.b) {
                fb7Var2.b.execute(new zp6(fb7Var2, (byte) 2));
            }
        }
    }
}
