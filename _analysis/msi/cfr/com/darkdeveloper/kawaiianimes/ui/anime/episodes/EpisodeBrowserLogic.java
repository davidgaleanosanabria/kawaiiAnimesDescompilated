/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeDensity;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeOrder;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeRange;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\u0006\u0010\r\u001a\u00020\u0005J\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u001a\u001a\u00020\u0005J\u001c\u0010\u001b\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u001c\u001a\u00020\u0005J\u0016\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005J#\u0010\u001f\u001a\u0004\u0018\u00010\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u001c\u001a\u00020\u0005\u00a2\u0006\u0002\u0010 J\"\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\"\u001a\u00020\u0017J(\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b,\u0012\b\b-\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006+"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserLogic;", "", "<init>", "()V", "SINGLE_PAGE_LIMIT", "", "MEDIUM_RANGE", "LARGE_RANGE", "LARGE_THRESHOLD", "COMFORTABLE_LIMIT", "COMPACT_LIMIT", "densityFor", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeDensity;", "count", "rangeSize", "order", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "episodes", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;", "ranges", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeRange;", "labels", "", "ordered", "slice", "range", "rangeOf", "number", "pageStart", "total", "indexInPage", "(Ljava/util/List;I)Ljava/lang/Integer;", "filter", "digits", "columnsFor", "widthDp", "", "minTileDp", "gapDp", "max", "MIN_COLUMNS", "MAX_COLUMNS", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nEpisodeBrowserLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EpisodeBrowserLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserLogic\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,126:1\n1227#2:127\n1239#2:128\n1745#2:129\n1820#2,3:130\n1745#2:133\n1820#2,2:134\n1745#2:136\n1820#2,3:137\n1822#2:140\n363#2,7:141\n363#2,7:148\n777#2:161\n873#2,2:162\n441#3:155\n517#3,5:156\n*S KotlinDebug\n*F\n+ 1 EpisodeBrowserLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserLogic\n*L\n42#1:127\n43#1:128\n50#1:129\n50#1:130,3\n56#1:133\n56#1:134,2\n57#1:136\n57#1:137,3\n56#1:140\n71#1:141,7\n84#1:148,7\n92#1:161\n92#1:162,2\n90#1:155\n90#1:156,5\n*E\n"})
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

    private EpisodeBrowserLogic() {
    }

    public static EpisodeDensity densityFor(int count) {
        int n;
        if (count <= 30) {
            return EpisodeDensity.Comfortable;
        }
        if (n <= 150) {
            return EpisodeDensity.Compact;
        }
        return EpisodeDensity.Dense;
    }

    public static int rangeSize(int count) {
        int n;
        if (count <= 30) {
            return Integer.MAX_VALUE;
        }
        if (n <= 400) {
            return 50;
        }
        return 100;
    }

    /*
     * WARNING - void declaration
     */
    public static List<Episode> order(List<Episode> episodes, EpisodeOrder order) {
        void var1_1;
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        Intrinsics.checkNotNullParameter((Object)((Object)order), (String)"order");
        switch (WhenMappings.$EnumSwitchMapping$0[var1_1.ordinal()]) {
            case 1: {
                episodes = episodes;
                return CollectionsKt.sortedWith((Iterable)episodes, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        a = (Episode)a;
                        Episode it = (Episode)((Object)comparable);
                        comparable = Integer.valueOf(((Episode)a).getNumber());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var1_1.getNumber()));
                    }
                });
            }
            case 2: {
                Iterable<Episode> iterable;
                iterable = iterable;
                return CollectionsKt.sortedWith((Iterable)iterable, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        b = (Episode)b;
                        Episode it = (Episode)((Object)comparable);
                        comparable = Integer.valueOf(((Episode)b).getNumber());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var2_2.getNumber()));
                    }
                });
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    public final List<EpisodeRange> ranges(int count) {
        void var3_3;
        void $this$mapTo$iv$iv;
        if (count <= 0) {
            return CollectionsKt.emptyList();
        }
        int size = EpisodeBrowserLogic.rangeSize(count);
        if (size == Integer.MAX_VALUE) {
            return CollectionsKt.listOf((Object)new EpisodeRange(0, 1, count));
        }
        Iterable $this$map$iv = (Iterable)RangesKt.until((int)0, (int)((count + size - 1) / size));
        Object object = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object = $this$mapTo$iv$iv.iterator();
        while (object.hasNext()) {
            void index;
            int item$iv$iv = ((IntIterator)object).nextInt();
            Collection collection = destination$iv$iv;
            void v0 = index;
            collection.add(new EpisodeRange((int)v0, (int)(v0 * size + true), Math.min((int)((index + true) * size), count)));
        }
        return (List)var3_3;
    }

    /*
     * WARNING - void declaration
     */
    public final List<String> labels(List<Episode> ordered) {
        void var2_2;
        Intrinsics.checkNotNullParameter(ordered, (String)"ordered");
        Iterable $this$map$iv = this.ranges(ordered.size());
        Object object = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            int high;
            Iterator $this$mapTo$iv$iv;
            void range;
            Iterable $this$map$iv2;
            Object item$iv$iv = object.next();
            item$iv$iv = (EpisodeRange)item$iv$iv;
            Collection collection = destination$iv$iv;
            Iterable iterable = $this$map$iv2 = (Iterable)INSTANCE.slice(ordered, range.getIndex());
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
            $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
            while ($this$mapTo$iv$iv.hasNext()) {
                void it;
                Object item$iv$iv2 = $this$mapTo$iv$iv.next();
                item$iv$iv2 = (Episode)item$iv$iv2;
                Collection collection2 = destination$iv$iv2;
                collection2.add(it.getNumber());
            }
            List numbers = (List)destination$iv$iv2;
            int low = ((Number)((Object)CollectionsKt.minOrThrow((Iterable)numbers))).intValue();
            collection.add(low == (high = ((Number)((Object)CollectionsKt.maxOrThrow((Iterable)numbers))).intValue()) ? String.valueOf(low) : low + "\u2013" + high);
        }
        return (List)var2_2;
    }

    /*
     * WARNING - void declaration
     */
    public final List<Episode> slice(List<Episode> ordered, int range) {
        void var1_1;
        void var3_3;
        void var2_2;
        Intrinsics.checkNotNullParameter(ordered, (String)"ordered");
        int size = EpisodeBrowserLogic.rangeSize(ordered.size());
        if (size == Integer.MAX_VALUE) {
            return ordered;
        }
        int safe = RangesKt.coerceIn((int)range, (int)0, (int)RangesKt.coerceAtLeast((int)((ordered.size() + size - 1) / size - 1), (int)0));
        return ordered.subList(safe * size, Math.min((int)((var2_2 + true) * var3_3), var1_1.size()));
    }

    /*
     * WARNING - void declaration
     */
    public final int rangeOf(List<Episode> ordered, int number) {
        void var3_4;
        void var2_2;
        void var1_1;
        int n;
        block4: {
            int position;
            Intrinsics.checkNotNullParameter(ordered, (String)"ordered");
            Object $this$indexOfFirst$iv = ordered;
            int index$iv = 0;
            $this$indexOfFirst$iv = $this$indexOfFirst$iv.iterator();
            while ($this$indexOfFirst$iv.hasNext()) {
                Object object = $this$indexOfFirst$iv.next();
                if (((Episode)(object = (Episode)object)).getNumber() == number) {
                    n = index$iv;
                    break block4;
                }
                ++index$iv;
            }
            n = position = -1;
        }
        if (n < 0) {
            return 0;
        }
        int size = EpisodeBrowserLogic.rangeSize(var1_1.size());
        if (size == Integer.MAX_VALUE) {
            return 0;
        }
        return (int)(var2_2 / var3_4);
    }

    /*
     * WARNING - void declaration
     */
    private int pageStart(int total, int range) {
        void var3_3;
        void var1_1;
        void var2_2;
        int size = EpisodeBrowserLogic.rangeSize(total);
        if (size == Integer.MAX_VALUE) {
            return 0;
        }
        return RangesKt.coerceIn((int)var2_2, (int)0, (int)RangesKt.coerceAtLeast((int)CollectionsKt.getLastIndex(this.ranges((int)var1_1)), (int)0)) * var3_3;
    }

    public final Integer indexInPage(List<Episode> ordered, int number) {
        int n;
        EpisodeBrowserLogic episodeBrowserLogic;
        int n2;
        int n3;
        block3: {
            int position;
            Intrinsics.checkNotNullParameter(ordered, (String)"ordered");
            Object $this$indexOfFirst$iv = ordered;
            int index$iv = 0;
            $this$indexOfFirst$iv = $this$indexOfFirst$iv.iterator();
            while ($this$indexOfFirst$iv.hasNext()) {
                Object object = $this$indexOfFirst$iv.next();
                if (((Episode)(object = (Episode)object)).getNumber() == number) {
                    n3 = index$iv;
                    break block3;
                }
                ++index$iv;
            }
            n3 = position = -1;
        }
        if (n3 < 0) {
            return null;
        }
        void v1 = n2;
        n2 = this.rangeOf((List<Episode>)((Object)episodeBrowserLogic), n);
        n = ordered.size();
        episodeBrowserLogic = this;
        int n4 = EpisodeBrowserLogic.rangeSize(n);
        return (int)(v1 - (n4 == Integer.MAX_VALUE ? 0 : RangesKt.coerceIn((int)n2, (int)0, (int)RangesKt.coerceAtLeast((int)CollectionsKt.getLastIndex(episodeBrowserLogic.ranges(n)), (int)0)) * n4));
    }

    /*
     * WARNING - void declaration
     */
    public static List<Episode> filter(List<Episode> episodes, String digits2) {
        void var3_4;
        List<Episode> list;
        Iterable $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        Intrinsics.checkNotNullParameter((Object)digits2, (String)"digits");
        CharSequence charSequence = digits2;
        charSequence = charSequence;
        Object destination$iv$iv = new StringBuilder();
        int n = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            char element$iv$iv;
            char digits2 = element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (!Character.isDigit(element$iv$iv)) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        String query = ((StringBuilder)destination$iv$iv).toString();
        if (((CharSequence)query).length() == 0) {
            return episodes;
        }
        $this$filterTo$iv$iv = list;
        destination$iv$iv = new ArrayList();
        Iterator iterator = charSequence.iterator();
        while (iterator.hasNext()) {
            Object element$iv$iv = iterator.next();
            Episode episode = (Episode)element$iv$iv;
            if (!StringsKt.startsWith$default((String)String.valueOf(episode.getNumber()), (String)query, (boolean)false, (int)2, null)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        return (List)var3_4;
    }

    /*
     * WARNING - void declaration
     */
    public static int columnsFor(float widthDp, float minTileDp, float gapDp, int max) {
        void var3_3;
        void var2_2;
        void var1_1;
        return RangesKt.coerceIn((int)((int)((widthDp + gapDp) / (var1_1 + var2_2))), (int)2, (int)var3_3);
    }

    private static /* synthetic */ int columnsFor$default$585b062c(EpisodeBrowserLogic episodeBrowserLogic, float f, float f2, float f3, int n, int n2) {
        if ((n2 & 8) != 0) {
            n = 8;
        }
        return EpisodeBrowserLogic.columnsFor(f, f2, f3, n);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[EpisodeOrder.values().length];
            try {
                nArray[EpisodeOrder.Oldest.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[EpisodeOrder.Newest.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

