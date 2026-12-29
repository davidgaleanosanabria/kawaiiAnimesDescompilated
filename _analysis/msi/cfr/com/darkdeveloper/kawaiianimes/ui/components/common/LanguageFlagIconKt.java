/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.ImageKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.painter.Painter
 *  androidx.compose.ui.layout.ContentScale
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Unit
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.compose.resources.DrawableResource
 *  org.jetbrains.compose.resources.ImageResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aS\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0004\b\n\u0010\u000b\u00a8\u0006\u0010"}, d2={"LanguageFlagIcon", "", "language", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "modifier", "Landroidx/compose/ui/Modifier;", "width", "Landroidx/compose/ui/unit/Dp;", "height", "cornerRadius", "LanguageFlagIcon-mkeQTyY", "(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;Landroidx/compose/ui/Modifier;FFFLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nLanguageFlagIcon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageFlagIcon.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/LanguageFlagIconKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,46:1\n142#2:47\n142#2:48\n142#2:49\n*S KotlinDebug\n*F\n+ 1 LanguageFlagIcon.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/LanguageFlagIconKt\n*L\n24#1:47\n25#1:48\n26#1:49\n*E\n"})
public final class LanguageFlagIconKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-859336658, startOffset=869, endOffset=1569)
    public static final void LanguageFlagIcon-mkeQTyY(AnimeLanguage language, Modifier modifier, float width, float height, float cornerRadius, Composer $composer, int $changed, int n) {
        int $dirty;
        block44: {
            int n2;
            int n3;
            block43: {
                block42: {
                    block41: {
                        int n4;
                        int n5;
                        block40: {
                            block39: {
                                block38: {
                                    int n6;
                                    int n7;
                                    block37: {
                                        block36: {
                                            block35: {
                                                int n8;
                                                int n9;
                                                block34: {
                                                    block33: {
                                                        $composer = $composer.startRestartGroup(-859336658);
                                                        $dirty = $changed;
                                                        if (($changed & 6) == 0) {
                                                            AnimeLanguage animeLanguage = language;
                                                            $dirty |= $composer.changed(animeLanguage == null ? -1 : ((Enum)animeLanguage).ordinal()) ? 4 : 2;
                                                        }
                                                        if ((n & 2) == 0) break block33;
                                                        n9 = $dirty;
                                                        n8 = 48;
                                                        break block34;
                                                    }
                                                    if (($changed & 0x30) != 0) break block35;
                                                    n9 = $dirty;
                                                    n8 = $composer.changed((Object)modifier) ? 32 : 16;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 4) == 0) break block36;
                                            n7 = $dirty;
                                            n6 = 384;
                                            break block37;
                                        }
                                        if (($changed & 0x180) != 0) break block38;
                                        n7 = $dirty;
                                        n6 = $composer.changed(width) ? 256 : 128;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 8) == 0) break block39;
                                n5 = $dirty;
                                n4 = 3072;
                                break block40;
                            }
                            if (($changed & 0xC00) != 0) break block41;
                            n5 = $dirty;
                            n4 = $composer.changed(height) ? 2048 : 1024;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x10) == 0) break block42;
                    n3 = $dirty;
                    n2 = 24576;
                    break block43;
                }
                if (($changed & 0x6000) != 0) break block44;
                n3 = $dirty;
                n2 = $composer.changed(cornerRadius) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 4) != 0) {
                width = Dp.constructor-impl((float)24.0f);
            }
            if ((n & 8) != 0) {
                height = Dp.constructor-impl((float)16.0f);
            }
            if ((n & 0x10) != 0) {
                cornerRadius = Dp.constructor-impl((float)2.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-859336658, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIcon (LanguageFlagIcon.kt:26)");
            }
            if (language == null) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageFlagIconKt.LanguageFlagIcon_mkeQTyY$lambda$0(language, modifier, width, height, cornerRadius, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            DrawableResource drawableResource = switch (WhenMappings.$EnumSwitchMapping$0[language.ordinal()]) {
                case 1 -> Drawable0_commonMainKt.getFlag_jp(Res.drawable.INSTANCE);
                case 2 -> Drawable0_commonMainKt.getFlag_mx(Res.drawable.INSTANCE);
                case 3 -> Drawable0_commonMainKt.getFlag_es(Res.drawable.INSTANCE);
                default -> throw new NoWhenBranchMatchedException();
            };
            DrawableResource drawableResource2 = drawableResource;
            ImageKt.Image((Painter)ImageResourcesKt.painterResource((DrawableResource)drawableResource, (Composer)$composer, (int)0), (String)language.getDisplayName(), (Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.width-3ABfNKs((Modifier)modifier, (float)width), (float)height), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)cornerRadius))), null, (ContentScale)ContentScale.Companion.getCrop(), (float)0.0f, null, (Composer)$composer, (int)(0x6000 | Painter.$stable), (int)104);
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
            AnimeLanguage animeLanguage;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageFlagIconKt.LanguageFlagIcon_mkeQTyY$lambda$1(animeLanguage, (Modifier)var1_1, (float)var2_2, (float)var3_3, cornerRadius, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LanguageFlagIcon_mkeQTyY$lambda$0(AnimeLanguage $language, Modifier $modifier, float $width, float $height, float $cornerRadius, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        LanguageFlagIconKt.LanguageFlagIcon-mkeQTyY($language, (Modifier)var1_1, (float)var2_2, (float)var3_3, $cornerRadius, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LanguageFlagIcon_mkeQTyY$lambda$1(AnimeLanguage $language, Modifier $modifier, float $width, float $height, float $cornerRadius, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        LanguageFlagIconKt.LanguageFlagIcon-mkeQTyY($language, (Modifier)var1_1, (float)var2_2, (float)var3_3, $cornerRadius, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[AnimeLanguage.values().length];
            try {
                nArray[AnimeLanguage.SUBTITULADO.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeLanguage.LATINO.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AnimeLanguage.CASTELLANO.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

