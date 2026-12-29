package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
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

/* JADX INFO: compiled from: DownloadsLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadRows.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011J\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fJ(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0011J\u001c\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\fJ+\u0010\u0019\u001a\u0004\u0018\u00010\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRows;", "", "<init>", "()V", "ACTIVE_SECTION", "", "LIBRARY_SECTION", "rank", "", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "flatten", "", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow;", "groups", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadAnimeGroup;", "collapsedAnimeIds", "", "defaultCollapsed", "collapsed", "defaults", "toggled", "clamp", "index", "rows", "step", "from", "direction", "(Ljava/util/List;II)Ljava/lang/Integer;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDownloadsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRows\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1745#2:248\n1820#2,2:249\n1550#2:251\n1639#2,5:252\n1822#2:257\n1550#2:258\n1639#2,5:259\n777#2:264\n873#2,2:265\n2199#2,2:267\n1801#2,10:269\n2199#2:279\n777#2:280\n873#2,2:281\n2200#2:285\n1811#2:286\n1227#2:287\n2199#2:288\n2199#2,2:289\n2200#2:291\n777#2:292\n873#2:293\n1945#2,3:294\n874#2:297\n1820#2,3:298\n296#2,2:301\n296#2,2:303\n1#3:283\n1#3:284\n*S KotlinDebug\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRows\n*L\n155#1:248\n155#1:249,2\n155#1:251\n155#1:252,5\n155#1:257\n156#1:258\n156#1:259,5\n156#1:264\n156#1:265,2\n160#1:267,2\n162#1:269,10\n162#1:279\n163#1:280\n163#1:281,2\n162#1:285\n162#1:286\n164#1:287\n167#1:288\n170#1:289,2\n167#1:291\n176#1:292\n176#1:293\n176#1:294,3\n176#1:297\n177#1:298,3\n185#1:301,2\n186#1:303,2\n162#1:284\n*E\n"})
public final class DownloadRows {
    public static final DownloadRows INSTANCE = new DownloadRows();
    private static String ACTIVE_SECTION = "Descargando ahora";
    private static String LIBRARY_SECTION = "Mi biblioteca";

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: DownloadsLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadRows$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DownloadStatus.values().length];
            try {
                iArr[DownloadStatus.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DownloadStatus.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DownloadStatus.QUEUED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DownloadStatus.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DownloadStatus.FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DownloadStatus.COMPLETED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DownloadRows() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static int rank(DownloadStatus status) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static List<DownloadRow> flatten(List<DownloadsViewModel.DownloadAnimeGroup> groups, Set<Integer> collapsedAnimeIds) {
        Pair pair;
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(collapsedAnimeIds, "collapsedAnimeIds");
        List $this$flatten_u24lambda_u240 = CollectionsKt.createListBuilder();
        List<DownloadsViewModel.DownloadAnimeGroup> $this$map$iv = groups;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            DownloadsViewModel.DownloadAnimeGroup group = (DownloadsViewModel.DownloadAnimeGroup) item$iv$iv;
            Iterable $this$flatMap$iv = group.getLanguages();
            Collection destination$iv$iv2 = new ArrayList();
            Iterator it = $this$flatMap$iv.iterator();
            while (it.hasNext()) {
                Iterable list$iv$iv = ((DownloadsViewModel.DownloadLanguageGroup) it.next()).getEpisodes();
                CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
            }
            destination$iv$iv.add(TuplesKt.to(group, (List) destination$iv$iv2));
        }
        Iterable all = (List) destination$iv$iv;
        Iterable $this$flatMapTo$iv$iv = all;
        Collection destination$iv$iv3 = new ArrayList();
        Iterator it2 = $this$flatMapTo$iv$iv.iterator();
        while (it2.hasNext()) {
            Iterable list$iv$iv2 = (Iterable) ((Pair) it2.next()).getSecond();
            CollectionsKt.addAll(destination$iv$iv3, list$iv$iv2);
        }
        Iterable $this$filterTo$iv$iv = (List) destination$iv$iv3;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (((DownloadedEpisode) element$iv$iv).getDownloadStatus() != DownloadStatus.COMPLETED) {
                destination$iv$iv4.add(element$iv$iv);
            }
        }
        List<DownloadedEpisode> active = CollectionsKt.sortedWith((List) destination$iv$iv4, ComparisonsKt.compareBy(new Function1[]{DownloadRows::flatten$lambda$0$3, DownloadRows::flatten$lambda$0$4, DownloadRows::flatten$lambda$0$5}));
        if (!active.isEmpty()) {
            $this$flatten_u24lambda_u240.add(new DownloadRow.Section("active", "Descargando ahora", active.size()));
            for (DownloadedEpisode it3 : active) {
                $this$flatten_u24lambda_u240.add(new DownloadRow.Episode(it3, true));
            }
        }
        Iterable<Pair> $this$mapNotNullTo$iv$iv = all;
        Collection destination$iv$iv5 = new ArrayList();
        for (Pair pair2 : $this$mapNotNullTo$iv$iv) {
            DownloadsViewModel.DownloadAnimeGroup group2 = (DownloadsViewModel.DownloadAnimeGroup) pair2.component1();
            Iterable $this$filterTo$iv$iv2 = (List) pair2.component2();
            Collection destination$iv$iv6 = new ArrayList();
            for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
                if (((DownloadedEpisode) element$iv$iv2).getDownloadStatus() == DownloadStatus.COMPLETED) {
                    destination$iv$iv6.add(element$iv$iv2);
                }
            }
            List list = (List) destination$iv$iv6;
            List list2 = !list.isEmpty() ? list : null;
            if (list2 != null) {
                List it4 = list2;
                pair = TuplesKt.to(group2, it4);
            } else {
                pair = null;
            }
            if (pair != null) {
                destination$iv$iv5.add(pair);
            }
        }
        List<Pair> library = CollectionsKt.sortedWith((List) destination$iv$iv5, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadRows$flatten$lambda$0$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                String lowerCase = ((DownloadsViewModel.DownloadAnimeGroup) ((Pair) t).getFirst()).getAnimeName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String str = lowerCase;
                Pair it5 = (Pair) t2;
                String lowerCase2 = ((DownloadsViewModel.DownloadAnimeGroup) it5.getFirst()).getAnimeName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return ComparisonsKt.compareValues(str, lowerCase2);
            }
        });
        if (!library.isEmpty()) {
            int size = 0;
            for (Pair it5 : library) {
                size += ((List) it5.getSecond()).size();
            }
            $this$flatten_u24lambda_u240.add(new DownloadRow.Section("library", "Mi biblioteca", size));
            for (Pair pair3 : library) {
                DownloadsViewModel.DownloadAnimeGroup group3 = (DownloadsViewModel.DownloadAnimeGroup) pair3.component1();
                List<DownloadedEpisode> done = (List) pair3.component2();
                boolean collapsed = collapsedAnimeIds.contains(Integer.valueOf(group3.getAnimeId()));
                $this$flatten_u24lambda_u240.add(new DownloadRow.Anime(group3.getAnimeId(), group3.getAnimeName(), group3.getAnimePoster(), done, collapsed));
                if (!collapsed) {
                    for (DownloadedEpisode it6 : done) {
                        $this$flatten_u24lambda_u240.add(new DownloadRow.Episode(it6, false, 2));
                    }
                }
            }
        }
        return CollectionsKt.build($this$flatten_u24lambda_u240);
    }

    private static final Comparable flatten$lambda$0$4(DownloadedEpisode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getAnimeName();
    }

    private static final Comparable flatten$lambda$0$5(DownloadedEpisode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getEpisodeNumber());
    }

    public static Set<Integer> defaultCollapsed(List<DownloadsViewModel.DownloadAnimeGroup> groups) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(groups, "groups");
        List<DownloadsViewModel.DownloadAnimeGroup> $this$filterTo$iv$iv = groups;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Iterable $this$all$iv = ((DownloadsViewModel.DownloadAnimeGroup) element$iv$iv).getLanguages();
            if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                Iterator it = $this$all$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Iterable $this$all$iv2 = ((DownloadsViewModel.DownloadLanguageGroup) it.next()).getEpisodes();
                    if (!($this$all$iv2 instanceof Collection) || !((Collection) $this$all$iv2).isEmpty()) {
                        Iterator it2 = $this$all$iv2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z = true;
                                break;
                            }
                            if (!(((DownloadedEpisode) it2.next()).getDownloadStatus() == DownloadStatus.COMPLETED)) {
                                z = false;
                                break;
                            }
                        }
                    } else {
                        z = true;
                        break;
                        break;
                    }
                    if (!z) {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = true;
                break;
            }
            if (z2) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$mapTo$iv = (List) destination$iv$iv;
        Collection destination$iv = new HashSet();
        for (Object item$iv : $this$mapTo$iv) {
            DownloadsViewModel.DownloadAnimeGroup it3 = (DownloadsViewModel.DownloadAnimeGroup) item$iv;
            destination$iv.add(Integer.valueOf(it3.getAnimeId()));
        }
        return (Set) destination$iv;
    }

    public static Set<Integer> collapsed(Set<Integer> defaults, Set<Integer> toggled) {
        Intrinsics.checkNotNullParameter(defaults, "defaults");
        Intrinsics.checkNotNullParameter(toggled, "toggled");
        return SetsKt.plus(SetsKt.minus(defaults, toggled), SetsKt.minus(toggled, defaults));
    }

    public static int clamp(int index, List<? extends DownloadRow> rows) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(rows, "rows");
        if (rows.isEmpty()) {
            return 0;
        }
        int target = RangesKt.coerceIn(index, 0, CollectionsKt.getLastIndex(rows));
        if (rows.get(target).getSelectable()) {
            return target;
        }
        Iterator it = new IntRange(target, CollectionsKt.getLastIndex(rows)).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object element$iv = it.next();
            int it2 = ((Number) element$iv).intValue();
            if (rows.get(it2).getSelectable()) {
                obj = element$iv;
                break;
            }
        }
        Integer num = (Integer) obj;
        if (num != null) {
            return num.intValue();
        }
        Iterator it3 = RangesKt.downTo(target, 0).iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj2 = null;
                break;
            }
            Object element$iv2 = it3.next();
            int it4 = ((Number) element$iv2).intValue();
            if (rows.get(it4).getSelectable()) {
                obj2 = element$iv2;
                break;
            }
        }
        Integer num2 = (Integer) obj2;
        return num2 != null ? num2.intValue() : target;
    }

    public static Integer step(List<? extends DownloadRow> rows, int from, int direction) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        do {
            from += direction;
            boolean z = from >= 0 && from < rows.size();
            if (!z) {
                return null;
            }
        } while (!rows.get(from).getSelectable());
        return Integer.valueOf(from);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Comparable flatten$lambda$0$3(DownloadedEpisode it) throws NoWhenBranchMatchedException {
        int i;
        Intrinsics.checkNotNullParameter(it, "it");
        switch (WhenMappings.$EnumSwitchMapping$0[it.getDownloadStatus().ordinal()]) {
            case 1:
                i = 0;
                break;
            case 2:
                i = 1;
                break;
            case 3:
                i = 2;
                break;
            case 4:
                i = 3;
                break;
            case 5:
                i = 4;
                break;
            case 6:
                i = 5;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Integer.valueOf(i);
    }
}
