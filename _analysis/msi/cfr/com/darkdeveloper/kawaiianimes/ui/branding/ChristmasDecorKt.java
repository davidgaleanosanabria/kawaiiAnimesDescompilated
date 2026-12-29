/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ImageKt
 *  androidx.compose.foundation.layout.BoxWithConstraintsKt
 *  androidx.compose.foundation.layout.BoxWithConstraintsScope
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.painter.Painter
 *  androidx.compose.ui.layout.ContentScale
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.compose.resources.DrawableResource
 *  org.jetbrains.compose.resources.ImageResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSpecialDay;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a3\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u000b\u001a)\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u0011\u001a\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015\u001a\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006\u0019"}, d2={"BethlehemGold", "Landroidx/compose/ui/graphics/Color;", "J", "BethlehemWarmText", "BethlehemPillBg", "ChristmasBethlehemSky", "", "modifier", "Landroidx/compose/ui/Modifier;", "alpha", "", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ChristmasProfileNote", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "christmasSpecialDay", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;", "month", "", "dayOfMonth", "christmasSpecialDayLabel", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nChristmasDecor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasDecor.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasDecorKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,141:1\n75#2:142\n75#2:143\n142#3:144\n142#3:145\n*S KotlinDebug\n*F\n+ 1 ChristmasDecor.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasDecorKt\n*L\n68#1:142\n89#1:143\n100#1:144\n101#1:145\n*E\n"})
public final class ChristmasDecorKt {
    private static final long BethlehemGold = ColorKt.Color((long)4294956367L);
    private static final long BethlehemWarmText = ColorKt.Color((long)4294959234L);
    private static final long BethlehemPillBg = ColorKt.Color((long)4280556814L);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1471208952, startOffset=2719, endOffset=3406)
    public static final void ChristmasBethlehemSky(Modifier modifier, float alpha, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty2;
        block22: {
            int n2;
            int n3;
            block21: {
                block20: {
                    block19: {
                        int n4;
                        int n5;
                        block18: {
                            block17: {
                                $composer = $composer.startRestartGroup(-1471208952);
                                $dirty2 = $changed;
                                if ((n & 1) == 0) break block17;
                                n5 = $dirty2;
                                n4 = 6;
                                break block18;
                            }
                            if (($changed & 6) != 0) break block19;
                            n5 = $dirty2;
                            n4 = $composer.changed((Object)modifier) ? 4 : 2;
                        }
                        $dirty2 = n5 | n4;
                    }
                    if ((n & 2) == 0) break block20;
                    n3 = $dirty2;
                    n2 = 48;
                    break block21;
                }
                if (($changed & 0x30) != 0) break block22;
                n3 = $dirty2;
                n2 = $composer.changed(alpha) ? 32 : 16;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            void this_$iv;
            if ((n & 1) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 2) != 0) {
                alpha = 0.96f;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1471208952, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.branding.ChristmasBethlehemSky (ChristmasDecor.kt:66)");
            }
            CompositionLocal $dirty2 = (CompositionLocal)ChristmasEffectsKt.getLocalChristmasEffects();
            Composer composer = $composer;
            Object object = composer.consume((CompositionLocal)this_$iv);
            if (!((ChristmasEffects)object).getDecorations()) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> ChristmasDecorKt.ChristmasBethlehemSky$lambda$0(modifier, alpha, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            BoxWithConstraintsKt.BoxWithConstraints((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), null, (boolean)false, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-24096290, (boolean)true, (arg_0, arg_1, arg_2) -> ChristmasDecorKt.ChristmasBethlehemSky$lambda$1(alpha, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)3072, (int)6);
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
            Modifier modifier2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ChristmasDecorKt.ChristmasBethlehemSky$lambda$2(modifier2, (float)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1748749514, startOffset=3486, endOffset=4139)
    public static final void ChristmasProfileNote(Modifier modifier, Composer $composer, int $changed, int n) {
        void var1_1;
        int $dirty2;
        block14: {
            int n2;
            int n3;
            block13: {
                block12: {
                    $composer = $composer.startRestartGroup(1748749514);
                    $dirty2 = $changed;
                    if ((n & 1) == 0) break block12;
                    n3 = $dirty2;
                    n2 = 6;
                    break block13;
                }
                if (($changed & 6) != 0) break block14;
                n3 = $dirty2;
                n2 = $composer.changed((Object)modifier) ? 4 : 2;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            void this_$iv;
            if ((n & 1) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1748749514, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.branding.ChristmasProfileNote (ChristmasDecor.kt:87)");
            }
            CompositionLocal $dirty2 = (CompositionLocal)ChristmasEffectsKt.getLocalChristmasEffects();
            Composer composer = $composer;
            Object object = composer.consume((CompositionLocal)this_$iv);
            if (!((ChristmasEffects)object).getShowBibleVerses()) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> ChristmasDecorKt.ChristmasProfileNote$lambda$0(modifier, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape((int)50);
            composer = MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium();
            FontWeight fontWeight = FontWeight.Companion.getMedium();
            long l = BethlehemWarmText;
            int n4 = TextAlign.Companion.getCenter-e0LSkKk();
            Modifier modifier2 = PaddingKt.padding-VpY3zN4((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)modifier, (Shape)((Shape)shape)), (long)Color.copy-wmQWz5c$default((long)BethlehemPillBg, (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)BethlehemGold, (float)0.3f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)shape)), (float)Dp.constructor-impl((float)12.0f), (float)Dp.constructor-impl((float)5.0f));
            TextKt.Text-Nvy7gAk((String)"\u2726 Jes\u00fas es la raz\u00f3n de esta temporada \u00b7 Lucas 2:11", (Modifier)modifier2, (long)l, null, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n4), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)composer, (Composer)$composer, (int)1573254, (int)0, (int)129976);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            Modifier modifier3;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ChristmasDecorKt.ChristmasProfileNote$lambda$1(modifier3, (int)var2_2, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final ChristmasSpecialDay christmasSpecialDay(int month, int dayOfMonth) {
        if (month == 12) {
            void var1_1;
            switch (var1_1) {
                case 24: {
                    return new ChristmasSpecialDay("Nochebuena", "Dios con nosotros", "\u2726 Nochebuena \u00b7 Dios con nosotros");
                }
                case 25: {
                    return new ChristmasSpecialDay("Navidad", "Naci\u00f3 el Salvador", "\u2726 Navidad \u00b7 Naci\u00f3 el Salvador");
                }
                case 31: {
                    return new ChristmasSpecialDay("Fin de a\u00f1o", "Gratitud a Dios", "\u2726 Gratitud \u00b7 Fin de a\u00f1o");
                }
            }
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static String christmasSpecialDayLabel(int month, int dayOfMonth) {
        void var1_1;
        ChristmasSpecialDay christmasSpecialDay = ChristmasDecorKt.christmasSpecialDay(month, (int)var1_1);
        if (christmasSpecialDay != null) {
            return christmasSpecialDay.getBadgeText();
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ChristmasBethlehemSky$lambda$0(Modifier $modifier, float $alpha, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ChristmasDecorKt.ChristmasBethlehemSky($modifier, (float)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-24096290, startOffset=2928, endOffset=3404)
    private static final Unit ChristmasBethlehemSky$lambda$1(float $alpha, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)$this$BoxWithConstraints, (String)"$this$BoxWithConstraints");
        int $dirty = $changed;
        if ((var3_3 & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            float f;
            DrawableResource drawableResource;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-24096290, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.branding.ChristmasBethlehemSky.<anonymous> (ChristmasDecor.kt:69)");
            }
            drawableResource = Dp.compareTo-0680j_4((float)$this$BoxWithConstraints.getMaxHeight-D9Ej5fM(), (float)drawableResource.getMaxWidth-D9Ej5fM()) > 0 ? Drawable0_commonMainKt.getChristmas_bethlehem_sky_vertical(Res.drawable.INSTANCE) : Drawable0_commonMainKt.getChristmas_bethlehem_sky_landscape(Res.drawable.INSTANCE);
            drawableResource = ImageResourcesKt.painterResource((DrawableResource)drawableResource, (Composer)$composer, (int)0);
            ContentScale contentScale = ContentScale.Companion.getCrop();
            Alignment alignment = Alignment.Companion.getTopCenter();
            Modifier modifier = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            ImageKt.Image((Painter)drawableResource, null, (Modifier)modifier, (Alignment)alignment, (ContentScale)contentScale, (float)f, null, (Composer)$composer, (int)(0x6DB0 | Painter.$stable), (int)64);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ChristmasBethlehemSky$lambda$2(Modifier $modifier, float $alpha, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ChristmasDecorKt.ChristmasBethlehemSky($modifier, (float)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ChristmasProfileNote$lambda$0(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var2_2;
        void var1_1;
        void var3_3;
        ChristmasDecorKt.ChristmasProfileNote($modifier, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)), (int)var2_2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ChristmasProfileNote$lambda$1(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var2_2;
        void var1_1;
        void var3_3;
        ChristmasDecorKt.ChristmasProfileNote($modifier, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)), (int)var2_2);
        return Unit.INSTANCE;
    }
}

