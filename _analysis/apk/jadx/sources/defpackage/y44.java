package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y44 implements k44 {
    public long a;
    public long b;
    public int c;
    public final Object d;

    public y44() {
        this.d = ByteBuffer.allocate(23).order(ByteOrder.LITTLE_ENDIAN);
        this.a = 0L;
        this.b = 0L;
        this.c = 0;
    }

    @Override // defpackage.k44
    public final float b(long j, float f, float f2, float f3) {
        long j2 = j - this.b;
        long j3 = this.a;
        if (j2 < 0) {
            j2 = 0;
        }
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 == 0) {
            return f3;
        }
        return (e(j4, f, f2, f3) - e(j4 - 1000000, f, f2, f3)) * 1000.0f;
    }

    @Override // defpackage.k44
    public final long c(float f, float f2, float f3) {
        return this.b + this.a;
    }

    @Override // defpackage.k44
    public final float e(long j, float f, float f2, float f3) {
        long j2 = j - this.b;
        long j3 = this.a;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 > j3) {
            j2 = j3;
        }
        float fB = ((wj3) this.d).b(this.c == 0 ? 1.0f : j2 / j3);
        return (f2 * fB) + ((1.0f - fB) * f);
    }

    public final void f() {
        ByteBuffer byteBuffer = (ByteBuffer) this.d;
        byteBuffer.flip();
        while (byteBuffer.remaining() >= 16) {
            g(byteBuffer);
        }
        byteBuffer.compact();
    }

    public final void g(ByteBuffer byteBuffer) {
        long j = byteBuffer.getLong();
        long j2 = byteBuffer.getLong();
        long jRotateLeft = this.a ^ (Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L);
        this.a = jRotateLeft;
        long jRotateLeft2 = Long.rotateLeft(jRotateLeft, 27);
        long j3 = this.b;
        this.a = ((jRotateLeft2 + j3) * 5) + 1390208809;
        long jRotateLeft3 = j3 ^ (Long.rotateLeft(j2 * 5545529020109919103L, 33) * (-8663945395140668459L));
        this.b = jRotateLeft3;
        this.b = ((Long.rotateLeft(jRotateLeft3, 31) + this.a) * 5) + 944331445;
        this.c += 16;
    }

    public final y44 h(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, 0, bArr.length).order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferOrder.remaining();
        ByteBuffer byteBuffer = (ByteBuffer) this.d;
        if (iRemaining <= byteBuffer.remaining()) {
            byteBuffer.put(byteBufferOrder);
            if (byteBuffer.remaining() < 8) {
                f();
            }
            return this;
        }
        int iPosition = 16 - byteBuffer.position();
        for (int i = 0; i < iPosition; i++) {
            byteBuffer.put(byteBufferOrder.get());
        }
        f();
        while (byteBufferOrder.remaining() >= 16) {
            g(byteBufferOrder);
        }
        byteBuffer.put(byteBufferOrder);
        return this;
    }

    public y44(int i, int i2, wj3 wj3Var) {
        this.c = i;
        this.d = wj3Var;
        this.a = ((long) i) * 1000000;
        this.b = ((long) i2) * 1000000;
    }
}
