/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u00a8\u0006\u000f"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TV", "MOVIE", "OVA", "ONA", "SPECIAL", "UNKNOWN", "Companion", "KawaiiAnimesKMP:composeApp"})
public final class AnimeType
extends Enum<AnimeType> {
    public static final Companion Companion;
    private final String value;
    public static final /* enum */ AnimeType TV;
    public static final /* enum */ AnimeType MOVIE;
    public static final /* enum */ AnimeType OVA;
    public static final /* enum */ AnimeType ONA;
    public static final /* enum */ AnimeType SPECIAL;
    public static final /* enum */ AnimeType UNKNOWN;
    private static final /* synthetic */ AnimeType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private AnimeType(String value) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.value = var3_3;
    }

    public final String getValue() {
        return this.value;
    }

    public static AnimeType[] values() {
        return (AnimeType[])$VALUES.clone();
    }

    public static AnimeType valueOf(String value) {
        String string2;
        return Enum.valueOf(AnimeType.class, string2);
    }

    public static EnumEntries<AnimeType> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AnimeType[] $values() {
        AnimeType[] animeTypeArray = new AnimeType[6];
        AnimeType[] animeTypeArray2 = animeTypeArray;
        animeTypeArray[0] = TV;
        animeTypeArray2[1] = MOVIE;
        animeTypeArray2[2] = OVA;
        animeTypeArray2[3] = ONA;
        animeTypeArray2[4] = SPECIAL;
        animeTypeArray2[5] = UNKNOWN;
        return animeTypeArray2;
    }

    static {
        TV = new AnimeType("TV");
        MOVIE = new AnimeType("Movie");
        OVA = new AnimeType("OVA");
        ONA = new AnimeType("ONA");
        SPECIAL = new AnimeType("Special");
        UNKNOWN = new AnimeType("Unknown");
        AnimeType[] animeTypeArray = new AnimeType[6];
        AnimeType[] animeTypeArray2 = animeTypeArray;
        animeTypeArray[0] = TV;
        animeTypeArray2[1] = MOVIE;
        animeTypeArray2[2] = OVA;
        animeTypeArray2[3] = ONA;
        animeTypeArray2[4] = SPECIAL;
        animeTypeArray2[5] = UNKNOWN;
        $VALUES = animeTypeArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])animeTypeArray2);
        Companion = new Companion(0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType$Companion;", "", "<init>", "()V", "fromString", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "value", "", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nAnime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Anime.kt\ncom/darkdeveloper/kawaiianimes/domain/model/AnimeType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        public static AnimeType fromString(String value) {
            AnimeType animeType;
            Object v0;
            block2: {
                Intrinsics.checkNotNullParameter((Object)value, (String)"value");
                Object object = (Iterable)AnimeType.getEntries();
                object = object.iterator();
                while (object.hasNext()) {
                    Object e = object.next();
                    AnimeType animeType2 = (AnimeType)((Object)e);
                    if (!StringsKt.equals((String)animeType2.getValue(), (String)value, (boolean)true)) continue;
                    v0 = e;
                    break block2;
                }
                v0 = null;
            }
            if ((animeType = (AnimeType)v0) == null) {
                animeType = UNKNOWN;
            }
            return animeType;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

