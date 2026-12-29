package defpackage;

import android.text.TextUtils;
import com.unity3d.ads.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wb4 {
    public final int A;
    public final float B;
    public final int C;
    public final boolean D;
    public final float E;
    public final byte[] F;
    public final int G;
    public final m02 H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public int U;
    public final String a;
    public final String b;
    public final g45 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final dv6 m;
    public final String n;
    public final String o;
    public final String p;
    public final int q;
    public final int r;
    public final List s;
    public final zh3 t;
    public final long u;
    public final boolean v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    static {
        new wb4(new vb4());
        String str = iib.a;
    }

    public wb4(vb4 vb4Var) {
        boolean z;
        String str;
        this.a = vb4Var.a;
        String strN = iib.N(vb4Var.d);
        this.d = strN;
        if (vb4Var.c.isEmpty() && vb4Var.b != null) {
            this.c = g45.B(new gx5(strN, vb4Var.b));
            this.b = vb4Var.b;
        } else if (vb4Var.c.isEmpty() || vb4Var.b != null) {
            if (!vb4Var.c.isEmpty() || vb4Var.b != null) {
                int i = 0;
                while (true) {
                    if (i >= vb4Var.c.size()) {
                        z = false;
                        break;
                    } else {
                        if (((gx5) vb4Var.c.get(i)).b.equals(vb4Var.b)) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
            } else {
                z = true;
                break;
            }
            i6c.z(z);
            this.c = vb4Var.c;
            this.b = vb4Var.b;
        } else {
            g45 g45Var = vb4Var.c;
            this.c = g45Var;
            Iterator it = g45Var.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = ((gx5) g45Var.get(0)).b;
                    break;
                }
                gx5 gx5Var = (gx5) it.next();
                if (TextUtils.equals(gx5Var.a, strN)) {
                    str = gx5Var.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = vb4Var.e;
        i6c.y("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", vb4Var.h == 0 || (vb4Var.f & 32768) != 0);
        this.f = vb4Var.f;
        this.g = vb4Var.g;
        this.h = vb4Var.h;
        int i2 = vb4Var.i;
        this.i = i2;
        int i3 = vb4Var.j;
        this.j = i3;
        this.k = i3 != -1 ? i3 : i2;
        this.l = vb4Var.k;
        this.m = vb4Var.l;
        this.n = vb4Var.m;
        this.o = vb4Var.n;
        this.p = vb4Var.o;
        this.q = vb4Var.p;
        this.r = vb4Var.q;
        List list = vb4Var.r;
        this.s = list == null ? Collections.EMPTY_LIST : list;
        zh3 zh3Var = vb4Var.s;
        this.t = zh3Var;
        this.u = vb4Var.t;
        this.v = vb4Var.u;
        this.w = vb4Var.v;
        this.x = vb4Var.w;
        this.y = vb4Var.x;
        this.z = vb4Var.y;
        this.A = vb4Var.z;
        this.B = vb4Var.A;
        int i4 = vb4Var.B;
        this.C = i4 == -1 ? 0 : i4;
        this.D = vb4Var.C;
        float f = vb4Var.D;
        this.E = f == -1.0f ? 1.0f : f;
        this.F = vb4Var.E;
        this.G = vb4Var.F;
        this.H = vb4Var.G;
        this.I = vb4Var.H;
        int i5 = vb4Var.I;
        this.J = i5;
        int i6 = vb4Var.J;
        this.K = i6;
        if (i5 != -1 && i6 != -1) {
            if (!(Integer.bitCount(i6) == i5)) {
                fi3.n(w57.s("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i5), Integer.valueOf(i6)));
                throw null;
            }
        }
        this.L = vb4Var.K;
        this.M = vb4Var.L;
        int i7 = vb4Var.M;
        this.N = i7 == -1 ? 0 : i7;
        int i8 = vb4Var.N;
        this.O = i8 != -1 ? i8 : 0;
        this.P = vb4Var.O;
        this.Q = vb4Var.P;
        this.R = vb4Var.Q;
        this.S = vb4Var.R;
        int i9 = vb4Var.S;
        if (i9 != 0 || zh3Var == null) {
            this.T = i9;
        } else {
            this.T = 1;
        }
    }

    public static String c(wb4 wb4Var) {
        float f;
        int i;
        String str;
        String strP;
        String str2;
        if (wb4Var == null) {
            return s1.NULL;
        }
        int i2 = wb4Var.e;
        g45 g45Var = wb4Var.c;
        String str3 = wb4Var.d;
        int i3 = wb4Var.L;
        int i4 = wb4Var.K;
        int i5 = wb4Var.J;
        int i6 = wb4Var.I;
        int i7 = wb4Var.C;
        float f2 = wb4Var.B;
        int i8 = wb4Var.y;
        m02 m02Var = wb4Var.H;
        float f3 = wb4Var.E;
        int i9 = wb4Var.A;
        int i10 = wb4Var.z;
        int i11 = wb4Var.x;
        int i12 = wb4Var.w;
        zh3 zh3Var = wb4Var.t;
        String str4 = wb4Var.l;
        float f4 = wb4Var.g;
        int i13 = wb4Var.k;
        String str5 = wb4Var.n;
        String str6 = wb4Var.o;
        int i14 = wb4Var.f;
        ge geVar = new ge(String.valueOf(s1.COMMA));
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(wb4Var.a);
        sb.append(", mimeType=");
        sb.append(wb4Var.p);
        if (str6 != null) {
            sb.append(", container=");
            sb.append(str6);
        }
        if (str5 != null) {
            sb.append(", primaryGroupId=");
            sb.append(str5);
        }
        if (i13 != -1) {
            sb.append(", bitrate=");
            sb.append(i13);
        }
        float f5 = -1.0f;
        if (f4 != -1.0f) {
            sb.append(", selectionPriority=");
            sb.append(f4);
        }
        if (str4 != null) {
            sb.append(", codecs=");
            sb.append(str4);
        }
        if (zh3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < zh3Var.G) {
                UUID uuid = zh3Var.D[i15].E;
                if (uuid.equals(be1.b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(be1.c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(be1.e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(be1.d)) {
                    linkedHashSet.add("widevine");
                } else {
                    if (uuid.equals(be1.a)) {
                        linkedHashSet.add("universal");
                    } else {
                        linkedHashSet.add("unknown (" + uuid + ")");
                    }
                    i15++;
                    f5 = f5;
                }
                i15++;
                f5 = f5;
            }
            f = f5;
            sb.append(", drm=[");
            geVar.a(sb, linkedHashSet.iterator());
            sb.append(s1.END_LIST);
        } else {
            f = -1.0f;
        }
        if (i12 != -1 && i11 != -1) {
            sb.append(", res=");
            sb.append(i12);
            sb.append("x");
            sb.append(i11);
        }
        if (i10 != -1 && i9 != -1) {
            sb.append(", decRes=");
            sb.append(i10);
            sb.append("x");
            sb.append(i9);
        }
        double d = f3;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d) {
            Double.isNaN(d);
            sb.append(", par=");
            Object[] objArr = {Float.valueOf(f3)};
            String str7 = iib.a;
            sb.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (m02Var != null) {
            int i16 = m02Var.f;
            int i17 = m02Var.e;
            if ((i17 != -1 && i16 != -1) || m02Var.d()) {
                sb.append(", color=");
                if (m02Var.d()) {
                    String strB = m02.b(m02Var.a);
                    String strA = m02.a(m02Var.b);
                    String strC = m02.c(m02Var.c);
                    String str8 = iib.a;
                    Locale locale = Locale.US;
                    strP = dl4.p(strB, "/", strA, "/", strC);
                } else {
                    strP = "NA/NA/NA";
                }
                if (i17 == -1 || i16 == -1) {
                    str2 = "NA/NA";
                } else {
                    str2 = i17 + "/" + i16;
                }
                sb.append(strP + "/" + str2);
            }
        }
        if (i8 != -1) {
            sb.append(", pixelFormat=");
            sb.append(i8);
        }
        if (f2 != f) {
            sb.append(", fps=");
            sb.append(f2);
        }
        if (i7 != 0) {
            sb.append(", rotation=");
            sb.append(i7);
        }
        if (wb4Var.D) {
            sb.append(", mirrorHorizontal");
        }
        if (i6 != -1) {
            sb.append(", maxSubLayers=");
            sb.append(i6);
        }
        if (i5 != -1) {
            sb.append(", channels=");
            sb.append(i5);
        }
        if (i4 != -1) {
            sb.append(", channel_mask=");
            sb.append(i4);
        }
        if (i3 != -1) {
            sb.append(", sample_rate=");
            sb.append(i3);
        }
        if (str3 != null) {
            sb.append(", language=");
            sb.append(str3);
        }
        if (!g45Var.isEmpty()) {
            sb.append(", labels=[");
            geVar.a(sb, ck1.f0(g45Var, new ba1((byte) 6)).iterator());
            sb.append("]");
        }
        if (i2 != 0) {
            sb.append(", selectionFlags=[");
            String str9 = iib.a;
            ArrayList arrayList = new ArrayList();
            if ((i2 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i2 & 1) != 0) {
                arrayList.add(BuildConfig.FLAVOR);
            }
            if ((i2 & 2) != 0) {
                arrayList.add("forced");
            }
            geVar.a(sb, arrayList.iterator());
            sb.append("]");
        }
        if (i14 != 0) {
            sb.append(", roleFlags=[");
            String str10 = iib.a;
            ArrayList arrayList2 = new ArrayList();
            if ((i14 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i14 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i14 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i14 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i14 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i14 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i14 & 64) != 0) {
                arrayList2.add("caption");
            }
            i = i14;
            if ((i & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i & c91.BATCH_SIZE) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            geVar.a(sb, arrayList2.iterator());
            sb.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            sb.append(", auxiliaryTrackType=");
            int i18 = wb4Var.h;
            String str11 = iib.a;
            if (i18 == 0) {
                str = "undefined";
            } else if (i18 == 1) {
                str = "original";
            } else if (i18 == 2) {
                str = "depth-linear";
            } else if (i18 == 3) {
                str = "depth-inverse";
            } else {
                if (i18 != 4) {
                    fi3.n("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public final vb4 a() {
        vb4 vb4Var = new vb4();
        vb4Var.a = this.a;
        vb4Var.b = this.b;
        vb4Var.c = this.c;
        vb4Var.d = this.d;
        vb4Var.e = this.e;
        vb4Var.f = this.f;
        vb4Var.g = this.g;
        vb4Var.i = this.i;
        vb4Var.j = this.j;
        vb4Var.k = this.l;
        vb4Var.l = this.m;
        vb4Var.m = this.n;
        vb4Var.n = this.o;
        vb4Var.o = this.p;
        vb4Var.p = this.q;
        vb4Var.q = this.r;
        vb4Var.r = this.s;
        vb4Var.s = this.t;
        vb4Var.t = this.u;
        vb4Var.u = this.v;
        vb4Var.v = this.w;
        vb4Var.w = this.x;
        vb4Var.x = this.y;
        vb4Var.y = this.z;
        vb4Var.z = this.A;
        vb4Var.A = this.B;
        vb4Var.B = this.C;
        vb4Var.C = this.D;
        vb4Var.D = this.E;
        vb4Var.E = this.F;
        vb4Var.F = this.G;
        vb4Var.G = this.H;
        vb4Var.H = this.I;
        vb4Var.I = this.J;
        vb4Var.J = this.K;
        vb4Var.K = this.L;
        vb4Var.L = this.M;
        vb4Var.M = this.N;
        vb4Var.N = this.O;
        vb4Var.O = this.P;
        vb4Var.P = this.Q;
        vb4Var.Q = this.R;
        vb4Var.R = this.S;
        vb4Var.S = this.T;
        return vb4Var;
    }

    public final boolean b(wb4 wb4Var) {
        List list = this.s;
        if (list.size() != wb4Var.s.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) wb4Var.s.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final wb4 d(wb4 wb4Var) {
        String str;
        g45 g45Var;
        String str2;
        int i;
        float f;
        if (this == wb4Var) {
            return this;
        }
        int iH = tv6.h(this.p);
        String str3 = wb4Var.a;
        float f2 = wb4Var.g;
        int i2 = wb4Var.R;
        int i3 = wb4Var.S;
        String str4 = wb4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        g45 g45Var2 = (!wb4Var.c.isEmpty() ? wb4Var : this).c;
        if ((iH != 3 && iH != 1) || (str = wb4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = wb4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = wb4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String strU = iib.u(iH, wb4Var.l);
            if (iib.X(strU).length == 1) {
                str5 = strU;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = wb4Var.n;
        }
        dv6 dv6VarB = wb4Var.m;
        dv6 dv6Var = this.m;
        if (dv6Var != null) {
            dv6VarB = dv6Var.b(dv6VarB);
        }
        float f3 = this.B;
        if (f3 == -1.0f) {
            g45Var = g45Var2;
            if (iH == 2) {
                f3 = wb4Var.B;
            }
        } else {
            g45Var = g45Var2;
        }
        int i6 = this.e | wb4Var.e;
        int i7 = this.f | wb4Var.f;
        zh3 zh3Var = wb4Var.t;
        ArrayList arrayList = new ArrayList();
        if (zh3Var != null) {
            String str7 = zh3Var.F;
            yh3[] yh3VarArr = zh3Var.D;
            int length = yh3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                yh3 yh3Var = yh3VarArr[i9];
                int i10 = length;
                if (yh3Var.H != null) {
                    arrayList.add(yh3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        zh3 zh3Var2 = this.t;
        if (zh3Var2 != null) {
            if (str2 == null) {
                str2 = zh3Var2.F;
            }
            int size = arrayList.size();
            yh3[] yh3VarArr2 = zh3Var2.D;
            String str8 = str2;
            int length2 = yh3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                yh3 yh3Var2 = yh3VarArr2[i12];
                int i13 = length2;
                if (yh3Var2.H != null) {
                    UUID uuid = yh3Var2.E;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            i = size;
                            arrayList.add(yh3Var2);
                            break;
                        }
                        i = size;
                        if (((yh3) arrayList.get(i14)).E.equals(uuid)) {
                            break;
                        }
                        i14++;
                        size = i;
                    }
                } else {
                    i = size;
                    f = f3;
                }
                i11 = i12 + 1;
                length2 = i13;
                f3 = f;
                size = i;
            }
            str2 = str8;
        }
        float f4 = f3;
        zh3 zh3Var3 = arrayList.isEmpty() ? null : new zh3(str2, false, (yh3[]) arrayList.toArray(new yh3[0]));
        vb4 vb4VarA = a();
        vb4VarA.a = str3;
        vb4VarA.b = str4;
        vb4VarA.c = g45.x(g45Var);
        vb4VarA.d = str;
        vb4VarA.e = i6;
        vb4VarA.f = i7;
        vb4VarA.g = f2;
        vb4VarA.i = i4;
        vb4VarA.j = i5;
        vb4VarA.k = str5;
        vb4VarA.l = dv6VarB;
        vb4VarA.m = str6;
        vb4VarA.s = zh3Var3;
        vb4VarA.a(f4);
        vb4VarA.Q = i2;
        vb4VarA.R = i3;
        return new wb4(vb4VarA);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || wb4.class != obj.getClass()) {
            return false;
        }
        wb4 wb4Var = (wb4) obj;
        int i2 = this.U;
        return (i2 == 0 || (i = wb4Var.U) == 0 || i2 == i) && this.e == wb4Var.e && this.f == wb4Var.f && this.h == wb4Var.h && this.i == wb4Var.i && this.j == wb4Var.j && this.q == wb4Var.q && this.u == wb4Var.u && this.w == wb4Var.w && this.x == wb4Var.x && this.y == wb4Var.y && this.z == wb4Var.z && this.A == wb4Var.A && this.C == wb4Var.C && this.D == wb4Var.D && this.G == wb4Var.G && this.I == wb4Var.I && this.J == wb4Var.J && this.K == wb4Var.K && this.L == wb4Var.L && this.M == wb4Var.M && this.N == wb4Var.N && this.O == wb4Var.O && this.P == wb4Var.P && this.R == wb4Var.R && this.S == wb4Var.S && this.T == wb4Var.T && Float.compare(this.B, wb4Var.B) == 0 && Float.compare(this.g, wb4Var.g) == 0 && Float.compare(this.E, wb4Var.E) == 0 && Objects.equals(this.a, wb4Var.a) && Objects.equals(this.b, wb4Var.b) && this.c.equals(wb4Var.c) && Objects.equals(this.l, wb4Var.l) && Objects.equals(this.n, wb4Var.n) && Objects.equals(this.o, wb4Var.o) && Objects.equals(this.p, wb4Var.p) && Objects.equals(this.d, wb4Var.d) && Arrays.equals(this.F, wb4Var.F) && Objects.equals(this.m, wb4Var.m) && Objects.equals(this.H, wb4Var.H) && Objects.equals(this.t, wb4Var.t) && b(wb4Var);
    }

    public final int hashCode() {
        int i = this.U;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.d;
        int iFloatToIntBits = (((((((Float.floatToIntBits(this.g) + ((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 31)) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31;
        String str4 = this.l;
        int iHashCode3 = (iFloatToIntBits + (str4 == null ? 0 : str4.hashCode())) * 31;
        dv6 dv6Var = this.m;
        int iHashCode4 = (iHashCode3 + (dv6Var == null ? 0 : dv6Var.hashCode())) * 961;
        String str5 = this.n;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.o;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.p;
        int iFloatToIntBits2 = ((((((((((((((((((((((((Float.floatToIntBits(this.E) + ((((((Float.floatToIntBits(this.B) + ((((((((((((((((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.q) * 31) + ((int) this.u)) * 31) + this.w) * 31) + this.x) * 31) + this.y) * 31) + this.z) * 31) + this.A) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31)) * 31) + this.G) * 31) + this.I) * 31) + this.J) * 31) + this.K) * 31) + this.L) * 31) + this.M) * 31) + this.N) * 31) + this.O) * 31) + this.P) * 31) + this.R) * 31) + this.S) * 31) + this.T;
        this.U = iFloatToIntBits2;
        return iFloatToIntBits2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.o);
        sb.append(", ");
        sb.append(this.p);
        sb.append(", ");
        sb.append(this.l);
        sb.append(", ");
        sb.append(this.k);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.w);
        sb.append(", ");
        sb.append(this.x);
        sb.append(", ");
        sb.append(this.B);
        sb.append(", ");
        sb.append(this.H);
        sb.append("], [");
        sb.append(this.J);
        sb.append(", ");
        sb.append(this.K);
        sb.append(", ");
        return rz1.l(sb, this.L, "])");
    }
}
