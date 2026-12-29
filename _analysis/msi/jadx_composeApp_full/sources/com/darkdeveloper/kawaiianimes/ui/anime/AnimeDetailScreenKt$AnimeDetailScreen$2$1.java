package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailFocusMemoryKt;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailZone;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeBrowserState;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.SavedDetail;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeDetailKey;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AnimeDetailScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailScreenKt$AnimeDetailScreen$2$1", v = 2)
final class AnimeDetailScreenKt$AnimeDetailScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ AnimeDetailKey $route;
    private /* synthetic */ EpisodeBrowserState $browser;
    private /* synthetic */ MutableState<DetailZone> $zone$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeDetailScreenKt$AnimeDetailScreen$2$1(AnimeDetailKey $route, EpisodeBrowserState $browser, MutableState<DetailZone> mutableState, Continuation<? super AnimeDetailScreenKt$AnimeDetailScreen$2$1> continuation) {
        super(2, continuation);
        this.$route = $route;
        this.$browser = $browser;
        this.$zone$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AnimeDetailScreenKt$AnimeDetailScreen$2$1(this.$route, this.$browser, this.$zone$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        DetailFocusMemoryKt.getDefaultDetailFocusMemory().put(this.$route.getAnimeId(), new SavedDetail(AnimeDetailScreenKt.AnimeDetailScreen$lambda$13(this.$zone$delegate), this.$browser.getOrder(), this.$browser.getRange(), this.$browser.getQuery()));
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
