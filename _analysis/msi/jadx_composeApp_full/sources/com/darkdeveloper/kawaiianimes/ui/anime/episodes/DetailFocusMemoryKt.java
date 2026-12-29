package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DetailFocusMemory.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemoryKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\n"}, d2 = {"DefaultDetailFocusMemory", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemory;", "getDefaultDetailFocusMemory", "()Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemory;", "clamp", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailNavigation;", "zone", "layout", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailLayout;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDetailFocusMemory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailFocusMemory.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemoryKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class DetailFocusMemoryKt {
    private static final DetailFocusMemory DefaultDetailFocusMemory = new DetailFocusMemory(0, 1);

    public static final DetailFocusMemory getDefaultDetailFocusMemory() {
        return DefaultDetailFocusMemory;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final DetailZone clamp(DetailNavigation $this$clamp, DetailZone zone, DetailLayout layout) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$clamp, "<this>");
        Intrinsics.checkNotNullParameter(layout, "layout");
        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), DetailZone.Hero.class, DetailZone.Toolbar.class, DetailZone.Episodes.class, DetailZone.Section.class).dynamicInvoker().invoke(zone, 0) /* invoke-custom */) {
            case -1:
                return null;
            case 0:
                return DetailZone.Hero.copy(RangesKt.coerceIn(((DetailZone.Hero) zone).getControl(), 0, RangesKt.coerceAtLeast(layout.getHeroControls() - 1, 0)));
            case 1:
                if (layout.getToolbarControls() <= 0) {
                    return new DetailZone.Hero(RangesKt.coerceAtMost(1, RangesKt.coerceAtLeast(layout.getHeroControls() - 1, 0)));
                }
                return DetailZone.Toolbar.copy(RangesKt.coerceIn(((DetailZone.Toolbar) zone).getControl(), 0, layout.getToolbarControls() - 1));
            case 2:
                if (layout.getEpisodeCount() <= 0) {
                    return new DetailZone.Hero(RangesKt.coerceAtMost(1, RangesKt.coerceAtLeast(layout.getHeroControls() - 1, 0)));
                }
                return DetailZone.Episodes.copy(RangesKt.coerceIn(((DetailZone.Episodes) zone).getIndex(), 0, layout.getEpisodeCount() - 1));
            case 3:
                List<Integer> sectionSizes = layout.getSectionSizes();
                int row = ((DetailZone.Section) zone).getRow();
                boolean z = row >= 0 && row < sectionSizes.size();
                int size = (z ? sectionSizes.get(row) : 0).intValue();
                if (size > 0) {
                    return DetailZone.Section.copy$default$4944d5c4((DetailZone.Section) zone, 0, RangesKt.coerceIn(((DetailZone.Section) zone).getIndex(), 0, size - 1), 1);
                }
                return new DetailZone.Hero(RangesKt.coerceAtMost(1, RangesKt.coerceAtLeast(layout.getHeroControls() - 1, 0)));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
