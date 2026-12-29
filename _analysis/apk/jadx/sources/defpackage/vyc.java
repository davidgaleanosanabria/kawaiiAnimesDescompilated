package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vyc {
    protected transient int zza;

    public static void b(ArrayList arrayList, List list) {
        int size = arrayList.size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof h2c) {
            h2c h2cVar = (h2c) list;
            int i = h2cVar.F + size;
            int length = h2cVar.E.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = dl4.x(length, 3, 2, 1);
                    }
                    h2cVar.E = Arrays.copyOf(h2cVar.E, length);
                } else {
                    h2cVar.E = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = list.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                int size4 = list.size() - size2;
                StringBuilder sb = new StringBuilder(String.valueOf(size4).length() + 26);
                sb.append("Element at index ");
                sb.append(size4);
                sb.append(" is null.");
                String string = sb.toString();
                int size5 = list.size();
                while (true) {
                    size5--;
                    if (size5 < size2) {
                        l24.r(string);
                        return;
                    }
                    list.remove(size5);
                }
            } else {
                list.add(obj);
            }
        }
    }

    public abstract int a(l2c l2cVar);
}
