package defpackage;

import androidx.work.impl.Schedulers;
import androidx.work.impl.model.WorkSpec;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hl implements Comparator {
    public final /* synthetic */ byte D;

    public /* synthetic */ hl(byte b) {
        this.D = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.D) {
            case 0:
                return ((Number) ge9.b.invoke(obj, obj2)).intValue();
            case 1:
                return vc5.f(((f98) obj2).a ? 1 : 0, ((f98) obj).a ? 1 : 0);
            case 2:
                return Integer.bitCount(((Integer) obj2).intValue()) - Integer.bitCount(((Integer) obj).intValue());
            case 3:
                return Integer.compare(((wb4) obj2).k, ((wb4) obj).k);
            case 4:
                return Integer.compare(((vn1) obj2).b, ((vn1) obj).b);
            case 5:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 6:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 7:
                String name = ((File) obj).getName();
                byte b = qn2.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 8:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() != -1 ? -1 : 0;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 9:
                return Integer.compare(((yx2) ((List) obj).get(0)).I, ((yx2) ((List) obj2).get(0)).I);
            case 10:
                List list = (List) obj;
                List list2 = (List) obj2;
                byte b2 = 13;
                byte b3 = 14;
                return s62.f(fy2.c((fy2) Collections.max(list, new hl(b2)), (fy2) Collections.max(list2, new hl(b2)))).a(list.size(), list2.size()).b((fy2) Collections.max(list, new hl(b3)), (fy2) Collections.max(list2, new hl(b3)), new hl(b3)).e();
            case 11:
                return ((xx2) Collections.max((List) obj)).compareTo((xx2) Collections.max((List) obj2));
            case 12:
                return ((cy2) ((List) obj).get(0)).compareTo((cy2) ((List) obj2).get(0));
            case 13:
                return fy2.c((fy2) obj, (fy2) obj2);
            case 14:
                fy2 fy2Var = (fy2) obj;
                fy2 fy2Var2 = (fy2) obj2;
                boolean z = fy2Var.H;
                int i = fy2Var.M;
                rl7 rl7VarA = (z && fy2Var.K) ? gy2.k : gy2.k.a();
                fy2Var.I.getClass();
                u62 u62VarB = u62.a.c(fy2Var.b0, fy2Var2.b0).b(Integer.valueOf(fy2Var.N), Integer.valueOf(fy2Var2.N), rl7VarA);
                if (fy2Var.X && fy2Var.Z) {
                    u62VarB = u62VarB.a(fy2Var.a0, fy2Var2.a0);
                }
                return u62VarB.c(fy2Var.Y, fy2Var2.Y).b(Integer.valueOf(i), Integer.valueOf(fy2Var2.M), rl7VarA).e();
            case 15:
                return Long.compare(((kb3) obj).c, ((kb3) obj2).c);
            case 16:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    byte b4 = bArr[i2];
                    byte b5 = bArr2[i2];
                    if (b4 != b5) {
                        return b4 - b5;
                    }
                }
                return 0;
            case 17:
                return vc5.f(((od5) obj).b, ((od5) obj2).b);
            case 18:
                return ((vp4) obj).a.compareTo(((vp4) obj2).a);
            case 19:
                return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
            case 20:
                ha5 ha5Var = (ha5) obj;
                ha5 ha5Var2 = (ha5) obj2;
                return (ha5Var.E - ha5Var.D) - (ha5Var2.E - ha5Var2.D);
            case 21:
                hz5 hz5Var = (hz5) obj;
                hz5 hz5Var2 = (hz5) obj2;
                float f = hz5Var.l0.p.h0;
                float f2 = hz5Var2.l0.p.h0;
                return f == f2 ? vc5.f(hz5Var.w(), hz5Var2.w()) : Float.compare(f, f2);
            case 22:
                return vc5.f(((v36) obj).getIndex(), ((v36) obj2).getIndex());
            case 23:
                return Schedulers.lambda$getRepresentativeJobsPrioritizedWorkToSchedule$2((WorkSpec) obj, (WorkSpec) obj2);
            case 24:
                return ((Number) ge9.b.invoke(obj, obj2)).intValue();
            case 25:
                return ((yt0) ((nm2) obj)).a.compareTo(((yt0) ((nm2) obj2)).a);
            case 26:
                return ((ft9) obj).a - ((ft9) obj2).a;
            case 27:
                return Float.compare(((ft9) obj).c, ((ft9) obj2).c);
            case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                return Integer.compare(((krb) obj).a.b, ((krb) obj2).a.b);
            default:
                return Long.compare(((jrb) obj).b, ((jrb) obj2).b);
        }
    }
}
