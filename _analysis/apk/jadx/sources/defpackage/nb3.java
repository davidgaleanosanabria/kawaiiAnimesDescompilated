package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nb3 {
    public final List a;

    public nb3(List list) {
        this.a = list;
        if (list.isEmpty()) {
            fi3.j("Failed requirement.");
            throw null;
        }
        if (list.size() <= 20) {
            return;
        }
        fi3.j("Failed requirement.");
        throw null;
    }

    public final String a() {
        List list = this.a;
        if (((bp3) e02.s0(list)).b == ((bp3) e02.B0(list)).b) {
            return dl4.g(((bp3) e02.s0(list)).b, "Capítulo ");
        }
        int i = ((bp3) e02.s0(list)).b;
        int i2 = ((bp3) e02.B0(list)).b;
        return rz1.l(dl4.s("Capítulos ", i, "–", i2, " ("), list.size(), ")");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof nb3) && this.a.equals(((nb3) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DownloadEpisodeRange(episodes=" + this.a + ")";
    }
}
