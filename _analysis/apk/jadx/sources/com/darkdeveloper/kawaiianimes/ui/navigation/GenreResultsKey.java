package com.darkdeveloper.kawaiianimes.ui.navigation;

import defpackage.dl4;
import defpackage.of9;
import defpackage.qh8;
import defpackage.sf9;
import defpackage.vc5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006%"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/GenreResultsKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "", "genreSlug", "<init>", "(Ljava/lang/String;)V", "", "seen0", "Lsf9;", "serializationConstructorMarker", "(ILjava/lang/String;Lsf9;)V", "self", "Lje2;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "Loab;", "write$Self$KawaiiAnimesKMP_composeApp", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/GenreResultsKey;Lje2;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/darkdeveloper/kawaiianimes/ui/navigation/GenreResultsKey;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGenreSlug", "Companion", "$serializer", "com/darkdeveloper/kawaiianimes/ui/navigation/e", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@of9
public final /* data */ class GenreResultsKey implements AppNavKey {
    public static final int $stable = 0;
    public static final e Companion = new e();
    private final String genreSlug;

    public /* synthetic */ GenreResultsKey(int i, String str, sf9 sf9Var) {
        if (1 == (i & 1)) {
            this.genreSlug = str;
        } else {
            qh8.L(GenreResultsKey$$serializer.INSTANCE.getDescriptor(), i, 1);
            throw null;
        }
    }

    public static /* synthetic */ GenreResultsKey copy$default(GenreResultsKey genreResultsKey, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = genreResultsKey.genreSlug;
        }
        return genreResultsKey.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGenreSlug() {
        return this.genreSlug;
    }

    public final GenreResultsKey copy(String genreSlug) {
        genreSlug.getClass();
        return new GenreResultsKey(genreSlug);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GenreResultsKey) && vc5.c(this.genreSlug, ((GenreResultsKey) other).genreSlug);
    }

    public final String getGenreSlug() {
        return this.genreSlug;
    }

    public int hashCode() {
        return this.genreSlug.hashCode();
    }

    public String toString() {
        return dl4.n("GenreResultsKey(genreSlug=", this.genreSlug, ")");
    }

    public GenreResultsKey(String str) {
        str.getClass();
        this.genreSlug = str;
    }
}
