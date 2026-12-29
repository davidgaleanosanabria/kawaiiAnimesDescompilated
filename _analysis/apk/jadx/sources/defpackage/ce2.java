package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ce2 extends zd2 {
    private final boolean forceQuoting;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce2(ac5 ac5Var, boolean z) {
        super(ac5Var);
        ac5Var.getClass();
        this.forceQuoting = z;
    }

    @Override // defpackage.zd2
    public void printQuoted(String str) {
        str.getClass();
        if (this.forceQuoting) {
            super.printQuoted(str);
        } else {
            print(str);
        }
    }
}
