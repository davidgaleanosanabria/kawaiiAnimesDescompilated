package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ke3 implements Comparable {
    public final float D;

    public static int a(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return 0;
        }
        return Float.compare(f, f2);
    }

    public static final boolean b(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public static String c(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return a(this.D, ((ke3) obj).D);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ke3) {
            return Float.compare(this.D, ((ke3) obj).D) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.D);
    }

    public final String toString() {
        return c(this.D);
    }
}
