package com.darkdeveloper.kawaiianimes.domain.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FranchiseTimeline.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/FranchiseTimelineKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001aL\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00052$\u0010\u0006\u001a \b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0086@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"buildFranchiseTimeline", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "currentAnime", "maxDepth", "", "findAnime", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;ILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nFranchiseTimeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FranchiseTimeline.kt\ncom/darkdeveloper/kawaiianimes/domain/model/FranchiseTimelineKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
public final class FranchiseTimelineKt {

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.domain.model.FranchiseTimelineKt$buildFranchiseTimeline$1, reason: invalid class name */
    /* JADX INFO: compiled from: FranchiseTimeline.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/FranchiseTimelineKt$buildFranchiseTimeline$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "FranchiseTimeline.kt", l = {28, 39}, nl = {29, 40}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2"}, n = {"currentAnime", "findAnime", "cache", "visited", "previous", "cursor", "maxDepth", "depth", "previousId", "currentAnime", "findAnime", "cache", "visited", "previous", "cursor", "next", "maxDepth", "depth", "nextId"}, m = "buildFranchiseTimeline", c = "com.darkdeveloper.kawaiianimes.domain.model.FranchiseTimelineKt", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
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

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return FranchiseTimelineKt.buildFranchiseTimeline(null, 0, null, (Continuation) this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:22:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:28:0x0140  */
    /* JADX WARN: Code duplicated, block: B:34:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x01a0 -> B:18:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x02b8 -> B:36:0x01c8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object buildFranchiseTimeline(com.darkdeveloper.kawaiianimes.domain.model.Anime r7, int r8, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super kotlin.coroutines.Continuation<? super com.darkdeveloper.kawaiianimes.domain.model.Anime>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super java.util.List<com.darkdeveloper.kawaiianimes.domain.model.Anime>> r10) {
        /*
            Method dump skipped, instruction units count: 752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.domain.model.FranchiseTimelineKt.buildFranchiseTimeline(com.darkdeveloper.kawaiianimes.domain.model.Anime, int, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public static final Object buildFranchiseTimeline$findCached(Map<Integer, Anime> map, Function2<? super Integer, ? super Continuation<? super Anime>, ? extends Object> function2, int id, Continuation<? super Anime> continuation) {
        FranchiseTimelineKt$buildFranchiseTimeline$findCached$1 franchiseTimelineKt$buildFranchiseTimeline$findCached$1;
        Object objInvoke;
        if (continuation instanceof FranchiseTimelineKt$buildFranchiseTimeline$findCached$1) {
            FranchiseTimelineKt$buildFranchiseTimeline$findCached$1 franchiseTimelineKt$buildFranchiseTimeline$findCached$2 = (FranchiseTimelineKt$buildFranchiseTimeline$findCached$1) continuation;
            franchiseTimelineKt$buildFranchiseTimeline$findCached$1 = franchiseTimelineKt$buildFranchiseTimeline$findCached$2;
            if ((franchiseTimelineKt$buildFranchiseTimeline$findCached$2.label & Integer.MIN_VALUE) != 0) {
                franchiseTimelineKt$buildFranchiseTimeline$findCached$1.label -= Integer.MIN_VALUE;
            } else {
                franchiseTimelineKt$buildFranchiseTimeline$findCached$1 = new FranchiseTimelineKt$buildFranchiseTimeline$findCached$1(continuation);
            }
        } else {
            franchiseTimelineKt$buildFranchiseTimeline$findCached$1 = new FranchiseTimelineKt$buildFranchiseTimeline$findCached$1(continuation);
        }
        Object $result = franchiseTimelineKt$buildFranchiseTimeline$findCached$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (franchiseTimelineKt$buildFranchiseTimeline$findCached$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Anime anime = map.get(Boxing.boxInt(id));
                if (anime != null) {
                    return anime;
                }
                Integer numBoxInt = Boxing.boxInt(id);
                FranchiseTimelineKt$buildFranchiseTimeline$findCached$1 franchiseTimelineKt$buildFranchiseTimeline$findCached$3 = franchiseTimelineKt$buildFranchiseTimeline$findCached$1;
                franchiseTimelineKt$buildFranchiseTimeline$findCached$3.L$0 = map;
                franchiseTimelineKt$buildFranchiseTimeline$findCached$1.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                franchiseTimelineKt$buildFranchiseTimeline$findCached$1.I$0 = id;
                franchiseTimelineKt$buildFranchiseTimeline$findCached$1.label = 1;
                objInvoke = function2.invoke(numBoxInt, franchiseTimelineKt$buildFranchiseTimeline$findCached$3);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                id = franchiseTimelineKt$buildFranchiseTimeline$findCached$1.I$0;
                map = (Map) franchiseTimelineKt$buildFranchiseTimeline$findCached$1.L$0;
                ResultKt.throwOnFailure($result);
                objInvoke = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Anime it = (Anime) objInvoke;
        if (it == null) {
            return null;
        }
        map.put(Boxing.boxInt(id), it);
        return it;
    }
}
