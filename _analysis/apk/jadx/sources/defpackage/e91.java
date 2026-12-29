package defpackage;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public interface e91 extends gr9, WritableByteChannel {
    e91 B(int i, byte[] bArr);

    e91 C(String str);

    @Override // defpackage.gr9, java.io.Flushable
    void flush();

    e91 writeByte(int i);
}
