package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class uac implements Iterator {
    public final /* synthetic */ byte D;
    public int E = 0;
    public final /* synthetic */ zac F;

    public /* synthetic */ uac(zac zacVar, byte b) {
        this.D = b;
        this.F = zacVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.D;
        zac zacVar = this.F;
        switch (b) {
            case 0:
                return this.E < zacVar.D.length();
            default:
                return this.E < zacVar.D.length();
        }
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        byte b = this.D;
        zac zacVar = this.F;
        switch (b) {
            case 0:
                String str = zacVar.D;
                int i = this.E;
                if (i < str.length()) {
                    this.E = i + 1;
                    return new zac(String.valueOf(i));
                }
                l24.f();
                return null;
            default:
                String str2 = zacVar.D;
                int i2 = this.E;
                if (i2 < str2.length()) {
                    this.E = i2 + 1;
                    return new zac(String.valueOf(str2.charAt(i2)));
                }
                l24.f();
                return null;
        }
    }
}
