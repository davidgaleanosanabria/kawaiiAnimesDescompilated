package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public enum p45 {
    E("definedByJavaScript"),
    F("unspecified"),
    G("loaded"),
    H("beginToRender"),
    I("onePixel"),
    J("viewable"),
    K("audible"),
    L("other");

    public final String D;

    p45(String str) {
        this.D = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.D;
    }
}
