package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class v45 implements jw9, in4 {
    public static final v45 F;
    public static final v45 G;
    public final /* synthetic */ byte D;
    public boolean E;

    static {
        byte b = 0;
        F = new v45(b, true);
        G = new v45(b, false);
    }

    public v45(qg7 qg7Var, pg7 pg7Var) throws og7 {
        this.D = (byte) 2;
        byte b = pg7Var.a;
        ByteBuffer byteBuffer = pg7Var.b;
        i6c.p(b == 6 || b == 3);
        int iMin = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[iMin];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        xn1 xn1Var = new xn1(iMin, bArr);
        if (qg7Var.a) {
            throw new og7();
        }
        if (xn1Var.e()) {
            this.E = false;
            return;
        }
        int iF = xn1Var.f(2);
        boolean zE = xn1Var.e();
        if (qg7Var.b) {
            throw new og7();
        }
        if (!zE) {
            this.E = true;
            return;
        }
        boolean zE2 = (iF == 3 || iF == 0) ? true : xn1Var.e();
        xn1Var.m();
        if (!qg7Var.d) {
            throw new og7();
        }
        if (xn1Var.e()) {
            if (!qg7Var.e) {
                throw new og7();
            }
            xn1Var.m();
        }
        if (qg7Var.c) {
            throw new og7();
        }
        if (iF != 3) {
            xn1Var.m();
        }
        xn1Var.n(qg7Var.f);
        if (iF != 2 && iF != 0 && !zE2) {
            xn1Var.n(3);
        }
        this.E = ((iF == 3 || iF == 0) ? 255 : xn1Var.f(8)) != 0;
    }

    @Override // defpackage.in4
    public final boolean b(ir9 ir9Var) {
        return this.E;
    }

    @Override // defpackage.in4
    public final boolean d() {
        return this.E;
    }

    public final String toString() {
        switch (this.D) {
            case 0:
                return ll7.p("}", new StringBuilder("IncorrectFragmentation{expected="), !this.E);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ v45(byte b, boolean z) {
        this.D = b;
        this.E = z;
    }
}
