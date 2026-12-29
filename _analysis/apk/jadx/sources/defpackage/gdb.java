package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class gdb extends IOException implements yj2 {
    public final ti2 D;

    /* JADX WARN: Illegal instructions before constructor call */
    public gdb(ti2 ti2Var) {
        String str;
        if (ti2Var != null) {
            str = "Content type " + ti2Var + " is not supported";
        } else {
            str = "Content-Type header is required";
        }
        super(str);
        this.D = ti2Var;
    }

    @Override // defpackage.yj2
    public final Throwable a() {
        gdb gdbVar = new gdb(this.D);
        gdbVar.initCause(this);
        return gdbVar;
    }
}
