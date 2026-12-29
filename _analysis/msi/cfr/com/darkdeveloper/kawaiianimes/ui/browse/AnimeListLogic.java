/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeFilters;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeSort;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J/\u0010\f\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00052\u0006\u0010\u000f\u001a\u0002H\r2\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000bH\u0002J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002\u00ca\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeListLogic;", "", "<init>", "()V", "apply", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "animes", "filters", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeFilters;", "years", "", "cycle", "T", "options", "current", "step", "", "(Ljava/util/List;Ljava/lang/Object;I)Ljava/lang/Object;", "typeLabel", "type", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "statusLabel", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "matches", "", "anime", "needle", "yearOf", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nAnimeListLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeListLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/AnimeListLogic\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,90:1\n777#2:91\n873#2,2:92\n1227#2:94\n1239#2:95\n1239#2:96\n1227#2:97\n1239#2:98\n1227#2:99\n1239#2:100\n1227#2:101\n1239#2:102\n1239#2:103\n1801#2,10:104\n2199#2:114\n2200#2:116\n1811#2:117\n1#3:115\n1#3:118\n1092#4,2:119\n*S KotlinDebug\n*F\n+ 1 AnimeListLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/AnimeListLogic\n*L\n36#1:91\n36#1:92,2\n43#1:94\n44#1:95\n47#1:96\n48#1:97\n49#1:98\n50#1:99\n51#1:100\n52#1:101\n53#1:102\n54#1:103\n59#1:104,10\n59#1:114\n59#1:116\n59#1:117\n59#1:115\n88#1:119,2\n*E\n"})
public final class AnimeListLogic {
    public static final AnimeListLogic INSTANCE = new AnimeListLogic();
    @JvmField
    private static int $stable;

    private AnimeListLogic() {
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static List<Anime> apply(List<Anime> animes, AnimeFilters filters) {
        Intrinsics.checkNotNullParameter(animes /* !! */ , (String)"animes");
        Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
        needle = GenreFilter.normalize(filters.getQuery());
        animes /* !! */  = animes /* !! */ ;
        destination$iv$iv = new ArrayList<E>();
        $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
        while ($this$filterTo$iv$iv.hasNext()) {
            block21: {
                element$iv$iv = $this$filterTo$iv$iv.next();
                anime = (Anime)element$iv$iv;
                if (((CharSequence)needle).length() == 0) break block21;
                var7_7 = needle;
                var6_6 = anime;
                if (StringsKt.contains$default((CharSequence)GenreFilter.normalize(var6_6.getName()), (CharSequence)var7_7, (boolean)false, (int)2, null)) ** GOTO lbl-1000
                v0 = var6_6.getNameAlternative();
                if (v0 != null) {
                    var6_6 = v0;
                    v1 = StringsKt.contains$default((CharSequence)GenreFilter.normalize((String)var6_6), (CharSequence)var7_7, (boolean)false, (int)2, null);
                } else {
                    v1 = false;
                }
                if (v1) lbl-1000:
                // 2 sources

                {
                    v2 = true;
                } else {
                    v2 = false;
                }
                if (!v2) ** GOTO lbl-1000
            }
            if (!(filters.getType() != null && anime.getType() != filters.getType() || filters.getStatus() != null && anime.getStatus() != filters.getStatus() || filters.getYear() != null && !Intrinsics.areEqual((Object)AnimeListLogic.yearOf(anime), (Object)filters.getYear()))) {
                v3 = true;
            } else lbl-1000:
            // 2 sources

            {
                v3 = false;
            }
            if (!v3) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        filtered = (List)var3_3;
        switch (WhenMappings.$EnumSwitchMapping$0[var1_1.getSort().ordinal()]) {
            case 1: {
                filtered = (Iterable)filtered;
                return CollectionsKt.sortedWith((Iterable)filtered, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        Anime it = (Anime)a;
                        Comparable comparable2 = (Comparable)((Object)GenreFilter.normalize(it.getName()));
                        it = (Anime)((Object)comparable);
                        comparable = comparable2;
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)GenreFilter.normalize(var1_1.getName()))));
                    }
                });
            }
            case 2: {
                filtered = (Iterable)filtered;
                return CollectionsKt.sortedWith((Iterable)filtered, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        Anime it = (Anime)b;
                        Comparable comparable2 = (Comparable)((Object)GenreFilter.normalize(it.getName()));
                        it = (Anime)((Object)comparable);
                        comparable = comparable2;
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)GenreFilter.normalize(var2_2.getName()))));
                    }
                });
            }
            case 3: {
                v4 = (Iterable)filtered;
                filtered = new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        String string2 = ((Anime)(b = (Anime)b)).getAired();
                        if (string2 == null) {
                            string2 = "";
                        }
                        Anime it = (Anime)((Object)comparable);
                        comparable = (Comparable)((Object)string2);
                        String string3 = var2_2.getAired();
                        if (string3 == null) {
                            string3 = "";
                        }
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)string3)));
                    }
                };
                return CollectionsKt.sortedWith((Iterable)v4, (Comparator)new Comparator((Comparator)filtered){
                    private /* synthetic */ Comparator $this_thenByDescending;
                    {
                        void var1_1;
                        this.$this_thenByDescending = var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        int previousCompare = this.$this_thenByDescending.compare(a, b);
                        if (previousCompare != 0) {
                            void var3_3;
                            return (int)var3_3;
                        }
                        b = (Anime)b;
                        Anime it = (Anime)((Object)comparable);
                        comparable = Integer.valueOf(((Anime)b).getId());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var2_2.getId()));
                    }
                });
            }
            case 4: {
                v5 = (Iterable)filtered;
                filtered = new Comparator(){

                    public final int compare(T a, T b) {
                        CharSequence charSequence;
                        Comparable comparable;
                        a = (Anime)a;
                        Anime it = (Anime)((Object)comparable);
                        comparable = Boolean.valueOf((a = (CharSequence)((Anime)a).getAired()) == null || StringsKt.isBlank(a));
                        charSequence = ((Anime)((Object)charSequence)).getAired();
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Boolean.valueOf(charSequence == null || StringsKt.isBlank((CharSequence)charSequence)));
                    }
                };
                filtered = new Comparator((Comparator)filtered){
                    private /* synthetic */ Comparator $this_thenBy;
                    {
                        void var1_1;
                        this.$this_thenBy = var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        int previousCompare = this.$this_thenBy.compare(a, b);
                        if (previousCompare != 0) {
                            void var3_3;
                            return (int)var3_3;
                        }
                        String string2 = ((Anime)(a = (Anime)a)).getAired();
                        if (string2 == null) {
                            string2 = "";
                        }
                        Anime it = (Anime)((Object)comparable);
                        comparable = (Comparable)((Object)string2);
                        String string3 = var1_1.getAired();
                        if (string3 == null) {
                            string3 = "";
                        }
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)string3)));
                    }
                };
                return CollectionsKt.sortedWith((Iterable)v5, (Comparator)new Comparator((Comparator)filtered){
                    private /* synthetic */ Comparator $this_thenBy;
                    {
                        void var1_1;
                        this.$this_thenBy = var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        int previousCompare = this.$this_thenBy.compare(a, b);
                        if (previousCompare != 0) {
                            void var3_3;
                            return (int)var3_3;
                        }
                        a = (Anime)a;
                        Anime it = (Anime)((Object)comparable);
                        comparable = Integer.valueOf(((Anime)a).getId());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var1_1.getId()));
                    }
                });
            }
            case 5: {
                filtered = (Iterable)filtered;
                return CollectionsKt.sortedWith((Iterable)filtered, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        b = (Anime)b;
                        Anime it = (Anime)((Object)comparable);
                        comparable = Long.valueOf(((Anime)b).getViews());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Long.valueOf(var2_2.getViews()));
                    }
                });
            }
            case 6: {
                filtered = (Iterable)filtered;
                return CollectionsKt.sortedWith((Iterable)filtered, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        a = (Anime)a;
                        Anime it = (Anime)((Object)comparable);
                        comparable = Long.valueOf(((Anime)a).getViews());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Long.valueOf(var1_1.getViews()));
                    }
                });
            }
            case 7: {
                filtered = (Iterable)filtered;
                return CollectionsKt.sortedWith((Iterable)filtered, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        b = (Anime)b;
                        Anime it = (Anime)((Object)comparable);
                        comparable = Double.valueOf(((Anime)b).getVoteAverage());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Double.valueOf(var2_2.getVoteAverage()));
                    }
                });
            }
            case 8: {
                filtered = (Iterable)filtered;
                return CollectionsKt.sortedWith((Iterable)filtered, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        a = (Anime)a;
                        Anime it = (Anime)((Object)comparable);
                        comparable = Double.valueOf(((Anime)a).getVoteAverage());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Double.valueOf(var1_1.getVoteAverage()));
                    }
                });
            }
            case 9: {
                filtered = (Iterable)filtered;
                return CollectionsKt.sortedWith((Iterable)filtered, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        b = (Anime)b;
                        Anime it = (Anime)((Object)comparable);
                        comparable = Integer.valueOf(((Anime)b).getEpisodeCount());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var2_2.getEpisodeCount()));
                    }
                });
            }
            case 10: {
                filtered = (Iterable)filtered;
                return CollectionsKt.sortedWith((Iterable)filtered, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        a = (Anime)a;
                        Anime it = (Anime)((Object)comparable);
                        comparable = Integer.valueOf(((Anime)a).getEpisodeCount());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var1_1.getEpisodeCount()));
                    }
                });
            }
            case 11: {
                filtered = (Iterable)filtered;
                return CollectionsKt.sortedWith((Iterable)filtered, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        b = (Anime)b;
                        Anime it = (Anime)((Object)comparable);
                        comparable = Integer.valueOf(((Anime)b).getId());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var2_2.getId()));
                    }
                });
            }
            case 12: {
                var0 = (Iterable)var0;
                return CollectionsKt.sortedWith((Iterable)var0, (Comparator)new Comparator(){

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var2_2;
                        Comparable comparable;
                        b = (Anime)b;
                        Anime it = (Anime)((Object)comparable);
                        comparable = (Comparable)((Object)((Anime)b).getUpdatedAt());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)var2_2.getUpdatedAt())));
                    }
                });
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    public final List<String> years(List<Anime> animes) {
        void var2_2;
        Iterator iterator;
        Intrinsics.checkNotNullParameter(animes, (String)"animes");
        animes = animes;
        Collection destination$iv$iv = new ArrayList();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            Object t = iterator.next();
            Object object = t;
            object = t;
            object = (Anime)t;
            if (AnimeListLogic.yearOf((Anime)object) == null) continue;
            destination$iv$iv.add(object);
        }
        return CollectionsKt.sortedDescending((Iterable)CollectionsKt.distinct((Iterable)((List)var2_2)));
    }

    /*
     * WARNING - void declaration
     */
    private static <T> T cycle(List<? extends T> options, T current, int step) {
        List<T> list;
        void var2_3;
        void var1_2;
        Intrinsics.checkNotNullParameter(options, (String)"options");
        if (options.isEmpty()) {
            return (T)current;
        }
        int n = ((Number)(current = Integer.valueOf(options.indexOf(current)))).intValue();
        Object object = n >= 0 ? current : null;
        int index = object != null ? (Integer)object : 0;
        return options.get(Math.floorMod((int)(var1_2 + var2_3), list.size()));
    }

    public static String typeLabel(AnimeType type) {
        AnimeType animeType = type;
        switch (animeType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[animeType.ordinal()]) {
            case -1: {
                return "Todos";
            }
            case 1: {
                return "TV";
            }
            case 2: {
                return "Pel\u00edcula";
            }
            case 3: {
                return "OVA";
            }
            case 4: {
                return "ONA";
            }
            case 5: {
                return "Especial";
            }
            case 6: {
                return "Otro";
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public static String statusLabel(AnimeStatus status) {
        AnimeStatus animeStatus = status;
        switch (animeStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$2[animeStatus.ordinal()]) {
            case -1: {
                return "Todos";
            }
            case 1: {
                return "Finalizado";
            }
            case 2: {
                return "En emisi\u00f3n";
            }
            case 3: {
                return "En pausa";
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    private static boolean matches(Anime anime, String needle) {
        block6: {
            block5: {
                boolean bl;
                if (StringsKt.contains$default((CharSequence)GenreFilter.normalize(anime.getName()), (CharSequence)needle, (boolean)false, (int)2, null)) break block5;
                String string2 = anime.getNameAlternative();
                if (string2 != null) {
                    void var1_1;
                    String string3;
                    String it = string2;
                    bl = StringsKt.contains$default((CharSequence)GenreFilter.normalize(string3), (CharSequence)((CharSequence)var1_1), (boolean)false, (int)2, null);
                } else {
                    bl = false;
                }
                if (!bl) break block6;
            }
            return true;
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static String yearOf(Anime anime) {
        String string2 = anime.getAired();
        String string3 = string2;
        if (string2 == null) return null;
        String string4 = StringsKt.take((String)string3, (int)4);
        string3 = string4;
        if (string4 == null) return null;
        String string5 = string3;
        String it = string3;
        if (string3.length() != 4) return null;
        CharSequence $this$all$iv = it;
        for (int i = 0; i < $this$all$iv.length(); ++i) {
            char c = $this$all$iv.charAt(i);
            char c2 = c;
            c2 = c;
            if (Character.isDigit(c)) continue;
            return null;
        }
        boolean bl = true;
        if (!bl) return null;
        boolean bl2 = true;
        if (!bl2) return null;
        return string5;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] nArray = new int[AnimeSort.values().length];
            try {
                nArray[AnimeSort.NameAsc.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeSort.NameDesc.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeSort.Recent.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeSort.Oldest.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeSort.Views.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeSort.FewestViews.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeSort.Rating.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeSort.LowestRating.ordinal()] = 8;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeSort.Episodes.ordinal()] = 9;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeSort.FewestEpisodes.ordinal()] = 10;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeSort.Added.ordinal()] = 11;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeSort.ListAdded.ordinal()] = 12;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
            nArray = new int[AnimeType.values().length];
            try {
                nArray[AnimeType.TV.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeType.MOVIE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeType.OVA.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeType.ONA.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeType.SPECIAL.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeType.UNKNOWN.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$1 = nArray;
            nArray = new int[AnimeStatus.values().length];
            try {
                nArray[AnimeStatus.FINISHED.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeStatus.AIRING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeStatus.PAUSED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$2 = nArray;
        }
    }
}

