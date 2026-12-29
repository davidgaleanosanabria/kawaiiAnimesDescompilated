package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DetailNavigation.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailNavigation.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ \u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J \u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J \u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0017\u001a\u00020\u0018X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailNavigation;", "", "<init>", "()V", "next", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "zone", "move", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailMove;", "layout", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailLayout;", "fromHero", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Hero;", "belowHero", "fromToolbar", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Toolbar;", "fromEpisodes", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Episodes;", "fromSection", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Section;", "below", "skipEpisodes", "", "PLAY_CONTROL", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDetailNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailNavigation.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailNavigation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1#2:95\n296#3,2:96\n296#3,2:98\n363#3,7:100\n*S KotlinDebug\n*F\n+ 1 DetailNavigation.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailNavigation\n*L\n72#1:96,2\n80#1:98,2\n88#1:100,7\n*E\n"})
public final class DetailNavigation {
    public static final DetailNavigation INSTANCE = new DetailNavigation();
    private static int PLAY_CONTROL = 1;

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: DetailNavigation.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailNavigation$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DetailMove.values().length];
            try {
                iArr[DetailMove.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetailMove.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DetailMove.Up.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DetailMove.Down.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DetailNavigation() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final DetailZone fromHero(DetailZone.Hero zone, DetailMove move, DetailLayout layout) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[move.ordinal()]) {
            case 1:
                return DetailZone.Hero.copy(RangesKt.coerceAtLeast(zone.getControl() - 1, 0));
            case 2:
                return DetailZone.Hero.copy(RangesKt.coerceAtMost(zone.getControl() + 1, RangesKt.coerceAtLeast(layout.getHeroControls() - 1, 0)));
            case 3:
                return zone;
            case 4:
                DetailZone detailZoneBelowHero = belowHero(layout);
                return detailZoneBelowHero == null ? zone : detailZoneBelowHero;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final DetailZone belowHero(DetailLayout layout) {
        return (layout.getToolbarControls() <= 0 || layout.getEpisodeCount() <= 0) ? below(layout, false) : new DetailZone.Toolbar(0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final DetailZone fromToolbar(DetailZone.Toolbar zone, DetailMove move, DetailLayout layout) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[move.ordinal()]) {
            case 1:
                return DetailZone.Toolbar.copy(RangesKt.coerceAtLeast(zone.getControl() - 1, 0));
            case 2:
                return DetailZone.Toolbar.copy(RangesKt.coerceAtMost(zone.getControl() + 1, RangesKt.coerceAtLeast(layout.getToolbarControls() - 1, 0)));
            case 3:
                return new DetailZone.Hero(RangesKt.coerceAtMost(1, RangesKt.coerceAtLeast(layout.getHeroControls() - 1, 0)));
            case 4:
                if (layout.getEpisodeCount() > 0) {
                    return new DetailZone.Episodes(0);
                }
                DetailZone detailZoneBelow = below(layout, true);
                return detailZoneBelow == null ? zone : detailZoneBelow;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final DetailZone fromEpisodes(DetailZone.Episodes zone, DetailMove move, DetailLayout layout) throws NoWhenBranchMatchedException {
        int columns = RangesKt.coerceAtLeast(layout.getEpisodeColumns(), 1);
        int index = zone.getIndex();
        switch (WhenMappings.$EnumSwitchMapping$0[move.ordinal()]) {
            case 1:
                return index % columns == 0 ? zone : DetailZone.Episodes.copy(index - 1);
            case 2:
                return (index % columns == columns - 1 || index + 1 >= layout.getEpisodeCount()) ? zone : DetailZone.Episodes.copy(index + 1);
            case 3:
                if (index >= columns) {
                    return DetailZone.Episodes.copy(index - columns);
                }
                return layout.getToolbarControls() > 0 ? new DetailZone.Toolbar(0) : new DetailZone.Hero(RangesKt.coerceAtMost(1, RangesKt.coerceAtLeast(layout.getHeroControls() - 1, 0)));
            case 4:
                if (index + columns < layout.getEpisodeCount()) {
                    return DetailZone.Episodes.copy(index + columns);
                }
                if (index / columns < (layout.getEpisodeCount() - 1) / columns) {
                    return DetailZone.Episodes.copy(layout.getEpisodeCount() - 1);
                }
                DetailZone detailZoneBelow = below(layout, true);
                return detailZoneBelow == null ? zone : detailZoneBelow;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static DetailZone fromSection(DetailZone.Section zone, DetailMove move, DetailLayout layout) throws NoWhenBranchMatchedException {
        Object obj;
        DetailZone.Section section;
        Object obj2;
        List<Integer> sectionSizes = layout.getSectionSizes();
        int row = zone.getRow();
        boolean z = row >= 0 && row < sectionSizes.size();
        int size = (z ? sectionSizes.get(row) : 0).intValue();
        switch (WhenMappings.$EnumSwitchMapping$0[move.ordinal()]) {
            case 1:
                return DetailZone.Section.copy$default$4944d5c4(zone, 0, RangesKt.coerceAtLeast(zone.getIndex() - 1, 0), 1);
            case 2:
                return DetailZone.Section.copy$default$4944d5c4(zone, 0, RangesKt.coerceAtMost(zone.getIndex() + 1, RangesKt.coerceAtLeast(size - 1, 0)), 1);
            case 3:
                Iterator it = RangesKt.downTo(zone.getRow() - 1, 0).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        if (layout.getSectionSizes().get(((Number) element$iv).intValue()).intValue() > 0) {
                            obj2 = element$iv;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                Integer previous = (Integer) obj2;
                if (previous != null) {
                    return new DetailZone.Section(previous.intValue(), RangesKt.coerceAtMost(zone.getIndex(), layout.getSectionSizes().get(previous.intValue()).intValue() - 1));
                }
                return layout.getEpisodeCount() > 0 ? new DetailZone.Episodes((layout.getEpisodeCount() - 1) - ((layout.getEpisodeCount() - 1) % RangesKt.coerceAtLeast(layout.getEpisodeColumns(), 1))) : new DetailZone.Hero(RangesKt.coerceAtMost(1, RangesKt.coerceAtLeast(layout.getHeroControls() - 1, 0)));
            case 4:
                Iterator it2 = RangesKt.until(zone.getRow() + 1, layout.getSectionSizes().size()).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object element$iv2 = it2.next();
                        if (layout.getSectionSizes().get(((Number) element$iv2).intValue()).intValue() > 0) {
                            obj = element$iv2;
                        }
                    } else {
                        obj = null;
                    }
                }
                Integer num = (Integer) obj;
                if (num != null) {
                    int it3 = num.intValue();
                    section = new DetailZone.Section(it3, RangesKt.coerceAtMost(zone.getIndex(), layout.getSectionSizes().get(it3).intValue() - 1));
                } else {
                    section = zone;
                }
                return section;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static DetailZone below(DetailLayout layout, boolean skipEpisodes) {
        int i;
        if (!skipEpisodes && layout.getEpisodeCount() > 0) {
            return new DetailZone.Episodes(0);
        }
        int index$iv = 0;
        Iterator<Integer> it = layout.getSectionSizes().iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().intValue() > 0) {
                    i = index$iv;
                    break;
                }
                index$iv++;
            } else {
                i = -1;
                break;
            }
        }
        int firstSection = i;
        if (i >= 0) {
            return new DetailZone.Section(firstSection, 0);
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final DetailZone next(DetailZone zone, DetailMove move, DetailLayout layout) throws NoWhenBranchMatchedException {
        Object obj;
        DetailZone.Section section;
        Object obj2;
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(move, "move");
        Intrinsics.checkNotNullParameter(layout, "layout");
        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), DetailZone.Hero.class, DetailZone.Toolbar.class, DetailZone.Episodes.class, DetailZone.Section.class).dynamicInvoker().invoke(zone, 0) /* invoke-custom */) {
            case 0:
                DetailZone.Hero hero = (DetailZone.Hero) zone;
                switch (WhenMappings.$EnumSwitchMapping$0[move.ordinal()]) {
                    case 1:
                        return DetailZone.Hero.copy(RangesKt.coerceAtLeast(hero.getControl() - 1, 0));
                    case 2:
                        return DetailZone.Hero.copy(RangesKt.coerceAtMost(hero.getControl() + 1, RangesKt.coerceAtLeast(layout.getHeroControls() - 1, 0)));
                    case 3:
                        return hero;
                    case 4:
                        DetailZone.Toolbar toolbarBelow = (layout.getToolbarControls() <= 0 || layout.getEpisodeCount() <= 0) ? below(layout, false) : new DetailZone.Toolbar(0);
                        return toolbarBelow == null ? hero : toolbarBelow;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 1:
                DetailZone.Toolbar toolbar = (DetailZone.Toolbar) zone;
                switch (WhenMappings.$EnumSwitchMapping$0[move.ordinal()]) {
                    case 1:
                        return DetailZone.Toolbar.copy(RangesKt.coerceAtLeast(toolbar.getControl() - 1, 0));
                    case 2:
                        return DetailZone.Toolbar.copy(RangesKt.coerceAtMost(toolbar.getControl() + 1, RangesKt.coerceAtLeast(layout.getToolbarControls() - 1, 0)));
                    case 3:
                        return new DetailZone.Hero(RangesKt.coerceAtMost(1, RangesKt.coerceAtLeast(layout.getHeroControls() - 1, 0)));
                    case 4:
                        if (layout.getEpisodeCount() > 0) {
                            return new DetailZone.Episodes(0);
                        }
                        DetailZone detailZoneBelow = below(layout, true);
                        return detailZoneBelow == null ? toolbar : detailZoneBelow;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 2:
                DetailZone.Episodes episodes = (DetailZone.Episodes) zone;
                int iCoerceAtLeast = RangesKt.coerceAtLeast(layout.getEpisodeColumns(), 1);
                int index = episodes.getIndex();
                switch (WhenMappings.$EnumSwitchMapping$0[move.ordinal()]) {
                    case 1:
                        return index % iCoerceAtLeast == 0 ? episodes : DetailZone.Episodes.copy(index - 1);
                    case 2:
                        return (index % iCoerceAtLeast == iCoerceAtLeast - 1 || index + 1 >= layout.getEpisodeCount()) ? episodes : DetailZone.Episodes.copy(index + 1);
                    case 3:
                        if (index >= iCoerceAtLeast) {
                            return DetailZone.Episodes.copy(index - iCoerceAtLeast);
                        }
                        return layout.getToolbarControls() > 0 ? new DetailZone.Toolbar(0) : new DetailZone.Hero(RangesKt.coerceAtMost(1, RangesKt.coerceAtLeast(layout.getHeroControls() - 1, 0)));
                    case 4:
                        if (index + iCoerceAtLeast < layout.getEpisodeCount()) {
                            return DetailZone.Episodes.copy(index + iCoerceAtLeast);
                        }
                        if (index / iCoerceAtLeast < (layout.getEpisodeCount() - 1) / iCoerceAtLeast) {
                            return DetailZone.Episodes.copy(layout.getEpisodeCount() - 1);
                        }
                        DetailZone detailZoneBelow2 = below(layout, true);
                        return detailZoneBelow2 == null ? episodes : detailZoneBelow2;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 3:
                DetailZone.Section section2 = (DetailZone.Section) zone;
                List<Integer> sectionSizes = layout.getSectionSizes();
                int row = section2.getRow();
                boolean z = row >= 0 && row < sectionSizes.size();
                int iIntValue = (z ? sectionSizes.get(row) : 0).intValue();
                switch (WhenMappings.$EnumSwitchMapping$0[move.ordinal()]) {
                    case 1:
                        return DetailZone.Section.copy$default$4944d5c4(section2, 0, RangesKt.coerceAtLeast(section2.getIndex() - 1, 0), 1);
                    case 2:
                        return DetailZone.Section.copy$default$4944d5c4(section2, 0, RangesKt.coerceAtMost(section2.getIndex() + 1, RangesKt.coerceAtLeast(iIntValue - 1, 0)), 1);
                    case 3:
                        Iterator it = RangesKt.downTo(section2.getRow() - 1, 0).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (layout.getSectionSizes().get(((Number) next).intValue()).intValue() > 0) {
                                    obj2 = next;
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        Integer num = (Integer) obj2;
                        if (num != null) {
                            return new DetailZone.Section(num.intValue(), RangesKt.coerceAtMost(section2.getIndex(), layout.getSectionSizes().get(num.intValue()).intValue() - 1));
                        }
                        return layout.getEpisodeCount() > 0 ? new DetailZone.Episodes((layout.getEpisodeCount() - 1) - ((layout.getEpisodeCount() - 1) % RangesKt.coerceAtLeast(layout.getEpisodeColumns(), 1))) : new DetailZone.Hero(RangesKt.coerceAtMost(1, RangesKt.coerceAtLeast(layout.getHeroControls() - 1, 0)));
                    case 4:
                        Iterator it2 = RangesKt.until(section2.getRow() + 1, layout.getSectionSizes().size()).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Object next2 = it2.next();
                                if (layout.getSectionSizes().get(((Number) next2).intValue()).intValue() > 0) {
                                    obj = next2;
                                }
                            } else {
                                obj = null;
                            }
                        }
                        Integer num2 = (Integer) obj;
                        if (num2 != null) {
                            int iIntValue2 = num2.intValue();
                            section = new DetailZone.Section(iIntValue2, RangesKt.coerceAtMost(section2.getIndex(), layout.getSectionSizes().get(iIntValue2).intValue() - 1));
                        } else {
                            section = section2;
                        }
                        return section;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
