/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material3.ColorScheme
 *  androidx.compose.material3.ColorSchemeKt
 *  androidx.compose.material3.MaterialThemeKt
 *  androidx.compose.material3.Typography
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.Font
 *  androidx.compose.ui.text.font.FontFamily
 *  androidx.compose.ui.text.font.FontFamilyKt
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.compose.resources.FontResource
 *  org.jetbrains.compose.resources.FontResources_skikoKt
 */
package com.darkdeveloper.kawaiianimes.ui.theme;

import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.theme.ColorKt;
import kawaiianimeskmp.composeapp.generated.resources.Font0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.FontResource;
import org.jetbrains.compose.resources.FontResources_skikoKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0002\b\u0006H\u0007b\u0002\b\u0006b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"KawaiiColorScheme", "Landroidx/compose/material3/ColorScheme;", "KawaiiTheme", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[0[0]]", "KawaiiAnimesKMP:composeApp"})
public final class KawaiiThemeKt {
    private static final ColorScheme KawaiiColorScheme;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[0[0]]")
    @FunctionKeyMeta(key=604033670, startOffset=2123, endOffset=2309)
    public static final void KawaiiTheme(Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed) {
        void var1_1;
        Intrinsics.checkNotNullParameter(content, (String)"content");
        $composer = $composer.startRestartGroup(604033670);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changedInstance(content) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)604033670, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.KawaiiTheme (KawaiiTheme.kt:72)");
            }
            boolean bl = false;
            Composer composer = $composer;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1054639449, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.KawaiiTypography (Type.kt:36)");
            }
            boolean bl2 = false;
            Composer composer2 = composer;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-911612358, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.RubikFontFamily (Type.kt:22)");
            }
            FontWeight fontWeight = new Font[6];
            FontWeight fontWeight2 = fontWeight;
            fontWeight[0] = FontResources_skikoKt.Font-r4zq5rk((FontResource)Font0_commonMainKt.getRubik_light(Res.font.INSTANCE), (FontWeight)FontWeight.Companion.getLight(), (int)0, null, (Composer)composer2, (int)48, (int)12);
            fontWeight2[1] = FontResources_skikoKt.Font-r4zq5rk((FontResource)Font0_commonMainKt.getRubik_regular(Res.font.INSTANCE), (FontWeight)FontWeight.Companion.getNormal(), (int)0, null, (Composer)composer2, (int)48, (int)12);
            fontWeight2[2] = FontResources_skikoKt.Font-r4zq5rk((FontResource)Font0_commonMainKt.getRubik_medium(Res.font.INSTANCE), (FontWeight)FontWeight.Companion.getMedium(), (int)0, null, (Composer)composer2, (int)48, (int)12);
            fontWeight2[3] = FontResources_skikoKt.Font-r4zq5rk((FontResource)Font0_commonMainKt.getRubik_semibold(Res.font.INSTANCE), (FontWeight)FontWeight.Companion.getSemiBold(), (int)0, null, (Composer)composer2, (int)48, (int)12);
            fontWeight2[4] = FontResources_skikoKt.Font-r4zq5rk((FontResource)Font0_commonMainKt.getRubik_bold(Res.font.INSTANCE), (FontWeight)FontWeight.Companion.getBold(), (int)0, null, (Composer)composer2, (int)48, (int)12);
            fontWeight2[5] = FontResources_skikoKt.Font-r4zq5rk((FontResource)Font0_commonMainKt.getRubik_extrabold(Res.font.INSTANCE), (FontWeight)FontWeight.Companion.getExtraBold(), (int)0, null, (Composer)composer2, (int)48, (int)12);
            composer2 = FontFamilyKt.FontFamily((Font[])fontWeight2);
            long l = TextUnitKt.getSp((int)57);
            fontWeight2 = FontWeight.Companion.getNormal();
            long l2 = TextUnitKt.getSp((int)64);
            long l3 = TextUnitKt.getSp((double)-0.5);
            TextStyle textStyle = new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, l3, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 16645977, null);
            l = TextUnitKt.getSp((int)45);
            fontWeight2 = FontWeight.Companion.getNormal();
            l2 = TextUnitKt.getSp((int)52);
            TextStyle textStyle2 = new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
            l = TextUnitKt.getSp((int)36);
            fontWeight2 = FontWeight.Companion.getNormal();
            l2 = TextUnitKt.getSp((int)44);
            TextStyle textStyle3 = new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
            l = TextUnitKt.getSp((int)32);
            fontWeight2 = FontWeight.Companion.getNormal();
            l2 = TextUnitKt.getSp((int)40);
            TextStyle textStyle4 = new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
            l = TextUnitKt.getSp((int)28);
            fontWeight2 = FontWeight.Companion.getBold();
            l2 = TextUnitKt.getSp((int)36);
            TextStyle textStyle5 = new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
            l = TextUnitKt.getSp((int)24);
            fontWeight2 = FontWeight.Companion.getSemiBold();
            l2 = TextUnitKt.getSp((int)32);
            TextStyle textStyle6 = new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
            l = TextUnitKt.getSp((int)20);
            fontWeight2 = FontWeight.Companion.getBold();
            l2 = TextUnitKt.getSp((int)24);
            TextStyle textStyle7 = new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
            l = TextUnitKt.getSp((int)18);
            fontWeight2 = FontWeight.Companion.getSemiBold();
            l2 = TextUnitKt.getSp((int)24);
            TextStyle textStyle8 = new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
            l = TextUnitKt.getSp((int)14);
            fontWeight2 = FontWeight.Companion.getBold();
            TextStyle textStyle9 = new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFD9, null);
            l = TextUnitKt.getSp((int)16);
            fontWeight2 = FontWeight.Companion.getBold();
            TextStyle textStyle10 = new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFD9, null);
            l = TextUnitKt.getSp((int)14);
            fontWeight2 = FontWeight.Companion.getNormal();
            l2 = TextUnitKt.getSp((int)20);
            TextStyle textStyle11 = new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
            l = TextUnitKt.getSp((int)13);
            fontWeight2 = FontWeight.Companion.getSemiBold();
            TextStyle textStyle12 = new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFD9, null);
            l = TextUnitKt.getSp((int)12);
            fontWeight2 = FontWeight.Companion.getSemiBold();
            TextStyle textStyle13 = new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFD9, null);
            l = TextUnitKt.getSp((int)11);
            fontWeight2 = FontWeight.Companion.getSemiBold();
            l2 = TextUnitKt.getSp((int)16);
            composer2 = new Typography(textStyle, textStyle2, textStyle3, textStyle4, textStyle5, textStyle6, textStyle7, textStyle8, textStyle9, textStyle10, textStyle11, null, textStyle12, textStyle13, new TextStyle(0L, l, fontWeight2, null, null, (FontFamily)composer2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null), 2048, null);
            MaterialThemeKt.MaterialTheme((ColorScheme)KawaiiColorScheme, null, (Typography)composer2, content, (Composer)$composer, (int)(6 | 0x1C00 & var3_3 << 9), (int)2);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            Function2<? super Composer, ? super Integer, Unit> function2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> KawaiiThemeKt.KawaiiTheme$lambda$0(function2, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit KawaiiTheme$lambda$0(Function2 $content, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        KawaiiThemeKt.KawaiiTheme((Function2<? super Composer, ? super Integer, Unit>)$content, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    static {
        long l = ColorKt.getBlack();
        long l2 = ColorKt.getWhite();
        long l3 = ColorKt.getGray24();
        long l4 = ColorKt.getWhite();
        long l5 = ColorKt.getGray24();
        long l6 = ColorKt.getWhite();
        long l7 = ColorKt.getWhite();
        long l8 = androidx.compose.ui.graphics.ColorKt.Color((long)0xFF2A2A2AL);
        long l9 = ColorKt.getBlack();
        long l10 = androidx.compose.ui.graphics.ColorKt.Color((long)0xFF121212L);
        long l11 = androidx.compose.ui.graphics.ColorKt.Color((long)0xFF1E1E1EL);
        long l12 = ColorKt.getGray24();
        long l13 = androidx.compose.ui.graphics.ColorKt.Color((long)0xFF0A0A0AL);
        long l14 = ColorKt.getBlack();
        long l15 = ColorKt.getWhite();
        long l16 = ColorKt.getBlack();
        long l17 = ColorKt.getRed8();
        long l18 = ColorKt.getWhite();
        long l19 = androidx.compose.ui.graphics.ColorKt.Color((long)4282187776L);
        long l20 = ColorKt.getWhite();
        long l21 = androidx.compose.ui.graphics.ColorKt.Color((long)4294927961L);
        long l22 = ColorKt.getGold();
        long l23 = ColorKt.getBlack();
        long l24 = androidx.compose.ui.graphics.ColorKt.Color((long)4282200064L);
        long l25 = ColorKt.getWhite();
        long l26 = androidx.compose.ui.graphics.ColorKt.Color((long)4282557941L);
        long l27 = ColorKt.getBlack();
        long l28 = androidx.compose.ui.graphics.ColorKt.Color((long)4278202968L);
        long l29 = ColorKt.getWhite();
        long l30 = ColorKt.getRed8();
        long l31 = ColorKt.getWhite();
        long l32 = androidx.compose.ui.graphics.ColorKt.Color((long)4282187776L);
        long l33 = ColorKt.getWhite();
        long l34 = androidx.compose.ui.graphics.ColorKt.Color((long)0xFF444444L);
        long l35 = androidx.compose.ui.graphics.ColorKt.Color((long)0xFF2A2A2AL);
        long l36 = ColorKt.getBlack();
        KawaiiColorScheme = ColorSchemeKt.darkColorScheme-_VG5OTI$default((long)l17, (long)l18, (long)l19, (long)l20, (long)l21, (long)l22, (long)l23, (long)l24, (long)l25, (long)l26, (long)l27, (long)l28, (long)l29, (long)l, (long)l2, (long)l3, (long)l4, (long)l5, (long)l6, (long)l7, (long)l15, (long)l16, (long)l30, (long)l31, (long)l32, (long)l33, (long)l34, (long)l35, (long)l36, (long)l8, (long)l10, (long)l11, (long)l12, (long)l13, (long)l14, (long)l9, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (long)0L, (int)0, (int)65520, null);
    }
}

