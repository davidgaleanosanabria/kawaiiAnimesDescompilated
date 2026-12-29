package defpackage;

import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftWindow;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yt1 {
    public final ChristmasGiftWindow a;
    public final ChristmasGiftWindow b;

    public yt1(ChristmasGiftWindow christmasGiftWindow, ChristmasGiftWindow christmasGiftWindow2, int i) {
        christmasGiftWindow = (i & 1) != 0 ? null : christmasGiftWindow;
        christmasGiftWindow2 = (i & 2) != 0 ? null : christmasGiftWindow2;
        this.a = christmasGiftWindow;
        this.b = christmasGiftWindow2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt1)) {
            return false;
        }
        yt1 yt1Var = (yt1) obj;
        return vc5.c(this.a, yt1Var.a) && vc5.c(this.b, yt1Var.b);
    }

    public final int hashCode() {
        ChristmasGiftWindow christmasGiftWindow = this.a;
        int iHashCode = (christmasGiftWindow == null ? 0 : christmasGiftWindow.hashCode()) * 31;
        ChristmasGiftWindow christmasGiftWindow2 = this.b;
        return iHashCode + (christmasGiftWindow2 != null ? christmasGiftWindow2.hashCode() : 0);
    }

    public final String toString() {
        return "ChristmasGiftStatus(active=" + this.a + ", upcoming=" + this.b + ")";
    }
}
