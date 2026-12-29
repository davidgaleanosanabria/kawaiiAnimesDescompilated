/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDelivery;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u00b5\u0001\u0012(\u0010\u0002\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003\u0012.\u0010\b\u001a*\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t\u0012(\u0010\u000b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t\u0012(\u0010\f\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t\u00a2\u0006\u0004\b\r\u0010\u000eJ&\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0002\u0010\u001aJZ\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u001c\u0010\u001d\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001e2\u001c\u0010\u001f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eH\u0086@\u00a2\u0006\u0002\u0010 J\u001e\u0010!\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0002\u0010#J\u001e\u0010$\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0007H\u0082@\u00a2\u0006\u0002\u0010%J\u001e\u0010&\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0082@\u00a2\u0006\u0002\u0010#R2\u0010\u0002\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u000fR8\u0010\b\u001a*\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0010R2\u0010\u000b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0010R2\u0010\f\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006'"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery;", "", "readPending", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "writePending", "Lkotlin/Function3;", "", "send", "saveLocal", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function3;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "save", "userId", "progress", "online", "", "(ILcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flush", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAnime", "animeId", "remote", "Lkotlin/Function1;", "local", "(IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "discardEpisode", "episodeId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enqueue", "(ILcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remove", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nWatchProgressDelivery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchProgressDelivery.kt\ncom/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n117#2,10:95\n117#2,10:105\n117#2,7:115\n125#2,2:125\n117#2,7:127\n125#2,2:137\n832#3:122\n862#3,2:123\n832#3:134\n862#3,2:135\n832#3:139\n862#3,2:140\n832#3:142\n862#3,2:143\n*S KotlinDebug\n*F\n+ 1 WatchProgressDelivery.kt\ncom/darkdeveloper/kawaiianimes/data/repository/WatchProgressDelivery\n*L\n17#1:95,10\n43#1:105,10\n52#1:115,7\n52#1:125,2\n58#1:127,7\n58#1:137,2\n54#1:122\n54#1:123,2\n59#1:134\n59#1:135,2\n63#1:139\n63#1:140,2\n67#1:142\n67#1:143,2\n*E\n"})
public final class WatchProgressDelivery {
    private final Function2<Integer, Continuation<? super List<WatchProgress>>, Object> readPending;
    private final Function3<Integer, List<WatchProgress>, Continuation<? super Unit>, Object> writePending;
    private final Function3<Integer, WatchProgress, Continuation<? super WatchProgress>, Object> send;
    private final Function3<Integer, WatchProgress, Continuation<? super Unit>, Object> saveLocal;
    private final Mutex mutex;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public WatchProgressDelivery(Function2<? super Integer, ? super Continuation<? super List<WatchProgress>>, ? extends Object> readPending, Function3<? super Integer, ? super List<WatchProgress>, ? super Continuation<? super Unit>, ? extends Object> writePending, Function3<? super Integer, ? super WatchProgress, ? super Continuation<? super WatchProgress>, ? extends Object> send, Function3<? super Integer, ? super WatchProgress, ? super Continuation<? super Unit>, ? extends Object> saveLocal) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(readPending, (String)"readPending");
        Intrinsics.checkNotNullParameter(writePending, (String)"writePending");
        Intrinsics.checkNotNullParameter(send, (String)"send");
        Intrinsics.checkNotNullParameter(saveLocal, (String)"saveLocal");
        this.readPending = var1_1;
        this.writePending = var2_2;
        this.send = var3_3;
        this.saveLocal = saveLocal;
        this.mutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
    }

    /*
     * Exception decompiling
     */
    public final Object save(int userId, WatchProgress progress, boolean online, Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [15[CASE], 12[SWITCH]], but top level block is 1[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    public final Object flush(int userId, Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 14[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    public final Object deleteAnime(int userId, int animeId, Function1<? super Continuation<? super Unit>, ? extends Object> remote, Function1<? super Continuation<? super Unit>, ? extends Object> local, Continuation<? super Unit> $completion) {
        if (!($completion instanceof deleteAnime.1)) ** GOTO lbl-1000
        var12_8 = $completion;
        if ((var12_8.label & -2147483648) != 0) {
            var12_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                Mutex L$2$5f790d9c;
                Object L$3;
                Function3 L$4$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ WatchProgressDelivery this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteAnime(0, 0, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$withLock_u24default$iv = this.mutex;
                $continuation.L$0 = remote;
                $continuation.L$1 = local;
                $continuation.L$2$5f790d9c = $this$withLock_u24default$iv;
                $continuation.I$0 = userId;
                $continuation.I$1 = animeId;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var13_10) {
                    return var13_10;
                }
                ** GOTO lbl30
            }
            case 1: {
                animeId = $continuation.I$1;
                userId = $continuation.I$0;
                $this$withLock_u24default$iv = $continuation.L$2$5f790d9c;
                local = (Function1)$continuation.L$1;
                remote = (Function1)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl30:
                // 3 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)remote);
                $continuation.L$1 = local;
                $continuation.L$2$5f790d9c = $this$withLock_u24default$iv;
                $continuation.I$0 = userId;
                $continuation.I$1 = animeId;
                $continuation.label = 2;
                if (remote.invoke((Object)$continuation) == var13_10) {
                    return var13_10;
                }
                ** GOTO lbl47
            }
            case 2: {
                animeId = $continuation.I$1;
                userId = $continuation.I$0;
                $this$withLock_u24default$iv = $continuation.L$2$5f790d9c;
                local = (Function1)$continuation.L$1;
                remote = (Function1)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl47:
                // 2 sources

                var6_11 = Boxing.boxInt((int)userId);
                var7_12 = this.writePending;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)remote);
                $continuation.L$1 = local;
                $continuation.L$2$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$3 = var6_11;
                $continuation.L$4$5f790d9c = var7_12;
                $continuation.I$0 = userId;
                $continuation.I$1 = animeId;
                $continuation.label = 3;
                v0 = this.readPending.invoke((Object)Boxing.boxInt((int)userId), (Object)$continuation);
                ** if (v0 != var13_10) goto lbl60
lbl59:
                // 1 sources

                return var13_10;
lbl60:
                // 1 sources

                ** GOTO lbl72
            }
            case 3: {
                animeId = $continuation.I$1;
                userId = $continuation.I$0;
                var7_12 = $continuation.L$4$5f790d9c;
                var6_11 = (Integer)$continuation.L$3;
                $this$withLock_u24default$iv = $continuation.L$2$5f790d9c;
                local = (Function1)$continuation.L$1;
                remote = (Function1)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl72:
                // 2 sources

                $result = v0;
                $result = (Iterable)$result;
                destination$iv$iv = new ArrayList<E>();
                for (T element$iv$iv : $this$filterNotTo$iv$iv) {
                    var11_15 = (WatchProgress)element$iv$iv;
                    if (var11_15.getAnimeId() == animeId) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                var8_9 = (List)destination$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)remote);
                $continuation.L$1 = local;
                $continuation.L$2$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$3 = null;
                $continuation.L$4$5f790d9c = null;
                $continuation.I$0 = userId;
                $continuation.I$1 = animeId;
                $continuation.label = 4;
                if (var7_12.invoke((Object)var6_11, (Object)var8_9, (Object)$continuation) == var13_10) {
                    return var13_10;
                }
                ** GOTO lbl100
            }
            case 4: {
                animeId = $continuation.I$1;
                userId = $continuation.I$0;
                $this$withLock_u24default$iv = $continuation.L$2$5f790d9c;
                local = (Function1)$continuation.L$1;
                remote = (Function1)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)var8_9);
lbl100:
                    // 2 sources

                    $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var3_5);
                    $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)local);
                    $continuation.L$2$5f790d9c = $this$withLock_u24default$iv;
                    $continuation.I$0 = var1_1;
                    $continuation.I$1 = var2_4;
                    $continuation.label = 5;
                    if (local.invoke((Object)$continuation) == var13_10) {
                        return var13_10;
                    }
                    ** GOTO lbl120
                }
            }
            case 5: {
                $continuation.I$1;
                $continuation.I$0;
                $this$withLock_u24default$iv = $continuation.L$2$5f790d9c;
                (Function1)$continuation.L$1;
                (Function1)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)var8_9);
lbl120:
                    // 2 sources

                    var1_2 = Unit.INSTANCE;
                    ** GOTO lbl127
                }
            }
            catch (Throwable var1_3) {
                throw var1_3;
            }
            {
                finally {
                    $this$withLock_u24default$iv.unlock(null);
                }
            }
lbl127:
            // 1 sources

            return var1_2;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object discardEpisode(int userId, int episodeId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof discardEpisode.1)) ** GOTO lbl-1000
        var10_6 = $completion;
        if ((var10_6.label & -2147483648) != 0) {
            var10_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                int I$1;
                Mutex L$0$5f790d9c;
                Object L$1;
                Function3 L$2$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ WatchProgressDelivery this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.discardEpisode(0, 0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv = this.mutex;
                $continuation.I$0 = userId;
                $continuation.I$1 = episodeId;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl25
            }
            case 1: {
                episodeId = $continuation.I$1;
                userId = $continuation.I$0;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl25:
                // 3 sources

                var4_9 = Boxing.boxInt((int)userId);
                var5_10 = this.writePending;
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$1 = var4_9;
                $continuation.L$2$5f790d9c = var5_10;
                $continuation.I$0 = userId;
                $continuation.I$1 = episodeId;
                $continuation.label = 2;
                v0 = this.readPending.invoke((Object)Boxing.boxInt((int)userId), (Object)$continuation);
                ** if (v0 != var11_8) goto lbl36
lbl35:
                // 1 sources

                return var11_8;
lbl36:
                // 1 sources

                ** GOTO lbl46
            }
            case 2: {
                episodeId = $continuation.I$1;
                userId = $continuation.I$0;
                var5_10 = $continuation.L$2$5f790d9c;
                var4_9 = (Integer)$continuation.L$1;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl46:
                // 2 sources

                $result = v0;
                $result = (Iterable)$result;
                destination$iv$iv = new ArrayList<E>();
                for (T element$iv$iv : $this$filterNotTo$iv$iv) {
                    var9_13 = (WatchProgress)element$iv$iv;
                    if (var9_13.getEpisodeId() == episodeId) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                var6_7 = (List)destination$iv$iv;
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$1 = null;
                $continuation.L$2$5f790d9c = null;
                $continuation.I$0 = var1_1;
                $continuation.I$1 = var2_4;
                $continuation.label = 3;
                if (var5_10.invoke((Object)var4_9, (Object)var6_7, (Object)$continuation) == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl73
            }
            case 3: {
                $continuation.I$1;
                $continuation.I$0;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                try {
                    ResultKt.throwOnFailure((Object)var6_7);
lbl73:
                    // 2 sources

                    var1_2 = Unit.INSTANCE;
                }
                catch (Throwable var1_3) {
                    var3_5.unlock(null);
                    throw var1_3;
                }
                $this$withLock_u24default$iv.unlock(null);
                return var1_2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object enqueue(int userId, WatchProgress progress, Continuation<? super Unit> $completion) {
        if (!($completion instanceof enqueue.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ WatchProgressDelivery this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return WatchProgressDelivery.access$enqueue(this.this$0, 0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = progress;
                $continuation.I$0 = userId;
                $continuation.label = 1;
                v0 = this.readPending.invoke((Object)Boxing.boxInt((int)userId), (Object)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                userId = $continuation.I$0;
                progress = (WatchProgress)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                $result = (Iterable)v0;
                destination$iv$iv = new ArrayList<E>();
                $this$filterNotTo$iv$iv = $this$filterNotTo$iv$iv.iterator();
                while ($this$filterNotTo$iv$iv.hasNext()) {
                    element$iv$iv = $this$filterNotTo$iv$iv.next();
                    var6_8 = (WatchProgress)element$iv$iv;
                    if (var6_8.getEpisodeId() == progress.getEpisodeId()) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                pending = CollectionsKt.plus((Collection)((List)destination$iv$iv), (Object)progress);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.I$0 = var1_1;
                $continuation.label = 2;
                if (this.writePending.invoke((Object)Boxing.boxInt((int)userId), (Object)pending, (Object)$continuation) == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl50
            }
            case 2: {
                $continuation.I$0;
                (List)$continuation.L$1;
                (WatchProgress)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
lbl50:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object remove(int userId, int episodeId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof remove.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                int I$1;
                Function3 L$0$5f790d9c;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ WatchProgressDelivery this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return WatchProgressDelivery.access$remove(this.this$0, 0, 0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var8_6 = Boxing.boxInt((int)userId);
                $continuation.L$0$5f790d9c = var7_7 = this.writePending;
                $continuation.L$1 = var8_6;
                $continuation.I$0 = userId;
                $continuation.I$1 = episodeId;
                $continuation.label = 1;
                v0 = this.readPending.invoke((Object)Boxing.boxInt((int)userId), (Object)$continuation);
                if (v0 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl29
            }
            case 1: {
                episodeId = $continuation.I$1;
                userId = $continuation.I$0;
                var8_6 = (Integer)$continuation.L$1;
                var7_7 = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                $result = v0;
                $result = (Iterable)$result;
                destination$iv$iv = new ArrayList<E>();
                var3_3 = var3_3.iterator();
                while (var3_3.hasNext()) {
                    element$iv$iv = var3_3.next();
                    var6_10 = (WatchProgress)element$iv$iv;
                    if (var6_10.getEpisodeId() == episodeId) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                var3_3 = (List)destination$iv$iv;
                $continuation.L$0$5f790d9c = null;
                $continuation.L$1 = null;
                $continuation.I$0 = var1_1;
                $continuation.I$1 = var2_2;
                $continuation.label = 2;
                if (var7_7.invoke((Object)var8_6, var3_3, (Object)$continuation) == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl55
            }
            case 2: {
                $continuation.I$1;
                $continuation.I$0;
                ResultKt.throwOnFailure((Object)var3_3);
lbl55:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$enqueue(WatchProgressDelivery $this, int userId, WatchProgress progress, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.enqueue((int)var1_1, (WatchProgress)var2_2, (Continuation<? super Unit>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$remove(WatchProgressDelivery $this, int userId, int episodeId, Continuation $completion) {
        void var3_3;
        return $this.remove(0, 0, (Continuation<? super Unit>)var3_3);
    }
}

