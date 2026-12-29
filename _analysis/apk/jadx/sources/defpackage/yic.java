package defpackage;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yic extends ulc {
    public char F;
    public long G;
    public String H;
    public final uic I;
    public final uic J;
    public final uic K;
    public final uic L;
    public final uic M;
    public final uic N;
    public final uic O;
    public final uic P;
    public final uic Q;

    public yic(pkc pkcVar) {
        super(pkcVar);
        this.F = (char) 0;
        this.G = -1L;
        this.I = new uic(this, 6, false, false);
        this.J = new uic(this, 6, true, false);
        this.K = new uic(this, 6, false, true);
        this.L = new uic(this, 5, false, false);
        this.M = new uic(this, 5, true, false);
        this.N = new uic(this, 5, false, true);
        this.O = new uic(this, 4, false, false);
        this.P = new uic(this, 3, false, false);
        this.Q = new uic(this, 2, false, false);
    }

    public static vic j1(String str) {
        if (str == null) {
            return null;
        }
        return new vic(str);
    }

    public static String m1(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String strN1 = n1(obj, z);
        String strN2 = n1(obj2, z);
        String strN3 = n1(obj3, z);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strN1)) {
            sb.append(str2);
            sb.append(strN1);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strN2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strN2);
        }
        if (!TextUtils.isEmpty(strN3)) {
            sb.append(str3);
            sb.append(strN3);
        }
        return sb.toString();
    }

    public static String n1(Object obj, boolean z) {
        String className;
        int iLastIndexOf;
        int iLastIndexOf2;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return obj.toString();
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            int length = String.valueOf(jRound).length();
            String str = cCharAt == '-' ? "-" : "";
            StringBuilder sb = new StringBuilder(str.length() + str.length() + length + 3 + String.valueOf(jRound2).length());
            ll7.t(sb, str, jRound, "...");
            sb.append(str);
            sb.append(jRound2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof vic) {
                return ((vic) obj).a;
            }
            return z ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String canonicalName = pkc.class.getCanonicalName();
        String strSubstring = (TextUtils.isEmpty(canonicalName) || (iLastIndexOf2 = canonicalName.lastIndexOf(46)) == -1) ? "" : canonicalName.substring(0, iLastIndexOf2);
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                if (((TextUtils.isEmpty(className) || (iLastIndexOf = className.lastIndexOf(46)) == -1) ? "" : className.substring(0, iLastIndexOf)).equals(strSubstring)) {
                    sb2.append(": ");
                    sb2.append(stackTraceElement);
                    break;
                }
            }
        }
        return sb2.toString();
    }

    @Override // defpackage.ulc
    public final boolean g1() {
        return false;
    }

    public final void k1(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Log.isLoggable(l1(), i)) {
            Log.println(i, l1(), m1(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        c6c.l(str);
        ohc ohcVar = ((pkc) this.D).J;
        if (ohcVar == null) {
            Log.println(6, l1(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!ohcVar.E) {
                Log.println(6, l1(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i >= 9) {
                i = 8;
            }
            ohcVar.p1(new sic(this, i, str, obj, obj2, obj3));
        }
    }

    public final String l1() {
        String str;
        synchronized (this) {
            str = this.H;
            if (str == null) {
                ((pkc) ((pkc) this.D).G.D).getClass();
                str = "FA";
                this.H = "FA";
            }
        }
        return str;
    }
}
