package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class k2 extends f2 implements SortedMap {
    public SortedSet H;
    public final /* synthetic */ w07 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(w07 w07Var, SortedMap sortedMap) {
        super(w07Var, sortedMap);
        this.I = w07Var;
    }

    public SortedSet b() {
        return new l2(this.I, d());
    }

    @Override // defpackage.f2, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.H;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetB = b();
        this.H = sortedSetB;
        return sortedSetB;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.F;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new k2(this.I, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new k2(this.I, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new k2(this.I, d().tailMap(obj));
    }
}
