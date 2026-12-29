package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wxa {
    public final String a;
    public final short b;
    public final List c;
    public final byte[] d;

    /* JADX WARN: Multi-variable type inference failed */
    public wxa(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        this.a = str;
        this.b = i2;
        this.c = arrayList == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList);
        this.d = bArr;
    }

    public final int a() {
        short s = this.b;
        if (s != 2) {
            return s != 3 ? 0 : 512;
        }
        return 2048;
    }
}
