package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jg5 implements l4a {
    public static final a Default = new a(null);
    private final h33 _schemaCache;
    private final qg5 configuration;
    private final eg9 serializersModule;

    private jg5(qg5 qg5Var, eg9 eg9Var) {
        this.configuration = qg5Var;
        this.serializersModule = eg9Var;
        this._schemaCache = new h33();
    }

    public final <T> T decodeFromJsonElement(o33 o33Var, zg5 zg5Var) {
        o33Var.getClass();
        zg5Var.getClass();
        return (T) ywa.readJson$default(this, zg5Var, o33Var, null, 8, null);
    }

    @Override // defpackage.l4a
    public final <T> T decodeFromString(o33 o33Var, String str) {
        o33Var.getClass();
        str.getClass();
        p4a p4aVarStringJsonLexer = q4a.StringJsonLexer(this, str);
        T t = (T) new r3a(this, q76.OBJ, p4aVarStringJsonLexer, o33Var.getDescriptor(), null).decodeSerializableValue(o33Var);
        p4aVarStringJsonLexer.expectEof();
        return t;
    }

    public final <T> zg5 encodeToJsonElement(yf9 yf9Var, T t) {
        yf9Var.getClass();
        return zwa.writeJson(this, t, yf9Var);
    }

    @Override // defpackage.l4a
    public final <T> String encodeToString(yf9 yf9Var, T t) {
        yf9Var.getClass();
        s4a s4aVar = new s4a();
        try {
            ki5.encodeByWriter(this, s4aVar, yf9Var, t);
            return s4aVar.toString();
        } finally {
            s4aVar.release();
        }
    }

    public final qg5 getConfiguration() {
        return this.configuration;
    }

    @Override // defpackage.l4a
    public eg9 getSerializersModule() {
        return this.serializersModule;
    }

    public final h33 get_schemaCache$org_jetbrains_kotlinx_kotlinx_serialization_json() {
        return this._schemaCache;
    }

    public final zg5 parseToJsonElement(String str) {
        str.getClass();
        return (zg5) decodeFromString(dh5.INSTANCE, str);
    }

    public /* synthetic */ jg5(qg5 qg5Var, eg9 eg9Var, fu2 fu2Var) {
        this(qg5Var, eg9Var);
    }

    public final <T> String encodeToString(T t) {
        getSerializersModule();
        vc5.a0();
        throw null;
    }

    public final <T> T decodeFromString(String str) {
        str.getClass();
        getSerializersModule();
        vc5.a0();
        throw null;
    }

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    public static final class a extends jg5 {
        private a() {
            super(new qg5(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, false, 0, 524287, null), hg9.a, null);
        }

        public /* synthetic */ a(fu2 fu2Var) {
            this();
        }
    }

    @z03
    public static /* synthetic */ void get_schemaCache$org_jetbrains_kotlinx_kotlinx_serialization_json$annotations() {
    }
}
