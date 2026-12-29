/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "FINISHED", "AIRING", "PAUSED", "Companion", "KawaiiAnimesKMP:composeApp"})
public final class AnimeStatus
extends Enum<AnimeStatus> {
    public static final Companion Companion;
    private final int value;
    public static final /* enum */ AnimeStatus FINISHED;
    public static final /* enum */ AnimeStatus AIRING;
    public static final /* enum */ AnimeStatus PAUSED;
    private static final /* synthetic */ AnimeStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private AnimeStatus(int value) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.value = var3_3;
    }

    public final int getValue() {
        return this.value;
    }

    public static AnimeStatus[] values() {
        return (AnimeStatus[])$VALUES.clone();
    }

    public static AnimeStatus valueOf(String value) {
        String string2;
        return Enum.valueOf(AnimeStatus.class, string2);
    }

    public static EnumEntries<AnimeStatus> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ AnimeStatus[] $values() {
        AnimeStatus[] animeStatusArray = new AnimeStatus[3];
        AnimeStatus[] animeStatusArray2 = animeStatusArray;
        animeStatusArray[0] = FINISHED;
        animeStatusArray2[1] = AIRING;
        animeStatusArray2[2] = PAUSED;
        return animeStatusArray2;
    }

    static {
        FINISHED = new AnimeStatus(0);
        AIRING = new AnimeStatus(1);
        PAUSED = new AnimeStatus(2);
        AnimeStatus[] animeStatusArray = new AnimeStatus[3];
        AnimeStatus[] animeStatusArray2 = animeStatusArray;
        animeStatusArray[0] = FINISHED;
        animeStatusArray2[1] = AIRING;
        animeStatusArray2[2] = PAUSED;
        $VALUES = animeStatusArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])animeStatusArray2);
        Companion = new Companion(0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus$Companion;", "", "<init>", "()V", "fromInt", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "value", "", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nAnime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Anime.kt\ncom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        public static AnimeStatus fromInt(int value) {
            AnimeStatus animeStatus;
            Object v0;
            block2: {
                Object object = (Iterable)AnimeStatus.getEntries();
                object = object.iterator();
                while (object.hasNext()) {
                    Object e = object.next();
                    AnimeStatus animeStatus2 = (AnimeStatus)((Object)e);
                    if (!(animeStatus2.getValue() == value)) continue;
                    v0 = e;
                    break block2;
                }
                v0 = null;
            }
            if ((animeStatus = (AnimeStatus)v0) == null) {
                animeStatus = FINISHED;
            }
            return animeStatus;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

