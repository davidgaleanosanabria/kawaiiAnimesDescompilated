package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopShapes;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImageKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.PremiumUserBadgeKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.ProfileUsernameKt;
import com.darkdeveloper.kawaiianimes.ui.profile.AppearanceEditorKt;
import com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialogKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: AppearanceModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModalKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000V\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aY\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0001b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010\u0010\u001aY\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010\u001a\u001a]\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00052\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0003b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010!\u001aG\u0010\"\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0003b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010#\u001aG\u0010$\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0003b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010#\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006%²\u0006\n\u0010&\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"FRAME_GRID_COLUMNS", "", "AppearanceModal", "", "visible", "", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "editor", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;", "saving", "avatarLoading", "error", "", "callbacks", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;", "(ZLcom/darkdeveloper/kawaiianimes/domain/model/User;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;ZZLjava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PreviewPane", "layout", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;", "cursor", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;ZLjava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;Landroidx/compose/runtime/Composer;I)V", "FramesPane", "busy", "onRemoteFrames", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "ControlsPane", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceLayout;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;ZLcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;Landroidx/compose/runtime/Composer;I)V", "FooterBar", "KawaiiAnimesKMP:composeApp", "showRemoteFrames"})
@SourceDebugExtension({"SMAP\nAppearanceModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppearanceModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModalKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n*L\n1#1,236:1\n1047#2,6:237\n1047#2,6:274\n1047#2,6:285\n1047#2,6:326\n1047#2,6:447\n1047#2,6:462\n1047#2,6:472\n1047#2,6:542\n1047#2,6:556\n1047#2,6:562\n1047#2,6:568\n1047#2,6:594\n142#3:243\n142#3:244\n142#3:273\n142#3:291\n142#3:323\n142#3:324\n142#3:325\n142#3:336\n142#3:337\n142#3:370\n142#3:372\n142#3:379\n142#3:380\n142#3:453\n142#3:468\n142#3:469\n142#3:470\n142#3:471\n87#4,6:245\n94#4:284\n87#4:292\n85#4,8:293\n94#4:335\n87#4:338\n85#4,8:339\n94#4:378\n87#4:478\n84#4,9:479\n94#4:555\n81#5,6:251\n88#5,6:266\n96#5:283\n81#5,6:301\n88#5,6:316\n96#5:334\n81#5,6:347\n88#5,6:362\n96#5:377\n81#5,6:387\n88#5,6:402\n81#5,6:419\n88#5,6:434\n96#5:443\n96#5:457\n81#5,6:488\n88#5,6:503\n81#5,6:520\n88#5,6:535\n96#5:550\n96#5:554\n402#6,9:257\n411#6:272\n412#6,2:281\n402#6,9:307\n411#6:322\n412#6,2:332\n402#6,9:353\n411#6:368\n412#6,2:375\n402#6,9:393\n411#6:408\n402#6,9:425\n411#6,3:440\n412#6,2:455\n402#6,9:494\n411#6:509\n402#6,9:526\n411#6:541\n412#6,2:548\n412#6,2:552\n1#7:280\n2199#8:369\n2199#8:371\n2200#8:373\n2200#8:374\n2208#8,2:445\n2210#8:454\n2208#8,2:592\n2210#8:600\n99#9,6:381\n99#9:409\n96#9,9:410\n106#9:444\n106#9:458\n99#9:510\n96#9,9:511\n106#9:551\n85#10:459\n117#10,2:460\n706#11,18:574\n*S KotlinDebug\n*F\n+ 1 AppearanceModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModalKt\n*L\n66#1:237,6\n135#1:274,6\n151#1:285,6\n168#1:326,6\n227#1:447,6\n68#1:462,6\n81#1:472,6\n85#1:542,6\n93#1:556,6\n94#1:562,6\n96#1:568,6\n196#1:594,6\n117#1:243\n119#1:244\n123#1:273\n158#1:291\n164#1:323\n165#1:324\n166#1:325\n184#1:336\n185#1:337\n188#1:370\n191#1:372\n211#1:379\n212#1:380\n231#1:453\n73#1:468\n76#1:469\n77#1:470\n80#1:471\n116#1:245,6\n116#1:284\n158#1:292\n158#1:293,8\n158#1:335\n183#1:338\n183#1:339,8\n183#1:378\n71#1:478\n71#1:479,9\n71#1:555\n116#1:251,6\n116#1:266,6\n116#1:283\n158#1:301,6\n158#1:316,6\n158#1:334\n183#1:347,6\n183#1:362,6\n183#1:377\n210#1:387,6\n210#1:402,6\n221#1:419,6\n221#1:434,6\n221#1:443\n210#1:457\n71#1:488,6\n71#1:503,6\n83#1:520,6\n83#1:535,6\n83#1:550\n71#1:554\n116#1:257,9\n116#1:272\n116#1:281,2\n158#1:307,9\n158#1:322\n158#1:332,2\n183#1:353,9\n183#1:368\n183#1:375,2\n210#1:393,9\n210#1:408\n221#1:425,9\n221#1:440,3\n210#1:455,2\n71#1:494,9\n71#1:509\n83#1:526,9\n83#1:541\n83#1:548,2\n71#1:552,2\n187#1:369\n189#1:371\n189#1:373\n187#1:374\n222#1:445,2\n222#1:454\n192#1:592,2\n192#1:600\n210#1:381,6\n221#1:409\n221#1:410,9\n221#1:444\n210#1:458\n83#1:510\n83#1:511,9\n83#1:551\n68#1:459\n68#1:460,2\n169#1:574,18\n*E\n"})
public final class AppearanceModalKt {
    private static int FRAME_GRID_COLUMNS = 5;

    private static final Unit AppearanceModal$lambda$2(boolean $visible, User $user, AppearanceEditorState $editor, boolean $saving, boolean $avatarLoading, String $error, AppearanceCallbacks $callbacks, int $$changed, Composer $composer, int $force) {
        AppearanceModal($visible, $user, $editor, $saving, $avatarLoading, $error, $callbacks, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PreviewPane$lambda$1(User $user, AppearanceEditorState $editor, AppearanceLayout $layout, AppearanceCursor $cursor, boolean $avatarLoading, String $error, AppearanceCallbacks $callbacks, int $$changed, Composer $composer, int $force) {
        PreviewPane($user, $editor, $layout, $cursor, $avatarLoading, $error, $callbacks, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit FramesPane$lambda$2(User $user, AppearanceEditorState $editor, AppearanceLayout $layout, AppearanceCursor $cursor, boolean $busy, Function0 $onRemoteFrames, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        FramesPane($user, $editor, $layout, $cursor, $busy, $onRemoteFrames, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ControlsPane$lambda$1(AppearanceEditorState $editor, AppearanceLayout $layout, AppearanceCursor $cursor, boolean $busy, AppearanceCallbacks $callbacks, int $$changed, Composer $composer, int $force) {
        ControlsPane($editor, $layout, $cursor, $busy, $callbacks, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit FooterBar$lambda$1(AppearanceEditorState $editor, AppearanceLayout $layout, AppearanceCursor $cursor, boolean $busy, AppearanceCallbacks $callbacks, int $$changed, Composer $composer, int $force) {
        FooterBar($editor, $layout, $cursor, $busy, $callbacks, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1351938881, startOffset = 2742, endOffset = 4852)
    @Composable
    public static final void AppearanceModal(boolean visible, User user, AppearanceEditorState editor, boolean saving, boolean avatarLoading, String error, AppearanceCallbacks callbacks, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Composer $composer2 = $composer.startRestartGroup(1351938881);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(visible) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(user) : $composer2.changedInstance(user) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(editor) : $composer2.changedInstance(editor) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(saving) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(avatarLoading) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(error) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= ($changed & 2097152) == 0 ? $composer2.changed(callbacks) : $composer2.changedInstance(callbacks) ? 1048576 : 524288;
        }
        if (!$composer2.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1351938881, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModal (AppearanceModal.kt:64)");
            }
            boolean z = visible;
            boolean invalid$iv = (($dirty & 7168) == 2048) | (($dirty & 57344) == 16384) | (($dirty & 3670016) == 1048576 || (($dirty & 2097152) != 0 && $composer2.changedInstance(callbacks)));
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object it$iv2 = () -> {
                    return AppearanceModal$lambda$0$0(r0, r1, r2);
                };
                z = z;
                $composer2.updateRememberedValue(it$iv2);
                obj = it$iv2;
            } else {
                obj = it$iv;
            }
            DesktopScreenModalKt.ModalScrim(z, (Function0) obj, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), ComposableLambdaKt.rememberComposableLambda(-2134838038, true, (v6, v7) -> {
                return AppearanceModal$lambda$1(r5, r6, r7, r8, r9, r10, v6, v7);
            }, $composer2, 54), $composer2, 3456 | (14 & $dirty), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return AppearanceModal$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Unit AppearanceModal$lambda$0$0(boolean $saving, boolean $avatarLoading, AppearanceCallbacks $callbacks) {
        if (!$saving && !$avatarLoading) {
            $callbacks.getOnDismiss().invoke();
        }
        return Unit.INSTANCE;
    }

    private static final void AppearanceModal$lambda$1$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2134838038, startOffset = 3084, endOffset = 4850)
    @Composable
    private static final Unit AppearanceModal$lambda$1(boolean $saving, boolean $avatarLoading, User $user, AppearanceEditorState $editor, AppearanceCallbacks $callbacks, String $error, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2134838038, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModal.<anonymous> (AppearanceModal.kt:66)");
            }
            boolean busy = $saving || $avatarLoading;
            boolean invalid$iv = $composer.changed($user.getId());
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            State state = (MutableState) obj;
            AppearanceLayout layout = $editor.layout(busy);
            AppearanceCursor cursor = $editor.getCursor();
            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(1200.0f), 1, (Object) null), 0.0f, 1, (Object) null), 0.9f), Dp.constructor-impl(24.0f));
            float f = Dp.constructor-impl(40.0f);
            DesktopShapes desktopShapes = DesktopShapes.INSTANCE;
            Shape hero = DesktopShapes.getHero();
            long j = Color.Companion.getBlack-0d7_KjU();
            DesktopColors desktopColors = DesktopColors.INSTANCE;
            Modifier modifier2 = ShadowKt.shadow-s4CzXII$default(modifier, f, hero, false, j, DesktopColors.m961getViolet0d7_KjU(), 4, (Object) null);
            DesktopShapes desktopShapes2 = DesktopShapes.INSTANCE;
            Modifier modifierBackground$default = BackgroundKt.background$default(ClipKt.clip(modifier2, DesktopShapes.getHero()), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4280097579L)), Color.box-impl(ColorKt.Color(4279242775L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            float f2 = Dp.constructor-impl(1.0f);
            long j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            DesktopShapes desktopShapes3 = DesktopShapes.INSTANCE;
            Modifier modifier3 = BorderKt.border-xT4_qwU(modifierBackground$default, f2, j2, DesktopShapes.getHero());
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                modifier3 = modifier3;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj2;
            Indication indication = null;
            boolean z = false;
            String str2 = null;
            Role role = null;
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Modifier modifier4 = modifier3;
                Object value$iv3 = AppearanceModalKt::AppearanceModal$lambda$1$4$0;
                modifier3 = modifier4;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z = false;
                str2 = null;
                role = null;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(modifier3, mutableInteractionSource, indication, z, str2, role, (Function0) obj3, 28, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(ColumnScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 0);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$AppearanceModal_u24lambda_u241_u245_u240 = RowScopeInstance.INSTANCE;
            int i = User.$stable | (AppearanceEditorState.$stable << 3);
            int i2 = AppearanceLayout.$stable;
            int i3 = AppearanceCursor.$stable;
            int i4 = AppearanceCallbacks.$stable;
            PreviewPane($user, $editor, layout, cursor, $avatarLoading, $error, $callbacks, $composer, i);
            User user = $user;
            AppearanceEditorState appearanceEditorState = $editor;
            AppearanceLayout appearanceLayout = layout;
            AppearanceCursor appearanceCursor = cursor;
            boolean z2 = busy;
            boolean invalid$iv2 = $composer.changed(state);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = () -> {
                    return AppearanceModal$lambda$1$5$0$0$0(r0);
                };
                user = user;
                appearanceEditorState = appearanceEditorState;
                appearanceLayout = appearanceLayout;
                appearanceCursor = appearanceCursor;
                z2 = z2;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            Modifier modifierWeight$default = RowScope.weight$default($this$AppearanceModal_u24lambda_u241_u245_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
            int i5 = User.$stable | (AppearanceEditorState.$stable << 3);
            int i6 = AppearanceLayout.$stable;
            int i7 = AppearanceCursor.$stable;
            FramesPane(user, appearanceEditorState, appearanceLayout, appearanceCursor, z2, (Function0) obj4, modifierWeight$default, $composer, i5);
            int i8 = AppearanceEditorState.$stable;
            int i9 = AppearanceLayout.$stable;
            int i10 = AppearanceCursor.$stable;
            int i11 = AppearanceCallbacks.$stable;
            ControlsPane($editor, layout, cursor, busy, $callbacks, $composer, i8);
            $composer.endNode();
            int i12 = AppearanceEditorState.$stable;
            int i13 = AppearanceLayout.$stable;
            int i14 = AppearanceCursor.$stable;
            int i15 = AppearanceCallbacks.$stable;
            FooterBar($editor, layout, cursor, busy, $callbacks, $composer, i12);
            $composer.endNode();
            Integer picking = $editor.getPicking();
            Integer picking2 = $editor.getPicking();
            if (picking2 != null) {
                int it = picking2.intValue();
                picking = picking;
                str = (String) CollectionsKt.getOrNull($editor.getDraft().getNameColors(), it);
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            boolean invalid$iv3 = $composer.changedInstance($editor);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                Integer num = picking;
                Object value$iv5 = (v1) -> {
                    return AppearanceModal$lambda$1$7$0(r0, v1);
                };
                picking = num;
                str = str;
                $composer.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            Function1 function1 = (Function1) obj5;
            boolean invalid$iv4 = $composer.changedInstance($editor);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv6 == Composer.Companion.getEmpty()) {
                Integer num2 = picking;
                Object value$iv6 = (KFunction) new AppearanceModalKt$AppearanceModal$2$6$1($editor);
                picking = num2;
                str = str;
                function1 = function1;
                $composer.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            ColorPickerModalKt.ColorPickerModal(picking, str, function1, (KFunction) obj6, $composer, 0);
            if (((Boolean) state.getValue()).booleanValue()) {
                $composer.startReplaceGroup(1415064454);
                boolean invalid$iv5 = $composer.changed(state);
                Object it$iv7 = $composer.rememberedValue();
                if (invalid$iv5 || it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv7 = () -> {
                        return AppearanceModal$lambda$1$9$0(r0);
                    };
                    $composer.updateRememberedValue(value$iv7);
                    obj7 = value$iv7;
                } else {
                    obj7 = it$iv7;
                }
                Function0 function0 = (Function0) obj7;
                boolean invalid$iv6 = $composer.changedInstance($editor) | $composer.changed(state);
                Object it$iv8 = $composer.rememberedValue();
                if (invalid$iv6 || it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv8 = (v2) -> {
                        return AppearanceModal$lambda$1$10$0(r0, r1, v2);
                    };
                    function0 = function0;
                    $composer.updateRememberedValue(value$iv8);
                    obj8 = value$iv8;
                } else {
                    obj8 = it$iv8;
                }
                RemoteFramesDialogKt.RemoteFramesDialog(function0, (Function1) obj8, $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(917475032);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit AppearanceModal$lambda$1$4$0() {
        return Unit.INSTANCE;
    }

    private static final Unit AppearanceModal$lambda$1$5$0$0$0(MutableState $showRemoteFrames$delegate) {
        AppearanceModal$lambda$1$2($showRemoteFrames$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit AppearanceModal$lambda$1$7$0(AppearanceEditorState $editor, String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        Integer picking = $editor.getPicking();
        if (picking != null) {
            int it = picking.intValue();
            $editor.chooseColor(it, color);
        }
        return Unit.INSTANCE;
    }

    private static final Unit AppearanceModal$lambda$1$9$0(MutableState $showRemoteFrames$delegate) {
        AppearanceModal$lambda$1$2($showRemoteFrames$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit AppearanceModal$lambda$1$10$0(AppearanceEditorState $editor, MutableState $showRemoteFrames$delegate, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        $editor.selectRemoteFrame(id);
        AppearanceModal$lambda$1$2($showRemoteFrames$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1343327684, startOffset = 4874, endOffset = 6640)
    @Composable
    private static final void PreviewPane(User user, AppearanceEditorState editor, AppearanceLayout layout, AppearanceCursor cursor, boolean avatarLoading, String error, AppearanceCallbacks callbacks, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-1343327684);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(user) : $composer2.changedInstance(user) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(editor) : $composer2.changedInstance(editor) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(layout) : $composer2.changedInstance(layout) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(cursor) : $composer2.changedInstance(cursor) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(avatarLoading) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(error) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= ($changed & 2097152) == 0 ? $composer2.changed(callbacks) : $composer2.changedInstance(callbacks) ? 1048576 : 524288;
        }
        if ($composer2.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1343327684, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.PreviewPane (AppearanceModal.kt:111)");
            }
            ProfileAppearance draft = editor.getDraft();
            boolean premium = editor.getPremium();
            User previewUser = User.copy$default$5a04726d(user, 0, null, null, null, 0, 0, null, draft.forMembership(premium), 127);
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(260.0f)), 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.04f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(22.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(14.0f), Alignment.Companion.getCenterVertically());
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(premium ? "Tu estilo Premium" : "Tu apariencia", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(18), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
            ProfileUsernameKt.m1036ProfileUsernamenW1ISZY(previewUser, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0, $composer2, User.$stable, 20);
            PremiumProfileImageKt.m1031AccountProfileAvatarTN_CM5M(user.getAvatar(), premium, Dp.constructor-impl(124.0f), draft, null, $composer2, 384 | (ProfileAppearance.$stable << 9), 16);
            PremiumUserBadgeKt.UserMembershipBadge(premium, null, $composer2, 0, 2);
            TextKt.Text-Nvy7gAk(AppearanceEditorKt.profileFrameDescription(previewUser.getAppearance(), $composer2, ProfileAppearance.$stable), (Modifier) null, ColorKt.Color(4290688203L), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 261098);
            AppearanceControl photo = layout.getPhoto();
            if (photo == null) {
                $composer2.startReplaceGroup(247454056);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(247454057);
                AppearanceControl appearanceControlCopy$default$7dce8d25 = AppearanceControl.copy$default$7dce8d25(photo, null, null, avatarLoading ? "Guardando imagen…" : photo.getLabel(), false, false, null, 59);
                boolean z = cursor.getZone() == AppearanceZone.Photo;
                boolean invalid$iv = (($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(editor))) | (($dirty & 3670016) == 1048576 || (($dirty & 2097152) != 0 && $composer2.changedInstance(callbacks)));
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return PreviewPane$lambda$0$0$0$0(r0, r1);
                    };
                    appearanceControlCopy$default$7dce8d25 = appearanceControlCopy$default$7dce8d25;
                    z = z;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                AppearanceControlsKt.ChipControl(appearanceControlCopy$default$7dce8d25, z, (Function0) obj, null, $composer2, AppearanceControl.$stable, 8);
                Unit unit = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            if (error == null) {
                $composer2.startReplaceGroup(247848500);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(247848501);
                TextKt.Text-Nvy7gAk(error, (Modifier) null, ColorKt.Color(4293874512L), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 261098);
                Unit unit3 = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return PreviewPane$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit PreviewPane$lambda$0$0$0$0(AppearanceEditorState $editor, AppearanceCallbacks $callbacks) throws NoWhenBranchMatchedException {
        $editor.focus(AppearanceZone.Photo, 0, 0);
        $editor.activate(false, $callbacks);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -726468238, startOffset = 6662, endOffset = 8507)
    @Composable
    private static final void FramesPane(User user, AppearanceEditorState editor, AppearanceLayout layout, AppearanceCursor cursor, boolean busy, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Composer $composer2 = $composer.startRestartGroup(-726468238);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(user) : $composer2.changedInstance(user) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(editor) : $composer2.changedInstance(editor) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(layout) : $composer2.changedInstance(layout) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(cursor) : $composer2.changedInstance(cursor) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(busy) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changed(modifier) ? 1048576 : 524288;
        }
        if (!$composer2.shouldExecute(($dirty & 599187) != 599186, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-726468238, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.FramesPane (AppearanceModal.kt:148)");
            }
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
            Object it$iv = cursor.getZone();
            Integer numValueOf = Integer.valueOf(cursor.getCol());
            boolean invalid$iv = (($dirty & 7168) == 2048 || (($dirty & 4096) != 0 && $composer2.changedInstance(cursor))) | $composer2.changed(gridState);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new AppearanceModalKt$FramesPane$1$1(cursor, gridState, null);
                it$iv = it$iv;
                numValueOf = numValueOf;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv2;
            }
            EffectsKt.LaunchedEffect(it$iv, numValueOf, (Function2) obj, $composer2, 0);
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxHeight$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(22.0f), Dp.constructor-impl(20.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Marco del avatar", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            if (editor.getPremium()) {
                $composer2.startReplaceGroup(-1844744529);
                boolean z = !busy;
                ComposableSingletons$AppearanceModalKt composableSingletons$AppearanceModalKt = ComposableSingletons$AppearanceModalKt.INSTANCE;
                ButtonKt.TextButton(function0, (Modifier) null, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$AppearanceModalKt.f101lambda$1341918236, $composer2, 805306368 | (14 & ($dirty >> 15)), 506);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1352425786);
                $composer2.endReplaceGroup();
            }
            GridCells fixed = new GridCells.Fixed(5);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(8.0f), 7, (Object) null);
            GridCells gridCells = fixed;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            LazyGridState lazyGridState = gridState;
            PaddingValues paddingValues2 = paddingValues;
            boolean z2 = false;
            Arrangement.Vertical vertical2 = vertical;
            Arrangement.Horizontal horizontal2 = horizontal;
            FlingBehavior flingBehavior = null;
            boolean z3 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv2 = (($dirty & 896) == 256 || (($dirty & 512) != 0 && $composer2.changedInstance(layout))) | (($dirty & 7168) == 2048 || (($dirty & 4096) != 0 && $composer2.changedInstance(cursor))) | (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(user))) | (($dirty & 112) == 32 || (($dirty & 64) != 0 && $composer2.changedInstance(editor)));
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v4) -> {
                    return FramesPane$lambda$1$0$0(r0, r1, r2, r3, v4);
                };
                gridCells = gridCells;
                modifierFillMaxSize$default = modifierFillMaxSize$default;
                lazyGridState = lazyGridState;
                paddingValues2 = paddingValues2;
                z2 = false;
                vertical2 = vertical2;
                horizontal2 = horizontal2;
                flingBehavior = null;
                z3 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv3;
            }
            LazyGridDslKt.LazyVerticalGrid(gridCells, modifierFillMaxSize$default, lazyGridState, paddingValues2, z2, vertical2, horizontal2, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, $composer2, 1772592, 0, 1936);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return FramesPane$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Object FramesPane$lambda$1$0$0$0(int i, AppearanceControl control) {
        Intrinsics.checkNotNullParameter(control, "control");
        return control.getId();
    }

    private static final Unit FramesPane$lambda$1$0$0(AppearanceLayout $layout, final AppearanceCursor $cursor, final User $user, final AppearanceEditorState $editor, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        final List<AppearanceControl> frames = $layout.getFrames();
        final Function2 key$iv = (v0, v1) -> {
            return FramesPane$lambda$1$0$0$0(v0, v1);
        };
        $this$LazyVerticalGrid.items(frames.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModalKt$FramesPane$lambda$1$0$0$$inlined$itemsIndexed$default$1
            private Object invoke(int index) {
                return key$iv.invoke(Integer.valueOf(index), frames.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                int iIntValue = ((Number) p1).intValue();
                return key$iv.invoke(Integer.valueOf(iIntValue), frames.get(iIntValue));
            }
        } : null, (Function2) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModalKt$FramesPane$lambda$1$0$0$$inlined$itemsIndexed$default$3
            private Object invoke(int index) {
                frames.get(index);
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                frames.get(((Number) p1).intValue());
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1942245546, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceModalKt$FramesPane$lambda$1$0$0$$inlined$itemsIndexed$default$4
            @FunctionKeyMeta(key = -1942245546, startOffset = 33345, endOffset = 33387)
            @Composable
            private void invoke(LazyGridItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1942245546, $dirty, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:721)");
                }
                int $changed2 = (14 & $dirty) | (112 & $dirty);
                AppearanceControl control = (AppearanceControl) frames.get(it);
                $composer.startReplaceGroup(695669879);
                AppearanceControl appearanceControl = control;
                boolean z = $cursor.getZone() == AppearanceZone.Frames && $cursor.getCol() == it;
                String avatar = $user.getAvatar();
                ProfileAppearance draft = $editor.getDraft();
                Modifier modifier = Modifier.Companion;
                boolean invalid$iv = $composer.changedInstance($editor) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(it)) || ($changed2 & 48) == 32);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function0) new AppearanceModalKt$FramesPane$2$1$1$2$1$1($editor, it);
                    appearanceControl = appearanceControl;
                    z = z;
                    avatar = avatar;
                    draft = draft;
                    modifier = modifier;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                int i = AppearanceControl.$stable;
                AppearanceControlsKt.FrameCard(appearanceControl, z, avatar, draft, modifier, (Function0) obj, $composer, 24576 | (14 & ($changed2 >> 6)) | (ProfileAppearance.$stable << 9));
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                Object obj;
                LazyGridItemScope lazyGridItemScope = (LazyGridItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyGridItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1942245546, i, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:721)");
                    }
                    int i2 = (14 & i) | (112 & i);
                    AppearanceControl appearanceControl = (AppearanceControl) frames.get(iIntValue);
                    composer.startReplaceGroup(695669879);
                    AppearanceControl appearanceControl2 = appearanceControl;
                    boolean z = $cursor.getZone() == AppearanceZone.Frames && $cursor.getCol() == iIntValue;
                    String avatar = $user.getAvatar();
                    ProfileAppearance draft = $editor.getDraft();
                    Modifier modifier = Modifier.Companion;
                    boolean zChangedInstance = composer.changedInstance($editor) | ((((i2 & 112) ^ 48) > 32 && composer.changed(iIntValue)) || (i2 & 48) == 32);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                        AppearanceModalKt$FramesPane$2$1$1$2$1$1 appearanceModalKt$FramesPane$2$1$1$2$1$1 = new AppearanceModalKt$FramesPane$2$1$1$2$1$1($editor, iIntValue);
                        appearanceControl2 = appearanceControl2;
                        z = z;
                        avatar = avatar;
                        draft = draft;
                        modifier = modifier;
                        composer.updateRememberedValue(appearanceModalKt$FramesPane$2$1$1$2$1$1);
                        obj = appearanceModalKt$FramesPane$2$1$1$2$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    int i3 = AppearanceControl.$stable;
                    AppearanceControlsKt.FrameCard(appearanceControl2, z, avatar, draft, modifier, (Function0) obj, composer, 24576 | (14 & (i2 >> 6)) | (ProfileAppearance.$stable << 9));
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2024547432, startOffset = 8566, endOffset = 9964)
    @Composable
    private static final void ControlsPane(AppearanceEditorState editor, AppearanceLayout layout, AppearanceCursor cursor, boolean busy, AppearanceCallbacks callbacks, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-2024547432);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(editor) : $composer2.changedInstance(editor) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(layout) : $composer2.changedInstance(layout) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(cursor) : $composer2.changedInstance(cursor) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(busy) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= ($changed & 32768) == 0 ? $composer2.changed(callbacks) : $composer2.changedInstance(callbacks) ? 16384 : 8192;
        }
        if (!$composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2024547432, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.ControlsPane (AppearanceModal.kt:180)");
            }
            int rowIndex = 0;
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(330.0f)), 0.0f, 1, (Object) null), Dp.constructor-impl(22.0f), Dp.constructor-impl(20.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(2006048600);
            for (ControlGroup group : layout.getGroups()) {
                String it = group.getTitle();
                if (it == null) {
                    $composer2.startReplaceGroup(614316317);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(614316318);
                    TextKt.Text-Nvy7gAk(it, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4.0f), 0.0f, 0.0f, 13, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597872, 0, 262056);
                    $composer2.endReplaceGroup();
                }
                $composer2.startReplaceGroup(2006054759);
                Iterator<T> it2 = group.getRows().iterator();
                while (it2.hasNext()) {
                    List controls = (List) it2.next();
                    int currentRow = rowIndex;
                    rowIndex = currentRow + 1;
                    FlowLayoutKt.FlowRow(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f)), (Alignment.Vertical) null, 0, 0, ComposableLambdaKt.rememberComposableLambda(516505913, true, (v6, v7, v8) -> {
                        return ControlsPane$lambda$0$0$1$0(r8, r9, r10, r11, r12, r13, v6, v7, v8);
                    }, $composer2, 54), $composer2, 1573302, 56);
                }
                $composer2.endReplaceGroup();
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return ControlsPane$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 516505913, startOffset = 9369, endOffset = 9932)
    @Composable
    private static final Unit ControlsPane$lambda$0$0$1$0(List $controls, AppearanceCursor $cursor, int $currentRow, AppearanceEditorState $editor, boolean $busy, AppearanceCallbacks $callbacks, FlowRowScope $this$FlowRow, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(516505913, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.ControlsPane.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AppearanceModal.kt:191)");
            }
            List $this$forEachIndexed$iv = $controls;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int col = index$iv;
                index$iv++;
                if (col < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                AppearanceControl control = (AppearanceControl) item$iv;
                AppearanceControl appearanceControl = control;
                boolean z = $cursor.getZone() == AppearanceZone.Controls && $cursor.getRow() == $currentRow && $cursor.getCol() == col;
                boolean invalid$iv = $composer.changedInstance($editor) | $composer.changed($currentRow) | $composer.changed(col) | $composer.changed($busy) | $composer.changedInstance($callbacks);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return ControlsPane$lambda$0$0$1$0$0$0$0(r0, r1, r2, r3, r4);
                    };
                    appearanceControl = appearanceControl;
                    z = z;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                AppearanceControlsKt.ChipControl(appearanceControl, z, (Function0) obj, null, $composer, AppearanceControl.$stable, 8);
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit ControlsPane$lambda$0$0$1$0$0$0$0(AppearanceEditorState $editor, int $currentRow, int $col, boolean $busy, AppearanceCallbacks $callbacks) throws NoWhenBranchMatchedException {
        $editor.focus(AppearanceZone.Controls, $currentRow, $col);
        $editor.activate($busy, $callbacks);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 320737974, startOffset = 9986, endOffset = 11335)
    @Composable
    private static final void FooterBar(AppearanceEditorState editor, AppearanceLayout layout, AppearanceCursor cursor, boolean busy, AppearanceCallbacks callbacks, Composer $composer, int $changed) {
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(320737974);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(editor) : $composer2.changedInstance(editor) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(layout) : $composer2.changedInstance(layout) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(cursor) : $composer2.changedInstance(cursor) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(busy) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= ($changed & 32768) == 0 ? $composer2.changed(callbacks) : $composer2.changedInstance(callbacks) ? 16384 : 8192;
        }
        if (!$composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(320737974, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.FooterBar (AppearanceModal.kt:208)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(14.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$FooterBar_u24lambda_u240 = RowScopeInstance.INSTANCE;
            KeyCapKt.KeyCap("←↑↓→", null, 11.0f, $composer2, 390, 2);
            TextKt.Text-Nvy7gAk("mover", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
            KeyCapKt.KeyCap("↵", null, 11.0f, $composer2, 390, 2);
            TextKt.Text-Nvy7gAk("elegir", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
            KeyCapKt.KeyCap("Esc", null, 11.0f, $composer2, 390, 2);
            TextKt.Text-Nvy7gAk("cerrar", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
            Modifier modifier$iv2 = RowScope.weight$default($this$FooterBar_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 0);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope = RowScopeInstance.INSTANCE;
            $composer2.endNode();
            $composer2.startReplaceGroup(-395391791);
            Iterable $this$forEachIndexed$iv = layout.getFooter();
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int col = index$iv;
                index$iv++;
                if (col < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                AppearanceControl control = (AppearanceControl) item$iv;
                AppearanceControl appearanceControl = control;
                boolean z = cursor.getZone() == AppearanceZone.Footer && cursor.getCol() == col;
                boolean z2 = busy;
                boolean invalid$iv = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changedInstance(editor))) | $composer2.changed(col) | (($dirty & 7168) == 2048) | (($dirty & 57344) == 16384 || (($dirty & 32768) != 0 && $composer2.changedInstance(callbacks)));
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return FooterBar$lambda$0$1$0$0(r0, r1, r2, r3);
                    };
                    appearanceControl = appearanceControl;
                    z = z;
                    z2 = z2;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                AppearanceControlsKt.FooterButton(appearanceControl, z, z2, (Function0) obj, SizeKt.width-3ABfNKs(Modifier.Companion, control.getTarget() == AppearanceTarget.Save ? Dp.constructor-impl(170.0f) : Dp.constructor-impl(130.0f)), $composer2, AppearanceControl.$stable | (896 & ($dirty >> 3)));
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return FooterBar$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit FooterBar$lambda$0$1$0$0(AppearanceEditorState $editor, int $col, boolean $busy, AppearanceCallbacks $callbacks) throws NoWhenBranchMatchedException {
        $editor.focus(AppearanceZone.Footer, 0, $col);
        $editor.activate($busy, $callbacks);
        return Unit.INSTANCE;
    }
}
