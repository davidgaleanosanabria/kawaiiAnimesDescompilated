package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class q63 implements s63 {
    public final int a;

    public static void a(int i) {
        if (i > 0) {
            return;
        }
        fi3.j("px must be > 0.");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q63) {
            return this.a == ((q63) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return dl4.h(this.a, "Pixels(px=", ")");
    }
}
