package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ona {
    public Integer a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;

    static {
        String str = iib.a;
    }

    public ona() {
        i9 i9Var = i9.c;
    }

    public final long a(int i, int i2) {
        g9 g9VarA = i9.c.a(i);
        if (g9VarA.a != -1) {
            return g9VarA.e[i2];
        }
        return -9223372036854775807L;
    }

    public final int b(long j) {
        g9 g9VarA;
        int i;
        i9 i9Var = i9.c;
        long j2 = this.d;
        int i2 = i9Var.a;
        if (j != Long.MIN_VALUE && (j2 == -9223372036854775807L || j < j2)) {
            int i3 = 0;
            while (i3 < i2) {
                i9Var.a(i3).getClass();
                i9Var.a(i3).getClass();
                if (0 > j && ((i = (g9VarA = i9Var.a(i3)).a) == -1 || g9VarA.a(-1) < i)) {
                    break;
                }
                i3++;
            }
            if (i3 < i2) {
                if (j2 != -9223372036854775807L) {
                    i9Var.a(i3).getClass();
                    if (0 <= j2) {
                    }
                }
                return i3;
            }
        }
        return -1;
    }

    public final int c(long j) {
        i9 i9Var = i9.c;
        int i = i9Var.a;
        int i2 = i - 1;
        if (i2 == i - 1) {
            i9Var.a(i2).getClass();
        }
        while (i2 >= 0 && j != Long.MIN_VALUE) {
            i9Var.a(i2).getClass();
            if (j >= 0) {
                break;
            }
            i2--;
        }
        if (i2 >= 0) {
            g9 g9VarA = i9Var.a(i2);
            int i3 = g9VarA.a;
            if (i3 != -1) {
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = g9VarA.d[i4];
                    if (i5 != 0 && i5 != 1) {
                    }
                }
            }
            return i2;
        }
        return -1;
    }

    public final long d(int i) {
        i9.c.a(i).getClass();
        return 0L;
    }

    public final int e(int i) {
        return i9.c.a(i).a(-1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !ona.class.equals(obj.getClass())) {
            return false;
        }
        ona onaVar = (ona) obj;
        if (!Objects.equals(this.a, onaVar.a) || !Objects.equals(this.b, onaVar.b) || this.c != onaVar.c || this.d != onaVar.d || this.e != onaVar.e || this.f != onaVar.f) {
            return false;
        }
        i9 i9Var = i9.c;
        return i9Var.equals(i9Var);
    }

    public final boolean f(int i) {
        i9 i9Var = i9.c;
        int i2 = i9Var.a;
        if (i != i2 - 1 || i != i2 - 1) {
            return false;
        }
        i9Var.a(i).getClass();
        return false;
    }

    public final boolean g(int i) {
        i9.c.a(i).getClass();
        return false;
    }

    public final void h(Integer num, Object obj, int i, long j, long j2, boolean z) {
        i9 i9Var = i9.c;
        this.a = num;
        this.b = obj;
        this.c = i;
        this.d = j;
        this.e = j2;
        this.f = z;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (217 + (num == null ? 0 : num.hashCode())) * 31;
        Object obj = this.b;
        int iHashCode2 = (((iHashCode + (obj != null ? obj.hashCode() : 0)) * 31) + this.c) * 31;
        long j = this.d;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        return i9.c.hashCode() + ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31);
    }
}
