package defpackage;

import androidx.room.AmbiguousColumnResolver;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zf implements ie4 {
    public final /* synthetic */ byte D = 1;
    public final /* synthetic */ int E;
    public final /* synthetic */ Serializable F;
    public final /* synthetic */ Object G;

    public /* synthetic */ zf(int i, String str, z17 z17Var) {
        this.E = i;
        this.F = str;
        this.G = z17Var;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        Object obj4 = this.G;
        Object obj5 = this.F;
        switch (b) {
            case 0:
                return AmbiguousColumnResolver.resolve$lambda$16$lambda$7((String[]) obj5, (ArrayList) obj4, this.E, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (List) obj3);
            case 1:
                int iIntValue = ((Integer) obj3).intValue();
                return sya.TvAnimeDetailScreen$lambda$6$2$2$0$3(this.E, (String) obj5, (z17) obj4, (q19) obj, (ae2) obj2, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj3).intValue();
                return o0b.TvDirectoryScreen$lambda$4$0$0((String) obj5, this.E, (x0a) obj4, (p71) obj, (ae2) obj2, iIntValue2);
        }
    }

    public /* synthetic */ zf(String str, int i, x0a x0aVar) {
        this.F = str;
        this.E = i;
        this.G = x0aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zf(String[] strArr, ArrayList arrayList, int i) {
        this.F = strArr;
        this.G = arrayList;
        this.E = i;
    }
}
