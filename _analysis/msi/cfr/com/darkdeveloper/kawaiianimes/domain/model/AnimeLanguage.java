/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.ui.graphics.ColorKt
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u00020\b\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "", "code", "", "displayName", "flagEmoji", "shortName", "primaryColor", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getCode", "()Ljava/lang/String;", "getDisplayName", "getFlagEmoji", "getShortName", "getPrimaryColor-0d7_KjU", "()J", "J", "SUBTITULADO", "LATINO", "CASTELLANO", "Companion", "KawaiiAnimesKMP:composeApp"})
public final class AnimeLanguage
extends Enum<AnimeLanguage> {
    public static final Companion Companion;
    private final String code;
    private final String displayName;
    private final String flagEmoji;
    private final String shortName;
    private final long primaryColor;
    public static final /* enum */ AnimeLanguage SUBTITULADO;
    public static final /* enum */ AnimeLanguage LATINO;
    public static final /* enum */ AnimeLanguage CASTELLANO;
    private static final /* synthetic */ AnimeLanguage[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private AnimeLanguage(String code, String displayName, String flagEmoji, String shortName, long primaryColor) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.code = var3_3;
        this.displayName = displayName;
        this.flagEmoji = flagEmoji;
        this.shortName = shortName;
        this.primaryColor = primaryColor;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getFlagEmoji() {
        return this.flagEmoji;
    }

    public final String getShortName() {
        return this.shortName;
    }

    public final long getPrimaryColor-0d7_KjU() {
        return this.primaryColor;
    }

    public static AnimeLanguage[] values() {
        return (AnimeLanguage[])$VALUES.clone();
    }

    public static AnimeLanguage valueOf(String value) {
        String string2;
        return Enum.valueOf(AnimeLanguage.class, string2);
    }

    public static EnumEntries<AnimeLanguage> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AnimeLanguage[] $values() {
        AnimeLanguage[] animeLanguageArray = new AnimeLanguage[3];
        AnimeLanguage[] animeLanguageArray2 = animeLanguageArray;
        animeLanguageArray[0] = SUBTITULADO;
        animeLanguageArray2[1] = LATINO;
        animeLanguageArray2[2] = CASTELLANO;
        return animeLanguageArray2;
    }

    static {
        SUBTITULADO = new AnimeLanguage("0", "Subtitulado", "\ud83c\uddef\ud83c\uddf5", "SUB", ColorKt.Color((long)4280391411L));
        LATINO = new AnimeLanguage("1", "Latino", "\ud83c\uddf2\ud83c\uddfd", "LAT", ColorKt.Color((long)4283215696L));
        CASTELLANO = new AnimeLanguage("2", "Castellano", "\ud83c\uddea\ud83c\uddf8", "CAST", ColorKt.Color((long)4294940672L));
        AnimeLanguage[] animeLanguageArray = new AnimeLanguage[3];
        AnimeLanguage[] animeLanguageArray2 = animeLanguageArray;
        animeLanguageArray[0] = SUBTITULADO;
        animeLanguageArray2[1] = LATINO;
        animeLanguageArray2[2] = CASTELLANO;
        $VALUES = animeLanguageArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])animeLanguageArray2);
        Companion = new Companion(0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\b\u00a8\u0006\t"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage$Companion;", "", "<init>", "()V", "fromCode", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "code", "", "", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nAnimeLanguage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeLanguage.kt\ncom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        public static AnimeLanguage fromCode(String code) {
            Object v0;
            block1: {
                Intrinsics.checkNotNullParameter((Object)code, (String)"code");
                Object object = (Iterable)AnimeLanguage.getEntries();
                object = object.iterator();
                while (object.hasNext()) {
                    Object e = object.next();
                    AnimeLanguage animeLanguage = (AnimeLanguage)((Object)e);
                    if (!Intrinsics.areEqual((Object)animeLanguage.getCode(), (Object)code)) continue;
                    v0 = e;
                    break block1;
                }
                v0 = null;
            }
            return v0;
        }

        private static AnimeLanguage fromCode(int code) {
            Object v0;
            block1: {
                Object object = (Iterable)AnimeLanguage.getEntries();
                object = object.iterator();
                while (object.hasNext()) {
                    Object e = object.next();
                    AnimeLanguage animeLanguage = (AnimeLanguage)((Object)e);
                    if (!Intrinsics.areEqual((Object)animeLanguage.getCode(), (Object)String.valueOf(code))) continue;
                    v0 = e;
                    break block1;
                }
                v0 = null;
            }
            return v0;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

