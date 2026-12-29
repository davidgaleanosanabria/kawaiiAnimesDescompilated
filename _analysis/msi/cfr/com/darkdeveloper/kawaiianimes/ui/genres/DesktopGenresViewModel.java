/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharingStarted
 *  kotlinx.coroutines.flow.SharingStarted$Companion
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import com.darkdeveloper.kawaiianimes.domain.model.GenreKt;
import com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresState;
import com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresViewModel$special$;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreCountSource;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreCounts;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreEntry;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel;", "Landroidx/lifecycle/ViewModel;", "source", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreCountSource;", "genres", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreCountSource;Ljava/util/List;)V", "query", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "setQuery", "", "text", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDesktopGenresViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopGenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n49#2:85\n51#2:89\n45#3:86\n49#3:88\n105#4:87\n1745#5:90\n1820#5,3:91\n*S KotlinDebug\n*F\n+ 1 DesktopGenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel\n*L\n52#1:85\n52#1:89\n52#1:86\n52#1:88\n52#1:87\n68#1:90\n68#1:91,3\n*E\n"})
public final class DesktopGenresViewModel
extends ViewModel {
    private static final Companion Companion;
    private final List<Genre> genres;
    private final MutableStateFlow<String> query;
    private final StateFlow<DesktopGenresState> state;
    @JvmField
    private static int $stable;
    @Deprecated
    private static long STOP_TIMEOUT_MS = 5000L;

    /*
     * WARNING - void declaration
     */
    private DesktopGenresViewModel(GenreCountSource source, List<Genre> genres) {
        Iterable<GenreEntry> iterable;
        Iterable<GenreEntry> iterable2;
        Object object;
        Collection<GenreEntry> collection;
        Object item$iv$iv;
        Iterator $this$mapTo$iv$iv;
        void $this$map$iv;
        Intrinsics.checkNotNullParameter((Object)source, (String)"source");
        Intrinsics.checkNotNullParameter(genres, (String)"genres");
        this.genres = genres;
        this.query = StateFlowKt.MutableStateFlow((Object)"");
        Flow<List<String>> $this$unsafeTransform$iv$iv = source = source.observeGenreLists();
        source = this.genres;
        SharingStarted sharingStarted = SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)5000L, (long)0L, (int)2, null);
        CoroutineScope coroutineScope = ViewModelKt.getViewModelScope((ViewModel)this);
        Flow flow = FlowKt.combine((Flow)FlowKt.catch((Flow)FlowKt.flowOn((Flow)FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<List<? extends GenreEntry>>($this$unsafeTransform$iv$iv, this){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            private /* synthetic */ DesktopGenresViewModel this$0;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.this$0 = desktopGenresViewModel;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof special$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ special$$inlined$map$1 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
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
                            return this.this$0.collect(null, (Continuation)this);
                        }
                    };
                }
                $result /* !! */  = $continuation.result;
                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                        $result /* !! */  = $continuation;
                        $this$unsafeTransform_u24lambda_u240 = collector;
                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$unsafeTransform_u24lambda_u240);
                        $continuation.label = 1;
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            private /* synthetic */ DesktopGenresViewModel this$0;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                                this.this$0 = desktopGenresViewModel;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof special$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        Object L$0;
                                        /* synthetic */ Object result;
                                        int label;
                                        Object L$1;
                                        Object L$2;
                                        Object L$3;
                                        private Object L$4;
                                        private int I$0;
                                        private /* synthetic */ special$$inlined$map$1$2 this$0;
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
                                            return this.this$0.emit(null, (Continuation)this);
                                        }
                                    };
                                }
                                $result /* !! */  = $continuation.result;
                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                        $result /* !! */  = $continuation;
                                        var5_5 = value;
                                        var7_7 = $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                                        (Continuation)$continuation;
                                        rows = (List)value;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (var7_7.emit(GenreCounts.INSTANCE.entries(rows, DesktopGenresViewModel.access$getGenres$p(this.this$0)), (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl36
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl36:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }, (Continuation)$continuation) == var4_4) {
                            return var4_4;
                        }
                        ** GOTO lbl29
                    }
                    case 1: {
                        (FlowCollector)$continuation.L$2;
                        $continuation.L$1;
                        (FlowCollector)var3_3.L$0;
                        ResultKt.throwOnFailure((Object)var2_2);
lbl29:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        })), (CoroutineContext)((CoroutineContext)Dispatchers.getDefault())), (Function3)((Function3)new Function3<FlowCollector<? super List<? extends GenreEntry>>, Throwable, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ DesktopGenresViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(3, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var1_1;
                        void $this$map$iv;
                        void $this$catch;
                        ResultKt.throwOnFailure((Object)$result);
                        $result = DesktopGenresViewModel.access$getGenres$p(this.this$0);
                        void var5_4 = $this$catch;
                        Iterator<T> iterator = $this$map$iv;
                        Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        iterator = iterator.iterator();
                        while (iterator.hasNext()) {
                            T t = iterator.next();
                            Genre genre = (Genre)t;
                            Collection collection = destination$iv$iv;
                            collection.add(new GenreEntry(genre, 0));
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.label = 1;
                        if (var5_4.emit((Object)((List)var1_1), (Continuation)this) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke$65189443(FlowCollector<? super List<GenreEntry>> p1, Continuation<? super Unit> p3) {
                void var1_1;
                var var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return var2_2.invokeSuspend(Unit.INSTANCE);
            }
        })), (Flow)((Flow)this.query), (Function3)((Function3)new Function3<List<? extends GenreEntry>, String, Continuation<? super DesktopGenresState>, Object>(null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void entries2;
                void text;
                void var1_1;
                List list = (List)this.L$0;
                String string2 = (String)this.L$1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                return new DesktopGenresState((String)text, (List<GenreEntry>)entries2, GenreFilter.INSTANCE.filter((List<GenreEntry>)entries2, string2), GenreCounts.popular$default$1426f2e(GenreCounts.INSTANCE, list, 0, 2), true);
            }

            /*
             * WARNING - void declaration
             */
            private static Object invoke(List<GenreEntry> p1, String p2, Continuation<? super DesktopGenresState> p3) {
                void var1_1;
                List<GenreEntry> list;
                var var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = list;
                var2_2.L$1 = var1_1;
                return var2_2.invokeSuspend(Unit.INSTANCE);
            }
        }));
        DesktopGenresViewModel desktopGenresViewModel = this;
        $this$unsafeTransform$iv$iv = $this$map$iv;
        Iterable destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
        while ($this$mapTo$iv$iv.hasNext()) {
            void it;
            item$iv$iv = $this$mapTo$iv$iv.next();
            item$iv$iv = (Genre)item$iv$iv;
            collection = destination$iv$iv;
            collection.add(new GenreEntry((Genre)it, 0));
        }
        collection = (List)destination$iv$iv;
        destination$iv$iv = this.genres;
        $this$mapTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            void var3_7;
            item$iv$iv = object.next();
            item$iv$iv = (Genre)item$iv$iv;
            iterable2 = destination$iv$iv;
            iterable2.add(new GenreEntry((Genre)var3_7, 0));
        }
        iterable = iterable2 = (List)iterable;
        object = collection;
        desktopGenresViewModel.state = FlowKt.stateIn((Flow)flow, (CoroutineScope)coroutineScope, (SharingStarted)sharingStarted, (Object)new DesktopGenresState(null, (List)object, (List)iterable, null, false, 25));
    }

    public /* synthetic */ DesktopGenresViewModel(GenreCountSource genreCountSource, List list, int n) {
        list = GenreKt.getGeneros();
        this(genreCountSource, list);
    }

    public final StateFlow<DesktopGenresState> getState() {
        return this.state;
    }

    /*
     * WARNING - void declaration
     */
    public final void setQuery(String text) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        this.query.setValue((Object)var1_1);
    }

    public static final /* synthetic */ List access$getGenres$p(DesktopGenresViewModel $this) {
        return $this.genres;
    }

    static {
        new Companion(0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModel$Companion;", "", "<init>", "()V", "STOP_TIMEOUT_MS", "", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

