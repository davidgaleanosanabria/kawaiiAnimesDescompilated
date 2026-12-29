package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cs7 {
    static {
        char c = File.separatorChar;
    }

    public static final yq7 a(String str) {
        return new yq7(new File(str));
    }
}
