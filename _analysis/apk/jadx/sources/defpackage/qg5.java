package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qg5 {
    private final boolean allowComments;
    private final boolean allowSpecialFloatingPointValues;
    private final boolean allowStructuredMapKeys;
    private final boolean allowTrailingComma;
    private final String classDiscriminator;
    private wv1 classDiscriminatorMode;
    private final boolean coerceInputValues;
    private final boolean decodeEnumsCaseInsensitive;
    private final boolean encodeDefaults;
    private boolean exceptionsWithDebugInfo;
    private final boolean explicitNulls;
    private final boolean ignoreUnknownKeys;
    private final boolean isLenient;
    private final int maxNestingDepth;
    private final wh5 namingStrategy;
    private final boolean prettyPrint;
    private final String prettyPrintIndent;
    private final boolean useAlternativeNames;
    private final boolean useArrayPolymorphism;

    public /* synthetic */ qg5(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, boolean z7, boolean z8, String str2, boolean z9, boolean z10, wh5 wh5Var, boolean z11, boolean z12, boolean z13, wv1 wv1Var, boolean z14, int i, int i2, fu2 fu2Var) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? false : z3, (i2 & 8) != 0 ? false : z4, (i2 & 16) != 0 ? false : z5, (i2 & 32) != 0 ? true : z6, (i2 & 64) != 0 ? "    " : str, (i2 & 128) != 0 ? false : z7, (i2 & 256) != 0 ? false : z8, (i2 & 512) != 0 ? "type" : str2, (i2 & 1024) != 0 ? false : z9, (i2 & 2048) != 0 ? true : z10, (i2 & 4096) != 0 ? null : wh5Var, (i2 & 8192) != 0 ? false : z11, (i2 & c91.BATCH_SIZE) != 0 ? false : z12, (i2 & 32768) != 0 ? false : z13, (i2 & 65536) != 0 ? wv1.POLYMORPHIC : wv1Var, (i2 & 131072) != 0 ? true : z14, (i2 & 262144) != 0 ? 400 : i);
    }

    public final boolean getAllowComments() {
        return this.allowComments;
    }

    public final boolean getAllowSpecialFloatingPointValues() {
        return this.allowSpecialFloatingPointValues;
    }

    public final boolean getAllowStructuredMapKeys() {
        return this.allowStructuredMapKeys;
    }

    public final boolean getAllowTrailingComma() {
        return this.allowTrailingComma;
    }

    public final String getClassDiscriminator() {
        return this.classDiscriminator;
    }

    public final wv1 getClassDiscriminatorMode() {
        return this.classDiscriminatorMode;
    }

    public final boolean getCoerceInputValues() {
        return this.coerceInputValues;
    }

    public final boolean getDecodeEnumsCaseInsensitive() {
        return this.decodeEnumsCaseInsensitive;
    }

    public final boolean getEncodeDefaults() {
        return this.encodeDefaults;
    }

    public final boolean getExceptionsWithDebugInfo() {
        return this.exceptionsWithDebugInfo;
    }

    public final boolean getExplicitNulls() {
        return this.explicitNulls;
    }

    public final boolean getIgnoreUnknownKeys() {
        return this.ignoreUnknownKeys;
    }

    public final int getMaxNestingDepth() {
        return this.maxNestingDepth;
    }

    public final wh5 getNamingStrategy() {
        return this.namingStrategy;
    }

    public final boolean getPrettyPrint() {
        return this.prettyPrint;
    }

    public final String getPrettyPrintIndent() {
        return this.prettyPrintIndent;
    }

    public final boolean getUseAlternativeNames() {
        return this.useAlternativeNames;
    }

    public final boolean getUseArrayPolymorphism() {
        return this.useArrayPolymorphism;
    }

    public final boolean isLenient() {
        return this.isLenient;
    }

    @z03
    public final /* synthetic */ void setClassDiscriminatorMode(wv1 wv1Var) {
        wv1Var.getClass();
        this.classDiscriminatorMode = wv1Var;
    }

    @z03
    public final /* synthetic */ void setExceptionsWithDebugInfo(boolean z) {
        this.exceptionsWithDebugInfo = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("JsonConfiguration(encodeDefaults=");
        sb.append(this.encodeDefaults);
        sb.append(", ignoreUnknownKeys=");
        sb.append(this.ignoreUnknownKeys);
        sb.append(", isLenient=");
        sb.append(this.isLenient);
        sb.append(", allowStructuredMapKeys=");
        sb.append(this.allowStructuredMapKeys);
        sb.append(", prettyPrint=");
        sb.append(this.prettyPrint);
        sb.append(", explicitNulls=");
        sb.append(this.explicitNulls);
        sb.append(", prettyPrintIndent='");
        sb.append(this.prettyPrintIndent);
        sb.append("', coerceInputValues=");
        sb.append(this.coerceInputValues);
        sb.append(", useArrayPolymorphism=");
        sb.append(this.useArrayPolymorphism);
        sb.append(", classDiscriminator='");
        sb.append(this.classDiscriminator);
        sb.append("', allowSpecialFloatingPointValues=");
        sb.append(this.allowSpecialFloatingPointValues);
        sb.append(", useAlternativeNames=");
        sb.append(this.useAlternativeNames);
        sb.append(", namingStrategy=");
        sb.append(this.namingStrategy);
        sb.append(", decodeEnumsCaseInsensitive=");
        sb.append(this.decodeEnumsCaseInsensitive);
        sb.append(", allowTrailingComma=");
        sb.append(this.allowTrailingComma);
        sb.append(", allowComments=");
        sb.append(this.allowComments);
        sb.append(", classDiscriminatorMode=");
        sb.append(this.classDiscriminatorMode);
        sb.append(", exceptionsWithDebugInfo=");
        sb.append(this.exceptionsWithDebugInfo);
        sb.append(", maxNestingDepth=");
        return dl4.q(sb, this.maxNestingDepth, ')');
    }

    public qg5(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, boolean z7, boolean z8, String str2, boolean z9, boolean z10, wh5 wh5Var, boolean z11, boolean z12, boolean z13, wv1 wv1Var, boolean z14, int i) {
        str.getClass();
        str2.getClass();
        wv1Var.getClass();
        this.encodeDefaults = z;
        this.ignoreUnknownKeys = z2;
        this.isLenient = z3;
        this.allowStructuredMapKeys = z4;
        this.prettyPrint = z5;
        this.explicitNulls = z6;
        this.prettyPrintIndent = str;
        this.coerceInputValues = z7;
        this.useArrayPolymorphism = z8;
        this.classDiscriminator = str2;
        this.allowSpecialFloatingPointValues = z9;
        this.useAlternativeNames = z10;
        this.namingStrategy = wh5Var;
        this.decodeEnumsCaseInsensitive = z11;
        this.allowTrailingComma = z12;
        this.allowComments = z13;
        this.classDiscriminatorMode = wv1Var;
        this.exceptionsWithDebugInfo = z14;
        this.maxNestingDepth = i;
    }

    public qg5() {
        this(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, false, 0, 524287, null);
    }

    public static /* synthetic */ void getClassDiscriminatorMode$annotations() {
    }

    public static /* synthetic */ void getExceptionsWithDebugInfo$annotations() {
    }

    public static /* synthetic */ void getMaxNestingDepth$annotations() {
    }
}
