package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fb7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ gb7 c;

    public fb7(gb7 gb7Var, bu2 bu2Var, Executor executor) {
        this.c = gb7Var;
        this.a = new WeakReference(bu2Var);
        this.b = executor;
    }
}
