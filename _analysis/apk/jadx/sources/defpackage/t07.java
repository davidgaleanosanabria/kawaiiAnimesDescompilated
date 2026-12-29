package defpackage;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.reflection.Consumer2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class t07 implements fh2, Consumer2 {
    public final Context a;
    public final ReentrantLock b;
    public yub c;
    public final LinkedHashSet d;

    public t07(Context context) {
        context.getClass();
        this.a = context;
        this.b = new ReentrantLock();
        this.d = new LinkedHashSet();
    }

    public final void a(fc4 fc4Var) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            yub yubVar = this.c;
            if (yubVar != null) {
                fc4Var.accept(yubVar);
            }
            this.d.add(fc4Var);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.fh2
    public final void accept(Object obj) {
        WindowLayoutInfo windowLayoutInfo = (WindowLayoutInfo) obj;
        windowLayoutInfo.getClass();
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            yub yubVarC = fx3.c(this.a, windowLayoutInfo);
            this.c = yubVarC;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((fh2) it.next()).accept(yubVarC);
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
