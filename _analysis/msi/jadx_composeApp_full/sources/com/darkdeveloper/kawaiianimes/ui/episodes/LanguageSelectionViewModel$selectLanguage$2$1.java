package com.darkdeveloper.kawaiianimes.ui.episodes;

import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LanguageSelectionViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$selectLanguage$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "LanguageSelectionViewModel.kt", l = {254}, nl = {255}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageSelectionViewModel$selectLanguage$2$1", v = 2)
final class LanguageSelectionViewModel$selectLanguage$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ AppSettingsRepository $repo;
    private /* synthetic */ LanguageSelectionViewModel this$0;
    private /* synthetic */ AnimeLanguage $language;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LanguageSelectionViewModel$selectLanguage$2$1(AppSettingsRepository $repo, LanguageSelectionViewModel $receiver, AnimeLanguage $language, Continuation<? super LanguageSelectionViewModel$selectLanguage$2$1> continuation) {
        super(2, continuation);
        this.$repo = $repo;
        this.this$0 = $receiver;
        this.$language = $language;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new LanguageSelectionViewModel$selectLanguage$2$1(this.$repo, this.this$0, this.$language, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (this.$repo.setPreferredLanguageForAnime(this.this$0.animeId, this.$language.getCode(), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
