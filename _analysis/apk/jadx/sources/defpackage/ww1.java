package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ww1 extends df4 implements vd4 {
    public static final ww1 D = new ww1(1, File.class, "isFile", "isFile()Z", 0);

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        File file = (File) obj;
        file.getClass();
        return Boolean.valueOf(file.isFile());
    }
}
