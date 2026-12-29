package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d6c implements Cloneable {
    public final f6c D;
    public f6c E;

    public d6c(f6c f6cVar) {
        this.D = f6cVar;
        if (f6cVar.g()) {
            fi3.j("Default instance must be immutable.");
            throw null;
        }
        this.E = f6cVar.i();
    }

    public static void a(int i, List list) {
        int size = list.size() - i;
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 26);
        sb.append("Element at index ");
        sb.append(size);
        sb.append(" is null.");
        String string = sb.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    public static void b(Iterable iterable, List list) {
        iterable.getClass();
        if (iterable instanceof u6c) {
            List listA = ((u6c) iterable).a();
            if (list != null) {
                rj6.h();
                return;
            }
            list.size();
            Iterator it = listA.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof p5c) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                p5c.s(bArr, 0, bArr.length);
                throw null;
            }
            return;
        }
        if (iterable instanceof e7c) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof g7c) {
                g7c g7cVar = (g7c) list;
                int i = g7cVar.F + size;
                int length = g7cVar.E.length;
                if (i > length) {
                    if (length != 0) {
                        while (length < i) {
                            length = dl4.x(length, 3, 2, 1);
                        }
                        g7cVar.E = Arrays.copyOf(g7cVar.E, length);
                    } else {
                        g7cVar.E = new Object[Math.max(i, 10)];
                    }
                }
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    a(size2, list);
                    throw null;
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj2 = list2.get(i2);
            if (obj2 == null) {
                a(size2, list);
                throw null;
            }
            list.add(obj2);
        }
    }

    public final void c() {
        if (this.E.g()) {
            return;
        }
        f6c f6cVarI = this.D.i();
        f7c.b.a(f6cVarI.getClass()).b(f6cVarI, this.E);
        this.E = f6cVarI;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final d6c clone() {
        d6c d6cVar = (d6c) this.D.s(5);
        boolean zG = this.E.g();
        f6c f6cVar = this.E;
        if (zG) {
            f6cVar.getClass();
            f7c.b.a(f6cVar.getClass()).g(f6cVar);
            f6cVar.h();
            f6cVar = this.E;
        }
        d6cVar.E = f6cVar;
        return d6cVar;
    }

    public final f6c e() {
        boolean zG = this.E.g();
        f6c f6cVar = this.E;
        if (zG) {
            f6cVar.getClass();
            f7c.b.a(f6cVar.getClass()).g(f6cVar);
            f6cVar.h();
            f6cVar = this.E;
        }
        f6cVar.getClass();
        if (f6c.q(f6cVar, true)) {
            return f6cVar;
        }
        throw new m7c();
    }

    public final void f(f6c f6cVar) {
        f6c f6cVar2 = this.D;
        if (f6cVar != null && !f6cVar2.getClass().isInstance(f6cVar)) {
            fi3.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        } else {
            if (f6cVar2.equals(f6cVar)) {
                return;
            }
            c();
            f6c f6cVar3 = this.E;
            f7c.b.a(f6cVar3.getClass()).b(f6cVar3, f6cVar);
        }
    }

    public final void g(byte[] bArr, int i, z5c z5cVar) throws s6c {
        c();
        try {
            f7c.b.a(this.E.getClass()).h(this.E, bArr, 0, i, new yi0(z5cVar));
        } catch (IndexOutOfBoundsException unused) {
            vwb.h("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (s6c e) {
            throw e;
        } catch (IOException e2) {
            l24.o("Reading from byte array should not throw IOException.", e2);
        }
    }
}
