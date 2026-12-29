/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailLayout;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailMove;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailZone;
import java.lang.runtime.SwitchBootstraps;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ \u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J \u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J \u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0017\u001a\u00020\u0018X\u0086T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailNavigation;", "", "<init>", "()V", "next", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "zone", "move", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailMove;", "layout", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailLayout;", "fromHero", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Hero;", "belowHero", "fromToolbar", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Toolbar;", "fromEpisodes", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Episodes;", "fromSection", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Section;", "below", "skipEpisodes", "", "PLAY_CONTROL", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDetailNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailNavigation.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailNavigation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1#2:95\n296#3,2:96\n296#3,2:98\n363#3,7:100\n*S KotlinDebug\n*F\n+ 1 DetailNavigation.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailNavigation\n*L\n72#1:96,2\n80#1:98,2\n88#1:100,7\n*E\n"})
public final class DetailNavigation {
    public static final DetailNavigation INSTANCE = new DetailNavigation();
    private static int PLAY_CONTROL = 1;
    @JvmField
    private static int $stable;

    private DetailNavigation() {
    }

    /*
     * Unable to fully structure code
     */
    public final DetailZone next(DetailZone zone, DetailMove move, DetailLayout layout) {
        Intrinsics.checkNotNullParameter((Object)zone, (String)"zone");
        Intrinsics.checkNotNullParameter((Object)move, (String)"move");
        Intrinsics.checkNotNullParameter((Object)layout, (String)"layout");
        block0 : switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{DetailZone.Hero.class, DetailZone.Toolbar.class, DetailZone.Episodes.class, DetailZone.Section.class}, (Object)zone, 0)) {
            case 0: {
                var4_5 = layout;
                layout = move;
                move = (DetailZone.Hero)zone;
                zone = this;
                switch (WhenMappings.$EnumSwitchMapping$0[layout.ordinal()]) {
                    case 1: {
                        v0 = DetailZone.Hero.copy(RangesKt.coerceAtLeast((int)(move.getControl() - 1), (int)0));
                        break block0;
                    }
                    case 2: {
                        v0 = DetailZone.Hero.copy(RangesKt.coerceAtMost((int)(move.getControl() + 1), (int)RangesKt.coerceAtLeast((int)(var4_5.getHeroControls() - 1), (int)0)));
                        break block0;
                    }
                    case 3: {
                        v0 = (DetailZone)move;
                        break block0;
                    }
                    case 4: {
                        var6_11 = var4_5;
                        var5_14 = zone;
                        v1 = var6_11.getToolbarControls() > 0 && var6_11.getEpisodeCount() > 0 ? (DetailZone)new DetailZone.Toolbar(0) : DetailNavigation.below(var6_11, false);
                        if (v1 != null) break;
                        v0 = (DetailZone)move;
                        break block0;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return v1;
            }
            case 1: {
                var4_6 = layout;
                layout = move;
                move = (DetailZone.Toolbar)zone;
                zone = this;
                switch (WhenMappings.$EnumSwitchMapping$0[layout.ordinal()]) {
                    case 1: {
                        v0 = DetailZone.Toolbar.copy(RangesKt.coerceAtLeast((int)(move.getControl() - 1), (int)0));
                        break block0;
                    }
                    case 2: {
                        v0 = DetailZone.Toolbar.copy(RangesKt.coerceAtMost((int)(move.getControl() + 1), (int)RangesKt.coerceAtLeast((int)(var4_6.getToolbarControls() - 1), (int)0)));
                        break block0;
                    }
                    case 3: {
                        v0 = new DetailZone.Hero(RangesKt.coerceAtMost((int)1, (int)RangesKt.coerceAtLeast((int)(var4_6.getHeroControls() - 1), (int)0)));
                        break block0;
                    }
                    case 4: {
                        if (var4_6.getEpisodeCount() > 0) {
                            v0 = new DetailZone.Episodes(0);
                            break block0;
                        }
                        v2 = DetailNavigation.below(var4_6, true);
                        if (v2 != null) break;
                        v0 = (DetailZone)move;
                        break block0;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return v2;
            }
            case 2: {
                var4_7 = layout;
                layout = move;
                move = (DetailZone.Episodes)zone;
                zone = this;
                var5_15 = RangesKt.coerceAtLeast((int)var4_7.getEpisodeColumns(), (int)1);
                var6_12 = move.getIndex();
                switch (WhenMappings.$EnumSwitchMapping$0[layout.ordinal()]) {
                    case 1: {
                        v0 = (DetailZone)(var6_12 % var5_15 == 0 ? move : DetailZone.Episodes.copy(var6_12 - 1));
                        break block0;
                    }
                    case 2: {
                        v0 = (DetailZone)(var6_12 % var5_15 == var5_15 - 1 || var6_12 + 1 >= var4_7.getEpisodeCount() ? move : DetailZone.Episodes.copy(var6_12 + 1));
                        break block0;
                    }
                    case 3: {
                        if (var6_12 >= var5_15) {
                            v0 = DetailZone.Episodes.copy(var6_12 - var5_15);
                            break block0;
                        }
                        if (var4_7.getToolbarControls() > 0) {
                            v0 = new DetailZone.Toolbar(0);
                            break block0;
                        }
                        v0 = new DetailZone.Hero(RangesKt.coerceAtMost((int)1, (int)RangesKt.coerceAtLeast((int)(var4_7.getHeroControls() - 1), (int)0)));
                        break block0;
                    }
                    case 4: {
                        if (var6_12 + var5_15 < var4_7.getEpisodeCount()) {
                            v0 = DetailZone.Episodes.copy(var6_12 + var5_15);
                            break block0;
                        }
                        if (var6_12 / var5_15 < (var4_7.getEpisodeCount() - 1) / var5_15) {
                            v0 = DetailZone.Episodes.copy(var4_7.getEpisodeCount() - 1);
                            break block0;
                        }
                        v3 = DetailNavigation.below(var4_7, true);
                        if (v3 != null) break;
                        v0 = (DetailZone)move;
                        break block0;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return v3;
            }
            case 3: {
                var1_1 = var1_1;
                var6_13 = var3_4.getSectionSizes();
                var4_8 = var1_1.getRow();
                var5_16 = ((Number)((var4_8 >= 0 ? var4_8 < var6_13.size() : false) != false ? var6_13.get(var4_8) : Integer.valueOf(0))).intValue();
                switch (WhenMappings.$EnumSwitchMapping$0[var2_2.ordinal()]) {
                    case 1: {
                        v0 = DetailZone.Section.copy$default$4944d5c4(var1_1, 0, RangesKt.coerceAtLeast((int)(var1_1.getIndex() - 1), (int)0), 1);
                        break block0;
                    }
                    case 2: {
                        v0 = DetailZone.Section.copy$default$4944d5c4(var1_1, 0, RangesKt.coerceAtMost((int)(var1_1.getIndex() + 1), (int)RangesKt.coerceAtLeast((int)(var5_16 - 1), (int)0)), 1);
                        break block0;
                    }
                    case 3: {
                        var2_2 = (Iterable)RangesKt.downTo((int)(var1_1.getRow() - 1), (int)0);
                        var2_2 = var2_2.iterator();
                        while (var2_2.hasNext()) {
                            var4_9 = var2_2.next();
                            var5_16 = ((Number)var4_9).intValue();
                            if (!(((Number)var3_4.getSectionSizes().get(var5_16)).intValue() > 0)) continue;
                            v4 = var4_9;
                            ** GOTO lbl115
                        }
                        v4 = null;
lbl115:
                        // 2 sources

                        var2_2 = v4;
                        if (var2_2 != null) {
                            v0 = new DetailZone.Section(var2_2.intValue(), RangesKt.coerceAtMost((int)var1_1.getIndex(), (int)(((Number)var3_4.getSectionSizes().get(var2_2.intValue())).intValue() - 1)));
                            break block0;
                        }
                        if (var3_4.getEpisodeCount() > 0) {
                            v0 = new DetailZone.Episodes(var3_4.getEpisodeCount() - 1 - (var3_4.getEpisodeCount() - 1) % RangesKt.coerceAtLeast((int)var3_4.getEpisodeColumns(), (int)1));
                            break block0;
                        }
                        v0 = new DetailZone.Hero(RangesKt.coerceAtMost((int)1, (int)RangesKt.coerceAtLeast((int)(var3_4.getHeroControls() - 1), (int)0)));
                        break block0;
                    }
                    case 4: {
                        var2_2 = (Iterable)RangesKt.until((int)(var1_1.getRow() + 1), (int)var3_4.getSectionSizes().size());
                        var2_2 = var2_2.iterator();
                        while (var2_2.hasNext()) {
                            var4_10 = var2_2.next();
                            var5_16 = ((Number)var4_10).intValue();
                            if (!(((Number)var3_4.getSectionSizes().get(var5_16)).intValue() > 0)) continue;
                            v5 = var4_10;
                            ** GOTO lbl134
                        }
                        v5 = null;
lbl134:
                        // 2 sources

                        var2_2 = v5;
                        if (var2_2 != null) {
                            var2_3 = ((Number)var2_2).intValue();
                            v6 = new DetailZone.Section(var2_3, RangesKt.coerceAtMost((int)var1_1.getIndex(), (int)(((Number)var3_4.getSectionSizes().get(var2_3)).intValue() - 1)));
                        } else {
                            v6 = var1_1;
                        }
                        v0 = v6;
                        break block0;
                    }
                }
                throw new NoWhenBranchMatchedException();
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return v0;
    }

    /*
     * WARNING - void declaration
     */
    private final DetailZone fromHero(DetailZone.Hero zone, DetailMove move2, DetailLayout layout) {
        DetailZone detailZone;
        switch (WhenMappings.$EnumSwitchMapping$0[move2.ordinal()]) {
            case 1: {
                return DetailZone.Hero.copy(RangesKt.coerceAtLeast((int)(zone.getControl() - 1), (int)0));
            }
            case 2: {
                return DetailZone.Hero.copy(RangesKt.coerceAtMost((int)(zone.getControl() + 1), (int)RangesKt.coerceAtLeast((int)(layout.getHeroControls() - 1), (int)0)));
            }
            case 3: {
                return zone;
            }
            case 4: {
                void var1_1;
                void var3_3;
                detailZone = this.belowHero((DetailLayout)var3_3);
                if (detailZone != null) break;
                return (DetailZone)var1_1;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return detailZone;
    }

    /*
     * WARNING - void declaration
     */
    private final DetailZone belowHero(DetailLayout layout) {
        void var1_1;
        if (layout.getToolbarControls() > 0 && layout.getEpisodeCount() > 0) {
            return new DetailZone.Toolbar(0);
        }
        return DetailNavigation.below((DetailLayout)var1_1, false);
    }

    /*
     * WARNING - void declaration
     */
    private final DetailZone fromToolbar(DetailZone.Toolbar zone, DetailMove move2, DetailLayout layout) {
        DetailZone detailZone;
        switch (WhenMappings.$EnumSwitchMapping$0[move2.ordinal()]) {
            case 1: {
                return DetailZone.Toolbar.copy(RangesKt.coerceAtLeast((int)(zone.getControl() - 1), (int)0));
            }
            case 2: {
                return DetailZone.Toolbar.copy(RangesKt.coerceAtMost((int)(zone.getControl() + 1), (int)RangesKt.coerceAtLeast((int)(layout.getToolbarControls() - 1), (int)0)));
            }
            case 3: {
                return new DetailZone.Hero(RangesKt.coerceAtMost((int)1, (int)RangesKt.coerceAtLeast((int)(layout.getHeroControls() - 1), (int)0)));
            }
            case 4: {
                void var1_1;
                void var3_3;
                if (layout.getEpisodeCount() > 0) {
                    return new DetailZone.Episodes(0);
                }
                detailZone = DetailNavigation.below((DetailLayout)var3_3, true);
                if (detailZone != null) break;
                return (DetailZone)var1_1;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return detailZone;
    }

    /*
     * WARNING - void declaration
     */
    private final DetailZone fromEpisodes(DetailZone.Episodes zone, DetailMove move2, DetailLayout layout) {
        DetailZone detailZone;
        void var2_2;
        int columns = RangesKt.coerceAtLeast((int)layout.getEpisodeColumns(), (int)1);
        int index = zone.getIndex();
        switch (WhenMappings.$EnumSwitchMapping$0[var2_2.ordinal()]) {
            case 1: {
                return index % columns == 0 ? zone : DetailZone.Episodes.copy(index - 1);
            }
            case 2: {
                return index % columns == columns - 1 || index + 1 >= layout.getEpisodeCount() ? zone : DetailZone.Episodes.copy(index + 1);
            }
            case 3: {
                if (index >= columns) {
                    return DetailZone.Episodes.copy(index - columns);
                }
                if (layout.getToolbarControls() > 0) {
                    return new DetailZone.Toolbar(0);
                }
                return new DetailZone.Hero(RangesKt.coerceAtMost((int)1, (int)RangesKt.coerceAtLeast((int)(layout.getHeroControls() - 1), (int)0)));
            }
            case 4: {
                void var1_1;
                void var3_3;
                if (index + columns < layout.getEpisodeCount()) {
                    return DetailZone.Episodes.copy(index + columns);
                }
                if (index / columns < (layout.getEpisodeCount() - 1) / columns) {
                    return DetailZone.Episodes.copy(layout.getEpisodeCount() - 1);
                }
                detailZone = DetailNavigation.below((DetailLayout)var3_3, true);
                if (detailZone != null) break;
                return (DetailZone)var1_1;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return detailZone;
    }

    /*
     * Unable to fully structure code
     */
    private static DetailZone fromSection(DetailZone.Section zone, DetailMove move, DetailLayout layout) {
        var3_4 = layout.getSectionSizes();
        var4_8 = zone.getRow();
        size = ((Number)((var4_8 >= 0 ? var4_8 < var3_4.size() : false) != false ? var3_4.get(var4_8) : Integer.valueOf(0))).intValue();
        switch (WhenMappings.$EnumSwitchMapping$0[move.ordinal()]) {
            case 1: {
                return DetailZone.Section.copy$default$4944d5c4(zone, 0, RangesKt.coerceAtLeast((int)(zone.getIndex() - 1), (int)0), 1);
            }
            case 2: {
                return DetailZone.Section.copy$default$4944d5c4(zone, 0, RangesKt.coerceAtMost((int)(zone.getIndex() + 1), (int)RangesKt.coerceAtLeast((int)(size - 1), (int)0)), 1);
            }
            case 3: {
                move = (Iterable)RangesKt.downTo((int)(zone.getRow() - 1), (int)0);
                move = move.iterator();
                while (move.hasNext()) {
                    element$iv = move.next();
                    it = ((Number)element$iv).intValue();
                    if (!(((Number)layout.getSectionSizes().get(it)).intValue() > 0)) continue;
                    v0 = element$iv;
                    ** GOTO lbl19
                }
                v0 = null;
lbl19:
                // 2 sources

                previous = v0;
                if (previous != null) {
                    return new DetailZone.Section(previous.intValue(), RangesKt.coerceAtMost((int)zone.getIndex(), (int)(((Number)layout.getSectionSizes().get(previous.intValue())).intValue() - 1)));
                }
                if (layout.getEpisodeCount() > 0) {
                    return new DetailZone.Episodes(layout.getEpisodeCount() - 1 - (layout.getEpisodeCount() - 1) % RangesKt.coerceAtLeast((int)layout.getEpisodeColumns(), (int)1));
                }
                return new DetailZone.Hero(RangesKt.coerceAtMost((int)1, (int)RangesKt.coerceAtLeast((int)(layout.getHeroControls() - 1), (int)0)));
            }
            case 4: {
                previous = (Iterable)RangesKt.until((int)(zone.getRow() + 1), (int)layout.getSectionSizes().size());
                previous = previous.iterator();
                while (previous.hasNext()) {
                    element$iv = previous.next();
                    it = ((Number)element$iv).intValue();
                    if (!(((Number)layout.getSectionSizes().get(it)).intValue() > 0)) continue;
                    v1 = var3_7;
                    ** GOTO lbl35
                }
                v1 = null;
lbl35:
                // 2 sources

                previous = v1;
                if (previous != null) {
                    it = ((Number)previous).intValue();
                    v2 = new DetailZone.Section(it, RangesKt.coerceAtMost((int)zone.getIndex(), (int)(((Number)var2_3.getSectionSizes().get((int)var1_2)).intValue() - 1)));
                } else {
                    v2 = var0;
                }
                return v2;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    private static DetailZone below(DetailLayout layout, boolean skipEpisodes) {
        int n;
        block4: {
            int firstSection;
            if (!skipEpisodes && layout.getEpisodeCount() > 0) {
                return new DetailZone.Episodes(0);
            }
            Iterator $this$indexOfFirst$iv = layout.getSectionSizes();
            int index$iv = 0;
            $this$indexOfFirst$iv = $this$indexOfFirst$iv.iterator();
            while ($this$indexOfFirst$iv.hasNext()) {
                Object e = $this$indexOfFirst$iv.next();
                int n2 = ((Number)e).intValue();
                if (n2 > 0) {
                    n = index$iv;
                    break block4;
                }
                ++index$iv;
            }
            n = firstSection = -1;
        }
        if (n >= 0) {
            void var0_1;
            return new DetailZone.Section((int)var0_1, 0);
        }
        return null;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DetailMove.values().length];
            try {
                nArray[DetailMove.Left.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DetailMove.Right.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DetailMove.Up.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DetailMove.Down.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

