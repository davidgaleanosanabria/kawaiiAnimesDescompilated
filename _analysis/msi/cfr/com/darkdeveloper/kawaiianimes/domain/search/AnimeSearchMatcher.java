/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0002\u001f B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\u0005J\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\f\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\bJ3\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0013\u001a\u00020\u000eH\u0000\u00a2\u0006\u0002\b\u0014J4\u0010\u0015\u001a\u00020\u00162\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J$\u0010\u0019\u001a\u00020\u00162\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0002J$\u0010\u001a\u001a\u00020\u00162\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002\u00ca\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006!"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher;", "", "<init>", "()V", "normalizeForSearch", "", "text", "tokenize", "", "normalized", "rankCandidates", "", "rawQuery", "candidates", "Lcom/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher$SearchCandidate;", "scoreCandidate", "queryNorm", "queryCompact", "queryTokens", "candidate", "scoreCandidate$KawaiiAnimesKMP_composeApp", "matchesTokens", "", "targetWords", "targetCompact", "allWordPrefixesUnordered", "allWordPrefixesInOrder", "foldMultiChar", "ch", "", "foldSingleChar", "SearchCandidate", "ScoredCandidate", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nAnimeSearchMatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeSearchMatcher.kt\ncom/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n777#2:244\n873#2,2:245\n1745#2:247\n1820#2,3:248\n1745#2:251\n1820#2,3:252\n777#2:255\n873#2,2:256\n2091#2,3:258\n2091#2,3:261\n1945#2,2:264\n2091#2,3:266\n1947#2:269\n1945#2,2:270\n2091#2,3:272\n1947#2:275\n1945#2,2:276\n2091#2,3:278\n1947#2:281\n*S KotlinDebug\n*F\n+ 1 AnimeSearchMatcher.kt\ncom/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher\n*L\n67#1:244\n67#1:245,2\n105#1:247\n105#1:248,3\n133#1:251\n133#1:252,3\n134#1:255\n134#1:256,2\n139#1:258,3\n146#1:261,3\n158#1:264,2\n158#1:266,3\n158#1:269\n179#1:270,2\n180#1:272,3\n179#1:275\n190#1:276,2\n191#1:278,3\n190#1:281\n*E\n"})
public final class AnimeSearchMatcher {
    public static final AnimeSearchMatcher INSTANCE = new AnimeSearchMatcher();
    @JvmField
    private static int $stable;

    private AnimeSearchMatcher() {
    }

    /*
     * WARNING - void declaration
     */
    private String normalizeForSearch(String text) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        if (StringsKt.isBlank((CharSequence)text)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(text.length());
        int lastWasSpace = 1;
        int n = text.length();
        for (int i = 0; i < n; ++i) {
            char folded;
            String mapped;
            int rawChar2 = text.charAt(i);
            if (768 <= rawChar2 ? rawChar2 < 880 : false) continue;
            int n2 = rawChar2;
            if ((switch (n2) {
                case 198, 230 -> "ae";
                case 338, 339 -> "oe";
                case 223 -> "ss";
                default -> mapped = null;
            }) != null) {
                String rawChar2 = mapped;
                n2 = rawChar2.length();
                for (lastWasSpace = 0; lastWasSpace < n2; ++lastWasSpace) {
                    char c = rawChar2.charAt(lastWasSpace);
                    sb.append(c);
                }
                lastWasSpace = 0;
                continue;
            }
            n2 = Character.toLowerCase((char)rawChar2);
            if (Character.isLetterOrDigit(switch (n2) {
                case 224, 225, 226, 227, 228, 229, 257, 259, 261 -> 'a';
                case 232, 233, 234, 235, 275, 279, 281, 283 -> 'e';
                case 236, 237, 238, 239, 299, 303, 305 -> 'i';
                case 242, 243, 244, 245, 246, 248, 333, 337 -> 'o';
                case 249, 250, 251, 252, 363, 369, 371 -> 'u';
                case 241, 324, 328 -> 'n';
                case 231, 263, 269 -> 'c';
                case 253, 255 -> 'y';
                case 347, 351, 353 -> 's';
                case 378, 380, 382 -> 'z';
                case 322 -> 'l';
                case 273 -> 'd';
                default -> folded = (char)n2;
            })) {
                sb.append(folded);
                lastWasSpace = 0;
                continue;
            }
            if (lastWasSpace != 0) continue;
            sb.append(' ');
            lastWasSpace = 1;
        }
        if (((CharSequence)sb).length() > 0) {
            StringBuilder stringBuilder = sb;
            if (stringBuilder.charAt(stringBuilder.length() - 1) == ' ') {
                StringBuilder stringBuilder2 = sb;
                stringBuilder2.setLength(stringBuilder2.length() - 1);
            }
        }
        String string2 = var2_2.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString(...)");
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    private static List<String> tokenize(String normalized) {
        void var1_1;
        Iterator iterator;
        Intrinsics.checkNotNullParameter((Object)normalized, (String)"normalized");
        if (((CharSequence)normalized).length() == 0) {
            return CollectionsKt.emptyList();
        }
        CharSequence charSequence = (CharSequence)normalized;
        char[] cArray = new char[1];
        normalized = cArray;
        cArray[0] = 32;
        normalized = StringsKt.split$default((CharSequence)charSequence, (char[])normalized, (boolean)false, (int)0, (int)6, null);
        Collection destination$iv$iv = new ArrayList();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void var2_2;
            Object element$iv$iv = iterator.next();
            String string2 = (String)element$iv$iv;
            if (!(((CharSequence)string2).length() > 0)) continue;
            destination$iv$iv.add(var2_2);
        }
        return (List)var1_1;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final List<Integer> rankCandidates(String rawQuery, List<SearchCandidate> candidates) {
        Intrinsics.checkNotNullParameter((Object)rawQuery, (String)"rawQuery");
        Intrinsics.checkNotNullParameter(candidates, (String)"candidates");
        queryNorm = this.normalizeForSearch(rawQuery);
        queryTokens = AnimeSearchMatcher.tokenize(queryNorm);
        if (queryTokens.isEmpty() || candidates.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        queryCompact = CollectionsKt.joinToString$default((Iterable)queryTokens, (CharSequence)"", null, null, (int)0, null, null, (int)62, null);
        scored = new ArrayList<ScoredCandidate>(Math.min(candidates.size(), 128));
        candidates = candidates.iterator();
        while (candidates.hasNext()) {
            block33: {
                block35: {
                    block31: {
                        block38: {
                            block37: {
                                block36: {
                                    block34: {
                                        block32: {
                                            candidate = (SearchCandidate)candidates.next();
                                            var11_13 = candidate;
                                            var10_12 = queryTokens;
                                            var9_11 = queryCompact;
                                            var8_10 /* !! */  = queryNorm;
                                            var7_8 = this;
                                            Intrinsics.checkNotNullParameter((Object)var8_10 /* !! */ , (String)"queryNorm");
                                            Intrinsics.checkNotNullParameter((Object)var9_11, (String)"queryCompact");
                                            Intrinsics.checkNotNullParameter(var10_12, (String)"queryTokens");
                                            Intrinsics.checkNotNullParameter((Object)var11_13, (String)"candidate");
                                            var12_15 = var7_8.normalizeForSearch(var11_13.getName());
                                            var13_17 = AnimeSearchMatcher.tokenize(var12_15);
                                            var14_18 = CollectionsKt.joinToString$default((Iterable)var13_17, (CharSequence)"", null, null, (int)0, null, null, (int)62, null);
                                            v0 = var11_13.getNameAlternative();
                                            if (v0 == null) {
                                                v0 = "";
                                            }
                                            var11_13 = v0;
                                            var15_19 = var7_8.normalizeForSearch((String)var11_13);
                                            var15_19 = AnimeSearchMatcher.tokenize((String)var15_19);
                                            var16_21 = CollectionsKt.joinToString$default((Iterable)((Iterable)var15_19), (CharSequence)"", null, null, (int)0, null, null, (int)62, null);
                                            var17_25 = AnimeSearchMatcher.matchesTokens(var10_12, (String)var9_11, var13_17, var14_18);
                                            v1 = var18_26 = ((Collection)var15_19).isEmpty() == false != false && AnimeSearchMatcher.matchesTokens(var10_12, (String)var9_11, (List<String>)var15_19, var16_21) != false;
                                            v2 = var17_25 == false && var18_26 == false && ((Collection)var15_19).isEmpty() == false != false && AnimeSearchMatcher.matchesTokens(var10_12, (String)var9_11, CollectionsKt.plus((Collection)var13_17, (Iterable)((Iterable)var15_19)), var14_18 + var16_21) != false ? 1 : (var16_20 = 0);
                                            if (var17_25 || var18_26 || var16_20 != 0) break block32;
                                            v3 = 0;
                                            break block33;
                                        }
                                        if (StringsKt.isBlank((CharSequence)((CharSequence)var11_13))) {
                                            v4 = CollectionsKt.emptyList();
                                        } else {
                                            v5 = (CharSequence)var11_13;
                                            v6 = new char[4];
                                            var11_13 = v6;
                                            v6[0] = 44;
                                            var11_13[1] = 59;
                                            var11_13[2] = 47;
                                            var11_13[3] = 124;
                                            var11_13 = StringsKt.split$default((CharSequence)v5, (char[])var11_13, (boolean)false, (int)0, (int)6, null);
                                            var19_27 = var11_13;
                                            var20_32 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)var11_13, (int)10));
                                            var19_27 = var19_27.iterator();
                                            while (var19_27.hasNext()) {
                                                var21_33 = var19_27.next();
                                                var22_34 = (String)var21_33;
                                                var11_13 = var20_32;
                                                var11_13.add(var7_8.normalizeForSearch(var22_34));
                                            }
                                            var11_13 = (List)var20_32;
                                            var19_27 = var11_13;
                                            var20_32 = new ArrayList<E>();
                                            var19_27 = var19_27.iterator();
                                            while (var19_27.hasNext()) {
                                                var21_33 = var19_27.next();
                                                var22_34 = (String)var21_33;
                                                if (!(((CharSequence)var22_34).length() > 0)) continue;
                                                var20_32.add(var21_33);
                                            }
                                            v4 = var7_8 = (List)var20_32;
                                        }
                                        if (!Intrinsics.areEqual((Object)var12_15, (Object)var8_10 /* !! */ ) && (var9_11.length() < 2 || !Intrinsics.areEqual((Object)var14_18, (Object)var9_11))) break block34;
                                        v7 = 10000;
                                        break block35;
                                    }
                                    var16_22 = (Iterable)var7_8;
                                    if (!(var16_22 instanceof Collection) || !((Collection)var16_22).isEmpty()) {
                                        for (Object var11_13 : var16_22) {
                                            var19_27 = (String)var11_13;
                                            if (!(Intrinsics.areEqual((Object)var19_27, (Object)var8_10 /* !! */ ) != false || var9_11.length() >= 2 && Intrinsics.areEqual((Object)StringsKt.replace$default(var19_27, (String)" ", (String)"", (boolean)false, (int)4, null), (Object)var9_11) != false)) continue;
                                            v8 = true;
                                            break;
                                        }
                                    } else {
                                        v8 = false;
                                    }
                                    if (!v8) break block36;
                                    v7 = 9000;
                                    break block35;
                                }
                                if (!StringsKt.startsWith$default((String)var12_15, (String)(var8_10 /* !! */  + " "), (boolean)false, (int)2, null) && (var10_12.size() != 1 || !Intrinsics.areEqual((Object)CollectionsKt.firstOrNull(var13_17), (Object)var10_12.get(0)))) break block37;
                                v7 = 8000;
                                break block35;
                            }
                            if (!StringsKt.startsWith$default((String)var12_15, (String)var8_10 /* !! */ , (boolean)false, (int)2, null) && (var9_11.length() < 2 || !StringsKt.startsWith$default((String)var14_18, (String)var9_11, (boolean)false, (int)2, null))) break block38;
                            v7 = 7200;
                            break block35;
                        }
                        if (!var17_25) ** GOTO lbl-1000
                        var11_13 = var13_17;
                        var9_11 = var10_12;
                        var12_16 = 0;
                        var9_11 = var9_11.iterator();
                        while (var9_11.hasNext()) {
                            var14_18 = (String)var9_11.next();
                            var16_23 = -1;
                            var19_29 = var11_13.size();
                            while (var12_16 < var19_29) {
                                if (StringsKt.startsWith$default((String)((String)var11_13.get(var12_16)), (String)var14_18, (boolean)false, (int)2, null)) {
                                    var16_23 = var12_16;
                                    break;
                                }
                                ++var12_16;
                            }
                            if (var16_23 < 0) {
                                v9 = false;
                                break block31;
                            }
                            var12_16 = var16_23 + 1;
                        }
                        v9 = true;
                    }
                    if (v9) {
                        v7 = 6200;
                    } else if (var17_25 && AnimeSearchMatcher.allWordPrefixesUnordered(var10_12, var13_17)) {
                        v7 = 5200;
                    } else {
                        var16_24 = (Iterable)var7_8;
                        if (!(var16_24 instanceof Collection) || !((Collection)var16_24).isEmpty()) {
                            for (Object var11_13 : var16_24) {
                                var19_30 = (String)var11_13;
                                if (!StringsKt.startsWith$default((String)var19_30, (String)var8_10 /* !! */ , (boolean)false, (int)2, null)) continue;
                                v10 = true;
                                break;
                            }
                        } else {
                            v10 = false;
                        }
                        v7 = v10 != false ? 4400 : (var18_26 != false && AnimeSearchMatcher.allWordPrefixesUnordered(var10_12, (List<String>)var15_19) != false ? 3600 : (var17_25 != false ? 2800 : (var18_26 != false ? 2200 : 1600)));
                    }
                }
                var11_14 = v7;
                var16_20 = 0;
                var19_27 = (String)CollectionsKt.first(var10_12);
                v11 = (String)CollectionsKt.firstOrNull(var13_17);
                v12 = v11 != null ? StringsKt.startsWith$default((String)v11, (String)var19_27, (boolean)false, (int)2, null) : false;
                if (v12) {
                    var16_20 = 350;
                }
                if (var17_25) {
                    var20_32 = var10_12;
                    if (!(var20_32 instanceof Collection) || !((Collection)var20_32).isEmpty()) {
                        var19_27 = var20_32.iterator();
                        while (var19_27.hasNext()) {
                            var21_33 = var19_27.next();
                            var22_34 = (String)var21_33;
                            var7_8 = var13_17;
                            if (!(var7_8 instanceof Collection) || !((Collection)var7_8).isEmpty()) {
                                var7_8 = var7_8.iterator();
                                while (var7_8.hasNext()) {
                                    var8_10 /* !! */  = var7_8.next();
                                    if (!Intrinsics.areEqual((Object)(var8_10 /* !! */  = (String)var8_10 /* !! */ ), (Object)var22_34)) continue;
                                    v13 = true;
                                    break;
                                }
                            } else {
                                v13 = false;
                            }
                            if (v13) continue;
                            v14 = false;
                            break;
                        }
                    } else {
                        v14 = true;
                    }
                    if (v14) {
                        var16_20 += 200;
                    }
                }
                var20_31 = RangesKt.coerceAtMost((int)var13_17.size(), (int)24) * 5;
                v3 = score = RangesKt.coerceAtLeast((int)(var11_14 + var16_20 - var20_31), (int)1);
            }
            if (v3 <= 0) continue;
            scored.add(new ScoredCandidate(candidate.getId(), score, candidate.getViews(), candidate.getName().length()));
        }
        candidates = new Comparator(){

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var2_2;
                Comparable comparable;
                b = (ScoredCandidate)b;
                ScoredCandidate it = (ScoredCandidate)((Object)comparable);
                comparable = Integer.valueOf(((ScoredCandidate)b).getScore());
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var2_2.getScore()));
            }
        };
        candidates = new Comparator((Comparator)candidates){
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
                b = (ScoredCandidate)b;
                ScoredCandidate it = (ScoredCandidate)((Object)comparable);
                comparable = Long.valueOf(((ScoredCandidate)b).getViews());
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Long.valueOf(var2_2.getViews()));
            }
        };
        candidates = new Comparator((Comparator)candidates){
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
                a = (ScoredCandidate)a;
                ScoredCandidate it = (ScoredCandidate)((Object)comparable);
                comparable = Integer.valueOf(((ScoredCandidate)a).getNameLength());
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var1_1.getNameLength()));
            }
        };
        CollectionsKt.sortWith((List)scored, (Comparator)new Comparator((Comparator)candidates){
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
                a = (ScoredCandidate)a;
                ScoredCandidate it = (ScoredCandidate)((Object)comparable);
                comparable = Integer.valueOf(((ScoredCandidate)a).getId());
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var1_1.getId()));
            }
        });
        score = $this$map$iv = (Iterable)scored;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)var2_2, (int)10));
        for (T item$iv$iv : $this$mapTo$iv$iv) {
            item$iv$iv /* !! */  = (ScoredCandidate)item$iv$iv /* !! */ ;
            var4_4 = destination$iv$iv;
            var4_4.add(var3_3.getId());
        }
        return (List)var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private int scoreCandidate$KawaiiAnimesKMP_composeApp(String queryNorm, String queryCompact, List<String> queryTokens, SearchCandidate candidate2) {
        Object object;
        int n;
        List altVariants;
        boolean matchesCombined;
        boolean matchesAlt;
        Intrinsics.checkNotNullParameter((Object)queryNorm, (String)"queryNorm");
        Intrinsics.checkNotNullParameter((Object)queryCompact, (String)"queryCompact");
        Intrinsics.checkNotNullParameter(queryTokens, (String)"queryTokens");
        Intrinsics.checkNotNullParameter((Object)candidate2, (String)"candidate");
        String nameNorm = this.normalizeForSearch(candidate2.getName());
        List<String> nameWords = AnimeSearchMatcher.tokenize(nameNorm);
        String nameCompact = CollectionsKt.joinToString$default((Iterable)nameWords, (CharSequence)"", null, null, (int)0, null, null, (int)62, null);
        String string2 = candidate2.getNameAlternative();
        if (string2 == null) {
            string2 = "";
        }
        Object altRaw = string2;
        String string3 = this.normalizeForSearch((String)altRaw);
        List<String> altWords = AnimeSearchMatcher.tokenize(string3);
        String altCompact = CollectionsKt.joinToString$default((Iterable)altWords, (CharSequence)"", null, null, (int)0, null, null, (int)62, null);
        boolean matchesName = AnimeSearchMatcher.matchesTokens(queryTokens, queryCompact, nameWords, nameCompact);
        boolean bl = matchesAlt = !((Collection)altWords).isEmpty() && AnimeSearchMatcher.matchesTokens(queryTokens, queryCompact, altWords, altCompact);
        boolean bl2 = !matchesName && !matchesAlt && !((Collection)altWords).isEmpty() && AnimeSearchMatcher.matchesTokens(queryTokens, queryCompact, CollectionsKt.plus((Collection)nameWords, (Iterable)altWords), nameCompact + altCompact) ? true : (matchesCombined = false);
        if (!(matchesName || matchesAlt || matchesCombined)) {
            return 0;
        }
        if (StringsKt.isBlank((CharSequence)((CharSequence)altRaw))) {
            v3 = CollectionsKt.emptyList();
        } else {
            Iterator $this$filterTo$iv$iv;
            String p0;
            Object $this$mapTo$iv$iv;
            Object $this$map$iv;
            CharSequence charSequence = (CharSequence)altRaw;
            char[] cArray = new char[4];
            altRaw = cArray;
            cArray[0] = 44;
            altRaw[1] = 59;
            altRaw[2] = 47;
            altRaw[3] = 124;
            Object object2 = $this$map$iv = (Iterable)StringsKt.split$default((CharSequence)charSequence, (char[])altRaw, (boolean)false, (int)0, (int)6, null);
            Iterator destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
            while ($this$mapTo$iv$iv.hasNext()) {
                Object item$iv$iv = $this$mapTo$iv$iv.next();
                String string4 = (String)item$iv$iv;
                $this$map$iv = destination$iv$iv;
                $this$map$iv.add(this.normalizeForSearch(p0));
            }
            $this$mapTo$iv$iv = $this$map$iv = (Iterable)((List)((Object)destination$iv$iv));
            destination$iv$iv = new ArrayList();
            $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
            while ($this$filterTo$iv$iv.hasNext()) {
                Object element$iv$iv = $this$filterTo$iv$iv.next();
                p0 = (String)element$iv$iv;
                if (!(((CharSequence)p0).length() > 0)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            v3 = altVariants = (List)((Object)destination$iv$iv);
        }
        if (Intrinsics.areEqual((Object)nameNorm, (Object)queryNorm) || queryCompact.length() >= 2 && Intrinsics.areEqual((Object)nameCompact, (Object)queryCompact)) {
            n = 10000;
        } else {
            boolean bl3;
            String it;
            Iterable $this$any$iv2 = altVariants;
            if (!($this$any$iv2 instanceof Collection) || !((Collection)$this$any$iv2).isEmpty()) {
                for (Iterable $this$any$iv2 : $this$any$iv2) {
                    it = (String)((Object)$this$any$iv2);
                    if (!(Intrinsics.areEqual((Object)it, (Object)queryNorm) || queryCompact.length() >= 2 && Intrinsics.areEqual((Object)StringsKt.replace$default((String)it, (String)" ", (String)"", (boolean)false, (int)4, null), (Object)queryCompact))) continue;
                    bl3 = true;
                    break;
                }
            } else {
                bl3 = false;
            }
            if (bl3) {
                n = 9000;
            } else if (StringsKt.startsWith$default((String)nameNorm, (String)(queryNorm + " "), (boolean)false, (int)2, null) || queryTokens.size() == 1 && Intrinsics.areEqual((Object)CollectionsKt.firstOrNull(nameWords), (Object)queryTokens.get(0))) {
                n = 8000;
            } else if (StringsKt.startsWith$default((String)nameNorm, (String)queryNorm, (boolean)false, (int)2, null) || queryCompact.length() >= 2 && StringsKt.startsWith$default((String)nameCompact, (String)object, (boolean)false, (int)2, null)) {
                n = 7200;
            } else if (matchesName && AnimeSearchMatcher.allWordPrefixesInOrder(queryTokens, nameWords)) {
                n = 6200;
            } else if (matchesName && AnimeSearchMatcher.allWordPrefixesUnordered(queryTokens, nameWords)) {
                n = 5200;
            } else {
                boolean bl4;
                $this$any$iv2 = altVariants;
                if (!($this$any$iv2 instanceof Collection) || !((Collection)$this$any$iv2).isEmpty()) {
                    for (Iterable $this$any$iv2 : $this$any$iv2) {
                        it = (String)((Object)$this$any$iv2);
                        if (!StringsKt.startsWith$default((String)it, (String)queryNorm, (boolean)false, (int)2, null)) continue;
                        bl4 = true;
                        break;
                    }
                } else {
                    bl4 = false;
                }
                n = bl4 ? 4400 : (matchesAlt && AnimeSearchMatcher.allWordPrefixesUnordered(queryTokens, altWords) ? 3600 : (matchesName ? 2800 : (matchesAlt ? 2200 : 1600)));
            }
        }
        int baseScore = n;
        int bonus = 0;
        String firstQueryToken = (String)CollectionsKt.first(queryTokens);
        String string5 = (String)CollectionsKt.firstOrNull(nameWords);
        boolean bl5 = string5 != null ? StringsKt.startsWith$default((String)string5, (String)firstQueryToken, (boolean)false, (int)2, null) : false;
        if (bl5) {
            bonus = 350;
        }
        if (matchesName) {
            boolean bl6;
            void var3_3;
            Iterable $this$all$iv = (Iterable)var3_3;
            if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
                for (Object e : $this$all$iv) {
                    boolean bl7;
                    String token = (String)e;
                    Iterable $this$any$iv = nameWords;
                    if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                        Iterator iterator;
                        iterator = iterator.iterator();
                        while (iterator.hasNext()) {
                            object = iterator.next();
                            if (!Intrinsics.areEqual((Object)(object = (String)object), (Object)token)) continue;
                            bl7 = true;
                            break;
                        }
                    } else {
                        bl7 = false;
                    }
                    if (bl7) continue;
                    bl6 = false;
                    break;
                }
            } else {
                bl6 = true;
            }
            if (bl6) {
                bonus += 200;
            }
        }
        int lengthPenalty = RangesKt.coerceAtMost((int)nameWords.size(), (int)24) * 5;
        return RangesKt.coerceAtLeast((int)(baseScore + bonus - lengthPenalty), (int)1);
    }

    private static boolean matchesTokens(List<String> queryTokens, String queryCompact, List<String> targetWords, String targetCompact) {
        if (targetWords.isEmpty()) {
            return false;
        }
        if (queryCompact.length() >= 3 && StringsKt.contains$default((CharSequence)targetCompact, (CharSequence)queryCompact, (boolean)false, (int)2, null)) {
            return true;
        }
        if (queryTokens.size() == 1 && queryCompact.length() == 2 && StringsKt.startsWith$default((String)targetCompact, (String)queryCompact, (boolean)false, (int)2, null)) {
            return true;
        }
        Iterable $this$all$iv = queryTokens;
        if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
            Iterator iterator;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                boolean bl;
                targetCompact = iterator.next();
                String qToken = targetCompact;
                Iterable $this$any$iv = targetWords;
                if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                    for (Object t : $this$any$iv) {
                        String word = (String)t;
                        if (!(StringsKt.startsWith$default((String)word, (String)qToken, (boolean)false, (int)2, null) || (queryTokens.size() == 1 || qToken.length() >= 3) && StringsKt.contains$default((CharSequence)word, (CharSequence)qToken, (boolean)false, (int)2, null))) continue;
                        bl = true;
                        break;
                    }
                } else {
                    bl = false;
                }
                if (bl) continue;
                return false;
            }
        }
        return true;
    }

    private static boolean allWordPrefixesUnordered(List<String> queryTokens, List<String> targetWords) {
        Iterable $this$all$iv = queryTokens;
        if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
            Iterable iterable;
            iterable = iterable.iterator();
            while (iterable.hasNext()) {
                boolean bl;
                Object e = iterable.next();
                String qToken = (String)e;
                Iterable $this$any$iv = targetWords;
                if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                    Iterator iterator;
                    iterator = iterator.iterator();
                    while (iterator.hasNext()) {
                        Object object = iterator.next();
                        if (!StringsKt.startsWith$default((String)(object = (String)object), (String)qToken, (boolean)false, (int)2, null)) continue;
                        bl = true;
                        break;
                    }
                } else {
                    bl = false;
                }
                if (bl) continue;
                return false;
            }
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private static boolean allWordPrefixesInOrder(List<String> queryTokens, List<String> targetWords) {
        Iterator<String> iterator;
        boolean searchFrom = false;
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void i;
            String qToken = (String)iterator.next();
            int foundAt = -1;
            int n = targetWords.size();
            while (i < n) {
                if (StringsKt.startsWith$default((String)targetWords.get((int)i), (String)qToken, (boolean)false, (int)2, null)) {
                    foundAt = i;
                    break;
                }
                ++i;
            }
            if (foundAt < 0) {
                return false;
            }
            int n2 = foundAt + 1;
        }
        return true;
    }

    private static String foldMultiChar(char ch) {
        switch (ch) {
            case '\u00c6': 
            case '\u00e6': {
                return "ae";
            }
            case '\u0152': 
            case '\u0153': {
                return "oe";
            }
            case '\u00df': {
                return "ss";
            }
        }
        return null;
    }

    private static char foldSingleChar(char ch) {
        char c;
        switch (ch) {
            case '\u00e0': 
            case '\u00e1': 
            case '\u00e2': 
            case '\u00e3': 
            case '\u00e4': 
            case '\u00e5': 
            case '\u0101': 
            case '\u0103': 
            case '\u0105': {
                return 'a';
            }
            case '\u00e8': 
            case '\u00e9': 
            case '\u00ea': 
            case '\u00eb': 
            case '\u0113': 
            case '\u0117': 
            case '\u0119': 
            case '\u011b': {
                return 'e';
            }
            case '\u00ec': 
            case '\u00ed': 
            case '\u00ee': 
            case '\u00ef': 
            case '\u012b': 
            case '\u012f': 
            case '\u0131': {
                return 'i';
            }
            case '\u00f2': 
            case '\u00f3': 
            case '\u00f4': 
            case '\u00f5': 
            case '\u00f6': 
            case '\u00f8': 
            case '\u014d': 
            case '\u0151': {
                return 'o';
            }
            case '\u00f9': 
            case '\u00fa': 
            case '\u00fb': 
            case '\u00fc': 
            case '\u016b': 
            case '\u0171': 
            case '\u0173': {
                return 'u';
            }
            case '\u00f1': 
            case '\u0144': 
            case '\u0148': {
                return 'n';
            }
            case '\u00e7': 
            case '\u0107': 
            case '\u010d': {
                return 'c';
            }
            case '\u00fd': 
            case '\u00ff': {
                return 'y';
            }
            case '\u015b': 
            case '\u015f': 
            case '\u0161': {
                return 's';
            }
            case '\u017a': 
            case '\u017c': 
            case '\u017e': {
                return 'z';
            }
            case '\u0142': {
                return 'l';
            }
            case '\u0111': {
                return 'd';
            }
        }
        return c;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher$ScoredCandidate;", "", "id", "", "score", "views", "", "nameLength", "<init>", "(IIJI)V", "getId", "()I", "getScore", "getViews", "()J", "getNameLength", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private static final class ScoredCandidate {
        private final int id;
        private final int score;
        private final long views;
        private final int nameLength;

        /*
         * WARNING - void declaration
         */
        public ScoredCandidate(int id, int score, long views, int nameLength) {
            void var3_3;
            void var2_2;
            void var1_1;
            this.id = var1_1;
            this.score = var2_2;
            this.views = var3_3;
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

        /*
         * WARNING - void declaration
         */
        private static ScoredCandidate copy(int id, int score, long views, int nameLength) {
            void var2_2;
            void var1_1;
            int n;
            return new ScoredCandidate(n, (int)var1_1, (long)var2_2, nameLength);
        }

        private static /* synthetic */ ScoredCandidate copy$default$436e4a5b(ScoredCandidate scoredCandidate, int n, int n2, long l, int n3, int n4) {
            if ((n4 & 1) != 0) {
                n = scoredCandidate.id;
            }
            if ((n4 & 2) != 0) {
                n2 = scoredCandidate.score;
            }
            if ((n4 & 4) != 0) {
                l = scoredCandidate.views;
            }
            if ((n4 & 8) != 0) {
                n3 = scoredCandidate.nameLength;
            }
            int n5 = n;
            int n6 = n2;
            n2 = n3;
            long l2 = l;
            n = n6;
            int n7 = n5;
            return new ScoredCandidate(n7, n, l2, n2);
        }

        public final String toString() {
            return "ScoredCandidate(id=" + this.id + ", score=" + this.score + ", views=" + this.views + ", nameLength=" + this.nameLength + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.id);
            n = n * 31 + Integer.hashCode(this.score);
            n = n * 31 + Long.hashCode(this.views);
            n = n * 31 + Integer.hashCode(this.nameLength);
            return n;
        }

        public final boolean equals(Object other) {
            ScoredCandidate scoredCandidate;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScoredCandidate)) {
                return false;
            }
            scoredCandidate = scoredCandidate;
            if (this.id != scoredCandidate.id) {
                return false;
            }
            if (this.score != scoredCandidate.score) {
                return false;
            }
            if (this.views != scoredCandidate.views) {
                return false;
            }
            return this.nameLength == scoredCandidate.nameLength;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\bH\u00c6\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00ca\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001c"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/search/AnimeSearchMatcher$SearchCandidate;", "", "id", "", "name", "", "nameAlternative", "views", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;J)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getNameAlternative", "getViews", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class SearchCandidate {
        private final int id;
        private final String name;
        private final String nameAlternative;
        private final long views;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public SearchCandidate(int id, String name, String nameAlternative, long views) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)name, (String)"name");
            this.id = var1_1;
            this.name = var2_2;
            this.nameAlternative = var3_3;
            this.views = views;
        }

        private /* synthetic */ SearchCandidate(int n, String string2, String string3, long l, int n2) {
            if ((n2 & 8) != 0) {
                l = 0L;
            }
            this(n, string2, string3, l);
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

        /*
         * WARNING - void declaration
         */
        private static SearchCandidate copy(int id, String name, String nameAlternative, long views) {
            void var3_3;
            void var2_2;
            void var1_1;
            int n;
            Intrinsics.checkNotNullParameter((Object)name, (String)"name");
            return new SearchCandidate(n, (String)var1_1, (String)var2_2, (long)var3_3);
        }

        private static /* synthetic */ SearchCandidate copy$default$4e78b4b7(SearchCandidate searchCandidate, int n, String string2, String string3, long l, int n2) {
            if ((n2 & 1) != 0) {
                n = searchCandidate.id;
            }
            if ((n2 & 2) != 0) {
                string2 = searchCandidate.name;
            }
            if ((n2 & 4) != 0) {
                string3 = searchCandidate.nameAlternative;
            }
            if ((n2 & 8) != 0) {
                l = searchCandidate.views;
            }
            String string4 = string2;
            long l2 = l;
            string2 = string3;
            String string5 = string4;
            int n3 = n;
            Intrinsics.checkNotNullParameter((Object)string5, (String)"name");
            return new SearchCandidate(n3, string5, string2, l2);
        }

        public final String toString() {
            return "SearchCandidate(id=" + this.id + ", name=" + this.name + ", nameAlternative=" + this.nameAlternative + ", views=" + this.views + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.id);
            n = n * 31 + this.name.hashCode();
            n = n * 31 + (this.nameAlternative == null ? 0 : this.nameAlternative.hashCode());
            n = n * 31 + Long.hashCode(this.views);
            return n;
        }

        public final boolean equals(Object other) {
            SearchCandidate searchCandidate;
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchCandidate)) {
                return false;
            }
            searchCandidate = searchCandidate;
            if (this.id != searchCandidate.id) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.name, (Object)searchCandidate.name)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.nameAlternative, (Object)searchCandidate.nameAlternative)) {
                return false;
            }
            return this.views == searchCandidate.views;
        }
    }
}

