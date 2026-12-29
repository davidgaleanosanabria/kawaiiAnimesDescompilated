package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class de2 extends zd2 {
    private final boolean forceQuoting;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de2(ac5 ac5Var, boolean z) {
        super(ac5Var);
        ac5Var.getClass();
        this.forceQuoting = z;
    }

    @Override // defpackage.zd2
    public void print(long j) {
        int i = 63;
        String str = "0";
        if (this.forceQuoting) {
            if (j != 0) {
                if (j > 0) {
                    str = Long.toString(j, 10);
                } else {
                    char[] cArr = new char[64];
                    long j2 = (j >>> 1) / 5;
                    cArr[63] = Character.forDigit((int) (j - (j2 * 10)), 10);
                    while (j2 > 0) {
                        i--;
                        cArr[i] = Character.forDigit((int) (j2 % 10), 10);
                        j2 /= 10;
                    }
                    str = new String(cArr, i, 64 - i);
                }
            }
            printQuoted(str);
            return;
        }
        if (j != 0) {
            if (j > 0) {
                str = Long.toString(j, 10);
            } else {
                char[] cArr2 = new char[64];
                long j3 = (j >>> 1) / 5;
                cArr2[63] = Character.forDigit((int) (j - (j3 * 10)), 10);
                while (j3 > 0) {
                    i--;
                    cArr2[i] = Character.forDigit((int) (j3 % 10), 10);
                    j3 /= 10;
                }
                str = new String(cArr2, i, 64 - i);
            }
        }
        print(str);
    }

    @Override // defpackage.zd2
    public void print(int i) {
        boolean z = this.forceQuoting;
        String string = Long.toString(((long) i) & 4294967295L, 10);
        if (z) {
            printQuoted(string);
        } else {
            print(string);
        }
    }

    @Override // defpackage.zd2
    public void print(byte b) {
        boolean z = this.forceQuoting;
        String strValueOf = String.valueOf(b & 255);
        if (z) {
            printQuoted(strValueOf);
        } else {
            print(strValueOf);
        }
    }

    @Override // defpackage.zd2
    public void print(short s) {
        boolean z = this.forceQuoting;
        String strValueOf = String.valueOf(s & 65535);
        if (z) {
            printQuoted(strValueOf);
        } else {
            print(strValueOf);
        }
    }
}
