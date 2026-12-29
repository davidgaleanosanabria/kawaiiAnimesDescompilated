/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shadow
 *  androidx.compose.ui.graphics.TileMode
 *  androidx.compose.ui.layout.OnRemeasuredModifierKt
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Density
 *  androidx.compose.ui.unit.IntSize
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.CharsKt
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImageKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001aQ\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0004\b\u0011\u0010\u0012\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017\u00b2\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002"}, d2={"profileNameWords", "Lkotlin/text/Regex;", "capitalizedProfileName", "", "name", "ProfileUsername", "", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "style", "Landroidx/compose/ui/text/TextStyle;", "modifier", "Landroidx/compose/ui/Modifier;", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "maxLines", "", "ProfileUsername-nW1ISZY", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/style/TextAlign;ILandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "width", ""})
@SourceDebugExtension(value={"SMAP\nProfileUsername.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileUsername.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/ProfileUsernameKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,96:1\n1047#2,6:97\n1047#2,6:103\n1047#2,6:129\n75#3:109\n1745#4:110\n1820#4,3:111\n1945#4,3:118\n1745#4:125\n1820#4,3:126\n30#5:114\n30#5:121\n53#6,3:115\n53#6,3:122\n85#6:140\n85#7:135\n117#7,2:136\n1#8:138\n55#9:139\n*S KotlinDebug\n*F\n+ 1 ProfileUsername.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/ProfileUsernameKt\n*L\n41#1:97,6\n51#1:103,6\n92#1:129,6\n52#1:109\n53#1:110\n53#1:111,3\n68#1:118,3\n87#1:125\n87#1:126,3\n62#1:114\n75#1:121\n62#1:115,3\n75#1:122,3\n92#1:140\n51#1:135\n51#1:136,2\n92#1:139\n*E\n"})
public final class ProfileUsernameKt {
    private static final Regex profileNameWords = new Regex("\\S+");

    private static String capitalizedProfileName(String name) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        charSequence = charSequence;
        Regex regex = profileNameWords;
        Function1 function1 = ProfileUsernameKt::capitalizedProfileName$lambda$0;
        return regex.replace(charSequence, function1);
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-32707280, startOffset=1335, endOffset=4614)
    public static final void ProfileUsername-nW1ISZY(User user, TextStyle style, Modifier modifier, TextAlign textAlign, int maxLines, Composer $composer, int $changed, int n) {
        int $dirty;
        block50: {
            int n2;
            int n3;
            block49: {
                block48: {
                    block47: {
                        int n4;
                        int n5;
                        block46: {
                            block45: {
                                block44: {
                                    int n6;
                                    int n7;
                                    block43: {
                                        block42: {
                                            Intrinsics.checkNotNullParameter((Object)user, (String)"user");
                                            Intrinsics.checkNotNullParameter((Object)style, (String)"style");
                                            $composer = $composer.startRestartGroup(-32707280);
                                            $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)user) : $composer.changedInstance((Object)user)) ? 4 : 2;
                                            }
                                            if (($changed & 0x30) == 0) {
                                                $dirty |= $composer.changed((Object)style) ? 32 : 16;
                                            }
                                            if ((n & 4) == 0) break block42;
                                            n7 = $dirty;
                                            n6 = 384;
                                            break block43;
                                        }
                                        if (($changed & 0x180) != 0) break block44;
                                        n7 = $dirty;
                                        n6 = $composer.changed((Object)modifier) ? 256 : 128;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 8) == 0) break block45;
                                n5 = $dirty;
                                n4 = 3072;
                                break block46;
                            }
                            if (($changed & 0xC00) != 0) break block47;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)textAlign) ? 2048 : 1024;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x10) == 0) break block48;
                    n3 = $dirty;
                    n2 = 24576;
                    break block49;
                }
                if (($changed & 0x6000) != 0) break block50;
                n3 = $dirty;
                n2 = $composer.changed(maxLines) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            Object object;
            List list;
            Iterable iterable;
            long ink;
            Brush brush;
            void $this$mapTo$iv$iv;
            Pair[] this_$iv;
            Object object2;
            float f;
            boolean bl;
            String effect;
            String string2;
            Object object3;
            String value$iv;
            Regex regex;
            void $this$cache$iv;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 8) != 0) {
                textAlign = null;
            }
            if ((n & 0x10) != 0) {
                maxLines = 1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-32707280, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.common.ProfileUsername (ProfileUsername.kt:39)");
            }
            String string3 = user.getName();
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed((Object)string3);
            Object it$iv22 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv22 == Composer.Companion.getEmpty()) {
                String string4 = user.getName();
                Intrinsics.checkNotNullParameter((Object)string4, (String)"name");
                it$iv22 = string4;
                regex = profileNameWords;
                string4 = ProfileUsernameKt::capitalizedProfileName$lambda$0;
                value$iv = regex.replace((CharSequence)it$iv22, (Function1)string4);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv22;
            }
            String displayName = string2 = (String)object3;
            boolean premium = user.isPremium() > 0;
            ProfileAppearance appearance = user.getAppearance().forMembership(premium);
            String string5 = effect = premium ? appearance.getNameEffectId() : "none";
            if (premium && !Intrinsics.areEqual((Object)effect, (Object)"none")) {
                $composer.startReplaceGroup(-1366910637);
                boolean bl2 = PremiumProfileImageKt.appearanceMotionEnabled(appearance, $composer, ProfileAppearance.$stable);
                $composer.endReplaceGroup();
                bl = bl2;
            } else {
                $composer.startReplaceGroup(575444450);
                $composer.endReplaceGroup();
                bl = false;
            }
            boolean animated = bl;
            it$iv22 = effect;
            boolean bl3 = false;
            bl3 = false;
            regex = $composer;
            int it$iv22 = Intrinsics.areEqual((Object)it$iv22, (Object)"flow") ? 3600 : (Intrinsics.areEqual((Object)it$iv22, (Object)"pulse") ? 2200 : 2800);
            bl3 = bl;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1875110032, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.common.appearancePhase (PremiumProfileImage.kt:338)");
            }
            float phase = f = ((Number)PremiumProfileImageKt.rememberAppearancePhase(bl3, it$iv22, (Composer)regex, 0).getValue()).floatValue();
            Composer $this$cache$iv2 = $composer;
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Float.valueOf(1.0f), null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv;
            }
            regex = (MutableState)object2;
            MutableState width$delegate = regex;
            $this$cache$iv2 = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
            value$iv = $composer;
            Object object4 = value$iv.consume((CompositionLocal)this_$iv);
            float density = ((Density)object4).getDensity();
            Iterable $this$map$iv = appearance.getNameColors();
            it$iv = $this$map$iv;
            Pair[] destination$iv$iv2 = (Pair[])new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                Object it;
                String string6 = (String)item$iv$iv;
                this_$iv = destination$iv$iv2;
                this_$iv.add(Color.box-impl((long)ColorKt.Color((long)(0xFF000000L | Long.parseLong(StringsKt.drop((String)it, (int)1), CharsKt.checkRadix((int)16))))));
            }
            Collection<Color> colors = (List)destination$iv$iv2;
            long base = ((Color)CollectionsKt.first((List)colors)).unbox-impl();
            if (Intrinsics.areEqual((Object)effect, (Object)"shimmer") && animated) {
                Pair[] pairArray = new Pair[8];
                destination$iv$iv2 = pairArray;
                pairArray[0] = TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Color.box-impl((long)base));
                destination$iv$iv2[1] = TuplesKt.to((Object)Float.valueOf(0.3f), (Object)Color.box-impl((long)base));
                destination$iv$iv2[2] = TuplesKt.to((Object)Float.valueOf(0.42f), (Object)Color.box-impl((long)ColorKt.lerp-jxsXWHM((long)base, (long)Color.Companion.getBlack-0d7_KjU(), (float)0.48f)));
                destination$iv$iv2[3] = TuplesKt.to((Object)Float.valueOf(0.5f), (Object)Color.box-impl((long)ColorKt.lerp-jxsXWHM((long)base, (long)Color.Companion.getWhite-0d7_KjU(), (float)0.9f)));
                destination$iv$iv2[4] = TuplesKt.to((Object)Float.valueOf(0.58f), (Object)Color.box-impl((long)ColorKt.lerp-jxsXWHM((long)base, (long)Color.Companion.getBlack-0d7_KjU(), (float)0.48f)));
                destination$iv$iv2[5] = TuplesKt.to((Object)Float.valueOf(0.7f), (Object)CollectionsKt.last((List)colors));
                destination$iv$iv2[6] = TuplesKt.to((Object)Float.valueOf(0.85f), (Object)CollectionsKt.last((List)colors));
                destination$iv$iv2[7] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)base));
                float f2 = destination$iv$iv2 = -phase * ProfileUsernameKt.ProfileUsername_nW1ISZY$lambda$2((MutableState<Float>)width$delegate);
                long v1$iv$iv = Float.floatToRawIntBits(destination$iv$iv2);
                long v2$iv$iv = Float.floatToRawIntBits(0.0f);
                long l = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
                f2 = destination$iv$iv2 = ProfileUsernameKt.ProfileUsername_nW1ISZY$lambda$2((MutableState<Float>)width$delegate) - phase * ProfileUsernameKt.ProfileUsername_nW1ISZY$lambda$2((MutableState<Float>)width$delegate);
                v1$iv$iv = Float.floatToRawIntBits(destination$iv$iv2);
                v2$iv$iv = Float.floatToRawIntBits(0.0f);
                brush = Brush.Companion.linearGradient-mHitzGk(destination$iv$iv2, l, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), TileMode.Companion.getRepeated-3opZhB0());
            } else if (Intrinsics.areEqual((Object)effect, (Object)"flow") && animated) {
                float f3;
                boolean bl4;
                Iterable $this$all$iv = colors;
                if (!((Collection)$this$all$iv).isEmpty()) {
                    for (Object it : $this$all$iv) {
                        long l;
                        long it2 = ((Color)it).unbox-impl();
                        if (Math.max(Math.abs(Color.getRed-impl((long)l) - Color.getRed-impl((long)base)), Math.max(Math.abs(Color.getGreen-impl((long)it2) - Color.getGreen-impl((long)base)), Math.abs(Color.getBlue-impl((long)it2) - Color.getBlue-impl((long)base)))) < 0.18f) continue;
                        bl4 = false;
                        break;
                    }
                } else {
                    bl4 = true;
                }
                boolean destination$iv$iv2 = bl4;
                List palette = bl4 ? CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)colors, (Object)Color.box-impl((long)ColorKt.lerp-jxsXWHM((long)base, (long)Color.Companion.getBlack-0d7_KjU(), (float)0.5f))), (Object)Color.box-impl((long)ColorKt.lerp-jxsXWHM((long)base, (long)Color.Companion.getWhite-0d7_KjU(), (float)0.8f))) : colors;
                float it2 = f3 = -phase * ProfileUsernameKt.ProfileUsername_nW1ISZY$lambda$2((MutableState<Float>)width$delegate);
                long v1$iv$iv = Float.floatToRawIntBits(f3);
                long v2$iv$iv = Float.floatToRawIntBits(0.0f);
                long l = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
                it2 = f3 = ProfileUsernameKt.ProfileUsername_nW1ISZY$lambda$2((MutableState<Float>)width$delegate) - phase * ProfileUsernameKt.ProfileUsername_nW1ISZY$lambda$2((MutableState<Float>)width$delegate);
                v1$iv$iv = Float.floatToRawIntBits(f3);
                v2$iv$iv = Float.floatToRawIntBits(0.0f);
                brush = Brush.Companion.linearGradient-mHitzGk(CollectionsKt.plus((Collection)palette, (Object)CollectionsKt.first((List)palette)), l, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), TileMode.Companion.getRepeated-3opZhB0());
            } else {
                brush = Intrinsics.areEqual((Object)appearance.getNameStyleId(), (Object)"gradient") && premium ? Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)colors, (long)0L, (long)0L, (int)0, (int)14, null) : null;
            }
            Brush brush2 = brush;
            float pulse = ((float)Math.sin((double)(phase * 2.0f) * Math.PI) + 1.0f) / 2.0f;
            Shadow shadow = Intrinsics.areEqual((Object)effect, (Object)"pulse") && animated ? new Shadow(Color.copy-wmQWz5c$default((long)base, (float)(0.15f + 0.8f * pulse), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), Offset.Companion.getZero-F1C5BW0(), (3.0f + 13.0f * pulse) * density, null) : null;
            long l = ink = Intrinsics.areEqual((Object)effect, (Object)"pulse") && animated ? ColorKt.lerp-jxsXWHM((long)base, (long)Color.Companion.getBlack-0d7_KjU(), (float)(0.35f * (1.0f - pulse))) : base;
            if (Intrinsics.areEqual((Object)effect, (Object)"pulse") && animated) {
                void $this$mapTo$iv$iv2;
                Iterable $this$map$iv2;
                iterable = $this$map$iv2 = (Iterable)colors;
                Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
                for (Object item$iv$iv : $this$mapTo$iv$iv2) {
                    void it;
                    long l2 = ((Color)item$iv$iv).unbox-impl();
                    colors = destination$iv$iv3;
                    colors.add(Color.box-impl((long)ColorKt.lerp-jxsXWHM((long)it, (long)Color.Companion.getBlack-0d7_KjU(), (float)(0.35f * (1.0f - pulse)))));
                }
                list = (List)destination$iv$iv3;
            } else {
                list = colors;
            }
            List pulseColors = list;
            Brush visibleBrush = Intrinsics.areEqual((Object)effect, (Object)"pulse") && animated && Intrinsics.areEqual((Object)appearance.getNameStyleId(), (Object)"gradient") ? Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)pulseColors, (long)0L, (long)0L, (int)0, (int)14, null) : brush2;
            TextStyle nameStyle = visibleBrush == null ? TextStyle.copy-p1EtxEg$default((TextStyle)style, (long)ink, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)shadow, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFE, null) : TextStyle.copy-Ns73l9s$default((TextStyle)style, (Brush)visibleBrush, (float)0.0f, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)shadow, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)33538046, null);
            Modifier modifier2 = modifier;
            Composer $this$cache$iv3 = $composer;
            Object it$iv3 = $this$cache$iv3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Modifier modifier3;
                modifier2 = modifier3 = modifier2;
                Function1 value$iv3 = arg_0 -> ProfileUsernameKt.ProfileUsername_nW1ISZY$lambda$7$0(width$delegate, arg_0);
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                object = value$iv3;
            } else {
                object = it$iv3;
            }
            Function1 function1 = (Function1)object;
            iterable = OnRemeasuredModifierKt.onSizeChanged((Modifier)modifier2, (Function1)function1);
            int n8 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)displayName, (Modifier)iterable, (long)0L, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)textAlign, (long)0L, (int)n8, (boolean)false, (int)maxLines, (int)0, null, (TextStyle)nameStyle, (Composer)$composer, (int)0, (int)(0x180 | 0xE & $dirty >> 9 | 0xE000 & $dirty), (int)109564);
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
            User user2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfileUsernameKt.ProfileUsername_nW1ISZY$lambda$8(user2, (TextStyle)var1_1, (Modifier)var2_2, (TextAlign)var3_3, maxLines, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final float ProfileUsername_nW1ISZY$lambda$2(MutableState<Float> $width$delegate) {
        State state2 = (State)$width$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void ProfileUsername_nW1ISZY$lambda$3(MutableState<Float> $width$delegate, float f) {
        void var1_2;
        MutableState<Float> mutableState;
        Float value$iv = Float.valueOf(f);
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final CharSequence capitalizedProfileName$lambda$0(MatchResult it) {
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        string3 = string3.getValue();
        if (((CharSequence)string3).length() > 0) {
            void var1_1;
            char first = string3.charAt(0);
            StringBuilder stringBuilder = new StringBuilder();
            StringBuilder stringBuilder2 = stringBuilder.append((Object)CharsKt.titlecase((char)var1_1));
            Object object = string3;
            String string4 = ((String)object).substring(1);
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"substring(...)");
            string2 = stringBuilder2.append(string4).toString();
        } else {
            string2 = string3;
        }
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileUsername_nW1ISZY$lambda$7$0(MutableState $width$delegate, IntSize it) {
        void var1_1;
        long l;
        long l2 = l = var1_1.unbox-impl();
        float f = RangesKt.coerceAtLeast((float)((int)(l >> 32)), (float)1.0f);
        MutableState mutableState = $width$delegate;
        Float f2 = Float.valueOf(f);
        mutableState.setValue((Object)f2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileUsername_nW1ISZY$lambda$8(User $user, TextStyle $style, Modifier $modifier, TextAlign $textAlign, int $maxLines, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ProfileUsernameKt.ProfileUsername-nW1ISZY($user, (TextStyle)var1_1, (Modifier)var2_2, (TextAlign)var3_3, $maxLines, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

