package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class b72 extends RuntimeException {
    public final /* synthetic */ byte D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b72() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.D = (byte) 9;
    }

    public static b72 a(int i, int i2, String str, String str2) {
        return new b72(c(i, i2, str, str2), (byte) 14);
    }

    public static b72 b(int i, String str, String str2) {
        return new b72(c(i, i + 1, str, str2), (byte) 14);
    }

    public static String c(int i, int i2, String str, String str2) {
        if (i2 < 0) {
            i2 = str2.length();
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(": ");
        if (i > 8) {
            sb.append("...");
            sb.append((CharSequence) str2, i - 5, i);
        } else {
            sb.append((CharSequence) str2, 0, i);
        }
        sb.append(s1.BEGIN_LIST);
        sb.append(str2.substring(i, i2));
        sb.append(s1.END_LIST);
        if (str2.length() - i2 > 8) {
            sb.append((CharSequence) str2, i2, i2 + 5);
            sb.append("...");
        } else {
            sb.append((CharSequence) str2, i2, str2.length());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        switch (this.D) {
            case 14:
                synchronized (this) {
                }
                return this;
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b72(String str, byte b) {
        super(str);
        this.D = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b72(String str, Throwable th, byte b) {
        super(str, th);
        this.D = b;
    }
}
