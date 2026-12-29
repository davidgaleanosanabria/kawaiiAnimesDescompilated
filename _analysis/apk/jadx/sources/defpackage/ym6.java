package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ym6 {
    public final pm4 a;
    public final hl2 b;
    public final yab c;

    public ym6(pm4 pm4Var, hl2 hl2Var, yab yabVar) {
        pm4Var.getClass();
        hl2Var.getClass();
        yabVar.getClass();
        this.a = pm4Var;
        this.b = hl2Var;
        this.c = yabVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r2.equals("REWARDED_INTERSTITIAL") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        if (r2.equals("REWARDED_INTER") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        if (r2.equals("REWARDED") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        return defpackage.ca.H;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r2.equals("INTER") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
    
        if (r2.equals("INTERSTITIAL") != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
    
        return defpackage.ca.G;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.ca a(java.lang.String r4) {
        /*
            r0 = 0
            if (r4 == 0) goto L8d
            boolean r1 = defpackage.r5a.U0(r4)
            if (r1 != 0) goto L8d
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r2 = r4.toUpperCase(r1)
            r2.getClass()
            int r3 = r2.hashCode()
            switch(r3) {
                case -1999289321: goto L61;
                case -1372958932: goto L56;
                case 2374915: goto L4b;
                case 69823676: goto L42;
                case 543046670: goto L37;
                case 1654540619: goto L2e;
                case 1854800829: goto L25;
                case 1951953708: goto L1a;
                default: goto L19;
            }
        L19:
            goto L69
        L1a:
            java.lang.String r3 = "BANNER"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L69
            ca r4 = defpackage.ca.E
            return r4
        L25:
            java.lang.String r3 = "REWARDED_INTERSTITIAL"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L3f
            goto L69
        L2e:
            java.lang.String r3 = "REWARDED_INTER"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L3f
            goto L69
        L37:
            java.lang.String r3 = "REWARDED"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L69
        L3f:
            ca r4 = defpackage.ca.H
            return r4
        L42:
            java.lang.String r3 = "INTER"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L5e
            goto L69
        L4b:
            java.lang.String r3 = "MREC"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L69
            ca r4 = defpackage.ca.F
            return r4
        L56:
            java.lang.String r3 = "INTERSTITIAL"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L69
        L5e:
            ca r4 = defpackage.ca.G
            return r4
        L61:
            java.lang.String r3 = "NATIVE"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L8a
        L69:
            cg7 r2 = defpackage.ca.D
            r2.getClass()
            java.lang.String r4 = r4.toUpperCase(r1)     // Catch: java.lang.Throwable -> L7a
            r4.getClass()     // Catch: java.lang.Throwable -> L7a
            ca r4 = defpackage.ca.valueOf(r4)     // Catch: java.lang.Throwable -> L7a
            goto L81
        L7a:
            r4 = move-exception
            tw8 r1 = new tw8
            r1.<init>(r4)
            r4 = r1
        L81:
            boolean r1 = r4 instanceof defpackage.tw8
            if (r1 != 0) goto L87
            r0 = r4
        L87:
            ca r0 = (defpackage.ca) r0
            return r0
        L8a:
            ca r4 = defpackage.ca.I
            return r4
        L8d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym6.a(java.lang.String):ca");
    }

    public static String c(String str) {
        if (r5a.U0(str) || str.length() > 500) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:3:0x0006, B:5:0x000c, B:13:0x0031, B:15:0x0039, B:17:0x0040, B:19:0x0048, B:21:0x004f, B:23:0x0057, B:25:0x005e, B:27:0x0066, B:29:0x006d, B:6:0x0010, B:8:0x001a, B:10:0x0027, B:11:0x002d), top: B:33:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:3:0x0006, B:5:0x000c, B:13:0x0031, B:15:0x0039, B:17:0x0040, B:19:0x0048, B:21:0x004f, B:23:0x0057, B:25:0x005e, B:27:0x0066, B:29:0x006d, B:6:0x0010, B:8:0x001a, B:10:0x0027, B:11:0x002d), top: B:33:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0057 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:3:0x0006, B:5:0x000c, B:13:0x0031, B:15:0x0039, B:17:0x0040, B:19:0x0048, B:21:0x004f, B:23:0x0057, B:25:0x005e, B:27:0x0066, B:29:0x006d, B:6:0x0010, B:8:0x001a, B:10:0x0027, B:11:0x002d), top: B:33:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0066 A[Catch: Exception -> 0x007d, TryCatch #0 {Exception -> 0x007d, blocks: (B:3:0x0006, B:5:0x000c, B:13:0x0031, B:15:0x0039, B:17:0x0040, B:19:0x0048, B:21:0x004f, B:23:0x0057, B:25:0x005e, B:27:0x0066, B:29:0x006d, B:6:0x0010, B:8:0x001a, B:10:0x0027, B:11:0x002d), top: B:33:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    public final da b(Bundle bundle) {
        Double dValueOf;
        String string;
        String strC;
        String string2;
        String strC2;
        String string3;
        String strC3;
        String string4;
        String strC4;
        yab yabVar = this.c;
        try {
            if (bundle.containsKey("revenue")) {
                double d = bundle.getDouble("revenue");
                if (d < 0.0d || Math.abs(d) > Double.MAX_VALUE) {
                    yabVar.a(2);
                } else {
                    dValueOf = Double.valueOf(d);
                }
                string = bundle.getString("country_code");
                if (string != null) {
                    strC = c(string);
                } else {
                    strC = null;
                }
                string2 = bundle.getString("network_name");
                if (string2 != null) {
                    strC2 = c(string2);
                } else {
                    strC2 = null;
                }
                string3 = bundle.getString("max_ad_unit_id");
                if (string3 != null) {
                    strC3 = c(string3);
                } else {
                    strC3 = null;
                }
                string4 = bundle.getString("third_party_ad_placement_id");
                if (string4 != null) {
                    strC4 = c(string4);
                } else {
                    strC4 = null;
                }
                return new da(dValueOf, strC, strC2, strC3, strC4, a(bundle.getString("ad_format")));
            }
            yabVar.a(2);
            dValueOf = null;
            string = bundle.getString("country_code");
            if (string != null) {
                strC = c(string);
            } else {
                strC = null;
            }
            string2 = bundle.getString("network_name");
            if (string2 != null) {
                strC2 = c(string2);
            } else {
                strC2 = null;
            }
            string3 = bundle.getString("max_ad_unit_id");
            if (string3 != null) {
                strC3 = c(string3);
            } else {
                strC3 = null;
            }
            string4 = bundle.getString("third_party_ad_placement_id");
            if (string4 != null) {
                strC4 = c(string4);
            } else {
                strC4 = null;
            }
            return new da(dValueOf, strC, strC2, strC3, strC4, a(bundle.getString("ad_format")));
        } catch (Exception unused) {
            yabVar.getClass();
            yabVar.a(2);
            return null;
        }
    }
}
