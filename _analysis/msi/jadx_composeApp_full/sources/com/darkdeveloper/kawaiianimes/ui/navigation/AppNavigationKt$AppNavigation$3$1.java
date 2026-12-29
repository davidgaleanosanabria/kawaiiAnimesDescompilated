package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.navigation3.runtime.NavBackStack;
import androidx.navigation3.runtime.NavKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationKt$AppNavigation$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AppNavigation.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationKt$AppNavigation$3$1", v = 2)
final class AppNavigationKt$AppNavigation$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ NavKey $currentDestination;
    private /* synthetic */ String $navigateTo;
    private /* synthetic */ AppNavigator $navigator;
    private /* synthetic */ NavBackStack<NavKey> $backStack;
    private /* synthetic */ Function0<Unit> $onNavigationConsumed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppNavigationKt$AppNavigation$3$1(NavKey $currentDestination, String $navigateTo, AppNavigator $navigator, NavBackStack<NavKey> navBackStack, Function0<Unit> function0, Continuation<? super AppNavigationKt$AppNavigation$3$1> continuation) {
        super(2, continuation);
        this.$currentDestination = $currentDestination;
        this.$navigateTo = $navigateTo;
        this.$navigator = $navigator;
        this.$backStack = navBackStack;
        this.$onNavigationConsumed = function0;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AppNavigationKt$AppNavigation$3$1(this.$currentDestination, this.$navigateTo, this.$navigator, this.$backStack, this.$onNavigationConsumed, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (this.$currentDestination instanceof SplashKey) {
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(this.$navigateTo, "home")) {
            this.$navigator.resetTo(HomeKey.INSTANCE);
        } else if (Intrinsics.areEqual(this.$navigateTo, "downloads")) {
            if (!(CollectionsKt.lastOrNull(this.$backStack) instanceof DownloadsKey)) {
                this.$backStack.add(DownloadsKey.INSTANCE);
            }
            this.$onNavigationConsumed.invoke();
        } else {
            String str = this.$navigateTo;
            boolean z = str != null && StringsKt.startsWith$default(str, "anime:", false, 2, (Object) null);
            if (z) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.substringAfter$default(this.$navigateTo, "anime:", (String) null, 2, (Object) null));
                if (intOrNull != null) {
                    NavBackStack<NavKey> navBackStack = this.$backStack;
                    int it = intOrNull.intValue();
                    Boxing.boxBoolean(navBackStack.add(new AnimeDetailKey(it)));
                }
                this.$onNavigationConsumed.invoke();
            } else {
                String str2 = this.$navigateTo;
                boolean z2 = str2 != null && StringsKt.startsWith$default(str2, "episode:", false, 2, (Object) null);
                if (z2) {
                    List values = StringsKt.split$default(StringsKt.substringAfter$default(this.$navigateTo, "episode:", (String) null, 2, (Object) null), new char[]{':'}, false, 0, 6, (Object) null);
                    String str3 = (String) CollectionsKt.getOrNull(values, 0);
                    Integer animeId = str3 != null ? StringsKt.toIntOrNull(str3) : null;
                    String str4 = (String) CollectionsKt.getOrNull(values, 1);
                    Integer episodeNumber = str4 != null ? StringsKt.toIntOrNull(str4) : null;
                    if (animeId != null && episodeNumber != null) {
                        this.$backStack.add(new LanguageSelectionKey(animeId.intValue(), episodeNumber.intValue()));
                    }
                    this.$onNavigationConsumed.invoke();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
