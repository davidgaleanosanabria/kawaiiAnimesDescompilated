package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class br6 {
    public final long a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof br6) && this.a == ((br6) obj).a;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), 0, Boolean.FALSE, null);
    }
}
