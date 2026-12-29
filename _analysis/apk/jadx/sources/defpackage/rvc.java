package defpackage;

import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rvc implements Function {
    public static final /* synthetic */ rvc a = new rvc();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        String str = null;
        try {
            String str2 = (String) xvc.a.invoke(null, (String) obj, null);
            if (!"".equals(str2)) {
                str = str2;
            }
        } catch (Exception unused) {
        }
        return str != null ? str : "";
    }
}
