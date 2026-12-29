package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class m85 extends n85 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m85(byte[] bArr, int i, byte b) {
        super(i, bArr);
        this.d = b;
    }

    @Override // defpackage.n85
    public final int[] c(int[] iArr, int i) {
        byte b = this.d;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (iArr.length != 3) {
                    throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length << 5)));
                }
                int[] iArr2 = new int[16];
                int[] iArr3 = lo1.a;
                System.arraycopy(iArr3, 0, iArr2, 0, iArr3.length);
                System.arraycopy((int[]) obj, 0, iArr2, iArr3.length, 8);
                iArr2[12] = i;
                System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
                return iArr2;
            default:
                if (iArr.length != 6) {
                    throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length << 5)));
                }
                int[] iArr4 = new int[16];
                int[] iArr5 = new int[16];
                int[] iArr6 = lo1.a;
                System.arraycopy(iArr6, 0, iArr5, 0, iArr6.length);
                System.arraycopy((int[]) obj, 0, iArr5, iArr6.length, 8);
                iArr5[12] = iArr[0];
                iArr5[13] = iArr[1];
                iArr5[14] = iArr[2];
                iArr5[15] = iArr[3];
                lo1.b(iArr5);
                iArr5[4] = iArr5[12];
                iArr5[5] = iArr5[13];
                iArr5[6] = iArr5[14];
                iArr5[7] = iArr5[15];
                int[] iArrCopyOf = Arrays.copyOf(iArr5, 8);
                System.arraycopy(iArr6, 0, iArr4, 0, iArr6.length);
                System.arraycopy(iArrCopyOf, 0, iArr4, iArr6.length, 8);
                iArr4[12] = i;
                iArr4[13] = 0;
                iArr4[14] = iArr[4];
                iArr4[15] = iArr[5];
                return iArr4;
        }
    }

    @Override // defpackage.n85
    public final int e() {
        switch (this.d) {
            case 0:
                return 12;
            default:
                return 24;
        }
    }
}
