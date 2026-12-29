package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class t15 {
    public static final p58 c = new p58("|S||P|");
    public static final p58 d = new p58("|S|id");
    public static final String[] e = {"*", "FCM", "GCM", ""};
    public final te5 a;
    public final String b;

    /* JADX WARN: Code duplicated, block: B:12:0x0043  */
    public t15(v14 v14Var) {
        v14Var.a();
        this.a = new te5(v14Var.a, "com.google.android.gms.appid");
        v14Var.a();
        i24 i24Var = v14Var.c;
        String str = i24Var.e;
        if (str == null) {
            v14Var.a();
            str = i24Var.b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length == 4) {
                    str = strArrSplit[1];
                    if (str.isEmpty()) {
                        str = null;
                    }
                } else {
                    str = null;
                }
            }
        }
        this.b = str;
    }
}
