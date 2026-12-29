package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum ma {
    E("html"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("native"),
    F("javascript");

    public final String D;

    ma(String str) {
        this.D = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.D;
    }
}
