package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class wk3 {
    public static final long[] e = new long[0];
    public final SerialDescriptor a;
    public final ch5.a b;
    public long c;
    public final long[] d;

    public wk3(SerialDescriptor serialDescriptor, ch5.a aVar) {
        this.a = serialDescriptor;
        this.b = aVar;
        int elementsCount = serialDescriptor.getElementsCount();
        if (elementsCount <= 64) {
            this.c = elementsCount != 64 ? (-1) << elementsCount : 0L;
            this.d = e;
            return;
        }
        this.c = 0L;
        int i = (elementsCount - 1) >>> 6;
        long[] jArr = new long[i];
        if ((elementsCount & 63) != 0) {
            jArr[i - 1] = (-1) << elementsCount;
        }
        this.d = jArr;
    }
}
