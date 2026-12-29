package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public enum wr3 {
    E("No member resolution should be done on captured type, it used only during constraint system resolution"),
    F("Scope for integer literal type (%s)"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Error scope for erased receiver type"),
    G("Scope for abbreviation %s"),
    /* JADX INFO: Fake field, exist only in values array */
    EF4("Scope for stub type %s"),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("A scope for common supertype which is not a normal classifier"),
    H("Scope for error type %s"),
    /* JADX INFO: Fake field, exist only in values array */
    EF7("Scope for unsupported type %s"),
    I("Error scope for class %s with arguments: %s"),
    /* JADX INFO: Fake field, exist only in values array */
    EF109("Error resolution candidate for call %s");

    public final String D;

    wr3(String str) {
        this.D = str;
    }
}
