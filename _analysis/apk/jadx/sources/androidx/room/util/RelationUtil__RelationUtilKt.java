package androidx.room.util;

import defpackage.di6;
import defpackage.vd4;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a[\u0010\n\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aE\u0010\r\u001a\u00020\b\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"", "K", "V", "", "map", "", "isRelationCollection", "Lkotlin/Function1;", "Loab;", "fetchBlock", "recursiveFetchMap", "(Ljava/util/Map;ZLvd4;)V", "Ldi6;", "recursiveFetchLongSparseArray", "(Ldi6;ZLvd4;)V", "", "MAX_BIND_PARAMETER_CNT", "I", "room-runtime_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/room/util/RelationUtil")
final /* synthetic */ class RelationUtil__RelationUtilKt {
    public static final <V> void recursiveFetchLongSparseArray(di6 di6Var, boolean z, vd4 vd4Var) {
        di6Var.getClass();
        vd4Var.getClass();
        di6 di6Var2 = new di6(999);
        int iF = di6Var.f();
        int i = 0;
        int i2 = 0;
        while (i < iF) {
            if (z) {
                di6Var2.d(di6Var.g(i), di6Var.c(i));
            } else {
                di6Var2.d(null, di6Var.c(i));
            }
            i++;
            i2++;
            if (i2 == 999) {
                vd4Var.invoke(di6Var2);
                if (!z) {
                    int iF2 = di6Var2.f();
                    for (int i3 = 0; i3 < iF2; i3++) {
                        di6Var.d(di6Var2.g(i3), di6Var2.c(i3));
                    }
                }
                di6Var2.a();
                i2 = 0;
            }
        }
        if (i2 > 0) {
            vd4Var.invoke(di6Var2);
            if (z) {
                return;
            }
            int iF3 = di6Var2.f();
            for (int i4 = 0; i4 < iF3; i4++) {
                di6Var.d(di6Var2.g(i4), di6Var2.c(i4));
            }
        }
    }

    public static final <K, V> void recursiveFetchMap(Map<K, V> map, boolean z, vd4 vd4Var) {
        int i;
        map.getClass();
        vd4Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<K> it = map.keySet().iterator();
        loop0: while (true) {
            i = 0;
            do {
                if (!it.hasNext()) {
                    break loop0;
                }
                K next = it.next();
                if (z) {
                    linkedHashMap.put(next, map.get(next));
                } else {
                    linkedHashMap.put(next, null);
                }
                i++;
            } while (i != 999);
            vd4Var.invoke(linkedHashMap);
            if (!z) {
                map.putAll(linkedHashMap);
            }
            linkedHashMap.clear();
        }
        if (i > 0) {
            vd4Var.invoke(linkedHashMap);
            if (z) {
                return;
            }
            map.putAll(linkedHashMap);
        }
    }
}
