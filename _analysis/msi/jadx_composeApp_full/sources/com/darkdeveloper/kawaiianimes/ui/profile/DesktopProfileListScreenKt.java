package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeSort;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowseSpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopProfileListScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileListScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t¨\u0006\u000e²\u0006\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u008a\u0084\u0002"}, d2 = {"DesktopProfileListScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel;", "onAnimeClick", "Lkotlin/Function1;", "", "onBack", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "items", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;"})
@SourceDebugExtension({"SMAP\nDesktopProfileListScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopProfileListScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileListScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,33:1\n1047#2,3:34\n1050#2,3:41\n1047#2,6:44\n1047#2,6:50\n1745#3:37\n1820#3,3:38\n85#4:56\n*S KotlinDebug\n*F\n+ 1 DesktopProfileListScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileListScreenKt\n*L\n14#1:34,3\n14#1:41,3\n16#1:44,6\n28#1:50,6\n14#1:37\n14#1:38,3\n13#1:56\n*E\n"})
public final class DesktopProfileListScreenKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit DesktopProfileListScreen$lambda$5(ProfileListViewModel $viewModel, Function1 $onAnimeClick, Function0 $onBack, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        DesktopProfileListScreen($viewModel, $onAnimeClick, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1780146723, startOffset = 438, endOffset = 1274)
    @Composable
    public static final void DesktopProfileListScreen(ProfileListViewModel viewModel, Function1<? super Integer, Unit> function1, Function0<Unit> function0, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function1, "onAnimeClick");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(1780146723);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ($composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1780146723, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.DesktopProfileListScreen (DesktopProfileListScreen.kt:11)");
            }
            State items$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getItems(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            boolean invalid$iv = $composer2.changed(DesktopProfileListScreen$lambda$0(items$delegate));
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Iterable $this$map$iv = DesktopProfileListScreen$lambda$0(items$delegate);
                ProfileListAnimes profileListAnimes = ProfileListAnimes.INSTANCE;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    ProfileAnimeItem p0 = (ProfileAnimeItem) item$iv$iv;
                    destination$iv$iv.add(ProfileListAnimes.from(p0));
                }
                Object value$iv = (List) destination$iv$iv;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            List animes = (List) obj;
            ProfileListType type = viewModel.getType();
            boolean invalid$iv2 = $composer2.changed(type.ordinal());
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new BrowseSpec("Todavía no hay animes en " + type.getTitle(), "Ningún anime coincide con tu búsqueda", AnimeSort.ListAdded, false);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            BrowseSpec spec = (BrowseSpec) obj2;
            List list = animes;
            boolean z = false;
            BrowseSpec browseSpec = spec;
            boolean invalid$iv3 = ($dirty & 112) == 32;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object it$iv4 = (v1) -> {
                    return DesktopProfileListScreen$lambda$3$0(r0, v1);
                };
                list = list;
                z = false;
                browseSpec = browseSpec;
                $composer2.updateRememberedValue(it$iv4);
                obj3 = it$iv4;
            } else {
                obj3 = it$iv3;
            }
            Function4 function4RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1229142356, true, (v2, v3, v4, v5) -> {
                return DesktopProfileListScreen$lambda$4(r7, r8, v2, v3, v4, v5);
            }, $composer2, 54);
            int i = BrowseSpec.$stable;
            AnimeBrowserKt.AnimeBrowser(list, z, browseSpec, (Function1) obj3, function0, function4RememberComposableLambda, null, null, null, $composer2, 196656 | (57344 & ($dirty << 6)), 448);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return DesktopProfileListScreen$lambda$5(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final List<ProfileAnimeItem> DesktopProfileListScreen$lambda$0(State<? extends List<ProfileAnimeItem>> state) {
        return (List) state.getValue();
    }

    private static final Unit DesktopProfileListScreen$lambda$3$0(Function1 $onAnimeClick, Anime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $onAnimeClick.invoke(Integer.valueOf(it.getId()));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1229142356, startOffset = 1180, endOffset = 1265)
    @Composable
    private static final Unit DesktopProfileListScreen$lambda$4(ProfileListType $type, Function0 $onBack, boolean collapsed, int visibleCount, Composer $composer, int $changed) {
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(collapsed) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer.changed(visibleCount) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1229142356, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.DesktopProfileListScreen.<anonymous> (DesktopProfileListScreen.kt:29)");
            }
            ProfileListHeroKt.ProfileListHero($type, visibleCount, collapsed, $onBack, $composer, (112 & $dirty) | (896 & ($dirty << 6)));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
