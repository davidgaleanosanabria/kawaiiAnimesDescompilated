package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface co0 {
    public static final ByteBuffer a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    boolean e();

    boolean f();

    ByteBuffer g();

    void h(ao0 ao0Var);

    void i(ByteBuffer byteBuffer);

    yn0 j(yn0 yn0Var);

    void k();

    void reset();

    default long l(long j) {
        return j;
    }
}
