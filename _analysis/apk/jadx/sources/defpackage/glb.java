package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class glb {
    public static final glb d = new glb(256, 256, 256);
    public final short a;
    public final short b;
    public final short c;

    /* JADX WARN: Multi-variable type inference failed */
    public glb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof glb)) {
            return false;
        }
        glb glbVar = (glb) obj;
        return this.a == glbVar.a && this.b == glbVar.b && this.c == glbVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + rz1.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        short s = this.b;
        short s2 = this.c;
        short s3 = this.a;
        if (s2 == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append((int) s3);
            sb.append('.');
            sb.append((int) s);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((int) s3);
        sb2.append('.');
        sb2.append((int) s);
        sb2.append('.');
        sb2.append((int) s2);
        return sb2.toString();
    }
}
