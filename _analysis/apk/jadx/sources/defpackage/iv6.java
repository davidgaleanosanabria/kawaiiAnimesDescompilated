package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class iv6 extends dk6 {
    public final int d(int i) {
        int iA = a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) this.G;
        int i2 = iA + this.D;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final int e() {
        int iA = a(16);
        if (iA == 0) {
            return 0;
        }
        int i = iA + this.D;
        return ((ByteBuffer) this.G).getInt(((ByteBuffer) this.G).getInt(i) + i);
    }
}
