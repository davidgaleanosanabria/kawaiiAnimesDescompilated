package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class q08 {
    public final dy7 a;
    public final dc7 b;
    public final int[] c;

    static {
        bp6.a("media3.ui.compose");
    }

    public q08(dy7 dy7Var, int[] iArr, dc7 dc7Var) {
        dy7Var.getClass();
        this.a = dy7Var;
        this.b = dc7Var;
        this.c = iArr;
        dc7Var.invoke(dy7Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(oj2 oj2Var) {
        p08 p08Var;
        if (oj2Var instanceof p08) {
            p08Var = (p08) oj2Var;
            int i = p08Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                p08Var.F = i - Integer.MIN_VALUE;
            } else {
                p08Var = new p08(this, oj2Var);
            }
        } else {
            p08Var = new p08(this, oj2Var);
        }
        Object obj = p08Var.D;
        int i2 = p08Var.F;
        if (i2 != 0) {
            if (i2 == 1) {
                throw hb6.d(obj);
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return;
        }
        jy0.F(obj);
        dc7 dc7Var = this.b;
        dy7 dy7Var = this.a;
        dc7Var.invoke(dy7Var);
        int[] iArr = this.c;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        i0 i0Var = new i0(this, (byte) 20);
        p08Var.F = 1;
        rd8.p(dy7Var, 7, iArrCopyOf, i0Var, p08Var);
    }
}
