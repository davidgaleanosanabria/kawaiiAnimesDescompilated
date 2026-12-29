package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ee5 implements Iterator {
    public static final ee5 D;
    public static final /* synthetic */ ee5[] E;

    static {
        ee5 ee5Var = new ee5("INSTANCE", 0);
        D = ee5Var;
        E = new ee5[]{ee5Var};
    }

    public static ee5 valueOf(String str) {
        return (ee5) Enum.valueOf(ee5.class, str);
    }

    public static ee5[] values() {
        return (ee5[]) E.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        i6c.y("no calls to next() since the last call to remove()", false);
    }
}
