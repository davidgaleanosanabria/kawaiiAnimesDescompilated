/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.layout.ContentScale
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  coil3.PlatformContext
 *  coil3.compose.LocalPlatformContext_nonAndroidKt
 *  coil3.compose.SingletonAsyncImageKt
 *  coil3.request.ImageRequest
 *  coil3.request.ImageRequest$Builder
 *  coil3.request.ImageRequests_nonAndroidKt
 *  coil3.size.Size
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import coil3.PlatformContext;
import coil3.compose.LocalPlatformContext_nonAndroidKt;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_nonAndroidKt;
import coil3.size.Size;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0001b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0004\b\b\u0010\t\u00a8\u0006\u000e"}, d2={"Backdrop", "", "path", "", "pageColor", "Landroidx/compose/ui/graphics/Color;", "modifier", "Landroidx/compose/ui/Modifier;", "Backdrop-3IgeMak", "(Ljava/lang/String;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nLanguageBackdrop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageBackdrop.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageBackdropKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,70:1\n75#2:71\n1047#3,3:72\n1050#3,3:76\n1#4:75\n70#5:79\n67#5,9:80\n70#5:111\n67#5,9:112\n77#5:146\n77#5:150\n81#6,6:89\n88#6,6:104\n81#6,6:121\n88#6,6:136\n96#6:145\n96#6:149\n402#7,9:95\n411#7:110\n402#7,9:127\n411#7,3:142\n412#7,2:147\n*S KotlinDebug\n*F\n+ 1 LanguageBackdrop.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageBackdropKt\n*L\n24#1:71\n25#1:72,3\n25#1:76,3\n32#1:79\n32#1:80,9\n33#1:111\n33#1:112,9\n33#1:146\n32#1:150\n32#1:89,6\n32#1:104,6\n33#1:121,6\n33#1:136,6\n33#1:145\n32#1:149\n32#1:95,9\n32#1:110\n33#1:127,9\n33#1:142,3\n32#1:147,2\n*E\n"})
public final class LanguageBackdropKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-471863613, startOffset=819, endOffset=2384)
    public static final void Backdrop-3IgeMak(String path, long pageColor, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block24: {
            int n2;
            int n3;
            block23: {
                block22: {
                    $composer = $composer.startRestartGroup(-471863613);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)path) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(pageColor) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block22;
                    n3 = $dirty;
                    n2 = 384;
                    break block23;
                }
                if (($changed & 0x180) != 0) break block24;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv;
            ImageRequest imageRequest;
            ImageRequest it;
            Alignment $this$cache$iv;
            void this_$iv;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-471863613, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.Backdrop (LanguageBackdrop.kt:22)");
            }
            CompositionLocal compositionLocal = (CompositionLocal)LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
            Pair[] pairArray = $composer;
            Object object = $composer.consume((CompositionLocal)this_$iv);
            PlatformContext context = (PlatformContext)object;
            Pair[] pairArray2 = $composer;
            boolean invalid$iv2 = ($dirty & 0xE) == 4;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                String string2;
                ImageRequest.Builder builder = new ImageRequest.Builder(context);
                String string3 = path;
                if (string3 != null) {
                    it$iv = string3;
                    ImageRequest.Builder invalid$iv2 = builder;
                    string2 = "https://image.tmdb.org/t/p/w780" + (String)it;
                    builder = invalid$iv2;
                } else {
                    string2 = null;
                }
                ImageRequest value$iv = ImageRequests_nonAndroidKt.crossfade((ImageRequest.Builder)builder.data(string2).size(Size.ORIGINAL), (int)350).build();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                imageRequest = value$iv;
            } else {
                imageRequest = it;
            }
            ImageRequest request2 = it = (ImageRequest)imageRequest;
            it = SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null);
            Pair[] $composer$iv = $composer;
            $this$cache$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
            Pair[] $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Pair[] $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv.getApplier() instanceof Applier)) {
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Pair[] $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            Modifier modifier2 = new Color[2];
            materialized$iv$iv = modifier2;
            modifier2[0] = Color.box-impl((long)ColorKt.Color((long)4279505948L));
            materialized$iv$iv[1] = Color.box-impl((long)ColorKt.Color((long)4278913808L));
            materialized$iv$iv = BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])materialized$iv$iv), (long)0L, (long)0L, (int)0, (int)14, null), null, (float)0.0f, (int)6, null);
            void $composer$iv22 = $composer3;
            localMap$iv$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)localMap$iv$iv, (boolean)false);
            void $composer$iv$iv2 = $composer$iv22;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv3 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            ContentScale contentScale = ContentScale.Companion.getCrop();
            Modifier modifier3 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            SingletonAsyncImageKt.AsyncImage-10Xjiaw((Object)request2, null, (Modifier)modifier3, null, null, null, (ContentScale)contentScale, (float)0.0f, null, (int)0, (boolean)false, (Composer)$composer2, (int)1573296, (int)0, (int)1976);
            $composer$iv$iv$iv2.endNode();
            Pair[] pairArray3 = new Pair[3];
            pairArray = pairArray3;
            pairArray3[0] = TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.62f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            pairArray[1] = TuplesKt.to((Object)Float.valueOf(0.7f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            pairArray[2] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.92f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (Pair[])pairArray, (long)0L, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (Composer)$composer3, (int)6);
            Pair[] pairArray4 = new Pair[4];
            pairArray = pairArray4;
            pairArray4[0] = TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            pairArray[1] = TuplesKt.to((Object)Float.valueOf(0.35f), (Object)Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU()));
            pairArray[2] = TuplesKt.to((Object)Float.valueOf(0.6f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)pageColor, (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            pairArray[3] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)pageColor));
            BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (Pair[])pairArray, (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (Composer)$composer3, (int)0);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_2;
            void var1_1;
            String string4;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageBackdropKt.Backdrop_3IgeMak$lambda$2(string4, (long)var1_1, (Modifier)var3_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit Backdrop_3IgeMak$lambda$2(String $path, long $pageColor, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_2;
        void var1_1;
        LanguageBackdropKt.Backdrop-3IgeMak($path, (long)var1_1, (Modifier)var3_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

