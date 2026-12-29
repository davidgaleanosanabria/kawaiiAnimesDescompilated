/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.IntRange
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadRow;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011J\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fJ(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0011J\u001c\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\fJ+\u0010\u0019\u001a\u0004\u0018\u00010\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b\u00a2\u0006\u0002\u0010\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRows;", "", "<init>", "()V", "ACTIVE_SECTION", "", "LIBRARY_SECTION", "rank", "", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "flatten", "", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow;", "groups", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadAnimeGroup;", "collapsedAnimeIds", "", "defaultCollapsed", "collapsed", "defaults", "toggled", "clamp", "index", "rows", "step", "from", "direction", "(Ljava/util/List;II)Ljava/lang/Integer;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDownloadsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRows\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1745#2:248\n1820#2,2:249\n1550#2:251\n1639#2,5:252\n1822#2:257\n1550#2:258\n1639#2,5:259\n777#2:264\n873#2,2:265\n2199#2,2:267\n1801#2,10:269\n2199#2:279\n777#2:280\n873#2,2:281\n2200#2:285\n1811#2:286\n1227#2:287\n2199#2:288\n2199#2,2:289\n2200#2:291\n777#2:292\n873#2:293\n1945#2,3:294\n874#2:297\n1820#2,3:298\n296#2,2:301\n296#2,2:303\n1#3:283\n1#3:284\n*S KotlinDebug\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRows\n*L\n155#1:248\n155#1:249,2\n155#1:251\n155#1:252,5\n155#1:257\n156#1:258\n156#1:259,5\n156#1:264\n156#1:265,2\n160#1:267,2\n162#1:269,10\n162#1:279\n163#1:280\n163#1:281,2\n162#1:285\n162#1:286\n164#1:287\n167#1:288\n170#1:289,2\n167#1:291\n176#1:292\n176#1:293\n176#1:294,3\n176#1:297\n177#1:298,3\n185#1:301,2\n186#1:303,2\n162#1:284\n*E\n"})
public final class DownloadRows {
    public static final DownloadRows INSTANCE = new DownloadRows();
    private static String ACTIVE_SECTION = "Descargando ahora";
    private static String LIBRARY_SECTION = "Mi biblioteca";
    @JvmField
    private static int $stable;

    private DownloadRows() {
    }

    private static int rank(DownloadStatus status) {
        switch (WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
            case 1: {
                return 0;
            }
            case 2: {
                return 1;
            }
            case 3: {
                return 2;
            }
            case 4: {
                return 3;
            }
            case 5: {
                return 4;
            }
            case 6: {
                return 5;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public static List<DownloadRow> flatten(List<DownloadsViewModel.DownloadAnimeGroup> groups, Set<Integer> collapsedAnimeIds) {
        Object group;
        Object object;
        Iterable iterable;
        Object element$iv$iv2;
        Object $this$filterTo$iv$iv;
        Iterable list$iv$iv;
        Pair $this$flatMapTo$iv$iv;
        Object $this$flatMapTo$iv$iv222;
        Object object2;
        List list;
        Intrinsics.checkNotNullParameter(groups, (String)"groups");
        Intrinsics.checkNotNullParameter(collapsedAnimeIds, (String)"collapsedAnimeIds");
        List $this$flatten_u24lambda_u240 = list = CollectionsKt.createListBuilder();
        Object $this$map$iv = groups;
        Iterable object3 = $this$map$iv;
        Iterable destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, (int)10));
        for (Object t : object3) {
            Object object4;
            Object group2;
            $this$map$iv = (DownloadsViewModel.DownloadAnimeGroup)t;
            object2 = destination$iv$iv;
            group2 = group2.getLanguages();
            Collection destination$iv$iv2 = new ArrayList();
            for (Object object5 : $this$flatMapTo$iv$iv222) {
                DownloadsViewModel.DownloadLanguageGroup downloadLanguageGroup = (DownloadsViewModel.DownloadLanguageGroup)object5;
                Iterable iterable2 = downloadLanguageGroup.getEpisodes();
                CollectionsKt.addAll((Collection)destination$iv$iv2, (Iterable)iterable2);
            }
            object2.add(TuplesKt.to((Object)object4, (Object)((List)destination$iv$iv2)));
        }
        List all = (List)destination$iv$iv;
        $this$flatMapTo$iv$iv222 = all;
        destination$iv$iv = $this$flatMapTo$iv$iv222;
        Collection collection = new ArrayList();
        for (Object $this$flatMapTo$iv$iv222 : $this$flatMapTo$iv$iv) {
            $this$flatMapTo$iv$iv = (Pair)$this$flatMapTo$iv$iv222;
            list$iv$iv = (Iterable)$this$flatMapTo$iv$iv.getSecond();
            CollectionsKt.addAll((Collection)collection, (Iterable)list$iv$iv);
        }
        $this$flatMapTo$iv$iv222 = (List)collection;
        list$iv$iv = $this$flatMapTo$iv$iv222;
        Collection collection2 = new ArrayList();
        Iterator iterator = $this$filterTo$iv$iv.iterator();
        while (iterator.hasNext()) {
            element$iv$iv2 = iterator.next();
            $this$filterTo$iv$iv = (DownloadedEpisode)element$iv$iv2;
            if (!(((DownloadedEpisode)$this$filterTo$iv$iv).getDownloadStatus() != DownloadStatus.COMPLETED)) continue;
            collection2.add(element$iv$iv2);
        }
        Function1[] function1Array = new Function1[3];
        element$iv$iv2 = function1Array;
        function1Array[0] = DownloadRows::flatten$lambda$0$3;
        element$iv$iv2[1] = DownloadRows::flatten$lambda$0$4;
        element$iv$iv2[2] = DownloadRows::flatten$lambda$0$5;
        Object active = CollectionsKt.sortedWith((Iterable)((List)collection2), (Comparator)ComparisonsKt.compareBy((Function1[])element$iv$iv2));
        if (!((Collection)active).isEmpty()) {
            $this$flatten_u24lambda_u240.add(new DownloadRow.Section("active", "Descargando ahora", active.size()));
            active = (Iterable)active;
            for (Object e : active) {
                DownloadedEpisode it = (DownloadedEpisode)e;
                $this$flatten_u24lambda_u240.add(new DownloadRow.Episode(it, true));
            }
        }
        Iterable iterable3 = iterable = (Iterable)all;
        Collection destination$iv$iv4 = new ArrayList();
        active = iterable3;
        for (Object e : active) {
            Pair pair;
            Iterable iterable4;
            $this$filterTo$iv$iv = e;
            object = (Pair)e;
            group = (DownloadsViewModel.DownloadAnimeGroup)object.component1();
            List list2 = (List)object.component2();
            Iterable iterable5 = iterable4 = (Iterable)list2;
            destination$iv$iv = new ArrayList();
            for (Object t : iterable5) {
                object2 = (DownloadedEpisode)t;
                if (!(((DownloadedEpisode)object2).getDownloadStatus() == DownloadStatus.COMPLETED)) continue;
                destination$iv$iv.add(t);
            }
            List list3 = (List)destination$iv$iv;
            destination$iv$iv = list3;
            if ((!((Collection)list3).isEmpty() ? list3 : null) != null) {
                List it232;
                it232 = it232;
                pair = TuplesKt.to((Object)group, (Object)it232);
            } else {
                pair = null;
            }
            if (pair == null) continue;
            Pair pair2 = pair;
            destination$iv$iv4.add(pair2);
        }
        Iterable iterable6 = (List)destination$iv$iv4;
        Object library = CollectionsKt.sortedWith((Iterable)iterable6, (Comparator)new Comparator(){

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var1_1;
                Comparable comparable;
                a = (Pair)a;
                String string2 = ((DownloadsViewModel.DownloadAnimeGroup)a.getFirst()).getAnimeName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
                Pair it = (Pair)comparable;
                comparable = (Comparable)((Object)string2);
                String string3 = ((DownloadsViewModel.DownloadAnimeGroup)var1_1.getFirst()).getAnimeName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)string3)));
            }
        });
        if (!((Collection)library).isEmpty()) {
            Object object52;
            Iterable iterable7 = (Iterable)library;
            object = "Mi biblioteca";
            group = "library";
            object2 = $this$flatten_u24lambda_u240;
            int it232 = 0;
            for (Object object52 : iterable7) {
                Pair pair = (Pair)object52;
                int n = ((List)pair.getSecond()).size();
                it232 += n;
            }
            int n = it232;
            Object it232 = object;
            object52 = group;
            object2.add(new DownloadRow.Section((String)object52, (String)it232, n));
            Iterable iterable8 = (Iterable)library;
            for (Object object52 : iterable8) {
                Object object622;
                Pair pair = (Pair)object52;
                DownloadsViewModel.DownloadAnimeGroup group3 = (DownloadsViewModel.DownloadAnimeGroup)pair.component1();
                Object done = (List)pair.component2();
                boolean bl = collapsedAnimeIds.contains(group3.getAnimeId());
                $this$flatten_u24lambda_u240.add(new DownloadRow.Anime(group3.getAnimeId(), group3.getAnimeName(), group3.getAnimePoster(), (List<DownloadedEpisode>)done, bl));
                if (bl) continue;
                Iterable iterable9 = (Iterable)object622;
                for (Object object622 : iterable9) {
                    DownloadedEpisode it3 = (DownloadedEpisode)object622;
                    $this$flatten_u24lambda_u240.add(new DownloadRow.Episode(it3, false, 2));
                }
            }
        }
        return CollectionsKt.build((List)list);
    }

    /*
     * WARNING - void declaration
     */
    public static Set<Integer> defaultCollapsed(List<DownloadsViewModel.DownloadAnimeGroup> groups) {
        void var1_2;
        DownloadsViewModel.DownloadAnimeGroup $this$mapTo$iv;
        Iterator iterator;
        Object object;
        DownloadsViewModel.DownloadAnimeGroup $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(groups, (String)"groups");
        groups = groups;
        Collection destination$iv$iv = new ArrayList();
        $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
        while ($this$filterTo$iv$iv.hasNext()) {
            boolean bl;
            Object element$iv$iv = $this$filterTo$iv$iv.next();
            object = (DownloadsViewModel.DownloadAnimeGroup)element$iv$iv;
            Iterable $this$all$iv = ((DownloadsViewModel.DownloadAnimeGroup)object).getLanguages();
            if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
                object = object.iterator();
                while (object.hasNext()) {
                    boolean bl2;
                    Object object2 = object.next();
                    Iterable $this$all$iv2 = ((DownloadsViewModel.DownloadLanguageGroup)(object2 = (DownloadsViewModel.DownloadLanguageGroup)object2)).getEpisodes();
                    if (!($this$all$iv2 instanceof Collection) || !((Collection)$this$all$iv2).isEmpty()) {
                        for (Object object3 : $this$all$iv2) {
                            if (((DownloadedEpisode)(object3 = (DownloadedEpisode)object3)).getDownloadStatus() == DownloadStatus.COMPLETED) continue;
                            bl2 = false;
                            break;
                        }
                    } else {
                        bl2 = true;
                    }
                    if (bl2) continue;
                    bl = false;
                    break;
                }
            } else {
                bl = true;
            }
            if (!bl) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filterTo$iv$iv = (List)((Object)iterator);
        Collection destination$iv = new HashSet();
        iterator = $this$mapTo$iv.iterator();
        while (iterator.hasNext()) {
            DownloadsViewModel.DownloadAnimeGroup downloadAnimeGroup;
            DownloadsViewModel.DownloadAnimeGroup item$iv = iterator.next();
            DownloadsViewModel.DownloadAnimeGroup it = item$iv;
            object = destination$iv;
            object.add(downloadAnimeGroup.getAnimeId());
        }
        return (Set)var1_2;
    }

    /*
     * WARNING - void declaration
     */
    public static Set<Integer> collapsed(Set<Integer> defaults, Set<Integer> toggled) {
        Set<Integer> set;
        void var1_1;
        Intrinsics.checkNotNullParameter(defaults, (String)"defaults");
        Intrinsics.checkNotNullParameter(toggled, (String)"toggled");
        return SetsKt.plus((Set)SetsKt.minus(defaults, (Iterable)toggled), (Iterable)SetsKt.minus((Set)var1_1, (Iterable)set));
    }

    /*
     * WARNING - void declaration
     */
    public static int clamp(int index, List<? extends DownloadRow> rows) {
        int n;
        Object v2;
        block7: {
            Iterator iterator;
            Iterator iterator2;
            Object object;
            int target;
            block6: {
                Intrinsics.checkNotNullParameter(rows, (String)"rows");
                if (rows.isEmpty()) {
                    return 0;
                }
                target = RangesKt.coerceIn((int)index, (int)0, (int)CollectionsKt.getLastIndex(rows));
                if (rows.get(target).getSelectable()) {
                    return target;
                }
                object = (Iterable)new IntRange(target, CollectionsKt.getLastIndex(rows));
                object = object.iterator();
                while (object.hasNext()) {
                    Object element$iv = object.next();
                    int it = ((Number)element$iv).intValue();
                    if (!rows.get(it).getSelectable()) continue;
                    iterator = iterator2;
                    break block6;
                }
                iterator = null;
            }
            Integer n2 = (Integer)((Object)iterator);
            if (n2 != null) {
                return n2;
            }
            object = (Iterable)RangesKt.downTo((int)target, (int)0);
            iterator2 = object.iterator();
            while (iterator2.hasNext()) {
                void var2_3;
                Object element$iv = iterator2.next();
                int it = ((Number)element$iv).intValue();
                if (!rows.get((int)var2_3).getSelectable()) continue;
                v2 = element$iv;
                break block7;
            }
            v2 = null;
        }
        Integer n3 = v2;
        if (n3 != null) {
            return n3;
        }
        return n;
    }

    public static Integer step(List<? extends DownloadRow> rows, int from, int direction) {
        Intrinsics.checkNotNullParameter(rows, (String)"rows");
        int index = from + direction;
        while (true) {
            boolean bl = index >= 0 ? index < ((Collection)rows).size() : false;
            if (!bl) break;
            if (rows.get(index).getSelectable()) {
                return index;
            }
            index += direction;
        }
        return null;
    }

    private static final Comparable flatten$lambda$0$3(DownloadedEpisode it) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        object = object.getDownloadStatus();
        return Integer.valueOf(switch (WhenMappings.$EnumSwitchMapping$0[((Enum)object).ordinal()]) {
            case 1 -> 0;
            case 2 -> 1;
            case 3 -> 2;
            case 4 -> 3;
            case 5 -> 4;
            case 6 -> 5;
            default -> throw new NoWhenBranchMatchedException();
        });
    }

    private static final Comparable flatten$lambda$0$4(DownloadedEpisode it) {
        DownloadedEpisode downloadedEpisode;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return (Comparable)((Object)downloadedEpisode.getAnimeName());
    }

    private static final Comparable flatten$lambda$0$5(DownloadedEpisode it) {
        DownloadedEpisode downloadedEpisode;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Integer.valueOf(downloadedEpisode.getEpisodeNumber());
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DownloadStatus.values().length];
            try {
                nArray[DownloadStatus.DOWNLOADING.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.PENDING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.QUEUED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.PAUSED.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.FAILED.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.COMPLETED.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

