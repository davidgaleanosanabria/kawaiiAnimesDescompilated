/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailFocusMemory;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailLayout;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailNavigation;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailZone;
import java.lang.runtime.SwitchBootstraps;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\n"}, d2={"DefaultDetailFocusMemory", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemory;", "getDefaultDetailFocusMemory", "()Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemory;", "clamp", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailNavigation;", "zone", "layout", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailLayout;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDetailFocusMemory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailFocusMemory.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemoryKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class DetailFocusMemoryKt {
    private static final DetailFocusMemory DefaultDetailFocusMemory = new DetailFocusMemory(0, 1);

    public static final DetailFocusMemory getDefaultDetailFocusMemory() {
        return DefaultDetailFocusMemory;
    }

    /*
     * WARNING - void declaration
     */
    public static final DetailZone clamp(DetailNavigation $this$clamp, DetailZone zone, DetailLayout layout) {
        Intrinsics.checkNotNullParameter((Object)$this$clamp, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)layout, (String)"layout");
        switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{DetailZone.Hero.class, DetailZone.Toolbar.class, DetailZone.Episodes.class, DetailZone.Section.class}, (Object)zone, 0)) {
            case -1: {
                return null;
            }
            case 0: {
                DetailZone.Hero cfr_ignored_0 = (DetailZone.Hero)zone;
                return DetailZone.Hero.copy(RangesKt.coerceIn((int)((DetailZone.Hero)zone).getControl(), (int)0, (int)RangesKt.coerceAtLeast((int)(layout.getHeroControls() - 1), (int)0)));
            }
            case 1: {
                if (layout.getToolbarControls() > 0) {
                    DetailZone.Toolbar cfr_ignored_1 = (DetailZone.Toolbar)zone;
                    return DetailZone.Toolbar.copy(RangesKt.coerceIn((int)((DetailZone.Toolbar)zone).getControl(), (int)0, (int)(layout.getToolbarControls() - 1)));
                }
                return new DetailZone.Hero(RangesKt.coerceAtMost((int)1, (int)RangesKt.coerceAtLeast((int)(layout.getHeroControls() - 1), (int)0)));
            }
            case 2: {
                if (layout.getEpisodeCount() > 0) {
                    DetailZone.Episodes cfr_ignored_2 = (DetailZone.Episodes)zone;
                    return DetailZone.Episodes.copy(RangesKt.coerceIn((int)((DetailZone.Episodes)zone).getIndex(), (int)0, (int)(layout.getEpisodeCount() - 1)));
                }
                return new DetailZone.Hero(RangesKt.coerceAtMost((int)1, (int)RangesKt.coerceAtLeast((int)(layout.getHeroControls() - 1), (int)0)));
            }
            case 3: {
                void var2_3;
                $this$clamp = layout.getSectionSizes();
                int n = ((DetailZone.Section)zone).getRow();
                int size = ((Number)((n >= 0 ? n < $this$clamp.size() : false) ? $this$clamp.get(n) : Integer.valueOf(0))).intValue();
                if (size > 0) {
                    void var0_1;
                    void var1_2;
                    return DetailZone.Section.copy$default$4944d5c4((DetailZone.Section)zone, 0, RangesKt.coerceIn((int)((DetailZone.Section)var1_2).getIndex(), (int)0, (int)(var0_1 - true)), 1);
                }
                return new DetailZone.Hero(RangesKt.coerceAtMost((int)1, (int)RangesKt.coerceAtLeast((int)(var2_3.getHeroControls() - 1), (int)0)));
            }
        }
        throw new NoWhenBranchMatchedException();
    }
}

