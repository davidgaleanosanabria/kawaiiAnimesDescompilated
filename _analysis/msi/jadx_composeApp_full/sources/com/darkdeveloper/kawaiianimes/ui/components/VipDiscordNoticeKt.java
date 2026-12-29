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
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.OpenInNewKt;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.IconButtonColors;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: VipDiscordNotice.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/VipDiscordNoticeKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0003H\u0007b\u0002\b\u0005¢\u0006\u0002\u0010\u0004\u001a7\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007b\u0002\b\u0005b\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\f\u001a)\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007b\u0002\b\u0005b\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u0011\u001aI\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tH\u0003b\u0002\b\u0005b\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u0015\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0003X\u008a\u0084\u0002"}, d2 = {"KAWAII_DISCORD_URL", "", "canShowAdFreeNotice", "", "(Landroidx/compose/runtime/Composer;I)Z", "Landroidx/compose/runtime/Composable;", "AdFreeVipNotice", "", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "VipDownloadsNotice", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "VipDiscordNotice", "title", "description", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "session", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "showDiscordAddress", "focused"})
@SourceDebugExtension({"SMAP\nVipDiscordNotice.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VipDiscordNotice.kt\ncom/darkdeveloper/kawaiianimes/ui/components/VipDiscordNoticeKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,127:1\n90#2:128\n88#2,4:129\n92#2:136\n1128#3,3:133\n1131#3,3:137\n1047#3,6:141\n1047#3,6:147\n1047#3,6:155\n1047#3,6:200\n1047#3,6:280\n75#4:140\n142#5:153\n142#5:154\n142#5:206\n142#5:207\n142#5:236\n85#6:161\n85#6:162\n117#6,2:163\n85#6:165\n1#7:166\n99#8:167\n95#8,10:168\n99#8,6:208\n106#8:275\n106#8:279\n81#9,6:178\n88#9,6:193\n81#9,6:214\n88#9,6:229\n81#9,6:246\n88#9,6:261\n96#9:270\n96#9:274\n96#9:278\n402#10,9:184\n411#10:199\n402#10,9:220\n411#10:235\n402#10,9:252\n411#10,3:267\n412#10,2:272\n412#10,2:276\n87#11:237\n85#11,8:238\n94#11:271\n*S KotlinDebug\n*F\n+ 1 VipDiscordNotice.kt\ncom/darkdeveloper/kawaiianimes/ui/components/VipDiscordNoticeKt\n*L\n42#1:128\n42#1:129,4\n42#1:136\n42#1:133,3\n42#1:137,3\n77#1:141,6\n78#1:147,6\n118#1:155,6\n93#1:200,6\n122#1:280,6\n76#1:140\n84#1:153\n86#1:154\n95#1:206\n96#1:207\n99#1:236\n42#1:161\n77#1:162\n77#1:163,2\n79#1:165\n88#1:167\n88#1:168,10\n89#1:208,6\n89#1:275\n88#1:279\n88#1:178,6\n88#1:193,6\n89#1:214,6\n89#1:229,6\n99#1:246,6\n99#1:261,6\n99#1:270\n89#1:274\n88#1:278\n88#1:184,9\n88#1:199\n89#1:220,9\n89#1:235\n99#1:252,9\n99#1:267,3\n89#1:272,2\n88#1:276,2\n99#1:237\n99#1:238,8\n99#1:271\n*E\n"})
public final class VipDiscordNoticeKt {
    private static String KAWAII_DISCORD_URL = "https://discord.gg/kawaiianimes";

    private static final Unit VipDownloadsNotice$lambda$0(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        VipDownloadsNotice($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit VipDiscordNotice$lambda$8(String $title, String $description, Modifier $modifier, Function0 $onDismiss, int $$changed, int $$default, Composer $composer, int $force) {
        VipDiscordNotice($title, $description, $modifier, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final SessionState canShowAdFreeNotice$lambda$0(State<? extends SessionState> state) {
        return (SessionState) state.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0088  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dc A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1517269064, startOffset = 2138, endOffset = 2442)
    @Composable
    private static void AdFreeVipNotice(Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(1517269064);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1517269064, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AdFreeVipNotice (VipDiscordNotice.kt:50)");
                }
                VipDiscordNotice("¿Quieres ver sin anuncios?", "Consulta cómo apoyar con una donación y conocer los beneficios VIP.", modifier, function0, $composer2, 54 | (896 & ($dirty << 3)) | (7168 & ($dirty << 9)), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return AdFreeVipNotice$lambda$0(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1517269064, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AdFreeVipNotice (VipDiscordNotice.kt:50)");
            }
            VipDiscordNotice("¿Quieres ver sin anuncios?", "Consulta cómo apoyar con una donación y conocer los beneficios VIP.", modifier, function0, $composer2, 54 | (896 & ($dirty << 3)) | (7168 & ($dirty << 9)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return AdFreeVipNotice$lambda$0(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 620137272, startOffset = 2456, endOffset = 2686)
    @Composable
    public static final void VipDownloadsNotice(Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer $composer2 = $composer.startRestartGroup(620137272);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 4 : 2;
            }
            if (($dirty & 3) != 2) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 1) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(620137272, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.VipDownloadsNotice (VipDiscordNotice.kt:60)");
                }
                VipDiscordNotice("Descargas para cuentas VIP", "Descarga episodios para verlos sin conexión.", modifier, null, $composer2, 54 | (896 & ($dirty << 6)), 8);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                    return VipDownloadsNotice$lambda$0(r1, r2, r3, v3, v4);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if (($dirty & 3) != 2) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 1) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(620137272, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.VipDownloadsNotice (VipDiscordNotice.kt:60)");
            }
            VipDiscordNotice("Descargas para cuentas VIP", "Descarga episodios para verlos sin conexión.", modifier, null, $composer2, 54 | (896 & ($dirty << 6)), 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return VipDownloadsNotice$lambda$0(r1, r2, r3, v3, v4);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:47:0x010a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0123  */
    /* JADX WARN: Code duplicated, block: B:51:0x0143  */
    /* JADX WARN: Code duplicated, block: B:52:0x0156  */
    /* JADX WARN: Code duplicated, block: B:55:0x019b  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:65:0x0212  */
    /* JADX WARN: Code duplicated, block: B:66:0x0229  */
    /* JADX WARN: Code duplicated, block: B:68:0x0272  */
    /* JADX WARN: Code duplicated, block: B:72:0x028b  */
    /* JADX WARN: Code duplicated, block: B:75:0x029d  */
    /* JADX WARN: Code duplicated, block: B:78:0x02b1 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -433401843, startOffset = 2708, endOffset = 5249)
    @Composable
    private static final void VipDiscordNotice(String title, String description, Modifier modifier, Function0<Unit> function0, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        MutableState showDiscordAddress$delegate;
        Object it$iv2;
        Object obj2;
        State focused$delegate;
        float f;
        float f2;
        Object it$iv3;
        Object obj3;
        Composer $composer2 = $composer.startRestartGroup(-433401843);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(description) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(modifier) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function0) ? 2048 : 1024;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 8) != 0) {
                    function0 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-433401843, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.VipDiscordNotice (VipDiscordNotice.kt:74)");
                }
                CompositionLocal this_$iv = CompositionLocalsKt.getLocalUriHandler();
                UriHandler uriHandler = (UriHandler) $composer2.consume(this_$iv);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                showDiscordAddress$delegate = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                InteractionSource interactionSource = (MutableInteractionSource) obj2;
                focused$delegate = FocusInteractionKt.collectIsFocusedAsState(interactionSource, $composer2, 6);
                ColorScheme colors = MaterialTheme.INSTANCE.getColorScheme($composer2, 6);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f));
                long j = colors.getSurfaceContainerHigh-0d7_KjU();
                if (VipDiscordNotice$lambda$4(focused$delegate)) {
                    f = Dp.constructor-impl(2.0f);
                } else {
                    f = Dp.constructor-impl(1.0f);
                }
                long j2 = colors.getPrimary-0d7_KjU();
                if (VipDiscordNotice$lambda$4(focused$delegate)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.42f;
                }
                Function0<Unit> function1 = function0;
                SurfaceKt.Surface-T9BRK9s(modifierFillMaxWidth$default, shape, j, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(f, Color.copy-wmQWz5c$default(j2, f2, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-262241262, true, (v7, v8) -> {
                    return VipDiscordNotice$lambda$5(r9, r10, r11, r12, r13, r14, r15, v7, v8);
                }, $composer2, 54), $composer2, User32.WS_CAPTION, 56);
                if (VipDiscordNotice$lambda$1(showDiscordAddress$delegate)) {
                    $composer2.startReplaceGroup(-800456644);
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = () -> {
                            return VipDiscordNotice$lambda$6$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        obj3 = value$iv3;
                    } else {
                        obj3 = it$iv3;
                    }
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1787403418, true, (v1, v2) -> {
                        return VipDiscordNotice$lambda$7(r3, v1, v2);
                    }, $composer2, 54);
                    ComposableSingletons$VipDiscordNoticeKt composableSingletons$VipDiscordNoticeKt = ComposableSingletons$VipDiscordNoticeKt.INSTANCE;
                    Function2<Composer, Integer, Unit> function2 = ComposableSingletons$VipDiscordNoticeKt.lambda$300174494;
                    ComposableSingletons$VipDiscordNoticeKt composableSingletons$VipDiscordNoticeKt2 = ComposableSingletons$VipDiscordNoticeKt.INSTANCE;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj3, function2RememberComposableLambda, (Modifier) null, (Function2) null, (Function2) null, function2, ComposableSingletons$VipDiscordNoticeKt.lambda$1002109087, (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1769526, 0, 16284);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-800094347);
                    $composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function0<Unit> function3 = function0;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return VipDiscordNotice$lambda$8(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if (($dirty & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 8) != 0) {
                function0 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-433401843, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.VipDiscordNotice (VipDiscordNotice.kt:74)");
            }
            CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalUriHandler();
            UriHandler uriHandler2 = (UriHandler) $composer2.consume(this_$iv2);
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            } else {
                obj = it$iv;
            }
            showDiscordAddress$delegate = (MutableState) obj;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv5 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                obj2 = it$iv2;
            }
            InteractionSource interactionSource2 = (MutableInteractionSource) obj2;
            focused$delegate = FocusInteractionKt.collectIsFocusedAsState(interactionSource2, $composer2, 6);
            ColorScheme colors2 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
            Shape shape2 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f));
            long j3 = colors2.getSurfaceContainerHigh-0d7_KjU();
            if (VipDiscordNotice$lambda$4(focused$delegate)) {
                f = Dp.constructor-impl(2.0f);
            } else {
                f = Dp.constructor-impl(1.0f);
            }
            long j4 = colors2.getPrimary-0d7_KjU();
            if (VipDiscordNotice$lambda$4(focused$delegate)) {
                f2 = 1.0f;
            } else {
                f2 = 0.42f;
            }
            Function0<Unit> function4 = function0;
            SurfaceKt.Surface-T9BRK9s(modifierFillMaxWidth$default2, shape2, j3, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(f, Color.copy-wmQWz5c$default(j4, f2, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-262241262, true, (v7, v8) -> {
                return VipDiscordNotice$lambda$5(r9, r10, r11, r12, r13, r14, r15, v7, v8);
            }, $composer2, 54), $composer2, User32.WS_CAPTION, 56);
            if (VipDiscordNotice$lambda$1(showDiscordAddress$delegate)) {
                $composer2.startReplaceGroup(-800456644);
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = () -> {
                        return VipDiscordNotice$lambda$6$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    obj3 = value$iv6;
                } else {
                    obj3 = it$iv3;
                }
                Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1787403418, true, (v1, v2) -> {
                    return VipDiscordNotice$lambda$7(r3, v1, v2);
                }, $composer2, 54);
                ComposableSingletons$VipDiscordNoticeKt composableSingletons$VipDiscordNoticeKt3 = ComposableSingletons$VipDiscordNoticeKt.INSTANCE;
                Function2<Composer, Integer, Unit> function5 = ComposableSingletons$VipDiscordNoticeKt.lambda$300174494;
                ComposableSingletons$VipDiscordNoticeKt composableSingletons$VipDiscordNoticeKt4 = ComposableSingletons$VipDiscordNoticeKt.INSTANCE;
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj3, function2RememberComposableLambda2, (Modifier) null, (Function2) null, (Function2) null, function5, ComposableSingletons$VipDiscordNoticeKt.lambda$1002109087, (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1769526, 0, 16284);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-800094347);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function0<Unit> function6 = function0;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return VipDiscordNotice$lambda$8(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final boolean VipDiscordNotice$lambda$1(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void VipDiscordNotice$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean VipDiscordNotice$lambda$4(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -262241262, startOffset = 3382, endOffset = 4840)
    @Composable
    private static final Unit VipDiscordNotice$lambda$5(MutableInteractionSource $interactions, UriHandler $uriHandler, Function0 $onDismiss, MutableState $showDiscordAddress$delegate, ColorScheme $colors, String $title, String $description, Composer $composer, int $changed) {
        Object obj;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-262241262, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.VipDiscordNotice.<anonymous> (VipDiscordNotice.kt:87)");
            }
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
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
            RowScope $this$VipDiscordNotice_u24lambda_u245_u240 = RowScopeInstance.INSTANCE;
            Modifier modifierWeight$default = RowScope.weight$default($this$VipDiscordNotice_u24lambda_u245_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
            boolean z = false;
            String str = null;
            Role role = Role.box-impl(Role.Companion.getButton-o7Vup1c());
            MutableInteractionSource mutableInteractionSource = $interactions;
            boolean invalid$iv = false | $composer.changedInstance($uriHandler);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return VipDiscordNotice$lambda$5$0$0$0(r0, r1, r2);
                };
                modifierWeight$default = modifierWeight$default;
                z = false;
                str = null;
                role = role;
                mutableInteractionSource = mutableInteractionSource;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0(ClickableKt.clickable-oSLSa3U$default(modifierWeight$default, z, str, role, mutableInteractionSource, (Function0) obj, 3, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(12.0f), $onDismiss == null ? Dp.constructor-impl(16.0f) : Dp.constructor-impl(4.0f), Dp.constructor-impl(12.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer, 54);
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
            Modifier modifier$iv3 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv3);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk($title, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), $composer, 0, 0, 131070);
            TextKt.Text-Nvy7gAk($description, (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 0, 0, 131066);
            TextKt.Text-Nvy7gAk("Consultar en Discord", (Modifier) null, $colors.getPrimary-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelLarge(), $composer, 6, 0, 131066);
            $composer.endNode();
            if ($onDismiss == null) {
                $composer.startReplaceGroup(712378756);
                IconKt.Icon-ww6aTOc(OpenInNewKt.getOpenInNew(Icons.AutoMirrored.Rounded.INSTANCE), (String) null, (Modifier) null, $colors.getPrimary-0d7_KjU(), $composer, 48, 4);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(712505608);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if ($onDismiss != null) {
                $composer.startReplaceGroup(-156272862);
                ComposableSingletons$VipDiscordNoticeKt composableSingletons$VipDiscordNoticeKt = ComposableSingletons$VipDiscordNoticeKt.INSTANCE;
                IconButtonKt.IconButton($onDismiss, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$VipDiscordNoticeKt.f24lambda$1246686801, $composer, 1572864, 62);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-156109492);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit VipDiscordNotice$lambda$5$0$0$0(RowScope $this_Row, UriHandler $uriHandler, MutableState $showDiscordAddress$delegate) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            $uriHandler.openUri("https://discord.gg/kawaiianimes");
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        VipDiscordNotice$lambda$2($showDiscordAddress$delegate, Result.isFailure-impl(obj));
        return Unit.INSTANCE;
    }

    private static final Unit VipDiscordNotice$lambda$6$0(MutableState $showDiscordAddress$delegate) {
        VipDiscordNotice$lambda$2($showDiscordAddress$delegate, false);
        return Unit.INSTANCE;
    }

    private static final Unit VipDiscordNotice$lambda$7$0$0(MutableState $showDiscordAddress$delegate) {
        VipDiscordNotice$lambda$2($showDiscordAddress$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1787403418, startOffset = 5127, endOffset = 5230)
    @Composable
    private static final Unit VipDiscordNotice$lambda$7(MutableState $showDiscordAddress$delegate, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1787403418, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.VipDiscordNotice.<anonymous> (VipDiscordNotice.kt:121)");
            }
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return VipDiscordNotice$lambda$7$0$0(r0);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$VipDiscordNoticeKt composableSingletons$VipDiscordNoticeKt = ComposableSingletons$VipDiscordNoticeKt.INSTANCE;
            ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$VipDiscordNoticeKt.lambda$1338518551, $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @FunctionKeyMeta(key = -1620323209, startOffset = 1806, endOffset = 2124)
    @Composable
    private static boolean canShowAdFreeNotice(Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        boolean z;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1620323209, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.canShowAdFreeNotice (VipDiscordNotice.kt:40)");
        }
        Scope scope$iv = KoinApplicationKt.currentKoinScope($composer, 0);
        boolean invalid$iv$iv = $composer.changed((Object) null) | $composer.changed(scope$iv);
        Object it$iv$iv = $composer.rememberedValue();
        if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
            Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
            $composer.updateRememberedValue(value$iv$iv);
            obj = value$iv$iv;
        } else {
            obj = it$iv$iv;
        }
        SessionState current = (SessionState) FlowExtKt.collectAsStateWithLifecycle(((SessionManager) obj).getSessionState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer, 0, 7).getValue();
        if (Intrinsics.areEqual(current, SessionState.Loading.INSTANCE)) {
            z = false;
        } else if (Intrinsics.areEqual(current, SessionState.LoggedOut.INSTANCE)) {
            z = true;
        } else {
            if (!(current instanceof SessionState.LoggedIn)) {
                throw new NoWhenBranchMatchedException();
            }
            z = ((SessionState.LoggedIn) current).getUser().isPremium() <= 0;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    /* JADX WARN: Code duplicated, block: B:22:0x0078  */
    /* JADX WARN: Code duplicated, block: B:25:0x0085  */
    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc  */
    private static final Unit AdFreeVipNotice$lambda$0(Function0 $onDismiss, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Modifier modifier = $modifier;
        Intrinsics.checkNotNullParameter($onDismiss, "onDismiss");
        Composer composerStartRestartGroup = $composer.startRestartGroup(1517269064);
        int i3 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onDismiss) ? 4 : 2;
        }
        if (($$default & 2) == 0) {
            if ((iUpdateChangedFlags & 48) == 0) {
                i = i3;
                i2 = composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (($$default & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1517269064, i3, -1, "com.darkdeveloper.kawaiianimes.ui.components.AdFreeVipNotice (VipDiscordNotice.kt:50)");
                }
                VipDiscordNotice("¿Quieres ver sin anuncios?", "Consulta cómo apoyar con una donación y conocer los beneficios VIP.", modifier, $onDismiss, composerStartRestartGroup, 54 | (896 & (i3 << 3)) | (7168 & (i3 << 9)), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return AdFreeVipNotice$lambda$0(r1, r2, r3, r4, v4, v5);
                });
            }
            return Unit.INSTANCE;
        }
        i = i3;
        i2 = 48;
        i3 = i | i2;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (($$default & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1517269064, i3, -1, "com.darkdeveloper.kawaiianimes.ui.components.AdFreeVipNotice (VipDiscordNotice.kt:50)");
            }
            VipDiscordNotice("¿Quieres ver sin anuncios?", "Consulta cómo apoyar con una donación y conocer los beneficios VIP.", modifier, $onDismiss, composerStartRestartGroup, 54 | (896 & (i3 << 3)) | (7168 & (i3 << 9)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return AdFreeVipNotice$lambda$0(r1, r2, r3, r4, v4, v5);
            });
        }
        return Unit.INSTANCE;
    }
}
