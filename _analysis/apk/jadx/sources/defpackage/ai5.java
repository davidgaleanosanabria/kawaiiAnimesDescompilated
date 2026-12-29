package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ai5 {
    private final Map<String, zg5> content = new LinkedHashMap();

    public final zh5 build() {
        return new zh5(this.content);
    }

    public final zg5 put(String str, zg5 zg5Var) {
        str.getClass();
        zg5Var.getClass();
        return this.content.put(str, zg5Var);
    }
}
