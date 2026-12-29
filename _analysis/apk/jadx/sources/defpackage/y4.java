package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.List;
import javax.crypto.AEADBadTagException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y4 {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public y4(byte[] bArr) throws GeneralSecurityException {
        this.a = (byte) 3;
        if (!ll7.a(1)) {
            l24.v("Can not use ChaCha20Poly1305 in FIPS-mode.");
            throw null;
        }
        this.b = h(1, bArr);
        this.c = h(0, bArr);
    }

    public static byte[] g(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining % 16;
        int i2 = (i == 0 ? iRemaining : (iRemaining + 16) - i) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i2 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i2);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    public final byte[] a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < 16) {
            l24.v("ciphertext too short");
            return null;
        }
        int iPosition = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            ((n85) this.c).a(0, bArr).get(bArr4);
            if (!MessageDigest.isEqual(zab.e(bArr4, g(bArr2, byteBuffer)), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(iPosition);
            n85 n85Var = (n85) this.b;
            n85Var.getClass();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            n85Var.g(bArr, byteBufferAllocate, byteBuffer);
            return byteBufferAllocate.array();
        } catch (GeneralSecurityException e) {
            throw new AEADBadTagException(e.toString());
        }
    }

    public final void b(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            fi3.j("Given ByteBuffer output is too small");
            return;
        }
        int iPosition = byteBuffer.position();
        n85 n85Var = (n85) this.b;
        n85Var.getClass();
        if (byteBuffer.remaining() < bArr2.length) {
            fi3.j("Given ByteBuffer output is too small");
            return;
        }
        n85Var.g(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        ByteBuffer byteBufferA = ((n85) this.c).a(0, bArr);
        byte[] bArr4 = new byte[32];
        byteBufferA.get(bArr4);
        byte[] bArrE = zab.e(bArr4, g(bArr3, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(bArrE);
    }

    public abstract int[] c(int i);

    public final int[] d(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.c;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public final String e() {
        String str = (String) this.b;
        if (str != null) {
            return str;
        }
        vc5.b0("text");
        throw null;
    }

    public final boolean f() {
        return ((qx0) this.b).b && ((px0) this.c).a();
    }

    public abstract n85 h(int i, byte[] bArr);

    public abstract void j();

    public final String m(String str) {
        str.getClass();
        List list = (List) this.c;
        int iA = vec.A(list);
        if (iA < 0) {
            return null;
        }
        int i = 0;
        while (true) {
            co4 co4Var = (co4) list.get(i);
            if (y5a.v0(co4Var.a, str, true)) {
                return co4Var.b;
            }
            if (i == iA) {
                return null;
            }
            i++;
        }
    }

    public abstract int[] n(int i);

    public final String toString() {
        switch (this.a) {
            case 2:
                List<co4> list = (List) this.c;
                boolean zIsEmpty = list.isEmpty();
                String str = (String) this.b;
                if (zIsEmpty) {
                    return str;
                }
                int length = str.length();
                int length2 = 0;
                for (co4 co4Var : list) {
                    length2 += co4Var.b.length() + co4Var.a.length() + 3;
                }
                StringBuilder sb = new StringBuilder(length + length2);
                sb.append(str);
                int iA = vec.A(list);
                if (iA >= 0) {
                    int i = 0;
                    while (true) {
                        co4 co4Var2 = (co4) list.get(i);
                        sb.append("; ");
                        sb.append(co4Var2.a);
                        sb.append("=");
                        String str2 = co4Var2.b;
                        uj0 uj0Var = do4.a;
                        if (str2.length() == 0) {
                            sb.append(do4.b(str2));
                        } else {
                            if (!do4.a(str2)) {
                                int length3 = str2.length();
                                int i2 = 0;
                                while (true) {
                                    if (i2 < length3) {
                                        if (do4.a.a(str2.charAt(i2))) {
                                            sb.append(do4.b(str2));
                                        } else {
                                            i2++;
                                        }
                                    }
                                }
                            }
                            sb.append(str2);
                        }
                        if (i != iA) {
                            i++;
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void i() {
    }

    public void l() {
    }

    public void k(kx0 kx0Var) {
    }

    public y4(String str, List list) {
        this.a = (byte) 2;
        str.getClass();
        list.getClass();
        this.b = str;
        this.c = list;
    }

    public y4(i87 i87Var) {
        this.a = (byte) 1;
        this.b = new qx0(this, (byte) 0);
        this.c = new px0(this, i87Var);
    }

    public y4(ji5 ji5Var, String str) {
        this.a = (byte) 4;
        ji5Var.getClass();
        this.c = ji5Var;
        this.b = str;
    }

    public y4() {
        this.a = (byte) 0;
        this.c = new int[2];
    }
}
