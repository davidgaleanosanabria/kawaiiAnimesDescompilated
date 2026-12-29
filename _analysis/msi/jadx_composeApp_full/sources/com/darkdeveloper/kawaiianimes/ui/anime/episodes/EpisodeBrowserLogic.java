package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EpisodeBrowserLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserLogic.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\u0006\u0010\r\u001a\u00020\u0005J\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u001a\u001a\u00020\u0005J\u001c\u0010\u001b\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u001c\u001a\u00020\u0005J\u0016\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005J#\u0010\u001f\u001a\u0004\u0018\u00010\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0002\u0010 J\"\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\"\u001a\u00020\u0017J(\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0002¨\u0006+"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserLogic;", "", "<init>", "()V", "SINGLE_PAGE_LIMIT", "", "MEDIUM_RANGE", "LARGE_RANGE", "LARGE_THRESHOLD", "COMFORTABLE_LIMIT", "COMPACT_LIMIT", "densityFor", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeDensity;", "count", "rangeSize", "order", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "episodes", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;", "ranges", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeRange;", "labels", "", "ordered", "slice", "range", "rangeOf", "number", "pageStart", "total", "indexInPage", "(Ljava/util/List;I)Ljava/lang/Integer;", "filter", "digits", "columnsFor", "widthDp", "", "minTileDp", "gapDp", "max", "MIN_COLUMNS", "MAX_COLUMNS", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nEpisodeBrowserLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeBrowserLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserLogic\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,126:1\n1227#2:127\n1239#2:128\n1745#2:129\n1820#2,3:130\n1745#2:133\n1820#2,2:134\n1745#2:136\n1820#2,3:137\n1822#2:140\n363#2,7:141\n363#2,7:148\n777#2:161\n873#2,2:162\n441#3:155\n517#3,5:156\n*S KotlinDebug\n*F\n+ 1 EpisodeBrowserLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserLogic\n*L\n42#1:127\n43#1:128\n50#1:129\n50#1:130,3\n56#1:133\n56#1:134,2\n57#1:136\n57#1:137,3\n56#1:140\n71#1:141,7\n84#1:148,7\n92#1:161\n92#1:162,2\n90#1:155\n90#1:156,5\n*E\n"})
public final class EpisodeBrowserLogic {
    public static final EpisodeBrowserLogic INSTANCE = new EpisodeBrowserLogic();
    private static int SINGLE_PAGE_LIMIT = 30;
    private static int MEDIUM_RANGE = 50;
    private static int LARGE_RANGE = 100;
    private static int LARGE_THRESHOLD = 400;
    private static int COMFORTABLE_LIMIT = 30;
    private static int COMPACT_LIMIT = 150;
    private static int MIN_COLUMNS = 2;
    private static int MAX_COLUMNS = 8;

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: EpisodeBrowserLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserLogic$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EpisodeOrder.values().length];
            try {
                iArr[EpisodeOrder.Oldest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EpisodeOrder.Newest.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private EpisodeBrowserLogic() {
    }

    public static EpisodeDensity densityFor(int count) {
        if (count <= 30) {
            return EpisodeDensity.Comfortable;
        }
        return count <= 150 ? EpisodeDensity.Compact : EpisodeDensity.Dense;
    }

    public static int rangeSize(int count) {
        if (count <= 30) {
            return Integer.MAX_VALUE;
        }
        return count <= 400 ? 50 : 100;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static List<Episode> order(List<Episode> episodes, EpisodeOrder order) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(episodes, "episodes");
        Intrinsics.checkNotNullParameter(order, "order");
        switch (WhenMappings.$EnumSwitchMapping$0[order.ordinal()]) {
            case 1:
                return CollectionsKt.sortedWith(episodes, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeBrowserLogic$order$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Episode it = (Episode) t2;
                        return ComparisonsKt.compareValues(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(it.getNumber()));
                    }
                });
            case 2:
                return CollectionsKt.sortedWith(episodes, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeBrowserLogic$order$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Episode it = (Episode) t;
                        return ComparisonsKt.compareValues(Integer.valueOf(((Episode) t2).getNumber()), Integer.valueOf(it.getNumber()));
                    }
                });
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final List<EpisodeRange> ranges(int count) {
        if (count <= 0) {
            return CollectionsKt.emptyList();
        }
        int size = rangeSize(count);
        if (size == Integer.MAX_VALUE) {
            return CollectionsKt.listOf(new EpisodeRange(0, 1, count));
        }
        Iterable $this$map$iv = RangesKt.until(0, ((count + size) - 1) / size);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        IntIterator it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = it.nextInt();
            destination$iv$iv.add(new EpisodeRange(item$iv$iv, (item$iv$iv * size) + 1, Math.min((item$iv$iv + 1) * size, count)));
        }
        return (List) destination$iv$iv;
    }

    public final List<String> labels(List<Episode> ordered) {
        Intrinsics.checkNotNullParameter(ordered, "ordered");
        Iterable $this$map$iv = ranges(ordered.size());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            EpisodeRange range = (EpisodeRange) item$iv$iv;
            Iterable $this$map$iv2 = INSTANCE.slice(ordered, range.getIndex());
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                Episode it = (Episode) item$iv$iv2;
                destination$iv$iv2.add(Integer.valueOf(it.getNumber()));
            }
            List numbers = (List) destination$iv$iv2;
            int low = ((Number) CollectionsKt.minOrThrow(numbers)).intValue();
            int high = ((Number) CollectionsKt.maxOrThrow(numbers)).intValue();
            destination$iv$iv.add(low == high ? String.valueOf(low) : low + "–" + high);
        }
        return (List) destination$iv$iv;
    }

    public final List<Episode> slice(List<Episode> ordered, int range) {
        Intrinsics.checkNotNullParameter(ordered, "ordered");
        int size = rangeSize(ordered.size());
        if (size == Integer.MAX_VALUE) {
            return ordered;
        }
        int safe = RangesKt.coerceIn(range, 0, RangesKt.coerceAtLeast((((ordered.size() + size) - 1) / size) - 1, 0));
        return ordered.subList(safe * size, Math.min((safe + 1) * size, ordered.size()));
    }

    public final int rangeOf(List<Episode> ordered, int number) {
        int i;
        int size;
        Intrinsics.checkNotNullParameter(ordered, "ordered");
        int index$iv = 0;
        Iterator<Episode> it = ordered.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().getNumber() == number) {
                    i = index$iv;
                    break;
                }
                index$iv++;
            } else {
                i = -1;
                break;
            }
        }
        int position = i;
        if (i >= 0 && (size = rangeSize(ordered.size())) != Integer.MAX_VALUE) {
            return position / size;
        }
        return 0;
    }

    private int pageStart(int total, int range) {
        int size = rangeSize(total);
        if (size == Integer.MAX_VALUE) {
            return 0;
        }
        return RangesKt.coerceIn(range, 0, RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(ranges(total)), 0)) * size;
    }

    public static List<Episode> filter(List<Episode> episodes, String digits) throws IOException {
        Intrinsics.checkNotNullParameter(episodes, "episodes");
        Intrinsics.checkNotNullParameter(digits, "digits");
        String $this$filterTo$iv$iv = digits;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String query = ((StringBuilder) destination$iv$iv).toString();
        if (query.length() == 0) {
            return episodes;
        }
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : episodes) {
            if (StringsKt.startsWith$default(String.valueOf(((Episode) element$iv$iv2).getNumber()), query, false, 2, (Object) null)) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        return (List) destination$iv$iv2;
    }

    private static /* synthetic */ int columnsFor$default$585b062c(EpisodeBrowserLogic episodeBrowserLogic, float f, float f2, float f3, int i, int i2) {
        if ((i2 & 8) != 0) {
            i = 8;
        }
        return columnsFor(f, f2, f3, i);
    }

    public static int columnsFor(float widthDp, float minTileDp, float gapDp, int max) {
        return RangesKt.coerceIn((int) ((widthDp + gapDp) / (minTileDp + gapDp)), 2, max);
    }

    public final Integer indexInPage(List<Episode> ordered, int number) {
        int i;
        Intrinsics.checkNotNullParameter(ordered, "ordered");
        int index$iv = 0;
        Iterator<Episode> it = ordered.iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().getNumber() == number) {
                i = index$iv;
                break;
            }
            index$iv++;
        }
        int position = i;
        if (i < 0) {
            return null;
        }
        int size = ordered.size();
        int iRangeOf = rangeOf(ordered, number);
        int iRangeSize = rangeSize(size);
        return Integer.valueOf(position - (iRangeSize == Integer.MAX_VALUE ? 0 : RangesKt.coerceIn(iRangeOf, 0, RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(ranges(size)), 0)) * iRangeSize));
    }
}
