package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class gt2 extends p81 {
    public wb4 F;
    public final bp2 G = new bp2();
    public ByteBuffer H;
    public boolean I;
    public long J;
    public ByteBuffer K;
    public final byte L;

    static {
        bp6.a("media3.decoder");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gt2(int i) {
        this.L = i;
    }

    public void d() {
        this.E = 0;
        ByteBuffer byteBuffer = this.H;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.K;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.I = false;
    }

    public final ByteBuffer e(int i) {
        byte b = this.L;
        if (b == 1) {
            return ByteBuffer.allocate(i);
        }
        if (b == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.H;
        throw new ft2(dl4.m("Buffer too small (", byteBuffer == null ? 0 : byteBuffer.capacity(), " < ", i, ")"));
    }

    public final void f(int i) {
        ByteBuffer byteBuffer = this.H;
        if (byteBuffer == null) {
            this.H = e(i);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i2 = i + iPosition;
        if (iCapacity >= i2) {
            this.H = byteBuffer;
            return;
        }
        ByteBuffer byteBufferE = e(i2);
        byteBufferE.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferE.put(byteBuffer);
        }
        this.H = byteBufferE;
    }

    public final void g() {
        ByteBuffer byteBuffer = this.H;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.K;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
