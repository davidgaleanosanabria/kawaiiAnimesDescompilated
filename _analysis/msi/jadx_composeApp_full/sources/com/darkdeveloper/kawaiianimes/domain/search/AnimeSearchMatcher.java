package com.darkdeveloper.kawaiianimes.domain.search;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AnimeSearchMatcher.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u001f B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\u0005J\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\f\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\bJ3\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0013\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u0014J4\u0010\u0015\u001a\u00020\u00162\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J$\u0010\u0019\u001a\u00020\u00162\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0002J$\u0010\u001a\u001a\u00020\u00162\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002Ê\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002¨\u0006!"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher;", "", "<init>", "()V", "normalizeForSearch", "", "text", "tokenize", "", "normalized", "rankCandidates", "", "rawQuery", "candidates", "Lcom/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher$SearchCandidate;", "scoreCandidate", "queryNorm", "queryCompact", "queryTokens", "candidate", "scoreCandidate$KawaiiAnimesKMP_composeApp", "matchesTokens", "", "targetWords", "targetCompact", "allWordPrefixesUnordered", "allWordPrefixesInOrder", "foldMultiChar", "ch", "", "foldSingleChar", "SearchCandidate", "ScoredCandidate", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAnimeSearchMatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeSearchMatcher.kt\ncom/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n777#2:244\n873#2,2:245\n1745#2:247\n1820#2,3:248\n1745#2:251\n1820#2,3:252\n777#2:255\n873#2,2:256\n2091#2,3:258\n2091#2,3:261\n1945#2,2:264\n2091#2,3:266\n1947#2:269\n1945#2,2:270\n2091#2,3:272\n1947#2:275\n1945#2,2:276\n2091#2,3:278\n1947#2:281\n*S KotlinDebug\n*F\n+ 1 AnimeSearchMatcher.kt\ncom/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher\n*L\n67#1:244\n67#1:245,2\n105#1:247\n105#1:248,3\n133#1:251\n133#1:252,3\n134#1:255\n134#1:256,2\n139#1:258,3\n146#1:261,3\n158#1:264,2\n158#1:266,3\n158#1:269\n179#1:270,2\n180#1:272,3\n179#1:275\n190#1:276,2\n191#1:278,3\n190#1:281\n*E\n"})
public final class AnimeSearchMatcher {
    public static final AnimeSearchMatcher INSTANCE = new AnimeSearchMatcher();

    @JvmField
    private static int $stable;

    private AnimeSearchMatcher() {
    }

    /* JADX INFO: compiled from: AnimeSearchMatcher.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher$SearchCandidate.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011Ê\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001c"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher$SearchCandidate;", "", "id", "", "name", "", "nameAlternative", "views", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;J)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getNameAlternative", "getViews", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class SearchCandidate {
        private final int id;
        private final String name;
        private final String nameAlternative;
        private final long views;

        @JvmField
        private static int $stable;

        private int component1() {
            return this.id;
        }

        private String component2() {
            return this.name;
        }

        private String component3() {
            return this.nameAlternative;
        }

        private long component4() {
            return this.views;
        }

        private static SearchCandidate copy(int id, String name, String nameAlternative, long views) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new SearchCandidate(id, name, nameAlternative, views);
        }

        public final String toString() {
            return "SearchCandidate(id=" + this.id + ", name=" + this.name + ", nameAlternative=" + this.nameAlternative + ", views=" + this.views + ")";
        }

        public final int hashCode() {
            return (((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + (this.nameAlternative == null ? 0 : this.nameAlternative.hashCode())) * 31) + Long.hashCode(this.views);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchCandidate)) {
                return false;
            }
            SearchCandidate searchCandidate = (SearchCandidate) other;
            return this.id == searchCandidate.id && Intrinsics.areEqual(this.name, searchCandidate.name) && Intrinsics.areEqual(this.nameAlternative, searchCandidate.nameAlternative) && this.views == searchCandidate.views;
        }

        public SearchCandidate(int id, String name, String nameAlternative, long views) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.id = id;
            this.name = name;
            this.nameAlternative = nameAlternative;
            this.views = views;
        }

        private /* synthetic */ SearchCandidate(int i, String str, String str2, long j, int i2) {
            this(i, str, str2, (i2 & 8) != 0 ? 0L : j);
        }

        public final int getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getNameAlternative() {
            return this.nameAlternative;
        }

        public final long getViews() {
            return this.views;
        }

        private static /* synthetic */ SearchCandidate copy$default$4e78b4b7(SearchCandidate searchCandidate, int i, String str, String str2, long j, int i2) {
            if ((i2 & 1) != 0) {
                i = searchCandidate.id;
            }
            if ((i2 & 2) != 0) {
                str = searchCandidate.name;
            }
            if ((i2 & 4) != 0) {
                str2 = searchCandidate.nameAlternative;
            }
            if ((i2 & 8) != 0) {
                j = searchCandidate.views;
            }
            String str3 = str;
            Intrinsics.checkNotNullParameter(str3, "name");
            return new SearchCandidate(i, str3, str2, j);
        }
    }

    private static List<String> tokenize(String normalized) {
        Intrinsics.checkNotNullParameter(normalized, "normalized");
        if (normalized.length() == 0) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$filterTo$iv$iv = StringsKt.split$default(normalized, new char[]{' '}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (((String) element$iv$iv).length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00e6  */
    private int scoreCandidate$KawaiiAnimesKMP_composeApp(String queryNorm, String queryCompact, List<String> queryTokens, SearchCandidate candidate) {
        boolean z;
        List listEmptyList;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Intrinsics.checkNotNullParameter(queryNorm, "queryNorm");
        Intrinsics.checkNotNullParameter(queryCompact, "queryCompact");
        Intrinsics.checkNotNullParameter(queryTokens, "queryTokens");
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        String nameNorm = normalizeForSearch(candidate.getName());
        List<String> list = tokenize(nameNorm);
        String nameCompact = CollectionsKt.joinToString$default(list, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        String nameAlternative = candidate.getNameAlternative();
        if (nameAlternative == null) {
            nameAlternative = "";
        }
        String altRaw = nameAlternative;
        List<String> list2 = tokenize(normalizeForSearch(altRaw));
        String altCompact = CollectionsKt.joinToString$default(list2, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        boolean matchesName = matchesTokens(queryTokens, queryCompact, list, nameCompact);
        boolean matchesAlt = (!list2.isEmpty()) && matchesTokens(queryTokens, queryCompact, list2, altCompact);
        if (matchesName || matchesAlt) {
            z = false;
        } else if ((!list2.isEmpty()) && matchesTokens(queryTokens, queryCompact, CollectionsKt.plus(list, list2), nameCompact + altCompact)) {
            z = true;
        } else {
            z = false;
        }
        boolean matchesCombined = z;
        if (!matchesName && !matchesAlt && !matchesCombined) {
            return 0;
        }
        if (StringsKt.isBlank(altRaw)) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            Iterable $this$map$iv = StringsKt.split$default(altRaw, new char[]{',', ';', '/', '|'}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String p0 = (String) item$iv$iv;
                destination$iv$iv.add(normalizeForSearch(p0));
            }
            Iterable $this$filterTo$iv$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                if (((String) element$iv$iv).length() > 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            listEmptyList = (List) destination$iv$iv2;
        }
        List altVariants = listEmptyList;
        if (Intrinsics.areEqual(nameNorm, queryNorm) || (queryCompact.length() >= 2 && Intrinsics.areEqual(nameCompact, queryCompact))) {
            i = 10000;
        } else {
            List $this$any$iv = altVariants;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z4 = false;
                        break;
                    }
                    String it2 = (String) it.next();
                    if (Intrinsics.areEqual(it2, queryNorm) || (queryCompact.length() >= 2 && Intrinsics.areEqual(StringsKt.replace$default(it2, " ", "", false, 4, (Object) null), queryCompact))) {
                        z4 = true;
                        break;
                    }
                }
            } else {
                z4 = false;
                break;
            }
            if (z4) {
                i = 9000;
            } else if (StringsKt.startsWith$default(nameNorm, queryNorm + " ", false, 2, (Object) null) || (queryTokens.size() == 1 && Intrinsics.areEqual(CollectionsKt.firstOrNull(list), queryTokens.get(0)))) {
                i = 8000;
            } else if (StringsKt.startsWith$default(nameNorm, queryNorm, false, 2, (Object) null) || (queryCompact.length() >= 2 && StringsKt.startsWith$default(nameCompact, queryCompact, false, 2, (Object) null))) {
                i = 7200;
            } else if (matchesName && allWordPrefixesInOrder(queryTokens, list)) {
                i = 6200;
            } else if (matchesName && allWordPrefixesUnordered(queryTokens, list)) {
                i = 5200;
            } else {
                List $this$any$iv2 = altVariants;
                if (!($this$any$iv2 instanceof Collection) || !$this$any$iv2.isEmpty()) {
                    Iterator it3 = $this$any$iv2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z5 = false;
                            break;
                        }
                        if (StringsKt.startsWith$default((String) it3.next(), queryNorm, false, 2, (Object) null)) {
                            z5 = true;
                            break;
                        }
                    }
                } else {
                    z5 = false;
                    break;
                }
                if (z5) {
                    i = 4400;
                } else if (matchesAlt && allWordPrefixesUnordered(queryTokens, list2)) {
                    i = 3600;
                } else if (matchesName) {
                    i = 2800;
                } else {
                    i = matchesAlt ? 2200 : 1600;
                }
            }
        }
        int baseScore = i;
        String firstQueryToken = (String) CollectionsKt.first(queryTokens);
        String str = (String) CollectionsKt.firstOrNull(list);
        boolean z6 = str != null && StringsKt.startsWith$default(str, firstQueryToken, false, 2, (Object) null);
        int bonus = z6 ? 350 : 0;
        if (matchesName) {
            List<String> $this$all$iv = queryTokens;
            if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                Iterator it4 = $this$all$iv.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z3 = true;
                        break;
                    }
                    String token = (String) it4.next();
                    List<String> $this$any$iv3 = list;
                    if (!($this$any$iv3 instanceof Collection) || !$this$any$iv3.isEmpty()) {
                        Iterator it5 = $this$any$iv3.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                z2 = false;
                                break;
                            }
                            if (Intrinsics.areEqual((String) it5.next(), token)) {
                                z2 = true;
                                break;
                            }
                        }
                    } else {
                        z2 = false;
                        break;
                        break;
                    }
                    if (!z2) {
                        z3 = false;
                        break;
                    }
                }
            } else {
                z3 = true;
                break;
            }
            if (z3) {
                bonus += 200;
            }
        }
        int lengthPenalty = RangesKt.coerceAtMost(list.size(), 24) * 5;
        return RangesKt.coerceAtLeast((baseScore + bonus) - lengthPenalty, 1);
    }

    private static boolean matchesTokens(List<String> queryTokens, String queryCompact, List<String> targetWords, String targetCompact) {
        boolean z;
        if (targetWords.isEmpty()) {
            return false;
        }
        if (queryCompact.length() >= 3 && StringsKt.contains$default(targetCompact, queryCompact, false, 2, (Object) null)) {
            return true;
        }
        if (queryTokens.size() == 1 && queryCompact.length() == 2 && StringsKt.startsWith$default(targetCompact, queryCompact, false, 2, (Object) null)) {
            return true;
        }
        List<String> $this$all$iv = queryTokens;
        if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
            for (String qToken : $this$all$iv) {
                List<String> $this$any$iv = targetWords;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String word = (String) it.next();
                            if (StringsKt.startsWith$default(word, qToken, false, 2, (Object) null) || ((queryTokens.size() == 1 || qToken.length() >= 3) && StringsKt.contains$default(word, qToken, false, 2, (Object) null))) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                    break;
                }
                if (!z) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    private static boolean allWordPrefixesUnordered(List<String> queryTokens, List<String> targetWords) {
        boolean z;
        List<String> $this$all$iv = queryTokens;
        if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
            for (String qToken : $this$all$iv) {
                List<String> $this$any$iv = targetWords;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (StringsKt.startsWith$default((String) it.next(), qToken, false, 2, (Object) null)) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                    break;
                }
                if (!z) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    private static boolean allWordPrefixesInOrder(List<String> queryTokens, List<String> targetWords) {
        int searchFrom = 0;
        for (String qToken : queryTokens) {
            int foundAt = -1;
            int size = targetWords.size();
            for (int i = searchFrom; i < size; i++) {
                if (StringsKt.startsWith$default(targetWords.get(i), qToken, false, 2, (Object) null)) {
                    foundAt = i;
                    break;
                }
            }
            if (foundAt < 0) {
                return false;
            }
            searchFrom = foundAt + 1;
        }
        return true;
    }

    private static String foldMultiChar(char ch) {
        switch (ch) {
            case 198:
            case 230:
                return "ae";
            case 223:
                return "ss";
            case 338:
            case 339:
                return "oe";
            default:
                return null;
        }
    }

    private static char foldSingleChar(char ch) {
        switch (ch) {
            case 224:
            case 225:
            case 226:
            case 227:
            case 228:
            case 229:
            case 257:
            case 259:
            case 261:
                return 'a';
            case 231:
            case 263:
            case 269:
                return 'c';
            case 232:
            case 233:
            case 234:
            case 235:
            case 275:
            case 279:
            case 281:
            case 283:
                return 'e';
            case 236:
            case 237:
            case 238:
            case 239:
            case 299:
            case 303:
            case 305:
                return 'i';
            case 241:
            case 324:
            case 328:
                return 'n';
            case 242:
            case 243:
            case 244:
            case 245:
            case 246:
            case 248:
            case 333:
            case 337:
                return 'o';
            case 249:
            case 250:
            case 251:
            case 252:
            case 363:
            case 369:
            case 371:
                return 'u';
            case 253:
            case 255:
                return 'y';
            case 273:
                return 'd';
            case 322:
                return 'l';
            case 347:
            case 351:
            case 353:
                return 's';
            case 378:
            case 380:
            case 382:
                return 'z';
            default:
                return ch;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AnimeSearchMatcher.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher$ScoredCandidate.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher$ScoredCandidate;", "", "id", "", "score", "views", "", "nameLength", "<init>", "(IIJI)V", "getId", "()I", "getScore", "getViews", "()J", "getNameLength", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp"})
    static final /* data */ class ScoredCandidate {
        private final int id;
        private final int score;
        private final long views;
        private final int nameLength;

        private int component1() {
            return this.id;
        }

        private int component2() {
            return this.score;
        }

        private long component3() {
            return this.views;
        }

        private int component4() {
            return this.nameLength;
        }

        private static ScoredCandidate copy(int id, int score, long views, int nameLength) {
            return new ScoredCandidate(id, score, views, nameLength);
        }

        public final String toString() {
            int i = this.id;
            int i2 = this.score;
            long j = this.views;
            int i3 = this.nameLength;
            return "ScoredCandidate(id=" + i + ", score=" + i2 + ", views=" + j + ", nameLength=" + i + ")";
        }

        public final int hashCode() {
            return (((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.score)) * 31) + Long.hashCode(this.views)) * 31) + Integer.hashCode(this.nameLength);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScoredCandidate)) {
                return false;
            }
            ScoredCandidate scoredCandidate = (ScoredCandidate) other;
            return this.id == scoredCandidate.id && this.score == scoredCandidate.score && this.views == scoredCandidate.views && this.nameLength == scoredCandidate.nameLength;
        }

        public ScoredCandidate(int id, int score, long views, int nameLength) {
            this.id = id;
            this.score = score;
            this.views = views;
            this.nameLength = nameLength;
        }

        public final int getId() {
            return this.id;
        }

        public final int getScore() {
            return this.score;
        }

        public final long getViews() {
            return this.views;
        }

        public final int getNameLength() {
            return this.nameLength;
        }

        private static /* synthetic */ ScoredCandidate copy$default$436e4a5b(ScoredCandidate scoredCandidate, int i, int i2, long j, int i3, int i4) {
            if ((i4 & 1) != 0) {
                i = scoredCandidate.id;
            }
            if ((i4 & 2) != 0) {
                i2 = scoredCandidate.score;
            }
            if ((i4 & 4) != 0) {
                j = scoredCandidate.views;
            }
            if ((i4 & 8) != 0) {
                i3 = scoredCandidate.nameLength;
            }
            return new ScoredCandidate(i, i2, j, i3);
        }
    }

    private String normalizeForSearch(String text) {
        String str;
        char c;
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(text.length());
        boolean lastWasSpace = true;
        int length = text.length();
        for (int i = 0; i < length; i++) {
            char rawChar = text.charAt(i);
            boolean z = 768 <= rawChar && rawChar < 880;
            if (!z) {
                switch (rawChar) {
                    case 198:
                    case 230:
                        str = "ae";
                        break;
                    case 223:
                        str = "ss";
                        break;
                    case 338:
                    case 339:
                        str = "oe";
                        break;
                    default:
                        str = null;
                        break;
                }
                String mapped = str;
                if (str != null) {
                    int length2 = mapped.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        char c2 = mapped.charAt(i2);
                        sb.append(c2);
                    }
                    lastWasSpace = false;
                } else {
                    char lowerCase = Character.toLowerCase(rawChar);
                    switch (lowerCase) {
                        case 224:
                        case 225:
                        case 226:
                        case 227:
                        case 228:
                        case 229:
                        case 257:
                        case 259:
                        case 261:
                            c = 'a';
                            break;
                        case 231:
                        case 263:
                        case 269:
                            c = 'c';
                            break;
                        case 232:
                        case 233:
                        case 234:
                        case 235:
                        case 275:
                        case 279:
                        case 281:
                        case 283:
                            c = 'e';
                            break;
                        case 236:
                        case 237:
                        case 238:
                        case 239:
                        case 299:
                        case 303:
                        case 305:
                            c = 'i';
                            break;
                        case 241:
                        case 324:
                        case 328:
                            c = 'n';
                            break;
                        case 242:
                        case 243:
                        case 244:
                        case 245:
                        case 246:
                        case 248:
                        case 333:
                        case 337:
                            c = 'o';
                            break;
                        case 249:
                        case 250:
                        case 251:
                        case 252:
                        case 363:
                        case 369:
                        case 371:
                            c = 'u';
                            break;
                        case 253:
                        case 255:
                            c = 'y';
                            break;
                        case 273:
                            c = 'd';
                            break;
                        case 322:
                            c = 'l';
                            break;
                        case 347:
                        case 351:
                        case 353:
                            c = 's';
                            break;
                        case 378:
                        case 380:
                        case 382:
                            c = 'z';
                            break;
                        default:
                            c = lowerCase;
                            break;
                    }
                    char folded = c;
                    if (Character.isLetterOrDigit(c)) {
                        sb.append(folded);
                        lastWasSpace = false;
                    } else if (!lastWasSpace) {
                        sb.append(' ');
                        lastWasSpace = true;
                    }
                }
            }
        }
        if ((sb.length() > 0) && sb.charAt(sb.length() - 1) == ' ') {
            sb.setLength(sb.length() - 1);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0400  */
    /* JADX WARN: Code duplicated, block: B:125:0x0415  */
    /* JADX WARN: Code duplicated, block: B:127:0x0423  */
    /* JADX WARN: Code duplicated, block: B:129:0x0430  */
    /* JADX WARN: Code duplicated, block: B:132:0x0443  */
    /* JADX WARN: Code duplicated, block: B:137:0x0466  */
    /* JADX WARN: Code duplicated, block: B:138:0x046c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0471  */
    /* JADX WARN: Code duplicated, block: B:143:0x0481  */
    /* JADX WARN: Code duplicated, block: B:145:0x0486  */
    /* JADX WARN: Code duplicated, block: B:146:0x048c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0491  */
    /* JADX WARN: Code duplicated, block: B:149:0x0497  */
    /* JADX WARN: Code duplicated, block: B:211:0x0462 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x045e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:? A[LOOP:5: B:130:0x0439->B:213:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0175  */
    public final List<Integer> rankCandidates(String rawQuery, List<SearchCandidate> candidates) {
        boolean z;
        ArrayList arrayListEmptyList;
        int i;
        int iCoerceAtLeast;
        boolean z2;
        boolean z3;
        boolean z4;
        Iterable iterable;
        Iterator it;
        boolean z5;
        boolean z6;
        Intrinsics.checkNotNullParameter(rawQuery, "rawQuery");
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        String queryNorm = normalizeForSearch(rawQuery);
        List<String> list = tokenize(queryNorm);
        if (list.isEmpty() || candidates.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        String queryCompact = CollectionsKt.joinToString$default(list, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        ArrayList scored = new ArrayList(Math.min(candidates.size(), 128));
        for (SearchCandidate candidate : candidates) {
            Intrinsics.checkNotNullParameter(queryNorm, "queryNorm");
            Intrinsics.checkNotNullParameter(queryCompact, "queryCompact");
            Intrinsics.checkNotNullParameter(list, "queryTokens");
            Intrinsics.checkNotNullParameter(candidate, "candidate");
            String strNormalizeForSearch = normalizeForSearch(candidate.getName());
            List<String> list2 = tokenize(strNormalizeForSearch);
            String strJoinToString$default = CollectionsKt.joinToString$default(list2, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            String nameAlternative = candidate.getNameAlternative();
            if (nameAlternative == null) {
                nameAlternative = "";
            }
            String str = nameAlternative;
            List<String> list3 = tokenize(normalizeForSearch(str));
            String strJoinToString$default2 = CollectionsKt.joinToString$default(list3, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            boolean zMatchesTokens = matchesTokens(list, queryCompact, list2, strJoinToString$default);
            boolean z7 = (!list3.isEmpty()) && matchesTokens(list, queryCompact, list3, strJoinToString$default2);
            if (zMatchesTokens || z7) {
                z = false;
            } else if ((!list3.isEmpty()) && matchesTokens(list, queryCompact, CollectionsKt.plus(list2, list3), strJoinToString$default + strJoinToString$default2)) {
                z = true;
            } else {
                z = false;
            }
            boolean z8 = z;
            if (zMatchesTokens || z7 || z8) {
                if (StringsKt.isBlank(str)) {
                    arrayListEmptyList = CollectionsKt.emptyList();
                } else {
                    List listSplit$default = StringsKt.split$default(str, new char[]{',', ';', '/', '|'}, false, 0, 6, (Object) null);
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                    Iterator it2 = listSplit$default.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(normalizeForSearch((String) it2.next()));
                    }
                    ArrayList arrayList2 = arrayList;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (((String) obj).length() > 0) {
                            arrayList3.add(obj);
                        }
                    }
                    arrayListEmptyList = arrayList3;
                }
                Iterable iterable2 = arrayListEmptyList;
                if (Intrinsics.areEqual(strNormalizeForSearch, queryNorm) || (queryCompact.length() >= 2 && Intrinsics.areEqual(strJoinToString$default, queryCompact))) {
                    i = 10000;
                } else {
                    Iterable iterable3 = iterable2;
                    if (!(iterable3 instanceof Collection) || !((Collection) iterable3).isEmpty()) {
                        Iterator it3 = iterable3.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z4 = false;
                                break;
                            }
                            String str2 = (String) it3.next();
                            if (Intrinsics.areEqual(str2, queryNorm) || (queryCompact.length() >= 2 && Intrinsics.areEqual(StringsKt.replace$default(str2, " ", "", false, 4, (Object) null), queryCompact))) {
                                z4 = true;
                                break;
                            }
                        }
                    } else {
                        z4 = false;
                        break;
                    }
                    if (z4) {
                        i = 9000;
                    } else if (StringsKt.startsWith$default(strNormalizeForSearch, queryNorm + " ", false, 2, (Object) null) || (list.size() == 1 && Intrinsics.areEqual(CollectionsKt.firstOrNull(list2), list.get(0)))) {
                        i = 8000;
                    } else if (StringsKt.startsWith$default(strNormalizeForSearch, queryNorm, false, 2, (Object) null) || (queryCompact.length() >= 2 && StringsKt.startsWith$default(strJoinToString$default, queryCompact, false, 2, (Object) null))) {
                        i = 7200;
                    } else if (zMatchesTokens) {
                        int i2 = 0;
                        Iterator<String> it4 = list.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z6 = true;
                                break;
                            }
                            String next = it4.next();
                            int i3 = -1;
                            int size = list2.size();
                            for (int i4 = i2; i4 < size; i4++) {
                                if (StringsKt.startsWith$default(list2.get(i4), next, false, 2, (Object) null)) {
                                    i3 = i4;
                                    break;
                                }
                            }
                            if (i3 < 0) {
                                z6 = false;
                                break;
                            }
                            i2 = i3 + 1;
                        }
                        if (z6) {
                            i = 6200;
                        } else if (zMatchesTokens || !allWordPrefixesUnordered(list, list2)) {
                            iterable = iterable2;
                            if (!(iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                                z5 = false;
                                break;
                            }
                            it = iterable.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (StringsKt.startsWith$default((String) it.next(), queryNorm, false, 2, (Object) null)) {
                                    z5 = true;
                                    break;
                                }
                            }
                            if (z5) {
                                i = 4400;
                            } else if (!z7 && allWordPrefixesUnordered(list, list3)) {
                                i = 3600;
                            } else if (zMatchesTokens) {
                                i = 2800;
                            } else if (z7) {
                                i = 2200;
                            } else {
                                i = 1600;
                            }
                        } else {
                            i = 5200;
                        }
                    } else if (zMatchesTokens) {
                        iterable = iterable2;
                        if (!(iterable instanceof Collection)) {
                            it = iterable.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (StringsKt.startsWith$default((String) it.next(), queryNorm, false, 2, (Object) null)) {
                                    z5 = true;
                                    break;
                                }
                            }
                        } else {
                            it = iterable.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (StringsKt.startsWith$default((String) it.next(), queryNorm, false, 2, (Object) null)) {
                                    z5 = true;
                                    break;
                                }
                            }
                        }
                        if (z5) {
                            i = 4400;
                        } else if (!z7) {
                            if (zMatchesTokens) {
                                i = 2800;
                            } else if (z7) {
                                i = 2200;
                            } else {
                                i = 1600;
                            }
                        } else if (zMatchesTokens) {
                            i = 2800;
                        } else if (z7) {
                            i = 2200;
                        } else {
                            i = 1600;
                        }
                    } else {
                        iterable = iterable2;
                        if (!(iterable instanceof Collection)) {
                            it = iterable.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (StringsKt.startsWith$default((String) it.next(), queryNorm, false, 2, (Object) null)) {
                                    z5 = true;
                                    break;
                                }
                            }
                        } else {
                            it = iterable.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (StringsKt.startsWith$default((String) it.next(), queryNorm, false, 2, (Object) null)) {
                                    z5 = true;
                                    break;
                                }
                            }
                        }
                        if (z5) {
                            i = 4400;
                        } else if (!z7) {
                            if (zMatchesTokens) {
                                i = 2800;
                            } else if (z7) {
                                i = 2200;
                            } else {
                                i = 1600;
                            }
                        } else if (zMatchesTokens) {
                            i = 2800;
                        } else if (z7) {
                            i = 2200;
                        } else {
                            i = 1600;
                        }
                    }
                }
                int i5 = i;
                String str3 = (String) CollectionsKt.first(list);
                String str4 = (String) CollectionsKt.firstOrNull(list2);
                boolean z9 = str4 != null && StringsKt.startsWith$default(str4, str3, false, 2, (Object) null);
                int i6 = z9 ? 350 : 0;
                if (zMatchesTokens) {
                    List<String> list4 = list;
                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                        Iterator<T> it5 = list4.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                z3 = true;
                                break;
                            }
                            String str5 = (String) it5.next();
                            List<String> list5 = list2;
                            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                Iterator<T> it6 = list5.iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        z2 = false;
                                        break;
                                    }
                                    if (Intrinsics.areEqual((String) it6.next(), str5)) {
                                        z2 = true;
                                        break;
                                    }
                                }
                            } else {
                                z2 = false;
                                break;
                                break;
                            }
                            if (!z2) {
                                z3 = false;
                                break;
                            }
                        }
                    } else {
                        z3 = true;
                        break;
                    }
                    if (z3) {
                        i6 += 200;
                    }
                }
                iCoerceAtLeast = RangesKt.coerceAtLeast((i5 + i6) - (RangesKt.coerceAtMost(list2.size(), 24) * 5), 1);
            } else {
                iCoerceAtLeast = 0;
            }
            int score = iCoerceAtLeast;
            if (iCoerceAtLeast > 0) {
                scored.add(new ScoredCandidate(candidate.getId(), score, candidate.getViews(), candidate.getName().length()));
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.domain.search.AnimeSearchMatcher$rankCandidates$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                AnimeSearchMatcher.ScoredCandidate it7 = (AnimeSearchMatcher.ScoredCandidate) t;
                return ComparisonsKt.compareValues(Integer.valueOf(((AnimeSearchMatcher.ScoredCandidate) t2).getScore()), Integer.valueOf(it7.getScore()));
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.domain.search.AnimeSearchMatcher$rankCandidates$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                AnimeSearchMatcher.ScoredCandidate it7 = (AnimeSearchMatcher.ScoredCandidate) t;
                return ComparisonsKt.compareValues(Long.valueOf(((AnimeSearchMatcher.ScoredCandidate) t2).getViews()), Long.valueOf(it7.getViews()));
            }
        };
        final Comparator comparator3 = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.domain.search.AnimeSearchMatcher$rankCandidates$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator2.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                AnimeSearchMatcher.ScoredCandidate it7 = (AnimeSearchMatcher.ScoredCandidate) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(((AnimeSearchMatcher.ScoredCandidate) t).getNameLength()), Integer.valueOf(it7.getNameLength()));
            }
        };
        CollectionsKt.sortWith(scored, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.domain.search.AnimeSearchMatcher$rankCandidates$$inlined$thenBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator3.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                AnimeSearchMatcher.ScoredCandidate it7 = (AnimeSearchMatcher.ScoredCandidate) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(((AnimeSearchMatcher.ScoredCandidate) t).getId()), Integer.valueOf(it7.getId()));
            }
        });
        ArrayList $this$map$iv = scored;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ScoredCandidate p0 = (ScoredCandidate) item$iv$iv;
            destination$iv$iv.add(Integer.valueOf(p0.getId()));
        }
        return (List) destination$iv$iv;
    }
}
