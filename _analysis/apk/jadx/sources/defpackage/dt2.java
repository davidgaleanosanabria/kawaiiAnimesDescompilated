package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dt2 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long k;
    public int l;

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        int i5 = this.e;
        int i6 = this.f;
        int i7 = this.g;
        int i8 = this.h;
        int i9 = this.i;
        int i10 = this.j;
        long j = this.k;
        int i11 = this.l;
        String str = iib.a;
        Locale locale = Locale.US;
        StringBuilder sbS = dl4.s("DecoderCounters {\n decoderInits=", i, ",\n decoderReleases=", i2, "\n queuedInputBuffers=");
        rz1.y(sbS, i3, "\n skippedInputBuffers=", i4, "\n renderedOutputBuffers=");
        rz1.y(sbS, i5, "\n skippedOutputBuffers=", i6, "\n droppedBuffers=");
        rz1.y(sbS, i7, "\n droppedInputBuffers=", i8, "\n maxConsecutiveDroppedBuffers=");
        rz1.y(sbS, i9, "\n droppedToKeyframeEvents=", i10, "\n totalVideoFrameProcessingOffsetUs=");
        sbS.append(j);
        sbS.append("\n videoFrameProcessingOffsetCount=");
        sbS.append(i11);
        sbS.append("\n}");
        return sbS.toString();
    }
}
