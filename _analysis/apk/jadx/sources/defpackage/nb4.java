package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nb4 {
    public final /* synthetic */ byte a;
    public List b;
    public boolean c;

    public nb4(ArrayList arrayList, boolean z) {
        this.a = (byte) 2;
        if (arrayList.isEmpty()) {
            this.b = Collections.EMPTY_LIST;
        } else {
            this.b = Collections.unmodifiableList(new ArrayList(arrayList));
        }
        this.c = z;
    }

    public static nb4 a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("routes");
        if (parcelableArrayList != null) {
            for (int i = 0; i < parcelableArrayList.size(); i++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                arrayList.add(bundle2 != null ? new fq6(bundle2, null, Collections.EMPTY_LIST) : null);
            }
        }
        return new nb4(arrayList, bundle.getBoolean("supportsDynamicGroupRoute", false));
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder("MediaRouteProviderDescriptor{ routes=");
                List list = this.b;
                sb.append(Arrays.toString(list.toArray()));
                sb.append(", isValid=");
                int size = list.size();
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    fq6 fq6Var = (fq6) list.get(i);
                    if (fq6Var == null || !fq6Var.e()) {
                        return ll7.p(" }", sb, z);
                    }
                }
                z = true;
                return ll7.p(" }", sb, z);
            default:
                return super.toString();
        }
    }

    public nb4(List list, boolean z) {
        this.a = (byte) 1;
        this.b = list;
        this.c = z;
    }

    public nb4(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                break;
            default:
                this.c = true;
                this.b = Collections.singletonList(null);
                break;
        }
    }

    public nb4(ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = false;
        this.b = arrayList;
    }
}
