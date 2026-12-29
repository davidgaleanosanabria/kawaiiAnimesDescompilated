package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class bc6 extends rd1 {
    public final byte[] E;
    public int F = 0;

    public bc6(byte[] bArr) {
        this.E = bArr;
    }

    @Override // defpackage.rd1
    public final void B(OutputStream outputStream, int i, int i2) throws IOException {
        outputStream.write(this.E, i, i2);
    }

    public final boolean C(bc6 bc6Var, int i, int i2) {
        byte[] bArr = bc6Var.E;
        int length = bArr.length;
        byte[] bArr2 = this.E;
        if (i2 > length) {
            int length2 = bArr2.length;
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(length2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i + i2 <= bArr.length) {
            int i3 = 0;
            while (i3 < i2) {
                if (bArr2[i3] != bArr[i]) {
                    return false;
                }
                i3++;
                i++;
            }
            return true;
        }
        int length3 = bArr.length;
        StringBuilder sb2 = new StringBuilder(59);
        sb2.append("Ran off end of other: ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(i2);
        fi3.j(rz1.n(sb2, ", ", length3));
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rd1) || size() != ((rd1) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof bc6) {
            return C((bc6) obj, 0, size());
        }
        if (obj instanceof pz8) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        fi3.j(rz1.o(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
        return false;
    }

    public final int hashCode() {
        int iU = this.F;
        if (iU == 0) {
            int size = size();
            iU = u(size, 0, size);
            if (iU == 0) {
                iU = 1;
            }
            this.F = iU;
        }
        return iU;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new fd1(this);
    }

    @Override // defpackage.rd1
    public final void j(int i, int i2, int i3, byte[] bArr) {
        System.arraycopy(this.E, i, bArr, i2, i3);
    }

    @Override // defpackage.rd1
    public final boolean q() {
        byte[] bArr = this.E;
        return hib.I(bArr, 0, bArr.length) == 0;
    }

    @Override // defpackage.rd1
    public final int size() {
        return this.E.length;
    }

    @Override // defpackage.rd1
    public final int u(int i, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + this.E[i4];
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
    
        if (r6[r8] > (-65)) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0046, code lost:
    
        if (r6[r8] <= (-65)) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x008f, code lost:
    
        if (r6[r7] > (-65)) goto L57;
     */
    @Override // defpackage.rd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int w(int r7, int r8, int r9) {
        /*
            r6 = this;
            int r9 = r9 + r8
            byte[] r6 = r6.E
            if (r7 == 0) goto L92
            if (r8 < r9) goto L8
            return r7
        L8:
            byte r0 = (byte) r7
            r1 = -32
            r2 = -1
            r3 = -65
            if (r0 >= r1) goto L1c
            r7 = -62
            if (r0 < r7) goto L91
            int r7 = r8 + 1
            r8 = r6[r8]
            if (r8 <= r3) goto L48
            goto L91
        L1c:
            r4 = -16
            if (r0 >= r4) goto L4a
            int r7 = r7 >> 8
            int r7 = ~r7
            byte r7 = (byte) r7
            if (r7 != 0) goto L34
            int r7 = r8 + 1
            r8 = r6[r8]
            if (r7 < r9) goto L31
            int r6 = defpackage.hib.A(r0, r8)
            return r6
        L31:
            r5 = r8
            r8 = r7
            r7 = r5
        L34:
            if (r7 > r3) goto L91
            r4 = -96
            if (r0 != r1) goto L3c
            if (r7 < r4) goto L91
        L3c:
            r1 = -19
            if (r0 != r1) goto L42
            if (r7 >= r4) goto L91
        L42:
            int r7 = r8 + 1
            r8 = r6[r8]
            if (r8 > r3) goto L91
        L48:
            r8 = r7
            goto L92
        L4a:
            int r1 = r7 >> 8
            int r1 = ~r1
            byte r1 = (byte) r1
            if (r1 != 0) goto L5d
            int r7 = r8 + 1
            r1 = r6[r8]
            if (r7 < r9) goto L5b
            int r6 = defpackage.hib.A(r0, r1)
            return r6
        L5b:
            r8 = 0
            goto L63
        L5d:
            int r7 = r7 >> 16
            byte r7 = (byte) r7
            r5 = r8
            r8 = r7
            r7 = r5
        L63:
            if (r8 != 0) goto L7e
            int r8 = r7 + 1
            r7 = r6[r7]
            if (r8 < r9) goto L7b
            r6 = -12
            if (r0 > r6) goto L7a
            if (r1 > r3) goto L7a
            if (r7 > r3) goto L7a
            int r1 = r1 << 8
            r0 = r0 ^ r1
            int r7 = r7 << 16
            r0 = r0 ^ r7
            return r0
        L7a:
            return r2
        L7b:
            r5 = r8
            r8 = r7
            r7 = r5
        L7e:
            if (r1 > r3) goto L91
            int r0 = r0 << 28
            int r1 = r1 + 112
            int r1 = r1 + r0
            int r1 = r1 >> 30
            if (r1 != 0) goto L91
            if (r8 > r3) goto L91
            int r8 = r7 + 1
            r7 = r6[r7]
            if (r7 <= r3) goto L92
        L91:
            return r2
        L92:
            int r6 = defpackage.hib.I(r6, r8, r9)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc6.w(int, int, int):int");
    }

    @Override // defpackage.rd1
    public final int x() {
        return this.F;
    }

    @Override // defpackage.rd1
    public final String z() {
        byte[] bArr = this.E;
        return new String(bArr, 0, bArr.length, "UTF-8");
    }
}
