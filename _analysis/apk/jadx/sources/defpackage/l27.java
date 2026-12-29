package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class l27 implements ListIterator, mm5 {
    public final /* synthetic */ byte D;
    public final List E;
    public int F;

    public l27(List list, int i, byte b) {
        this.D = b;
        switch (b) {
            case 1:
                this.E = list;
                this.F = i;
                break;
            default:
                this.E = list;
                this.F = i - 1;
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        byte b = this.D;
        List list = this.E;
        switch (b) {
            case 0:
                int i = this.F + 1;
                this.F = i;
                list.add(i, obj);
                break;
            default:
                list.add(this.F, obj);
                this.F++;
                break;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.D;
        List list = this.E;
        switch (b) {
            case 0:
                return this.F < list.size() - 1;
            default:
                return this.F < list.size();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.D) {
            case 0:
                return this.F >= 0;
            default:
                return this.F > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.D;
        List list = this.E;
        switch (b) {
            case 0:
                int i = this.F + 1;
                this.F = i;
                return list.get(i);
            default:
                int i2 = this.F;
                this.F = i2 + 1;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.D) {
            case 0:
                return this.F + 1;
            default:
                return this.F;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.D;
        List list = this.E;
        switch (b) {
            case 0:
                int i = this.F;
                this.F = i - 1;
                return list.get(i);
            default:
                int i2 = this.F - 1;
                this.F = i2;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.D) {
            case 0:
                return this.F;
            default:
                return this.F - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        byte b = this.D;
        List list = this.E;
        switch (b) {
            case 0:
                list.remove(this.F);
                this.F--;
                break;
            default:
                int i = this.F - 1;
                this.F = i;
                list.remove(i);
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.D;
        List list = this.E;
        switch (b) {
            case 0:
                list.set(this.F, obj);
                break;
            default:
                list.set(this.F, obj);
                break;
        }
    }
}
