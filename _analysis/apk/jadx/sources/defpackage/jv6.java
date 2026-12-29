package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jv6 extends dk6 {
    public final void d(iv6 iv6Var, int i) {
        int iA = a(6);
        if (iA != 0) {
            int i2 = iA + this.D;
            int i3 = ((ByteBuffer) this.G).getInt(i2) + i2 + 4 + (i << 2);
            int i4 = ((ByteBuffer) this.G).getInt(i3) + i3;
            ByteBuffer byteBuffer = (ByteBuffer) this.G;
            iv6Var.G = byteBuffer;
            if (byteBuffer == null) {
                iv6Var.D = 0;
                iv6Var.E = 0;
                iv6Var.F = 0;
            } else {
                iv6Var.D = i4;
                int i5 = i4 - byteBuffer.getInt(i4);
                iv6Var.E = i5;
                iv6Var.F = ((ByteBuffer) iv6Var.G).getShort(i5);
            }
        }
    }
}
