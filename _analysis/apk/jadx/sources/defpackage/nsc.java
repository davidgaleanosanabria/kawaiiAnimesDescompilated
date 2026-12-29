package defpackage;

import java.util.Arrays;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nsc implements Comparable {
    public static final /* synthetic */ long F = tj0.a.objectFieldOffset(nsc.class.getDeclaredField("E"));
    public final String D;
    public volatile Object E;

    public /* synthetic */ nsc(String str, byte[] bArr) {
        this.D = str;
        this.E = bArr;
    }

    public final /* synthetic */ void a(byte[] bArr) {
        byte[][] bArr2;
        nsc nscVar;
        int i = 0;
        while (true) {
            Object obj = this.E;
            if (!(obj instanceof byte[])) {
                byte[][] bArr3 = (byte[][]) obj;
                while (true) {
                    int length = bArr3.length;
                    if (i >= length) {
                        bArr2 = (byte[][]) Arrays.copyOf(bArr3, length + 1);
                        bArr2[length] = bArr;
                        break;
                    } else if (Arrays.equals(bArr, bArr3[i])) {
                        return;
                    } else {
                        i++;
                    }
                }
            } else {
                byte[] bArr4 = (byte[]) obj;
                if (Arrays.equals(bArr, bArr4)) {
                    return;
                }
                i = 1;
                bArr2 = new byte[][]{bArr4, bArr};
            }
            byte[][] bArr5 = bArr2;
            while (true) {
                Unsafe unsafe = tj0.a;
                long j = F;
                nscVar = this;
                if (unsafe.compareAndSwapObject(nscVar, j, obj, bArr5)) {
                    return;
                }
                if (unsafe.getObjectVolatile(nscVar, j) != obj) {
                    break;
                } else {
                    this = nscVar;
                }
            }
            this = nscVar;
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.D.compareTo((String) obj);
    }
}
