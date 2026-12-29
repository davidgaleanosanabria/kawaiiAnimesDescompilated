package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectEpisodeLanguagesByAnime.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SelectEpisodeLanguagesByAnime.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SelectEpisodeLanguagesByAnime;", "", "number", "", "language", "", "<init>", "(ILjava/lang/String;)V", "getNumber", "()I", "getLanguage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SelectEpisodeLanguagesByAnime {
    private final int number;
    private final String language;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.number;
    }

    private String component2() {
        return this.language;
    }

    private static SelectEpisodeLanguagesByAnime copy(int number, String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        return new SelectEpisodeLanguagesByAnime(number, language);
    }

    public final String toString() {
        return "SelectEpisodeLanguagesByAnime(number=" + this.number + ", language=" + this.language + ")";
    }

    public final int hashCode() {
        return (Integer.hashCode(this.number) * 31) + this.language.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectEpisodeLanguagesByAnime)) {
            return false;
        }
        SelectEpisodeLanguagesByAnime selectEpisodeLanguagesByAnime = (SelectEpisodeLanguagesByAnime) other;
        return this.number == selectEpisodeLanguagesByAnime.number && Intrinsics.areEqual(this.language, selectEpisodeLanguagesByAnime.language);
    }

    public SelectEpisodeLanguagesByAnime(int number, String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        this.number = number;
        this.language = language;
    }

    public final int getNumber() {
        return this.number;
    }

    public final String getLanguage() {
        return this.language;
    }

    private static /* synthetic */ SelectEpisodeLanguagesByAnime copy$default$704ab7df(SelectEpisodeLanguagesByAnime selectEpisodeLanguagesByAnime, int i, String str, int i2) {
        if ((i2 & 1) != 0) {
            i = selectEpisodeLanguagesByAnime.number;
        }
        if ((i2 & 2) != 0) {
            str = selectEpisodeLanguagesByAnime.language;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "language");
        return new SelectEpisodeLanguagesByAnime(i, str2);
    }
}
