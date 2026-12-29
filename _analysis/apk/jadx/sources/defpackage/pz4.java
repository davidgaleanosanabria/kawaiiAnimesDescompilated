package defpackage;

import androidx.work.impl.Scheduler;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class pz4 implements Comparable {
    public static final pz4 F;
    public static final pz4 G;
    public static final pz4 H;
    public static final pz4 I;
    public static final pz4 J;
    public static final pz4 K;
    public static final pz4 L;
    public static final pz4 M;
    public static final pz4 N;
    public static final pz4 O;
    public static final pz4 P;
    public static final pz4 Q;
    public static final pz4 R;
    public static final pz4 S;
    public static final pz4 T;
    public static final pz4 U;
    public static final pz4 V;
    public static final pz4 W;
    public static final pz4 X;
    public static final pz4 Y;
    public static final pz4 Z;
    public static final pz4 a0;
    public static final pz4 b0;
    public static final pz4 c0;
    public final int D;
    public final String E;

    static {
        pz4 pz4Var = new pz4(100, "Continue");
        pz4 pz4Var2 = new pz4(101, "Switching Protocols");
        pz4 pz4Var3 = new pz4(102, "Processing");
        pz4 pz4Var4 = new pz4(Scheduler.MAX_GREEDY_SCHEDULER_LIMIT, "OK");
        F = pz4Var4;
        pz4 pz4Var5 = new pz4(201, "Created");
        pz4 pz4Var6 = new pz4(202, "Accepted");
        pz4 pz4Var7 = new pz4(203, "Non-Authoritative Information");
        pz4 pz4Var8 = new pz4(204, "No Content");
        G = pz4Var8;
        pz4 pz4Var9 = new pz4(205, "Reset Content");
        H = pz4Var9;
        pz4 pz4Var10 = new pz4(206, "Partial Content");
        I = pz4Var10;
        pz4 pz4Var11 = new pz4(207, "Multi-Status");
        pz4 pz4Var12 = new pz4(300, "Multiple Choices");
        pz4 pz4Var13 = new pz4(301, "Moved Permanently");
        J = pz4Var13;
        pz4 pz4Var14 = new pz4(302, "Found");
        K = pz4Var14;
        pz4 pz4Var15 = new pz4(303, "See Other");
        L = pz4Var15;
        pz4 pz4Var16 = new pz4(304, "Not Modified");
        M = pz4Var16;
        pz4 pz4Var17 = new pz4(305, "Use Proxy");
        pz4 pz4Var18 = new pz4(306, "Switch Proxy");
        pz4 pz4Var19 = new pz4(307, "Temporary Redirect");
        N = pz4Var19;
        pz4 pz4Var20 = new pz4(308, "Permanent Redirect");
        O = pz4Var20;
        pz4 pz4Var21 = new pz4(400, "Bad Request");
        P = pz4Var21;
        pz4 pz4Var22 = new pz4(401, "Unauthorized");
        Q = pz4Var22;
        pz4 pz4Var23 = new pz4(402, "Payment Required");
        pz4 pz4Var24 = new pz4(403, "Forbidden");
        R = pz4Var24;
        pz4 pz4Var25 = new pz4(404, "Not Found");
        S = pz4Var25;
        pz4 pz4Var26 = new pz4(405, "Method Not Allowed");
        T = pz4Var26;
        pz4 pz4Var27 = new pz4(406, "Not Acceptable");
        U = pz4Var27;
        pz4 pz4Var28 = new pz4(407, "Proxy Authentication Required");
        pz4 pz4Var29 = new pz4(408, "Request Timeout");
        pz4 pz4Var30 = new pz4(409, "Conflict");
        pz4 pz4Var31 = new pz4(410, "Gone");
        V = pz4Var31;
        pz4 pz4Var32 = new pz4(411, "Length Required");
        pz4 pz4Var33 = new pz4(412, "Precondition Failed");
        pz4 pz4Var34 = new pz4(413, "Payload Too Large");
        pz4 pz4Var35 = new pz4(414, "Request-URI Too Long");
        pz4 pz4Var36 = new pz4(415, "Unsupported Media Type");
        W = pz4Var36;
        pz4 pz4Var37 = new pz4(416, "Requested Range Not Satisfiable");
        X = pz4Var37;
        pz4 pz4Var38 = new pz4(417, "Expectation Failed");
        Y = pz4Var38;
        pz4 pz4Var39 = new pz4(422, "Unprocessable Entity");
        pz4 pz4Var40 = new pz4(423, "Locked");
        pz4 pz4Var41 = new pz4(424, "Failed Dependency");
        pz4 pz4Var42 = new pz4(425, "Too Early");
        pz4 pz4Var43 = new pz4(426, "Upgrade Required");
        pz4 pz4Var44 = new pz4(428, "Precondition Required");
        pz4 pz4Var45 = new pz4(429, "Too Many Requests");
        Z = pz4Var45;
        pz4 pz4Var46 = new pz4(431, "Request Header Fields Too Large");
        pz4 pz4Var47 = new pz4(500, "Internal Server Error");
        a0 = pz4Var47;
        pz4 pz4Var48 = new pz4(501, "Not Implemented");
        pz4 pz4Var49 = new pz4(502, "Bad Gateway");
        b0 = pz4Var49;
        pz4 pz4Var50 = new pz4(503, "Service Unavailable");
        pz4 pz4Var51 = new pz4(504, "Gateway Timeout");
        c0 = pz4Var51;
        List listH = vec.H(pz4Var, pz4Var2, pz4Var3, pz4Var4, pz4Var5, pz4Var6, pz4Var7, pz4Var8, pz4Var9, pz4Var10, pz4Var11, pz4Var12, pz4Var13, pz4Var14, pz4Var15, pz4Var16, pz4Var17, pz4Var18, pz4Var19, pz4Var20, pz4Var21, pz4Var22, pz4Var23, pz4Var24, pz4Var25, pz4Var26, pz4Var27, pz4Var28, pz4Var29, pz4Var30, pz4Var31, pz4Var32, pz4Var33, pz4Var44, pz4Var34, pz4Var35, pz4Var36, pz4Var37, pz4Var38, pz4Var39, pz4Var40, pz4Var41, pz4Var42, pz4Var43, pz4Var45, pz4Var46, pz4Var47, pz4Var48, pz4Var49, pz4Var50, pz4Var51, new pz4(505, "HTTP Version Not Supported"), new pz4(506, "Variant Also Negotiates"), new pz4(507, "Insufficient Storage"));
        int iP0 = ql6.p0(f02.a0(listH, 10));
        if (iP0 < 16) {
            iP0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iP0);
        for (Object obj : listH) {
            linkedHashMap.put(Integer.valueOf(((pz4) obj).D), obj);
        }
    }

    public pz4(int i, String str) {
        str.getClass();
        this.D = i;
        this.E = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        pz4 pz4Var = (pz4) obj;
        pz4Var.getClass();
        return this.D - pz4Var.D;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pz4) && ((pz4) obj).D == this.D;
    }

    public final int hashCode() {
        return Integer.hashCode(this.D);
    }

    public final String toString() {
        return this.D + ' ' + this.E;
    }
}
