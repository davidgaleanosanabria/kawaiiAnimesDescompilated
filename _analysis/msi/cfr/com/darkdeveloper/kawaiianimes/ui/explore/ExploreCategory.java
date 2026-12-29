/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.explore;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0011\u001a\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "", "id", "", "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDisplayName", "EN_EMISION", "ANIMES", "MOVIES", "LATINOS", "CASTELLANOS", "MOST_VIEWED", "POPULARS", "tabCategory", "getTabCategory", "()Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "Companion", "KawaiiAnimesKMP:composeApp"})
public final class ExploreCategory
extends Enum<ExploreCategory> {
    public static final Companion Companion;
    private final String id;
    private final String displayName;
    private static final List<ExploreCategory> tabs;
    public static final /* enum */ ExploreCategory EN_EMISION;
    public static final /* enum */ ExploreCategory ANIMES;
    public static final /* enum */ ExploreCategory MOVIES;
    public static final /* enum */ ExploreCategory LATINOS;
    public static final /* enum */ ExploreCategory CASTELLANOS;
    public static final /* enum */ ExploreCategory MOST_VIEWED;
    public static final /* enum */ ExploreCategory POPULARS;
    private static final /* synthetic */ ExploreCategory[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private ExploreCategory(String id, String displayName) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.id = var3_3;
        this.displayName = displayName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final ExploreCategory getTabCategory() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: 
            case 2: {
                return ANIMES;
            }
        }
        return this;
    }

    public static ExploreCategory[] values() {
        return (ExploreCategory[])$VALUES.clone();
    }

    public static ExploreCategory valueOf(String value) {
        String string2;
        return Enum.valueOf(ExploreCategory.class, string2);
    }

    public static EnumEntries<ExploreCategory> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ExploreCategory[] $values() {
        ExploreCategory[] exploreCategoryArray = new ExploreCategory[7];
        ExploreCategory[] exploreCategoryArray2 = exploreCategoryArray;
        exploreCategoryArray[0] = EN_EMISION;
        exploreCategoryArray2[1] = ANIMES;
        exploreCategoryArray2[2] = MOVIES;
        exploreCategoryArray2[3] = LATINOS;
        exploreCategoryArray2[4] = CASTELLANOS;
        exploreCategoryArray2[5] = MOST_VIEWED;
        exploreCategoryArray2[6] = POPULARS;
        return exploreCategoryArray2;
    }

    static {
        EN_EMISION = new ExploreCategory("en_emision", "En Emisi\u00f3n");
        ANIMES = new ExploreCategory("animes", "Animes");
        MOVIES = new ExploreCategory("movies", "Pel\u00edculas");
        LATINOS = new ExploreCategory("latinos", "Latinos");
        CASTELLANOS = new ExploreCategory("castellanos", "Castellano");
        MOST_VIEWED = new ExploreCategory("most_viewed", "M\u00e1s Vistos");
        POPULARS = new ExploreCategory("populars", "Populares");
        ExploreCategory[] exploreCategoryArray = new ExploreCategory[7];
        ExploreCategory[] exploreCategoryArray2 = exploreCategoryArray;
        exploreCategoryArray[0] = EN_EMISION;
        exploreCategoryArray2[1] = ANIMES;
        exploreCategoryArray2[2] = MOVIES;
        exploreCategoryArray2[3] = LATINOS;
        exploreCategoryArray2[4] = CASTELLANOS;
        exploreCategoryArray2[5] = MOST_VIEWED;
        exploreCategoryArray2[6] = POPULARS;
        $VALUES = exploreCategoryArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])exploreCategoryArray2);
        Companion = new Companion(0);
        ExploreCategory[] exploreCategoryArray3 = new ExploreCategory[5];
        exploreCategoryArray2 = exploreCategoryArray3;
        exploreCategoryArray3[0] = EN_EMISION;
        exploreCategoryArray2[1] = ANIMES;
        exploreCategoryArray2[2] = MOVIES;
        exploreCategoryArray2[3] = LATINOS;
        exploreCategoryArray2[4] = CASTELLANOS;
        tabs = CollectionsKt.listOf((Object[])exploreCategoryArray2);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory$Companion;", "", "<init>", "()V", "tabs", "", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "getTabs", "()Ljava/util/List;", "fromId", "id", "", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nExploreViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n296#2,2:130\n*S KotlinDebug\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory$Companion\n*L\n46#1:130,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        public static List<ExploreCategory> getTabs() {
            return tabs;
        }

        /*
         * WARNING - void declaration
         */
        public static ExploreCategory fromId(String id) {
            ExploreCategory exploreCategory;
            Object v0;
            block2: {
                Intrinsics.checkNotNullParameter((Object)id, (String)"id");
                Object object = (Iterable)ExploreCategory.getEntries();
                object = object.iterator();
                while (object.hasNext()) {
                    void var2_2;
                    Object element$iv = object.next();
                    ExploreCategory exploreCategory2 = (ExploreCategory)((Object)element$iv);
                    if (!Intrinsics.areEqual((Object)exploreCategory2.getId(), (Object)id)) continue;
                    v0 = var2_2;
                    break block2;
                }
                v0 = null;
            }
            if ((exploreCategory = (ExploreCategory)v0) == null) {
                exploreCategory = EN_EMISION;
            }
            return exploreCategory;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ExploreCategory.values().length];
            try {
                nArray[ExploreCategory.MOST_VIEWED.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ExploreCategory.POPULARS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

