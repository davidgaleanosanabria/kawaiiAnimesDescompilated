/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.ui.explore;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetCastellanoAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetLatinoAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetMostViewedUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetMoviesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetNewAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetPopularAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetRecentAnimesUseCase;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreCategory;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreUiState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u001f\u001a\u00020 H\u0014J\u000e\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006$"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel;", "Landroidx/lifecycle/ViewModel;", "initialCategory", "", "getNew", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetNewAnimesUseCase;", "getMostViewed", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetMostViewedUseCase;", "getPopular", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase;", "getMovies", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetMoviesUseCase;", "getLatino", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetLatinoAnimesUseCase;", "getCastellano", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetCastellanoAnimesUseCase;", "getRecent", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRecentAnimesUseCase;", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetNewAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetMostViewedUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetMoviesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetLatinoAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetCastellanoAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRecentAnimesUseCase;)V", "log", "Lco/touchlab/kermit/Logger;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadJob", "Lkotlinx/coroutines/Job;", "onCleared", "", "selectCategory", "category", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nExploreViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,129:1\n102#2,2:130\n104#2:141\n102#2,2:142\n104#2:153\n31#3,9:132\n31#3,9:144\n230#4,5:154\n*S KotlinDebug\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel\n*L\n77#1:130,2\n77#1:141\n83#1:142,2\n83#1:153\n77#1:132,9\n83#1:144,9\n90#1:154,5\n*E\n"})
public final class ExploreViewModel
extends ViewModel {
    private final GetNewAnimesUseCase getNew;
    private final GetMostViewedUseCase getMostViewed;
    private final GetPopularAnimesUseCase getPopular;
    private final GetMoviesUseCase getMovies;
    private final GetLatinoAnimesUseCase getLatino;
    private final GetCastellanoAnimesUseCase getCastellano;
    private final GetRecentAnimesUseCase getRecent;
    private final Logger log;
    private final MutableStateFlow<ExploreUiState> _uiState;
    private final StateFlow<ExploreUiState> uiState;
    private Job loadJob;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public ExploreViewModel(String initialCategory, GetNewAnimesUseCase getNew, GetMostViewedUseCase getMostViewed, GetPopularAnimesUseCase getPopular, GetMoviesUseCase getMovies, GetLatinoAnimesUseCase getLatino, GetCastellanoAnimesUseCase getCastellano, GetRecentAnimesUseCase getRecent) {
        void var1_1;
        void var3_3;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)initialCategory, (String)"initialCategory");
        Intrinsics.checkNotNullParameter((Object)getNew, (String)"getNew");
        Intrinsics.checkNotNullParameter((Object)getMostViewed, (String)"getMostViewed");
        Intrinsics.checkNotNullParameter((Object)getPopular, (String)"getPopular");
        Intrinsics.checkNotNullParameter((Object)getMovies, (String)"getMovies");
        Intrinsics.checkNotNullParameter((Object)getLatino, (String)"getLatino");
        Intrinsics.checkNotNullParameter((Object)getCastellano, (String)"getCastellano");
        Intrinsics.checkNotNullParameter((Object)getRecent, (String)"getRecent");
        this.getNew = getNew;
        this.getMostViewed = getMostViewed;
        this.getPopular = getPopular;
        this.getMovies = getMovies;
        this.getLatino = getLatino;
        this.getCastellano = getCastellano;
        this.getRecent = getRecent;
        this.log = Logger.Companion.withTag("ExploreVM");
        this._uiState = StateFlowKt.MutableStateFlow((Object)new ExploreUiState(null, null, null, false, 15));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        if (var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3) <= 0) {
            String cfr_ignored_0 = "\u2705 CREATED \u2014 category=" + initialCategory;
        }
        this.selectCategory(ExploreCategory.Companion.fromId((String)var1_1));
    }

    public final StateFlow<ExploreUiState> getUiState() {
        return this.uiState;
    }

    /*
     * WARNING - void declaration
     */
    protected final void onCleared() {
        void var2_2;
        void var1_1;
        super.onCleared();
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public final void selectCategory(ExploreCategory category) {
        void var1_1;
        Object prevValue$iv;
        ExploreUiState exploreUiState;
        ExploreUiState nextValue$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)((Object)category), (String)"category");
        if (category == ((ExploreUiState)this._uiState.getValue()).getSelectedCategory() && !((ExploreUiState)this._uiState.getValue()).isLoading()) {
            return;
        }
        MutableStateFlow<ExploreUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = ExploreUiState.copy$default$22968b98(exploreUiState = (ExploreUiState)(prevValue$iv = $this$update$iv.getValue()), category, null, null, true, 6)))) {
        }
        Job job2 = this.loadJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.loadJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((ExploreCategory)var1_1, this, null){
            private Object L$0;
            private int label;
            private /* synthetic */ ExploreCategory $category;
            private /* synthetic */ ExploreViewModel this$0;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$category = var1_1;
                this.this$0 = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Exception decompiling
             */
            public final Object invokeSuspend(Object $result) {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[CASE]], but top level block is 6[SWITCH]
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredAssignment.dump(StructuredAssignment.java:69)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                 *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                 *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                 *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                 *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                 *     at org.benf.cfr.reader.Main.main(Main.java:54)
                 */
                throw new IllegalStateException("Decompilation failed");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    public static final /* synthetic */ GetLatinoAnimesUseCase access$getGetLatino$p(ExploreViewModel $this) {
        return $this.getLatino;
    }

    public static final /* synthetic */ MutableStateFlow access$get_uiState$p(ExploreViewModel $this) {
        return $this._uiState;
    }

    public static final /* synthetic */ GetCastellanoAnimesUseCase access$getGetCastellano$p(ExploreViewModel $this) {
        return $this.getCastellano;
    }

    public static final /* synthetic */ GetNewAnimesUseCase access$getGetNew$p(ExploreViewModel $this) {
        return $this.getNew;
    }

    public static final /* synthetic */ GetRecentAnimesUseCase access$getGetRecent$p(ExploreViewModel $this) {
        return $this.getRecent;
    }

    public static final /* synthetic */ GetMostViewedUseCase access$getGetMostViewed$p(ExploreViewModel $this) {
        return $this.getMostViewed;
    }

    public static final /* synthetic */ GetPopularAnimesUseCase access$getGetPopular$p(ExploreViewModel $this) {
        return $this.getPopular;
    }

    public static final /* synthetic */ GetMoviesUseCase access$getGetMovies$p(ExploreViewModel $this) {
        return $this.getMovies;
    }
}

