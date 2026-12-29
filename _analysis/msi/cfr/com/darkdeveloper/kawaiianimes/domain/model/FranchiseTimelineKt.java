/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.FranchiseTimelineKt;
import com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001aL\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00052$\u0010\u0006\u001a \b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0086@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b"}, d2={"buildFranchiseTimeline", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "currentAnime", "maxDepth", "", "findAnime", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;ILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nFranchiseTimeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FranchiseTimeline.kt\ncom/darkdeveloper/kawaiianimes/domain/model/FranchiseTimelineKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
public final class FranchiseTimelineKt {
    /*
     * Unable to fully structure code
     */
    public static final Object buildFranchiseTimeline(Anime currentAnime, int maxDepth, Function2<? super Integer, ? super Continuation<? super Anime>, ? extends Object> findAnime, Continuation<? super List<Anime>> $completion) {
        if (!($completion instanceof buildFranchiseTimeline.1)) ** GOTO lbl-1000
        var10_4 = $completion;
        if ((var10_4.label & -2147483648) != 0) {
            var10_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                Anime L$0$5f790d9c;
                Function2 L$1$5f790d9c;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                int I$0;
                int I$1;
                int I$2;
                /* synthetic */ Object result;
                int label;
                {
                    void var1_1;
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return FranchiseTimelineKt.buildFranchiseTimeline(null, 0, null, (Continuation<? super List<Anime>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!(maxDepth > 0)) {
                    var4_7 = "Failed requirement.";
                    throw new IllegalArgumentException(var4_7.toString());
                }
                v0 = new Pair[1];
                var4_8 = v0;
                v0[0] = TuplesKt.to((Object)Boxing.boxInt((int)currentAnime.getId()), (Object)currentAnime);
                cache = MapsKt.mutableMapOf((Pair[])var4_8);
                v1 = new Integer[1];
                var5_9 = v1;
                v1[0] = Boxing.boxInt((int)currentAnime.getId());
                visited = SetsKt.mutableSetOf((Object[])var5_9);
                previous = new ArrayList<E>();
                cursor = currentAnime;
                depth = 0;
lbl26:
                // 2 sources

                while (depth++ < maxDepth) {
                    v2 = cursor.getPrequel();
                    if (v2 != null) ** GOTO lbl30
                    ** GOTO lbl66
lbl30:
                    // 1 sources

                    previousId = v2;
                    if (!visited.add(Boxing.boxInt((int)previousId))) ** GOTO lbl66
                    $continuation.L$0$5f790d9c = currentAnime;
                    $continuation.L$1$5f790d9c = findAnime;
                    $continuation.L$2 = cache;
                    $continuation.L$3 = visited;
                    $continuation.L$4 = previous;
                    $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)cursor);
                    $continuation.I$0 = maxDepth;
                    $continuation.I$1 = depth;
                    $continuation.I$2 = previousId;
                    $continuation.label = 1;
                    v3 = FranchiseTimelineKt.buildFranchiseTimeline$findCached(cache, (Function2<? super Integer, ? super Continuation<? super Anime>, ? extends Object>)findAnime, previousId, (Continuation<? super Anime>)$continuation);
                    if (v3 == var11_6) {
                        return var11_6;
                    }
                    ** GOTO lbl61
                }
                ** GOTO lbl66
            }
            case 1: {
                $continuation.I$2;
                depth = $continuation.I$1;
                maxDepth = $continuation.I$0;
                (Anime)$continuation.L$5;
                previous = (List)$continuation.L$4;
                visited = (Set)$continuation.L$3;
                cache = (Map)$continuation.L$2;
                findAnime = $continuation.L$1$5f790d9c;
                currentAnime = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)cursor);
                v3 = cursor;
lbl61:
                // 2 sources

                if ((Anime)v3 == null) ** GOTO lbl66
                ((Collection)previous).add(previousAnime);
                cursor = previousAnime;
                ** GOTO lbl26
lbl66:
                // 4 sources

                next = new ArrayList<E>();
                cursor = currentAnime;
                depth = 0;
lbl69:
                // 2 sources

                while (depth++ < maxDepth) {
                    v4 = cursor.getSequel();
                    if (v4 != null) ** GOTO lbl73
                    ** GOTO lbl112
lbl73:
                    // 1 sources

                    nextId = v4;
                    if (!visited.add(Boxing.boxInt((int)nextId))) ** GOTO lbl112
                    $continuation.L$0$5f790d9c = currentAnime;
                    $continuation.L$1$5f790d9c = findAnime;
                    $continuation.L$2 = cache;
                    $continuation.L$3 = visited;
                    $continuation.L$4 = previous;
                    $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)cursor);
                    $continuation.L$6 = next;
                    $continuation.I$0 = maxDepth;
                    $continuation.I$1 = depth;
                    $continuation.I$2 = nextId;
                    $continuation.label = 2;
                    v5 = FranchiseTimelineKt.buildFranchiseTimeline$findCached(cache, (Function2<? super Integer, ? super Continuation<? super Anime>, ? extends Object>)findAnime, nextId, (Continuation<? super Anime>)$continuation);
                    if (v5 == var11_6) {
                        return var11_6;
                    }
                    ** GOTO lbl106
                }
                ** GOTO lbl112
            }
            case 2: {
                $continuation.I$2;
                depth = $continuation.I$1;
                maxDepth = $continuation.I$0;
                next = (List)$continuation.L$6;
                (Anime)$continuation.L$5;
                previous = (List)$continuation.L$4;
                visited = (Set)$continuation.L$3;
                cache = (Map)$continuation.L$2;
                findAnime = $continuation.L$1$5f790d9c;
                currentAnime = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)cursor);
                v5 = cursor;
lbl106:
                // 2 sources

                if (v5 == null) ** GOTO lbl112
                nextAnime = v5;
                ((Collection)next).add(nextAnime);
                cursor = nextAnime;
                ** GOTO lbl69
lbl112:
                // 4 sources

                return CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)CollectionsKt.asReversedMutable((List)previous), (Object)var0), (Iterable)next);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object buildFranchiseTimeline$default$533cb015$523f59de(Anime anime, int n, Function2 function2, AnimeDetailViewModel.loadExtras.1 var3_3, int n2) {
        return FranchiseTimelineKt.buildFranchiseTimeline(anime, 50, (Function2<? super Integer, ? super Continuation<? super Anime>, ? extends Object>)function2, (Continuation<? super List<Anime>>)var3_3);
    }

    /*
     * Unable to fully structure code
     */
    private static final Object buildFranchiseTimeline$findCached(Map<Integer, Anime> cache, Function2<? super Integer, ? super Continuation<? super Anime>, ? extends Object> $findAnime, int id, Continuation<? super Anime> $completion) {
        if (!($completion instanceof buildFranchiseTimeline.findCached.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                Object L$0;
                Object L$1;
                int I$0;
                /* synthetic */ Object result;
                int label;
                {
                    void var1_1;
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return FranchiseTimelineKt.access$buildFranchiseTimeline$findCached(null, null, 0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = cache.get(Boxing.boxInt((int)id));
                if (v0 != null) {
                    $result = v0;
                    return v0;
                }
                $continuation.L$0 = cache;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.I$0 = id;
                $continuation.label = 1;
                v1 = $findAnime.invoke((Object)Boxing.boxInt((int)id), (Object)$continuation);
                if (v1 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl31
            }
            case 1: {
                id = $continuation.I$0;
                (Function2)$continuation.L$1;
                cache = (Map)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl31:
                // 2 sources

                v2 = (Anime)v1;
                if (v2 != null) {
                    var1_1 = v2;
                    it = v2;
                    var0.put(Boxing.boxInt((int)var2_2), (Anime)var3_3);
                    return var1_1;
                }
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$buildFranchiseTimeline$findCached(Map cache, Function2 $findAnime, int id, Continuation $completion) {
        void var3_3;
        return FranchiseTimelineKt.buildFranchiseTimeline$findCached(null, null, 0, (Continuation<? super Anime>)var3_3);
    }
}

