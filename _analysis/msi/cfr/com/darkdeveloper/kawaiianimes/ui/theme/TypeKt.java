/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material3.Typography
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.Font
 *  androidx.compose.ui.text.font.FontFamily
 *  androidx.compose.ui.text.font.FontFamilyKt
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  org.jetbrains.compose.resources.FontResource
 *  org.jetbrains.compose.resources.FontResources_skikoKt
 */
package com.darkdeveloper.kawaiianimes.ui.theme;

import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnitKt;
import kawaiianimeskmp.composeapp.generated.resources.Font0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import org.jetbrains.compose.resources.FontResource;
import org.jetbrains.compose.resources.FontResources_skikoKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0000\u001a\u00020\u0001H\u0007b\u0002\b\u0003\u00a2\u0006\u0002\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0003\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007"}, d2={"RubikFontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/font/FontFamily;", "Landroidx/compose/runtime/Composable;", "KawaiiTypography", "Landroidx/compose/material3/Typography;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;", "KawaiiAnimesKMP:composeApp"})
public final class TypeKt {
    @Composable
    @FunctionKeyMeta(key=-911612358, startOffset=976, endOffset=1342)
    private static FontFamily RubikFontFamily(Composer $composer, int $changed) {
        Composer composer;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-911612358, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.RubikFontFamily (Type.kt:22)");
        }
        Font[] fontArray = new Font[6];
        Font[] fontArray2 = fontArray;
        fontArray[0] = FontResources_skikoKt.Font-r4zq5rk((FontResource)Font0_commonMainKt.getRubik_light(Res.font.INSTANCE), (FontWeight)FontWeight.Companion.getLight(), (int)0, null, (Composer)$composer, (int)48, (int)12);
        fontArray2[1] = FontResources_skikoKt.Font-r4zq5rk((FontResource)Font0_commonMainKt.getRubik_regular(Res.font.INSTANCE), (FontWeight)FontWeight.Companion.getNormal(), (int)0, null, (Composer)$composer, (int)48, (int)12);
        fontArray2[2] = FontResources_skikoKt.Font-r4zq5rk((FontResource)Font0_commonMainKt.getRubik_medium(Res.font.INSTANCE), (FontWeight)FontWeight.Companion.getMedium(), (int)0, null, (Composer)$composer, (int)48, (int)12);
        fontArray2[3] = FontResources_skikoKt.Font-r4zq5rk((FontResource)Font0_commonMainKt.getRubik_semibold(Res.font.INSTANCE), (FontWeight)FontWeight.Companion.getSemiBold(), (int)0, null, (Composer)$composer, (int)48, (int)12);
        fontArray2[4] = FontResources_skikoKt.Font-r4zq5rk((FontResource)Font0_commonMainKt.getRubik_bold(Res.font.INSTANCE), (FontWeight)FontWeight.Companion.getBold(), (int)0, null, (Composer)$composer, (int)48, (int)12);
        fontArray2[5] = FontResources_skikoKt.Font-r4zq5rk((FontResource)Font0_commonMainKt.getRubik_extrabold(Res.font.INSTANCE), (FontWeight)FontWeight.Companion.getExtraBold(), (int)0, null, (Composer)composer, (int)48, (int)12);
        composer = FontFamilyKt.FontFamily((Font[])fontArray2);
        return composer;
    }

    @Composable
    @FunctionKeyMeta(key=-1054639449, startOffset=1499, endOffset=4065)
    public static final Typography KawaiiTypography(Composer $composer, int $changed) {
        Composer composer;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1054639449, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.theme.KawaiiTypography (Type.kt:36)");
        }
        Composer rubik = TypeKt.RubikFontFamily($composer, 0);
        long l = TextUnitKt.getSp((int)57);
        FontWeight fontWeight = FontWeight.Companion.getNormal();
        long l2 = TextUnitKt.getSp((int)64);
        long l3 = TextUnitKt.getSp((double)-0.5);
        TextStyle textStyle = new TextStyle(0L, l, fontWeight, null, null, (FontFamily)rubik, null, l3, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 16645977, null);
        l = TextUnitKt.getSp((int)45);
        fontWeight = FontWeight.Companion.getNormal();
        l2 = TextUnitKt.getSp((int)52);
        TextStyle textStyle2 = new TextStyle(0L, l, fontWeight, null, null, (FontFamily)rubik, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
        l = TextUnitKt.getSp((int)36);
        fontWeight = FontWeight.Companion.getNormal();
        l2 = TextUnitKt.getSp((int)44);
        TextStyle textStyle3 = new TextStyle(0L, l, fontWeight, null, null, (FontFamily)rubik, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
        l = TextUnitKt.getSp((int)32);
        fontWeight = FontWeight.Companion.getNormal();
        l2 = TextUnitKt.getSp((int)40);
        TextStyle textStyle4 = new TextStyle(0L, l, fontWeight, null, null, (FontFamily)rubik, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
        l = TextUnitKt.getSp((int)28);
        fontWeight = FontWeight.Companion.getBold();
        l2 = TextUnitKt.getSp((int)36);
        TextStyle textStyle5 = new TextStyle(0L, l, fontWeight, null, null, (FontFamily)rubik, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
        l = TextUnitKt.getSp((int)24);
        fontWeight = FontWeight.Companion.getSemiBold();
        l2 = TextUnitKt.getSp((int)32);
        TextStyle textStyle6 = new TextStyle(0L, l, fontWeight, null, null, (FontFamily)rubik, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
        l = TextUnitKt.getSp((int)20);
        fontWeight = FontWeight.Companion.getBold();
        l2 = TextUnitKt.getSp((int)24);
        TextStyle textStyle7 = new TextStyle(0L, l, fontWeight, null, null, (FontFamily)rubik, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
        l = TextUnitKt.getSp((int)18);
        fontWeight = FontWeight.Companion.getSemiBold();
        l2 = TextUnitKt.getSp((int)24);
        TextStyle textStyle8 = new TextStyle(0L, l, fontWeight, null, null, (FontFamily)rubik, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
        l = TextUnitKt.getSp((int)14);
        fontWeight = FontWeight.Companion.getBold();
        TextStyle textStyle9 = new TextStyle(0L, l, fontWeight, null, null, (FontFamily)rubik, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFD9, null);
        l = TextUnitKt.getSp((int)16);
        fontWeight = FontWeight.Companion.getBold();
        TextStyle textStyle10 = new TextStyle(0L, l, fontWeight, null, null, (FontFamily)rubik, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFD9, null);
        l = TextUnitKt.getSp((int)14);
        fontWeight = FontWeight.Companion.getNormal();
        l2 = TextUnitKt.getSp((int)20);
        TextStyle textStyle11 = new TextStyle(0L, l, fontWeight, null, null, (FontFamily)rubik, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null);
        l = TextUnitKt.getSp((int)13);
        fontWeight = FontWeight.Companion.getSemiBold();
        TextStyle textStyle12 = new TextStyle(0L, l, fontWeight, null, null, (FontFamily)rubik, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFD9, null);
        l = TextUnitKt.getSp((int)12);
        fontWeight = FontWeight.Companion.getSemiBold();
        TextStyle textStyle13 = new TextStyle(0L, l, fontWeight, null, null, (FontFamily)rubik, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFD9, null);
        l = TextUnitKt.getSp((int)11);
        fontWeight = FontWeight.Companion.getSemiBold();
        l2 = TextUnitKt.getSp((int)16);
        composer = new Typography(textStyle, textStyle2, textStyle3, textStyle4, textStyle5, textStyle6, textStyle7, textStyle8, textStyle9, textStyle10, textStyle11, null, textStyle12, textStyle13, new TextStyle(0L, l, fontWeight, null, null, (FontFamily)composer, null, 0L, null, null, null, 0L, null, null, null, 0, 0, l2, null, null, null, 0, 0, null, 0xFDFFD9, null), 2048, null);
        return composer;
    }
}

