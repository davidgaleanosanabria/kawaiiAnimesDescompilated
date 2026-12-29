package androidx.window.layout.adapter.extensions;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutInfo;
import defpackage.fc4;
import defpackage.fh2;
import defpackage.fx3;
import defpackage.yub;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/window/layout/adapter/extensions/MulticastConsumer;", "Lfh2;", "Landroidx/window/extensions/layout/WindowLayoutInfo;", "value", "Loab;", "accept", "(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MulticastConsumer implements fh2 {
    public final Context a;
    public final ReentrantLock b;
    public yub c;
    public final LinkedHashSet d;

    public MulticastConsumer(Context context) {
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
    public void accept(WindowLayoutInfo value) {
        value.getClass();
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            yub yubVarC = fx3.c(this.a, value);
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
