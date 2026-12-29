package defpackage;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class wy1 extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public wy1(long j, long j2, int i, IndexOutOfBoundsException indexOutOfBoundsException, byte b) {
        switch (b) {
            case 11:
                Locale locale = Locale.US;
                StringBuilder sbR = ll7.r(j, "Pos: ", ", limit: ");
                sbR.append(j2);
                sbR.append(", len: ");
                sbR.append(i);
                super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbR.toString()), indexOutOfBoundsException);
                break;
            default:
                Locale locale2 = Locale.US;
                StringBuilder sbR2 = ll7.r(j, "Pos: ", ", limit: ");
                sbR2.append(j2);
                sbR2.append(", len: ");
                sbR2.append(i);
                super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbR2.toString()), indexOutOfBoundsException);
                break;
        }
    }

    public /* synthetic */ wy1(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }

    public wy1(Throwable th) {
        super(th != null ? th.getMessage() : null, th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy1(String str, IndexOutOfBoundsException indexOutOfBoundsException, byte b) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
        switch (b) {
            case 2:
                super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(str), indexOutOfBoundsException);
                break;
            default:
                break;
        }
    }
}
