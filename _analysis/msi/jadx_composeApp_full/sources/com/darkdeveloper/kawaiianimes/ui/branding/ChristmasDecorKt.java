package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;

/* JADX INFO: compiled from: ChristmasDecor.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasDecorKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a3\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b\u001a)\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u0011\u001a\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015\u001a\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0019"}, d2 = {"BethlehemGold", "Landroidx/compose/ui/graphics/Color;", "J", "BethlehemWarmText", "BethlehemPillBg", "ChristmasBethlehemSky", "", "modifier", "Landroidx/compose/ui/Modifier;", "alpha", "", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ChristmasProfileNote", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "christmasSpecialDay", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;", "month", "", "dayOfMonth", "christmasSpecialDayLabel", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nChristmasDecor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasDecor.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasDecorKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,141:1\n75#2:142\n75#2:143\n142#3:144\n142#3:145\n*S KotlinDebug\n*F\n+ 1 ChristmasDecor.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasDecorKt\n*L\n68#1:142\n89#1:143\n100#1:144\n101#1:145\n*E\n"})
public final class ChristmasDecorKt {
    private static final long BethlehemGold = ColorKt.Color(4294956367L);
    private static final long BethlehemWarmText = ColorKt.Color(4294959234L);
    private static final long BethlehemPillBg = ColorKt.Color(4280556814L);

    private static final Unit ChristmasBethlehemSky$lambda$0(Modifier $modifier, float $alpha, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasBethlehemSky($modifier, $alpha, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ChristmasBethlehemSky$lambda$2(Modifier $modifier, float $alpha, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasBethlehemSky($modifier, $alpha, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ChristmasProfileNote$lambda$0(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasProfileNote($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ChristmasProfileNote$lambda$1(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasProfileNote($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x010c  */
    /* JADX WARN: Code duplicated, block: B:51:0x011c  */
    /* JADX WARN: Code duplicated, block: B:54:0x012d A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1471208952, startOffset = 2719, endOffset = 3406)
    @Composable
    public static final void ChristmasBethlehemSky(Modifier modifier, float alpha, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        CompositionLocal this_$iv;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Composer $composer2 = $composer.startRestartGroup(-1471208952);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 4 : 2;
            }
            if ((i & 2) != 0) {
                if (($changed & 48) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(alpha)) {
                        i5 = 32;
                    } else {
                        i5 = 16;
                    }
                }
                if (($dirty & 19) != 18) {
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
                    if ((i & 2) != 0) {
                        alpha = 0.96f;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1471208952, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasBethlehemSky (ChristmasDecor.kt:66)");
                    }
                    this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                    if (!((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                        float f = alpha;
                        BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-24096290, true, (v1, v2, v3) -> {
                            return ChristmasBethlehemSky$lambda$1(r5, v1, v2, v3);
                        }, $composer2, 54), $composer2, 3072, 6);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            Modifier modifier2 = modifier;
                            float f2 = alpha;
                            scopeUpdateScopeEndRestartGroup2.updateScope((v4, v5) -> {
                                return ChristmasBethlehemSky$lambda$0(r1, r2, r3, r4, v4, v5);
                            });
                            return;
                        }
                        return;
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier3 = modifier;
                    float f3 = alpha;
                    scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                        return ChristmasBethlehemSky$lambda$2(r1, r2, r3, r4, v4, v5);
                    });
                }
            }
            i4 = $dirty;
            i5 = 48;
            $dirty = i4 | i5;
            if (($dirty & 19) != 18) {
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
                if ((i & 2) != 0) {
                    alpha = 0.96f;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1471208952, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasBethlehemSky (ChristmasDecor.kt:66)");
                }
                this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                if (!((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                    float f4 = alpha;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-24096290, true, (v1, v2, v3) -> {
                        return ChristmasBethlehemSky$lambda$1(r5, v1, v2, v3);
                    }, $composer2, 54), $composer2, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier4 = modifier;
                        float f5 = alpha;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v4, v5) -> {
                            return ChristmasBethlehemSky$lambda$0(r1, r2, r3, r4, v4, v5);
                        });
                        return;
                    }
                    return;
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                float f6 = alpha;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return ChristmasBethlehemSky$lambda$2(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if ((i & 2) != 0) {
            if (($changed & 48) == 0) {
                i4 = $dirty;
                if ($composer2.changed(alpha)) {
                    i5 = 32;
                } else {
                    i5 = 16;
                }
            }
            if (($dirty & 19) != 18) {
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
                if ((i & 2) != 0) {
                    alpha = 0.96f;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1471208952, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasBethlehemSky (ChristmasDecor.kt:66)");
                }
                this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                if (!((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                    float f7 = alpha;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-24096290, true, (v1, v2, v3) -> {
                        return ChristmasBethlehemSky$lambda$1(r5, v1, v2, v3);
                    }, $composer2, 54), $composer2, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier6 = modifier;
                        float f8 = alpha;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v4, v5) -> {
                            return ChristmasBethlehemSky$lambda$0(r1, r2, r3, r4, v4, v5);
                        });
                        return;
                    }
                    return;
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier7 = modifier;
                float f9 = alpha;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return ChristmasBethlehemSky$lambda$2(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i4 = $dirty;
        i5 = 48;
        $dirty = i4 | i5;
        if (($dirty & 19) != 18) {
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
            if ((i & 2) != 0) {
                alpha = 0.96f;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1471208952, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasBethlehemSky (ChristmasDecor.kt:66)");
            }
            this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
            if (!((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                float f10 = alpha;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-24096290, true, (v1, v2, v3) -> {
                    return ChristmasBethlehemSky$lambda$1(r5, v1, v2, v3);
                }, $composer2, 54), $composer2, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    Modifier modifier8 = modifier;
                    float f11 = alpha;
                    scopeUpdateScopeEndRestartGroup2.updateScope((v4, v5) -> {
                        return ChristmasBethlehemSky$lambda$0(r1, r2, r3, r4, v4, v5);
                    });
                    return;
                }
                return;
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier9 = modifier;
            float f12 = alpha;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return ChristmasBethlehemSky$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -24096290, startOffset = 2928, endOffset = 3404)
    @Composable
    private static final Unit ChristmasBethlehemSky$lambda$1(float $alpha, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        DrawableResource christmas_bethlehem_sky_landscape;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-24096290, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasBethlehemSky.<anonymous> (ChristmasDecor.kt:69)");
            }
            if (Dp.compareTo-0680j_4($this$BoxWithConstraints.getMaxHeight-D9Ej5fM(), $this$BoxWithConstraints.getMaxWidth-D9Ej5fM()) > 0) {
                christmas_bethlehem_sky_landscape = Drawable0_commonMainKt.getChristmas_bethlehem_sky_vertical(Res.drawable.INSTANCE);
            } else {
                christmas_bethlehem_sky_landscape = Drawable0_commonMainKt.getChristmas_bethlehem_sky_landscape(Res.drawable.INSTANCE);
            }
            ImageKt.Image(ImageResourcesKt.painterResource(christmas_bethlehem_sky_landscape, $composer, 0), (String) null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Alignment.Companion.getTopCenter(), ContentScale.Companion.getCrop(), $alpha, (ColorFilter) null, $composer, 28080 | Painter.$stable, 64);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x0141  */
    /* JADX WARN: Code duplicated, block: B:38:0x0151  */
    /* JADX WARN: Code duplicated, block: B:41:0x0160 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1748749514, startOffset = 3486, endOffset = 4139)
    @Composable
    public static final void ChristmasProfileNote(Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        CompositionLocal this_$iv;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Composer $composer2 = $composer.startRestartGroup(1748749514);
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
                    ComposerKt.traceEventStart(1748749514, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasProfileNote (ChristmasDecor.kt:87)");
                }
                this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                if (!((ChristmasEffects) $composer2.consume(this_$iv)).getShowBibleVerses()) {
                    Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
                    TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium();
                    TextKt.Text-Nvy7gAk("✦ Jesús es la razón de esta temporada · Lucas 2:11", PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, shapeRoundedCornerShape), Color.copy-wmQWz5c$default(BethlehemPillBg, 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(BethlehemGold, 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shapeRoundedCornerShape), Dp.constructor-impl(12.0f), Dp.constructor-impl(5.0f)), BethlehemWarmText, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, bodyMedium, $composer2, 1573254, 0, 129976);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier2 = modifier;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v3, v4) -> {
                            return ChristmasProfileNote$lambda$0(r1, r2, r3, v3, v4);
                        });
                        return;
                    }
                    return;
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                    return ChristmasProfileNote$lambda$1(r1, r2, r3, v3, v4);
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
                ComposerKt.traceEventStart(1748749514, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasProfileNote (ChristmasDecor.kt:87)");
            }
            this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
            if (!((ChristmasEffects) $composer2.consume(this_$iv)).getShowBibleVerses()) {
                Shape shapeRoundedCornerShape2 = RoundedCornerShapeKt.RoundedCornerShape(50);
                TextStyle bodyMedium2 = MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium();
                TextKt.Text-Nvy7gAk("✦ Jesús es la razón de esta temporada · Lucas 2:11", PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, shapeRoundedCornerShape2), Color.copy-wmQWz5c$default(BethlehemPillBg, 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(BethlehemGold, 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shapeRoundedCornerShape2), Dp.constructor-impl(12.0f), Dp.constructor-impl(5.0f)), BethlehemWarmText, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, bodyMedium2, $composer2, 1573254, 0, 129976);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    Modifier modifier4 = modifier;
                    scopeUpdateScopeEndRestartGroup2.updateScope((v3, v4) -> {
                        return ChristmasProfileNote$lambda$0(r1, r2, r3, v3, v4);
                    });
                    return;
                }
                return;
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return ChristmasProfileNote$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    public static final ChristmasSpecialDay christmasSpecialDay(int month, int dayOfMonth) {
        if (month == 12) {
            switch (dayOfMonth) {
                case 24:
                    return new ChristmasSpecialDay("Nochebuena", "Dios con nosotros", "✦ Nochebuena · Dios con nosotros");
                case 25:
                    return new ChristmasSpecialDay("Navidad", "Nació el Salvador", "✦ Navidad · Nació el Salvador");
                case 31:
                    return new ChristmasSpecialDay("Fin de año", "Gratitud a Dios", "✦ Gratitud · Fin de año");
                default:
                    return null;
            }
        }
        return null;
    }

    private static String christmasSpecialDayLabel(int month, int dayOfMonth) {
        ChristmasSpecialDay christmasSpecialDay = christmasSpecialDay(month, dayOfMonth);
        if (christmasSpecialDay != null) {
            return christmasSpecialDay.getBadgeText();
        }
        return null;
    }
}
