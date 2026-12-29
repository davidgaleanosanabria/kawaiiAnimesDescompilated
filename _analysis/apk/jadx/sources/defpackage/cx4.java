package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class cx4 extends qq2 {
    public final byte E;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public cx4(IOException iOException, int i, int i2) {
        if (i == 2000 && i2 == 1) {
            i = 2001;
        }
        super(iOException, i);
        this.E = i2;
    }

    public static cx4 a(IOException iOException, int i) {
        int i2;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i2 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i2 = 1004;
        } else {
            i2 = (message == null || !s27.K(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i2 == 2007 ? new ax4(iOException) : new cx4(iOException, i2, i);
    }

    public cx4(String str, int i) {
        super(str, i == 2000 ? 2001 : i);
        this.E = (byte) 1;
    }

    public cx4(int i) {
        super(i == 2000 ? 2001 : i);
        this.E = (byte) 1;
    }

    public cx4(String str, IOException iOException, int i) {
        super(str, iOException, i == 2000 ? 2001 : i);
        this.E = (byte) 1;
    }
}
