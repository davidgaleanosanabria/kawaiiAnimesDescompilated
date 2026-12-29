package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AnimeListLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/AnimeListLogic.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J/\u0010\f\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00052\u0006\u0010\u000f\u001a\u0002H\r2\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000bH\u0002J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002Ê\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeListLogic;", "", "<init>", "()V", "apply", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "animes", "filters", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeFilters;", "years", "", "cycle", "T", "options", "current", "step", "", "(Ljava/util/List;Ljava/lang/Object;I)Ljava/lang/Object;", "typeLabel", "type", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "statusLabel", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "matches", "", "anime", "needle", "yearOf", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAnimeListLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeListLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/AnimeListLogic\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,90:1\n777#2:91\n873#2,2:92\n1227#2:94\n1239#2:95\n1239#2:96\n1227#2:97\n1239#2:98\n1227#2:99\n1239#2:100\n1227#2:101\n1239#2:102\n1239#2:103\n1801#2,10:104\n2199#2:114\n2200#2:116\n1811#2:117\n1#3:115\n1#3:118\n1092#4,2:119\n*S KotlinDebug\n*F\n+ 1 AnimeListLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/AnimeListLogic\n*L\n36#1:91\n36#1:92,2\n43#1:94\n44#1:95\n47#1:96\n48#1:97\n49#1:98\n50#1:99\n51#1:100\n52#1:101\n53#1:102\n54#1:103\n59#1:104,10\n59#1:114\n59#1:116\n59#1:117\n59#1:115\n88#1:119,2\n*E\n"})
public final class AnimeListLogic {
    public static final AnimeListLogic INSTANCE = new AnimeListLogic();

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: AnimeListLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/AnimeListLogic$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[AnimeSort.values().length];
            try {
                iArr[AnimeSort.NameAsc.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimeSort.NameDesc.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimeSort.Recent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AnimeSort.Oldest.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AnimeSort.Views.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AnimeSort.FewestViews.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AnimeSort.Rating.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AnimeSort.LowestRating.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AnimeSort.Episodes.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AnimeSort.FewestEpisodes.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AnimeSort.Added.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AnimeSort.ListAdded.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AnimeType.values().length];
            try {
                iArr2[AnimeType.TV.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[AnimeType.MOVIE.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[AnimeType.OVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[AnimeType.ONA.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[AnimeType.SPECIAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[AnimeType.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[AnimeStatus.values().length];
            try {
                iArr3[AnimeStatus.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[AnimeStatus.AIRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[AnimeStatus.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private AnimeListLogic() {
    }

    public final List<String> years(List<Anime> animes) {
        Intrinsics.checkNotNullParameter(animes, "animes");
        List<Anime> $this$mapNotNullTo$iv$iv = animes;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$mapNotNullTo$iv$iv.iterator();
        while (it.hasNext()) {
            String strYearOf = yearOf((Anime) it.next());
            if (strYearOf != null) {
                destination$iv$iv.add(strYearOf);
            }
        }
        return CollectionsKt.sortedDescending(CollectionsKt.distinct((List) destination$iv$iv));
    }

    private static <T> T cycle(List<? extends T> options, T current, int step) {
        Intrinsics.checkNotNullParameter(options, "options");
        if (options.isEmpty()) {
            return current;
        }
        Integer numValueOf = Integer.valueOf(options.indexOf(current));
        Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
        int index = num != null ? num.intValue() : 0;
        return options.get(Math.floorMod(index + step, options.size()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static String typeLabel(AnimeType type) throws NoWhenBranchMatchedException {
        switch (type == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) {
            case -1:
                return "Todos";
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return "TV";
            case 2:
                return "Película";
            case 3:
                return "OVA";
            case 4:
                return "ONA";
            case 5:
                return "Especial";
            case 6:
                return "Otro";
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static String statusLabel(AnimeStatus status) throws NoWhenBranchMatchedException {
        switch (status == null ? -1 : WhenMappings.$EnumSwitchMapping$2[status.ordinal()]) {
            case -1:
                return "Todos";
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return "Finalizado";
            case 2:
                return "En emisión";
            case 3:
                return "En pausa";
        }
    }

    private static boolean matches(Anime anime, String needle) {
        boolean z;
        GenreFilter genreFilter = GenreFilter.INSTANCE;
        if (StringsKt.contains$default(GenreFilter.normalize(anime.getName()), needle, false, 2, (Object) null)) {
            return true;
        }
        String it = anime.getNameAlternative();
        if (it != null) {
            GenreFilter genreFilter2 = GenreFilter.INSTANCE;
            z = StringsKt.contains$default(GenreFilter.normalize(it), needle, false, 2, (Object) null);
        } else {
            z = false;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    private static String yearOf(Anime anime) {
        boolean z;
        boolean z2;
        String aired = anime.getAired();
        if (aired == null) {
            return null;
        }
        String it = StringsKt.take(aired, 4);
        if (it == null) {
            return null;
        }
        if (it.length() == 4) {
            String $this$all$iv = it;
            int i = 0;
            while (true) {
                if (i >= $this$all$iv.length()) {
                    z2 = true;
                    break;
                }
                if (!Character.isDigit($this$all$iv.charAt(i))) {
                    z2 = false;
                    break;
                }
                i++;
            }
            if (z2) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            return it;
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:20:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fb  */
    public static List<Anime> apply(List<Anime> animes, AnimeFilters filters) throws NoWhenBranchMatchedException {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(animes, "animes");
        Intrinsics.checkNotNullParameter(filters, "filters");
        GenreFilter genreFilter = GenreFilter.INSTANCE;
        String needle = GenreFilter.normalize(filters.getQuery());
        List<Anime> $this$filterTo$iv$iv = animes;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Anime anime = (Anime) element$iv$iv;
            if (needle.length() == 0) {
                z = filters.getType() == null ? true : true;
            } else {
                GenreFilter genreFilter2 = GenreFilter.INSTANCE;
                if (StringsKt.contains$default(GenreFilter.normalize(anime.getName()), needle, false, 2, (Object) null)) {
                    z2 = true;
                } else {
                    String nameAlternative = anime.getNameAlternative();
                    if (nameAlternative != null) {
                        GenreFilter genreFilter3 = GenreFilter.INSTANCE;
                        z3 = StringsKt.contains$default(GenreFilter.normalize(nameAlternative), needle, false, 2, (Object) null);
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (!z2) {
                    z = false;
                } else if ((filters.getType() == null && anime.getType() != filters.getType()) || ((filters.getStatus() != null && anime.getStatus() != filters.getStatus()) || (filters.getYear() != null && !Intrinsics.areEqual(yearOf(anime), filters.getYear())))) {
                    z = false;
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List filtered = (List) destination$iv$iv;
        switch (WhenMappings.$EnumSwitchMapping$0[filters.getSort().ordinal()]) {
            case 1:
                return CollectionsKt.sortedWith(filtered, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Anime it = (Anime) t;
                        GenreFilter genreFilter4 = GenreFilter.INSTANCE;
                        String strNormalize = GenreFilter.normalize(it.getName());
                        Anime it2 = (Anime) t2;
                        GenreFilter genreFilter5 = GenreFilter.INSTANCE;
                        return ComparisonsKt.compareValues(strNormalize, GenreFilter.normalize(it2.getName()));
                    }
                });
            case 2:
                return CollectionsKt.sortedWith(filtered, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Anime it = (Anime) t2;
                        GenreFilter genreFilter4 = GenreFilter.INSTANCE;
                        String strNormalize = GenreFilter.normalize(it.getName());
                        Anime it2 = (Anime) t;
                        GenreFilter genreFilter5 = GenreFilter.INSTANCE;
                        return ComparisonsKt.compareValues(strNormalize, GenreFilter.normalize(it2.getName()));
                    }
                });
            case 3:
                final Comparator comparator = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$compareByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        String aired = ((Anime) t2).getAired();
                        if (aired == null) {
                            aired = "";
                        }
                        String str = aired;
                        Anime it = (Anime) t;
                        String aired2 = it.getAired();
                        if (aired2 == null) {
                            aired2 = "";
                        }
                        return ComparisonsKt.compareValues(str, aired2);
                    }
                };
                return CollectionsKt.sortedWith(filtered, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$thenByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int previousCompare = comparator.compare(t, t2);
                        if (previousCompare != 0) {
                            return previousCompare;
                        }
                        Anime it = (Anime) t;
                        return ComparisonsKt.compareValues(Integer.valueOf(((Anime) t2).getId()), Integer.valueOf(it.getId()));
                    }
                });
            case 4:
                final Comparator comparator2 = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$compareBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        String aired = ((Anime) t).getAired();
                        Boolean boolValueOf = Boolean.valueOf(aired == null || StringsKt.isBlank(aired));
                        Anime it = (Anime) t2;
                        String aired2 = it.getAired();
                        return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(aired2 == null || StringsKt.isBlank(aired2)));
                    }
                };
                final Comparator comparator3 = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$thenBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int previousCompare = comparator2.compare(t, t2);
                        if (previousCompare != 0) {
                            return previousCompare;
                        }
                        String aired = ((Anime) t).getAired();
                        if (aired == null) {
                            aired = "";
                        }
                        String str = aired;
                        Anime it = (Anime) t2;
                        String aired2 = it.getAired();
                        if (aired2 == null) {
                            aired2 = "";
                        }
                        return ComparisonsKt.compareValues(str, aired2);
                    }
                };
                return CollectionsKt.sortedWith(filtered, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$thenBy$2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int previousCompare = comparator3.compare(t, t2);
                        if (previousCompare != 0) {
                            return previousCompare;
                        }
                        Anime it = (Anime) t2;
                        return ComparisonsKt.compareValues(Integer.valueOf(((Anime) t).getId()), Integer.valueOf(it.getId()));
                    }
                });
            case 5:
                return CollectionsKt.sortedWith(filtered, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$sortedByDescending$2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Anime it = (Anime) t;
                        return ComparisonsKt.compareValues(Long.valueOf(((Anime) t2).getViews()), Long.valueOf(it.getViews()));
                    }
                });
            case 6:
                return CollectionsKt.sortedWith(filtered, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$sortedBy$2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Anime it = (Anime) t2;
                        return ComparisonsKt.compareValues(Long.valueOf(((Anime) t).getViews()), Long.valueOf(it.getViews()));
                    }
                });
            case 7:
                return CollectionsKt.sortedWith(filtered, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$sortedByDescending$3
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Anime it = (Anime) t;
                        return ComparisonsKt.compareValues(Double.valueOf(((Anime) t2).getVoteAverage()), Double.valueOf(it.getVoteAverage()));
                    }
                });
            case 8:
                return CollectionsKt.sortedWith(filtered, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$sortedBy$3
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Anime it = (Anime) t2;
                        return ComparisonsKt.compareValues(Double.valueOf(((Anime) t).getVoteAverage()), Double.valueOf(it.getVoteAverage()));
                    }
                });
            case 9:
                return CollectionsKt.sortedWith(filtered, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$sortedByDescending$4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Anime it = (Anime) t;
                        return ComparisonsKt.compareValues(Integer.valueOf(((Anime) t2).getEpisodeCount()), Integer.valueOf(it.getEpisodeCount()));
                    }
                });
            case 10:
                return CollectionsKt.sortedWith(filtered, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$sortedBy$4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Anime it = (Anime) t2;
                        return ComparisonsKt.compareValues(Integer.valueOf(((Anime) t).getEpisodeCount()), Integer.valueOf(it.getEpisodeCount()));
                    }
                });
            case 11:
                return CollectionsKt.sortedWith(filtered, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$sortedByDescending$5
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Anime it = (Anime) t;
                        return ComparisonsKt.compareValues(Integer.valueOf(((Anime) t2).getId()), Integer.valueOf(it.getId()));
                    }
                });
            case 12:
                return CollectionsKt.sortedWith(filtered, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic$apply$$inlined$sortedByDescending$6
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Anime it = (Anime) t;
                        return ComparisonsKt.compareValues(((Anime) t2).getUpdatedAt(), it.getUpdatedAt());
                    }
                });
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
