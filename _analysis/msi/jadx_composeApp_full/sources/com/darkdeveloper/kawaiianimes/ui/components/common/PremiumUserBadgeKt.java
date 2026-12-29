package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material.icons.filled.StarsKt;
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
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PremiumUserBadge.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/PremiumUserBadgeKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006¨\u0006\u000b"}, d2 = {"UserMembershipBadge", "", "isPremium", "", "modifier", "Landroidx/compose/ui/Modifier;", "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nPremiumUserBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumUserBadge.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/PremiumUserBadgeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,33:1\n142#2:34\n142#2:35\n142#2:36\n142#2:65\n99#3,6:37\n106#3:69\n81#4,6:43\n88#4,6:58\n96#4:68\n402#5,9:49\n411#5:64\n412#5,2:66\n*S KotlinDebug\n*F\n+ 1 PremiumUserBadge.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/PremiumUserBadgeKt\n*L\n23#1:34\n24#1:35\n25#1:36\n27#1:65\n24#1:37,6\n24#1:69\n24#1:43,6\n24#1:58,6\n24#1:68\n24#1:49,9\n24#1:64\n24#1:66,2\n*E\n"})
public final class PremiumUserBadgeKt {
    private static final Unit UserMembershipBadge$lambda$1(boolean $isPremium, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        UserMembershipBadge($isPremium, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:46:0x011a  */
    /* JADX WARN: Code duplicated, block: B:49:0x012a  */
    /* JADX WARN: Code duplicated, block: B:52:0x013b A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 985771029, startOffset = 653, endOffset = 1674)
    @Composable
    public static final void UserMembershipBadge(boolean isPremium, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long jColor;
        long jColor2;
        long jColor3;
        Composer $composer2 = $composer.startRestartGroup(985771029);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(isPremium) ? 4 : 2;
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
                    ComposerKt.traceEventStart(985771029, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.UserMembershipBadge (PremiumUserBadge.kt:17)");
                }
                if (isPremium) {
                    jColor = ColorKt.Color(4281345306L);
                } else {
                    jColor = ColorKt.Color(4280756784L);
                }
                long background = jColor;
                if (isPremium) {
                    jColor2 = ColorKt.Color(4290022478L);
                } else {
                    jColor2 = ColorKt.Color(4289639871L);
                }
                long border = jColor2;
                if (isPremium) {
                    jColor3 = ColorKt.Color(4294960044L);
                } else {
                    jColor3 = ColorKt.Color(4292994539L);
                }
                long foreground = jColor3;
                SurfaceKt.Surface-T9BRK9s(modifier, RoundedCornerShapeKt.RoundedCornerShape(50), background, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(border, 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-1833302054, true, (v2, v3) -> {
                    return UserMembershipBadge$lambda$0(r9, r10, v2, v3);
                }, $composer2, 54), $composer2, 12582912 | (14 & ($dirty >> 3)), 56);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return UserMembershipBadge$lambda$1(r1, r2, r3, r4, v4, v5);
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
                ComposerKt.traceEventStart(985771029, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.UserMembershipBadge (PremiumUserBadge.kt:17)");
            }
            if (isPremium) {
                jColor = ColorKt.Color(4281345306L);
            } else {
                jColor = ColorKt.Color(4280756784L);
            }
            long background2 = jColor;
            if (isPremium) {
                jColor2 = ColorKt.Color(4290022478L);
            } else {
                jColor2 = ColorKt.Color(4289639871L);
            }
            long border2 = jColor2;
            if (isPremium) {
                jColor3 = ColorKt.Color(4294960044L);
            } else {
                jColor3 = ColorKt.Color(4292994539L);
            }
            long foreground2 = jColor3;
            SurfaceKt.Surface-T9BRK9s(modifier, RoundedCornerShapeKt.RoundedCornerShape(50), background2, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(border2, 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-1833302054, true, (v2, v3) -> {
                return UserMembershipBadge$lambda$0(r9, r10, v2, v3);
            }, $composer2, 54), $composer2, 12582912 | (14 & ($dirty >> 3)), 56);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return UserMembershipBadge$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1833302054, startOffset = 1094, endOffset = 1672)
    @Composable
    private static final Unit UserMembershipBadge$lambda$0(boolean $isPremium, long $foreground, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1833302054, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.UserMembershipBadge.<anonymous> (PremiumUserBadge.kt:23)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(12.0f), Dp.constructor-impl(6.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 54);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc($isPremium ? StarsKt.getStars(Icons.INSTANCE.getDefault()) : PersonKt.getPerson(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $isPremium ? ColorKt.Color(4294957455L) : $foreground, $composer, 432, 0);
            TextKt.Text-Nvy7gAk($isPremium ? "Usuario Premium" : "Usuario Gratis", (Modifier) null, $foreground, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelMedium(), $composer, 1572864, 0, 131002);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
