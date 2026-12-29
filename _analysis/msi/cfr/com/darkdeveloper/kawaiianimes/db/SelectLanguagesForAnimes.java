/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/SelectLanguagesForAnimes;", "", "anime_id", "", "language", "", "<init>", "(ILjava/lang/String;)V", "getAnime_id", "()I", "getLanguage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SelectLanguagesForAnimes {
    private final int anime_id;
    private final String language;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SelectLanguagesForAnimes(int anime_id, String language) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        this.anime_id = var1_1;
        this.language = var2_2;
    }

    public final int getAnime_id() {
        return this.anime_id;
    }

    public final String getLanguage() {
        return this.language;
    }

    private int component1() {
        return this.anime_id;
    }

    private String component2() {
        return this.language;
    }

    /*
     * WARNING - void declaration
     */
    private static SelectLanguagesForAnimes copy(int anime_id, String language) {
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        return new SelectLanguagesForAnimes(n, (String)var1_1);
    }

    private static /* synthetic */ SelectLanguagesForAnimes copy$default$3395a871(SelectLanguagesForAnimes selectLanguagesForAnimes2, int n, String string2, int n2) {
        if ((n2 & 1) != 0) {
            n = selectLanguagesForAnimes2.anime_id;
        }
        if ((n2 & 2) != 0) {
            string2 = selectLanguagesForAnimes2.language;
        }
        String string3 = string2;
        int n3 = n;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"language");
        return new SelectLanguagesForAnimes(n3, string3);
    }

    public final String toString() {
        return "SelectLanguagesForAnimes(anime_id=" + this.anime_id + ", language=" + this.language + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.anime_id);
        n = n * 31 + this.language.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        SelectLanguagesForAnimes selectLanguagesForAnimes2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectLanguagesForAnimes)) {
            return false;
        }
        selectLanguagesForAnimes2 = selectLanguagesForAnimes2;
        if (this.anime_id != selectLanguagesForAnimes2.anime_id) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.language, (Object)selectLanguagesForAnimes2.language);
    }
}

