package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class lb1 implements jx9 {
    public final ByteBuffer D;
    public final int E;

    public lb1(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        this.D = byteBufferSlice;
        this.E = byteBufferSlice.capacity();
    }

    @Override // defpackage.jx9
    public final long P(long j, o81 o81Var) {
        ByteBuffer byteBuffer = this.D;
        int iPosition = byteBuffer.position();
        int i = this.E;
        if (iPosition == i) {
            return -1L;
        }
        int iPosition2 = (int) (((long) byteBuffer.position()) + j);
        if (iPosition2 <= i) {
            i = iPosition2;
        }
        byteBuffer.limit(i);
        return o81Var.write(byteBuffer);
    }

    @Override // defpackage.jx9
    public final tna h() {
        return tna.d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
