package defpackage;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class l2 extends g2 implements SortedSet {
    public final /* synthetic */ w07 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(w07 w07Var, SortedMap sortedMap) {
        super(w07Var, sortedMap);
        this.F = w07Var;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return e().comparator();
    }

    public SortedMap e() {
        return (SortedMap) this.D;
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return e().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new l2(this.F, e().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return e().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new l2(this.F, e().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new l2(this.F, e().tailMap(obj));
    }
}
