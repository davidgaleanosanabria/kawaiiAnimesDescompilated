package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class vab extends Exception {
    public final String D;
    public final Integer E;
    public final String F;
    public final String G;
    public final String H;

    public /* synthetic */ vab(String str, Integer num, String str2, String str3, Integer num2, String str4, int i) {
        this(str, uk7.D, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 64) != 0 ? null : str4);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.D;
    }

    public vab(String str, uk7 uk7Var, Integer num, String str2, String str3, String str4) {
        super(str);
        this.D = str;
        this.E = num;
        this.F = str2;
        this.G = str3;
        this.H = str4;
    }
}
