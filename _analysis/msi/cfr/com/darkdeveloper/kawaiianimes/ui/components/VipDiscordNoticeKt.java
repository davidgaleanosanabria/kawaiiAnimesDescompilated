/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BorderStroke
 *  androidx.compose.foundation.BorderStrokeKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.FocusInteractionKt
 *  androidx.compose.foundation.interaction.InteractionSource
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.automirrored.rounded.OpenInNewKt
 *  androidx.compose.material3.AlertDialog_skikoKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.ColorScheme
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.SurfaceKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.platform.UriHandler
 *  androidx.compose.ui.semantics.Role
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.unit.Dp
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.koin.compose.KoinApplicationKt
 *  org.koin.core.scope.Scope
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.OpenInNewKt;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$VipDiscordNoticeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0003H\u0007b\u0002\b\u0005\u00a2\u0006\u0002\u0010\u0004\u001a7\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007b\u0002\b\u0005b\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\f\u001a)\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007b\u0002\b\u0005b\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u0011\u001aI\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tH\u0003b\u0002\b\u0005b\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u0015\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016\u00b2\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0019\u001a\u00020\u0003X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u001a\u001a\u00020\u0003X\u008a\u0084\u0002"}, d2={"KAWAII_DISCORD_URL", "", "canShowAdFreeNotice", "", "(Landroidx/compose/runtime/Composer;I)Z", "Landroidx/compose/runtime/Composable;", "AdFreeVipNotice", "", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "VipDownloadsNotice", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "VipDiscordNotice", "title", "description", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "session", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "showDiscordAddress", "focused"})
@SourceDebugExtension(value={"SMAP\nVipDiscordNotice.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VipDiscordNotice.kt\ncom/darkdeveloper/kawaiianimes/ui/components/VipDiscordNoticeKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,127:1\n90#2:128\n88#2,4:129\n92#2:136\n1128#3,3:133\n1131#3,3:137\n1047#3,6:141\n1047#3,6:147\n1047#3,6:155\n1047#3,6:200\n1047#3,6:280\n75#4:140\n142#5:153\n142#5:154\n142#5:206\n142#5:207\n142#5:236\n85#6:161\n85#6:162\n117#6,2:163\n85#6:165\n1#7:166\n99#8:167\n95#8,10:168\n99#8,6:208\n106#8:275\n106#8:279\n81#9,6:178\n88#9,6:193\n81#9,6:214\n88#9,6:229\n81#9,6:246\n88#9,6:261\n96#9:270\n96#9:274\n96#9:278\n402#10,9:184\n411#10:199\n402#10,9:220\n411#10:235\n402#10,9:252\n411#10,3:267\n412#10,2:272\n412#10,2:276\n87#11:237\n85#11,8:238\n94#11:271\n*S KotlinDebug\n*F\n+ 1 VipDiscordNotice.kt\ncom/darkdeveloper/kawaiianimes/ui/components/VipDiscordNoticeKt\n*L\n42#1:128\n42#1:129,4\n42#1:136\n42#1:133,3\n42#1:137,3\n77#1:141,6\n78#1:147,6\n118#1:155,6\n93#1:200,6\n122#1:280,6\n76#1:140\n84#1:153\n86#1:154\n95#1:206\n96#1:207\n99#1:236\n42#1:161\n77#1:162\n77#1:163,2\n79#1:165\n88#1:167\n88#1:168,10\n89#1:208,6\n89#1:275\n88#1:279\n88#1:178,6\n88#1:193,6\n89#1:214,6\n89#1:229,6\n99#1:246,6\n99#1:261,6\n99#1:270\n89#1:274\n88#1:278\n88#1:184,9\n88#1:199\n89#1:220,9\n89#1:235\n99#1:252,9\n99#1:267,3\n89#1:272,2\n88#1:276,2\n99#1:237\n99#1:238,8\n99#1:271\n*E\n"})
public final class VipDiscordNoticeKt {
    private static String KAWAII_DISCORD_URL = "https://discord.gg/kawaiianimes";

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1620323209, startOffset=1806, endOffset=2124)
    private static boolean canShowAdFreeNotice(Composer $composer, int $changed) {
        boolean bl;
        Composer composer;
        Object object;
        Object value$iv$iv;
        void var2_5;
        void $this$cache$iv$iv;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1620323209, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.canShowAdFreeNotice (VipDiscordNotice.kt:40)");
        }
        Composer $composer$iv = $composer;
        Scope scope$iv = KoinApplicationKt.currentKoinScope((Composer)$composer$iv, (int)0);
        Composer composer2 = $composer$iv;
        boolean invalid$iv$iv = $composer$iv.changed(null) | $composer$iv.changed((Object)scope$iv);
        Object it$iv$iv = $this$cache$iv$iv.rememberedValue();
        if (var2_5 != false || it$iv$iv == Composer.Companion.getEmpty()) {
            value$iv$iv = Scope.get$default((Scope)scope$iv, (KClass)Reflection.getOrCreateKotlinClass(SessionManager.class), null, null, (int)4, null);
            composer2.updateRememberedValue(value$iv$iv);
            object = value$iv$iv;
        } else {
            object = it$iv$iv;
        }
        value$iv$iv = object;
        value$iv$iv = object;
        State state2 = FlowExtKt.collectAsStateWithLifecycle(((SessionManager)object).getSessionState(), null, null, null, (Composer)composer, (int)0, (int)7);
        composer = state2;
        composer = state2;
        composer = state2;
        SessionState current = (SessionState)state2.getValue();
        if (Intrinsics.areEqual((Object)current, (Object)SessionState.Loading.INSTANCE)) {
            bl = false;
        } else if (Intrinsics.areEqual((Object)current, (Object)SessionState.LoggedOut.INSTANCE)) {
            bl = true;
        } else if (current instanceof SessionState.LoggedIn) {
            void var1_3;
            bl = ((SessionState.LoggedIn)var1_3).getUser().isPremium() <= 0;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        boolean bl2 = bl;
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1517269064, startOffset=2138, endOffset=2442)
    private static void AdFreeVipNotice(Function0<Unit> onDismiss, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block13: {
            int n2;
            int n3;
            block12: {
                block11: {
                    Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
                    $composer = $composer.startRestartGroup(1517269064);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changedInstance(onDismiss) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block11;
                    n3 = $dirty;
                    n2 = 48;
                    break block12;
                }
                if (($changed & 0x30) != 0) break block13;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1517269064, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.AdFreeVipNotice (VipDiscordNotice.kt:50)");
            }
            VipDiscordNoticeKt.VipDiscordNotice("\u00bfQuieres ver sin anuncios?", "Consulta c\u00f3mo apoyar con una donaci\u00f3n y conocer los beneficios VIP.", modifier, onDismiss, $composer, 0x36 | 0x380 & $dirty << 3 | 0x1C00 & $dirty << 9, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            Function0<Unit> function0;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> VipDiscordNoticeKt.AdFreeVipNotice$lambda$0(function0, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=620137272, startOffset=2456, endOffset=2686)
    public static final void VipDownloadsNotice(Modifier modifier, Composer $composer, int $changed, int n) {
        void var1_1;
        int $dirty;
        block12: {
            int n2;
            int n3;
            block11: {
                block10: {
                    $composer = $composer.startRestartGroup(620137272);
                    $dirty = $changed;
                    if ((n & 1) == 0) break block10;
                    n3 = $dirty;
                    n2 = 6;
                    break block11;
                }
                if (($changed & 6) != 0) break block12;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 4 : 2;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if ((n & 1) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)620137272, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.VipDownloadsNotice (VipDiscordNotice.kt:60)");
            }
            VipDiscordNoticeKt.VipDiscordNotice("Descargas para cuentas VIP", "Descarga episodios para verlos sin conexi\u00f3n.", modifier, null, $composer, 0x36 | 0x380 & $dirty << 6, 8);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            Modifier modifier2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> VipDiscordNoticeKt.VipDownloadsNotice$lambda$0(modifier2, (int)var2_2, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-433401843, startOffset=2708, endOffset=5249)
    private static final void VipDiscordNotice(String title, String description, Modifier modifier, Function0<Unit> onDismiss, Composer $composer, int $changed, int n) {
        int $dirty2;
        block23: {
            int n2;
            int n3;
            block22: {
                block21: {
                    $composer = $composer.startRestartGroup(-433401843);
                    $dirty2 = $changed;
                    if (($changed & 6) == 0) {
                        $dirty2 |= $composer.changed((Object)title) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty2 |= $composer.changed((Object)description) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty2 |= $composer.changed((Object)modifier) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block21;
                    n3 = $dirty2;
                    n2 = 3072;
                    break block22;
                }
                if (($changed & 0xC00) != 0) break block23;
                n3 = $dirty2;
                n2 = $composer.changedInstance(onDismiss) ? 2048 : 1024;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x493) != 1170, $dirty2 & 1)) {
            Object object;
            MutableInteractionSource value$iv;
            Object object2;
            void this_$iv;
            if ((n & 8) != 0) {
                onDismiss = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-433401843, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.VipDiscordNotice (VipDiscordNotice.kt:74)");
            }
            CompositionLocal compositionLocal = (CompositionLocal)CompositionLocalsKt.getLocalUriHandler();
            Composer composer = $composer;
            Object $dirty2 = composer.consume((CompositionLocal)this_$iv);
            UriHandler uriHandler = (UriHandler)$dirty2;
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv;
            }
            it$iv = (MutableState)object2;
            MutableState showDiscordAddress$delegate = it$iv;
            Composer $this$cache$iv2 = $composer;
            it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            MutableInteractionSource interactions = value$iv = (MutableInteractionSource)object;
            State focused$delegate = FocusInteractionKt.collectIsFocusedAsState((InteractionSource)((InteractionSource)value$iv), (Composer)$composer, (int)6);
            ColorScheme colors = MaterialTheme.INSTANCE.getColorScheme($composer, 6);
            SurfaceKt.Surface-T9BRK9s((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)14.0f))), (long)colors.getSurfaceContainerHigh-0d7_KjU(), (long)0L, (float)0.0f, (float)0.0f, (BorderStroke)BorderStrokeKt.BorderStroke-cXLIe8U((float)(VipDiscordNoticeKt.VipDiscordNotice$lambda$4((State<Boolean>)focused$delegate) ? Dp.constructor-impl((float)2.0f) : Dp.constructor-impl((float)1.0f)), (long)Color.copy-wmQWz5c$default((long)colors.getPrimary-0d7_KjU(), (float)(VipDiscordNoticeKt.VipDiscordNotice$lambda$4((State<Boolean>)focused$delegate) ? 1.0f : 0.42f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-262241262, (boolean)true, (arg_0, arg_1) -> VipDiscordNoticeKt.VipDiscordNotice$lambda$5(interactions, uriHandler, onDismiss, showDiscordAddress$delegate, colors, title, description, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)0xC00000, (int)56);
            if (VipDiscordNoticeKt.VipDiscordNotice$lambda$1((MutableState<Boolean>)showDiscordAddress$delegate)) {
                Object object3;
                $composer.startReplaceGroup(-800456644);
                Composer $this$cache$iv3 = $composer;
                Object it$iv2 = $this$cache$iv3.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Function0 value$iv3 = () -> VipDiscordNoticeKt.VipDiscordNotice$lambda$6$0(showDiscordAddress$delegate);
                    $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                    object3 = value$iv3;
                } else {
                    object3 = it$iv2;
                }
                Function0 function0 = (Function0)object3;
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0)function0, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1787403418, (boolean)true, (arg_0, arg_1) -> VipDiscordNoticeKt.VipDiscordNotice$lambda$7(showDiscordAddress$delegate, arg_0, arg_1), (Composer)$composer, (int)54)), null, null, null, ComposableSingletons$VipDiscordNoticeKt.INSTANCE.getLambda$300174494$KawaiiAnimesKMP_composeApp(), ComposableSingletons$VipDiscordNoticeKt.INSTANCE.getLambda$1002109087$KawaiiAnimesKMP_composeApp(), null, (long)0L, (long)0L, (long)0L, (long)0L, (float)0.0f, null, (Composer)$composer, (int)1769526, (int)0, (int)16284);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-800094347);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> VipDiscordNoticeKt.VipDiscordNotice$lambda$8(string2, (String)var1_1, (Modifier)var2_2, (Function0)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final SessionState canShowAdFreeNotice$lambda$0(State<? extends SessionState> $session$delegate) {
        State<? extends SessionState> state2 = $session$delegate;
        return (SessionState)state2.getValue();
    }

    private static final boolean VipDiscordNotice$lambda$1(MutableState<Boolean> $showDiscordAddress$delegate) {
        State state2 = (State)$showDiscordAddress$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void VipDiscordNotice$lambda$2(MutableState<Boolean> $showDiscordAddress$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean VipDiscordNotice$lambda$4(State<Boolean> $focused$delegate) {
        State<Boolean> state2 = $focused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AdFreeVipNotice$lambda$0(Function0 $onDismiss, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        block13: {
            Modifier modifier;
            int n;
            Function0 function0;
            Composer composer;
            void var4_6;
            int n2;
            block12: {
                int n3;
                int n4;
                block11: {
                    block10: {
                        void var2_2;
                        var4_6 = n2;
                        n2 = RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1));
                        composer = $composer;
                        function0 = $onDismiss;
                        Intrinsics.checkNotNullParameter((Object)function0, (String)"onDismiss");
                        composer = composer.startRestartGroup(1517269064);
                        n = n2;
                        if ((n2 & 6) == 0) {
                            n |= composer.changedInstance((Object)function0) ? 4 : 2;
                        }
                        if ((var4_6 & 2) == 0) break block10;
                        n4 = n;
                        n3 = 48;
                        break block11;
                    }
                    if ((n2 & 0x30) != 0) break block12;
                    n4 = n;
                    n3 = composer.changed((Object)modifier) ? 32 : 16;
                }
                n = n4 | n3;
            }
            if (composer.shouldExecute((n & 0x13) != 18, n & 1)) {
                if ((var4_6 & 2) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1517269064, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.AdFreeVipNotice (VipDiscordNotice.kt:50)");
                }
                VipDiscordNoticeKt.VipDiscordNotice("\u00bfQuieres ver sin anuncios?", "Consulta c\u00f3mo apoyar con una donaci\u00f3n y conocer los beneficios VIP.", modifier, (Function0<Unit>)function0, composer, 0x36 | 0x380 & n << 3 | 0x1C00 & n << 9, 0);
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block13;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> VipDiscordNoticeKt.AdFreeVipNotice$lambda$0(function0, modifier, n2, (int)var4_6, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit VipDownloadsNotice$lambda$0(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var2_2;
        void var1_1;
        void var3_3;
        VipDiscordNoticeKt.VipDownloadsNotice($modifier, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)), (int)var2_2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit VipDiscordNotice$lambda$5$0$0$0(RowScope $this_Row, UriHandler $uriHandler, MutableState $showDiscordAddress$delegate) {
        Object object;
        MutableState mutableState = $showDiscordAddress$delegate;
        try {
            void var1_2;
            var1_2.openUri("https://discord.gg/kawaiianimes");
            object = Result.constructor-impl((Object)Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        VipDiscordNoticeKt.VipDiscordNotice$lambda$2((MutableState<Boolean>)mutableState, Result.isFailure-impl((Object)object));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-262241262, startOffset=3382, endOffset=4840)
    private static final Unit VipDiscordNotice$lambda$5(MutableInteractionSource $interactions, UriHandler $uriHandler, Function0 $onDismiss, MutableState $showDiscordAddress$delegate, ColorScheme $colors, String $title, String $description, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void var1_5;
            void $composer2;
            void $composer$iv;
            void var3_9;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            void $composer3;
            void measurePolicy$iv$iv;
            Function0 modifier$iv$iv2;
            void modifier$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object;
            Function0 value$iv22;
            MutableInteractionSource $this$cache$iv22;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv3;
            void verticalAlignment$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-262241262, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.VipDiscordNotice.<anonymous> (VipDiscordNotice.kt:87)");
            }
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv2 = $composer;
            Modifier modifier$iv2 = (Modifier)Modifier.Companion;
            Arrangement.Horizontal $changed2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$changed2, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv2, (int)48);
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv22 = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv22, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            RowScope $this$VipDiscordNotice_u24lambda_u245_u240 = (RowScope)RowScopeInstance.INSTANCE;
            Modifier compositeKeyHash$iv$iv22 = RowScope.weight$default((RowScope)$this$VipDiscordNotice_u24lambda_u245_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            int localMap$iv$iv22 = Role.Companion.getButton-o7Vup1c();
            Modifier modifier = compositeKeyHash$iv$iv22;
            boolean bl = false;
            Object v2 = null;
            Object object2 = Role.box-impl((int)localMap$iv$iv22);
            MutableInteractionSource mutableInteractionSource = $interactions;
            $interactions = $composer;
            boolean invalid$iv222 = false | $composer.changedInstance((Object)$uriHandler);
            Object it$iv322 = $this$cache$iv22.rememberedValue();
            if (invalid$iv222 || it$iv322 == Composer.Companion.getEmpty()) {
                MutableInteractionSource invalid$iv222 = mutableInteractionSource;
                it$iv322 = object2;
                $this$Layout_u24lambda_u240$iv$iv = modifier;
                $uriHandler = () -> VipDiscordNoticeKt.VipDiscordNotice$lambda$5$0$0$0($this$VipDiscordNotice_u24lambda_u245_u240, $uriHandler, $showDiscordAddress$delegate);
                modifier = $this$Layout_u24lambda_u240$iv$iv;
                bl = false;
                v2 = null;
                object2 = it$iv322;
                mutableInteractionSource = invalid$iv222;
                $this$cache$iv22.updateRememberedValue((Object)value$iv22);
                object = value$iv22;
            } else {
                object = it$iv322;
            }
            value$iv22 = (Function0)object;
            $showDiscordAddress$delegate = ClickableKt.clickable-oSLSa3U$default((Modifier)modifier, (boolean)bl, v2, (Role)object2, (MutableInteractionSource)mutableInteractionSource, (Function0)value$iv22, (int)3, null);
            float invalid$iv222 = Dp.constructor-impl((float)16.0f);
            float it$iv322 = $onDismiss == null ? Dp.constructor-impl((float)16.0f) : Dp.constructor-impl((float)4.0f);
            float value$iv22 = Dp.constructor-impl((float)12.0f);
            float $this$cache$iv22 = Dp.constructor-impl((float)12.0f);
            $showDiscordAddress$delegate = PaddingKt.padding-qDBjuR0((Modifier)$showDiscordAddress$delegate, (float)invalid$iv222, (float)value$iv22, (float)it$iv322, (float)$this$cache$iv22);
            Arrangement.Horizontal invalid$iv222 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            Alignment.Vertical it$iv322 = Alignment.Companion.getCenterVertically();
            Composer $composer$iv4 = $composer;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv4, (int)54);
            verticalAlignment$iv = modifier$iv;
            Composer $composer$iv$iv2 = $composer$iv4;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            modifier$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv5 = $composer$iv$iv$iv2;
            RowScope compositeKeyHash$iv$iv32 = (RowScope)RowScopeInstance.INSTANCE;
            compositeKeyHash$iv$iv32 = RowScope.weight$default((RowScope)compositeKeyHash$iv$iv32, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            localMap$iv$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
            void $composer$iv6 = $composer3;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv6, (int)6);
            void $composer$iv$iv3 = $composer$iv6;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)var3_9, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var65_33 = $composer$iv = $composer$iv$iv$iv3;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)$title, null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleMedium(), (Composer)$composer2, (int)0, (int)0, (int)131070);
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodyMedium();
            long l = $colors.getOnSurfaceVariant-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)$description, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)0, (int)0, (int)131066);
            textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelLarge();
            l = $colors.getPrimary-0d7_KjU();
            TextKt.Text-Nvy7gAk((String)"Consultar en Discord", null, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)6, (int)0, (int)131066);
            $composer$iv$iv$iv3.endNode();
            if ($onDismiss == null) {
                $composer3.startReplaceGroup(712378756);
                IconKt.Icon-ww6aTOc((ImageVector)OpenInNewKt.getOpenInNew((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE), null, null, (long)$colors.getPrimary-0d7_KjU(), (Composer)$composer3, (int)48, (int)4);
                $composer3.endReplaceGroup();
            } else {
                void var0_2;
                $composer3.startReplaceGroup(712505608);
                var0_2.endReplaceGroup();
            }
            var1_5.endNode();
            if ($onDismiss != null) {
                void var2_6;
                $composer.startReplaceGroup(-156272862);
                IconButtonKt.IconButton((Function0)var2_6, null, (boolean)false, null, null, null, ComposableSingletons$VipDiscordNoticeKt.INSTANCE.getLambda$-1246686801$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x180000, (int)62);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-156109492);
                $composer.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var7_13;
            var7_13.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit VipDiscordNotice$lambda$6$0(MutableState $showDiscordAddress$delegate) {
        VipDiscordNoticeKt.VipDiscordNotice$lambda$2((MutableState<Boolean>)$showDiscordAddress$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit VipDiscordNotice$lambda$7$0$0(MutableState $showDiscordAddress$delegate) {
        VipDiscordNoticeKt.VipDiscordNotice$lambda$2((MutableState<Boolean>)$showDiscordAddress$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1787403418, startOffset=5127, endOffset=5230)
    private static final Unit VipDiscordNotice$lambda$7(MutableState $showDiscordAddress$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            MutableState mutableState;
            MutableState mutableState2;
            Composer $this$cache$iv;
            Object it$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1787403418, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.VipDiscordNotice.<anonymous> (VipDiscordNotice.kt:121)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                void var2_3;
                MutableState value$iv = () -> VipDiscordNoticeKt.VipDiscordNotice$lambda$7$0$0($showDiscordAddress$delegate);
                var2_3.updateRememberedValue((Object)value$iv);
                mutableState = mutableState2;
            } else {
                void var3_4;
                mutableState = var3_4;
            }
            mutableState2 = (Function0)mutableState;
            ButtonKt.TextButton((Function0)mutableState2, null, (boolean)false, null, null, null, null, null, null, ComposableSingletons$VipDiscordNoticeKt.INSTANCE.getLambda$1338518551$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x30000006, (int)510);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit VipDiscordNotice$lambda$8(String $title, String $description, Modifier $modifier, Function0 $onDismiss, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        VipDiscordNoticeKt.VipDiscordNotice($title, (String)var1_1, (Modifier)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

