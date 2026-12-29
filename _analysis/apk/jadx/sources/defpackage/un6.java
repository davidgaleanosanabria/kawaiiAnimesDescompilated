package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface un6 {
    void A0(Surface surface);

    MediaFormat G();

    ByteBuffer G0(int i);

    void L();

    void R0(ArrayList arrayList);

    void U(int i, long j);

    void U0(mo6 mo6Var, Handler handler);

    int V();

    default boolean W0(vj4 vj4Var) {
        return false;
    }

    int b0(MediaCodec.BufferInfo bufferInfo);

    void c1(ArrayList arrayList);

    void d(Bundle bundle);

    void e(int i, bp2 bp2Var, long j, int i2);

    void f(int i, int i2, int i3, long j);

    void flush();

    void j(int i);

    default void j0(wma wmaVar) {
        wmaVar.run();
    }

    void n0(int i);

    void release();

    ByteBuffer z0(int i);
}
