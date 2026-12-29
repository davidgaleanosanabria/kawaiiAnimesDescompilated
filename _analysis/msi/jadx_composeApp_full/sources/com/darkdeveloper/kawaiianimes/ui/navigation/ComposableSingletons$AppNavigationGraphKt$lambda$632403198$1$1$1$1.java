package com.darkdeveloper.kawaiianimes.ui.navigation;

import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt$lambda$-632403198$1$1$1$1, reason: invalid class name */
/* JADX INFO: compiled from: AppNavigationGraph.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/ComposableSingletons$AppNavigationGraphKt$lambda$-632403198$1$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AppNavigationGraph.kt", l = {200}, nl = {196}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$AppNavigationGraphKt$lambda$-632403198$1$1$1$1", v = 2)
final class ComposableSingletons$AppNavigationGraphKt$lambda$632403198$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private AppNavigator L$0$5f790d9c;
    private Object L$1;
    private int I$0;
    private int I$1;
    private int label;
    private /* synthetic */ AppNavigator $navigator;
    private /* synthetic */ LanguageSelectionKey $key;
    private /* synthetic */ AnimeLanguage $language;
    private /* synthetic */ LanguageSelectionViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComposableSingletons$AppNavigationGraphKt$lambda$632403198$1$1$1$1(AppNavigator $navigator, LanguageSelectionKey $key, AnimeLanguage $language, LanguageSelectionViewModel $viewModel, Continuation<? super ComposableSingletons$AppNavigationGraphKt$lambda$632403198$1$1$1$1> continuation) {
        super(2, continuation);
        this.$navigator = $navigator;
        this.$key = $key;
        this.$language = $language;
        this.$viewModel = $viewModel;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new ComposableSingletons$AppNavigationGraphKt$lambda$632403198$1$1$1$1(this.$navigator, this.$key, this.$language, this.$viewModel, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        int i;
        int i2;
        String code;
        AppNavigator appNavigator;
        Object offlinePathForLanguage;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AppNavigator appNavigator2 = this.$navigator;
                int animeId = this.$key.getAnimeId();
                int episodeNumber = this.$key.getEpisodeNumber();
                code = this.$language.getCode();
                i = episodeNumber;
                i2 = animeId;
                appNavigator = appNavigator2;
                this.L$0$5f790d9c = appNavigator;
                this.L$1 = code;
                this.I$0 = i2;
                this.I$1 = i;
                this.label = 1;
                offlinePathForLanguage = this.$viewModel.getOfflinePathForLanguage(this.$language, (Continuation) this);
                if (offlinePathForLanguage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                i = this.I$1;
                i2 = this.I$0;
                code = (String) this.L$1;
                appNavigator = this.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                offlinePathForLanguage = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        appNavigator.navigateTo(new PlayerKey(i2, i, code, (String) offlinePathForLanguage));
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
