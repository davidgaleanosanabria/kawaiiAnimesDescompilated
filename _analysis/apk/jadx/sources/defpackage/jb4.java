package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jb4 implements hb4 {
    public final int a;

    public jb4(int i) {
        this.a = i;
    }

    @Override // defpackage.hb4
    public final float a() {
        return this.a;
    }

    @Override // defpackage.hb4
    public final String b() {
        return "wght";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jb4) && this.a == ((jb4) obj).a;
    }

    public final int hashCode() {
        return 113071012 + this.a;
    }

    public final String toString() {
        return dl4.h(this.a, "FontVariation.Setting(axisName='wght', value=", ")");
    }
}
