/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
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
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeSort;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowseSpec;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListAnimes;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListHeroKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\t\u00a8\u0006\u000e\u00b2\u0006\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u008a\u0084\u0002"}, d2={"DesktopProfileListScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel;", "onAnimeClick", "Lkotlin/Function1;", "", "onBack", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "items", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;"})
@SourceDebugExtension(value={"SMAP\nDesktopProfileListScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopProfileListScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileListScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,33:1\n1047#2,3:34\n1050#2,3:41\n1047#2,6:44\n1047#2,6:50\n1745#3:37\n1820#3,3:38\n85#4:56\n*S KotlinDebug\n*F\n+ 1 DesktopProfileListScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileListScreenKt\n*L\n14#1:34,3\n14#1:41,3\n16#1:44,6\n28#1:50,6\n14#1:37\n14#1:38,3\n13#1:56\n*E\n"})
public final class DesktopProfileListScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1780146723, startOffset=438, endOffset=1274)
    public static final void DesktopProfileListScreen(ProfileListViewModel viewModel, Function1<? super Integer, Unit> onAnimeClick, Function0<Unit> onBack, Composer $composer, int $changed) {
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        $composer = $composer.startRestartGroup(1780146723);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onAnimeClick) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            Object object;
            BrowseSpec value$iv3;
            Object object2;
            Composer $this$cache$iv;
            List list;
            List $this$cache$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1780146723, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.DesktopProfileListScreen (DesktopProfileListScreen.kt:11)");
            }
            Object items$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getItems(), null, null, null, (Composer)$composer, (int)0, (int)7);
            List<ProfileAnimeItem> list2 = DesktopProfileListScreenKt.DesktopProfileListScreen$lambda$0((State<? extends List<ProfileAnimeItem>>)items$delegate);
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed(list2);
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                void $this$map$iv;
                items$delegate = DesktopProfileListScreenKt.DesktopProfileListScreen$lambda$0((State<? extends List<ProfileAnimeItem>>)items$delegate);
                it$iv = $this$map$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                while ($this$mapTo$iv$iv.hasNext()) {
                    void p0;
                    Object item$iv$iv = $this$mapTo$iv$iv.next();
                    item$iv$iv = (ProfileAnimeItem)item$iv$iv;
                    Collection collection = destination$iv$iv;
                    collection.add(ProfileListAnimes.from((ProfileAnimeItem)p0));
                }
                List value$iv2 = (List)destination$iv$iv;
                $this$cache$iv2.updateRememberedValue(value$iv2);
                list = value$iv2;
            } else {
                list = $this$mapTo$iv$iv;
            }
            List animes = $this$cache$iv2 = (List)list;
            ProfileListType type = viewModel.getType();
            Composer p0 = $composer;
            boolean invalid$iv2 = $composer.changed(((Enum)type).ordinal());
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                BrowseSpec value$iv3 = new BrowseSpec("Todav\u00eda no hay animes en " + type.getTitle(), "Ning\u00fan anime coincide con tu b\u00fasqueda", AnimeSort.ListAdded, false);
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                object2 = value$iv3;
            } else {
                object2 = it$iv2;
            }
            BrowseSpec spec = value$iv3 = (BrowseSpec)object2;
            List list3 = animes;
            boolean bl = false;
            BrowseSpec browseSpec = spec;
            $this$cache$iv = $composer;
            invalid$iv3 = ($dirty & 0x70) == 32;
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                BrowseSpec invalid$iv3 = browseSpec;
                List list4 = list3;
                it$iv2 = arg_0 -> DesktopProfileListScreenKt.DesktopProfileListScreen$lambda$3$0(onAnimeClick, arg_0);
                list3 = list4;
                bl = false;
                browseSpec = invalid$iv3;
                Object value$iv4 = it$iv2;
                $this$cache$iv.updateRememberedValue(value$iv4);
                object = value$iv4;
            } else {
                object = it$iv2;
            }
            Function1 function1 = (Function1)object;
            AnimeBrowserKt.AnimeBrowser(list3, bl, browseSpec, (Function1<? super Anime, Unit>)function1, onBack, (Function4<? super Boolean, ? super Integer, ? super Composer, ? super Integer, Unit>)((Function4)ComposableLambdaKt.rememberComposableLambda((int)1229142356, (boolean)true, (arg_0, arg_1, arg_2, arg_3) -> DesktopProfileListScreenKt.DesktopProfileListScreen$lambda$4(type, onBack, arg_0, arg_1, arg_2, arg_3), (Composer)$composer, (int)54)), null, null, null, $composer, 0x30030 | 0xE000 & $dirty << 6, 448);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            ProfileListViewModel profileListViewModel;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopProfileListScreenKt.DesktopProfileListScreen$lambda$5(profileListViewModel, (Function1)var1_1, (Function0)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final List<ProfileAnimeItem> DesktopProfileListScreen$lambda$0(State<? extends List<ProfileAnimeItem>> $items$delegate) {
        State<? extends List<ProfileAnimeItem>> state2 = $items$delegate;
        return (List)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopProfileListScreen$lambda$3$0(Function1 $onAnimeClick, Anime it) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function1.invoke((Object)var1_1.getId());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1229142356, startOffset=1180, endOffset=1265)
    private static final Unit DesktopProfileListScreen$lambda$4(ProfileListType $type, Function0 $onBack, boolean collapsed, int visibleCount, Composer $composer, int $changed) {
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(collapsed) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(visibleCount) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void var1_1;
            void var2_2;
            void var3_3;
            ProfileListType profileListType;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1229142356, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.DesktopProfileListScreen.<anonymous> (DesktopProfileListScreen.kt:29)");
            }
            ProfileListHeroKt.ProfileListHero(profileListType, (int)var3_3, (boolean)var2_2, (Function0<Unit>)var1_1, $composer, 0x70 & $dirty | 0x380 & $dirty << 6);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopProfileListScreen$lambda$5(ProfileListViewModel $viewModel, Function1 $onAnimeClick, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopProfileListScreenKt.DesktopProfileListScreen($viewModel, (Function1<? super Integer, Unit>)var1_1, (Function0<Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }
}

