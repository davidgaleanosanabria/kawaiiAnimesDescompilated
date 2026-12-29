/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.BoltKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.focus.FocusRequesterModifierKt
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.BoltKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerPanelStyleKt;
import com.darkdeveloper.kawaiianimes.ui.player.screen.ServerSelectionDialogKt;
import com.darkdeveloper.kawaiianimes.utils.LanguageMapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0089\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0007b\u0002\b\u0015b\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u00a2\u0006\u0002\u0010\u0014\u001aq\u0010\u0019\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\fH\u0001b\u0002\b\u0015b\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u00a2\u0006\u0002\u0010\u001c\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006\u001d"}, d2={"DownloadedLanguageGreen", "Landroidx/compose/ui/graphics/Color;", "J", "LanguageSelectionDialog", "", "currentLanguage", "", "availableLanguages", "", "cachedLanguages", "", "onLanguageSelected", "Lkotlin/Function1;", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "focusSelected", "", "downloadedLanguages", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLjava/util/Set;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PlayerLanguageOptions", "languages", "onSelectLanguage", "(Ljava/util/List;Ljava/lang/String;Ljava/util/Set;ZLjava/util/Set;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nLanguageSelectionDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageSelectionDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/LanguageSelectionDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,78:1\n1047#2,3:79\n1050#2,3:86\n1047#2,3:89\n1050#2,3:96\n1047#2,6:106\n1047#2,6:112\n1047#2,6:120\n1745#3:82\n1820#3,3:83\n1745#3:92\n1820#3,3:93\n363#3,7:99\n2208#3,2:118\n2210#3:126\n142#4:127\n142#4:128\n*S KotlinDebug\n*F\n+ 1 LanguageSelectionDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/LanguageSelectionDialogKt\n*L\n49#1:79,3\n49#1:86,3\n50#1:89,3\n50#1:96,3\n52#1:106,6\n53#1:112,6\n64#1:120,6\n49#1:82\n49#1:83,3\n50#1:92\n50#1:93,3\n51#1:99,7\n56#1:118,2\n56#1:126\n66#1:127\n71#1:128\n*E\n"})
public final class LanguageSelectionDialogKt {
    private static final long DownloadedLanguageGreen = ColorKt.Color((long)4283215696L);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-889201318, startOffset=850, endOffset=1448)
    private static void LanguageSelectionDialog(String currentLanguage, List<String> availableLanguages, Set<String> cachedLanguages2, Function1<? super String, Unit> onLanguageSelected, Function0<Unit> onDismiss, Modifier modifier, boolean focusSelected, Set<String> downloadedLanguages, Composer $composer, int $changed, int n) {
        int $dirty;
        block33: {
            int n2;
            int n3;
            block32: {
                block31: {
                    block30: {
                        int n4;
                        int n5;
                        block29: {
                            block28: {
                                block27: {
                                    int n6;
                                    int n7;
                                    block26: {
                                        block25: {
                                            Intrinsics.checkNotNullParameter((Object)currentLanguage, (String)"currentLanguage");
                                            Intrinsics.checkNotNullParameter(availableLanguages, (String)"availableLanguages");
                                            Intrinsics.checkNotNullParameter(cachedLanguages2, (String)"cachedLanguages");
                                            Intrinsics.checkNotNullParameter(onLanguageSelected, (String)"onLanguageSelected");
                                            Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
                                            $composer = $composer.startRestartGroup(-889201318);
                                            $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= $composer.changed((Object)currentLanguage) ? 4 : 2;
                                            }
                                            if (($changed & 0x30) == 0) {
                                                $dirty |= (($changed & 0x40) == 0 ? $composer.changed(availableLanguages) : $composer.changedInstance(availableLanguages)) ? 32 : 16;
                                            }
                                            if (($changed & 0x180) == 0) {
                                                $dirty |= (($changed & 0x200) == 0 ? $composer.changed(cachedLanguages2) : $composer.changedInstance(cachedLanguages2)) ? 256 : 128;
                                            }
                                            if (($changed & 0xC00) == 0) {
                                                $dirty |= $composer.changedInstance(onLanguageSelected) ? 2048 : 1024;
                                            }
                                            if (($changed & 0x6000) == 0) {
                                                $dirty |= $composer.changedInstance(onDismiss) ? 16384 : 8192;
                                            }
                                            if ((n & 0x20) == 0) break block25;
                                            n7 = $dirty;
                                            n6 = 196608;
                                            break block26;
                                        }
                                        if (($changed & 0x30000) != 0) break block27;
                                        n7 = $dirty;
                                        n6 = $composer.changed((Object)modifier) ? 131072 : 65536;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x40) == 0) break block28;
                                n5 = $dirty;
                                n4 = 0x180000;
                                break block29;
                            }
                            if (($changed & 0x180000) != 0) break block30;
                            n5 = $dirty;
                            n4 = $composer.changed(focusSelected) ? 0x100000 : 524288;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x80) == 0) break block31;
                    n3 = $dirty;
                    n2 = 0xC00000;
                    break block32;
                }
                if (($changed & 0xC00000) != 0) break block33;
                n3 = $dirty;
                n2 = (($changed & 0x1000000) == 0 ? $composer.changed(downloadedLanguages) : $composer.changedInstance(downloadedLanguages)) ? 0x800000 : 0x400000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            if ((n & 0x20) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x40) != 0) {
                focusSelected = false;
            }
            if ((n & 0x80) != 0) {
                downloadedLanguages = SetsKt.emptySet();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-889201318, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
            }
            ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", onDismiss, modifier, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-176978058, (boolean)true, (arg_0, arg_1, arg_2) -> LanguageSelectionDialogKt.LanguageSelectionDialog$lambda$0(availableLanguages, currentLanguage, cachedLanguages2, focusSelected, downloadedLanguages, onLanguageSelected, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 0x6036 | 0x380 & $dirty >> 6 | 0x1C00 & $dirty >> 6);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageSelectionDialogKt.LanguageSelectionDialog$lambda$1(string2, (List)var1_1, (Set)var2_2, (Function1)var3_3, onDismiss, modifier, focusSelected, downloadedLanguages, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-869795938, startOffset=1471, endOffset=3429)
    public static final void PlayerLanguageOptions(List<String> languages, String currentLanguage, Set<String> cachedLanguages2, boolean focusSelected, Set<String> downloadedLanguages, Function1<? super String, Unit> onSelectLanguage, Composer $composer, int $changed, int n) {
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
                                Intrinsics.checkNotNullParameter(languages, (String)"languages");
                                Intrinsics.checkNotNullParameter((Object)currentLanguage, (String)"currentLanguage");
                                Intrinsics.checkNotNullParameter(cachedLanguages2, (String)"cachedLanguages");
                                Intrinsics.checkNotNullParameter(onSelectLanguage, (String)"onSelectLanguage");
                                $composer = $composer.startRestartGroup(-869795938);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= (($changed & 8) == 0 ? $composer.changed(languages) : $composer.changedInstance(languages)) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= $composer.changed((Object)currentLanguage) ? 32 : 16;
                                }
                                if (($changed & 0x180) == 0) {
                                    $dirty |= (($changed & 0x200) == 0 ? $composer.changed(cachedLanguages2) : $composer.changedInstance(cachedLanguages2)) ? 256 : 128;
                                }
                                if ((n & 8) == 0) break block39;
                                n5 = $dirty;
                                n4 = 3072;
                                break block40;
                            }
                            if (($changed & 0xC00) != 0) break block41;
                            n5 = $dirty;
                            n4 = $composer.changed(focusSelected) ? 2048 : 1024;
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
                n2 = (($changed & 0x8000) == 0 ? $composer.changed((Object)downloadedLanguages) : $composer.changedInstance((Object)downloadedLanguages)) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onSelectLanguage) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            Object object;
            FocusRequester focusRequester;
            FocusRequester value$iv;
            int n6;
            Set cachedCodes;
            Set downloadedCodes;
            Iterable iterable;
            String currentCode;
            block38: {
                Object object2;
                void $this$cache$iv;
                Object object3;
                Object object4;
                Collection<String> destination$iv$iv;
                Set $this$cache$iv2;
                if ((n & 8) != 0) {
                    focusSelected = false;
                }
                if ((n & 0x10) != 0) {
                    downloadedLanguages = SetsKt.emptySet();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-869795938, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerLanguageOptions (LanguageSelectionDialog.kt:46)");
                }
                currentCode = LanguageMapper.toDbCode(currentLanguage);
                Composer composer = $composer;
                boolean invalid$iv232 = ($dirty & 0xE000) == 16384 || ($dirty & 0x8000) != 0 && $composer.changed((Object)downloadedLanguages);
                Object it$iv = $this$cache$iv2.rememberedValue();
                if (invalid$iv232 || it$iv == Composer.Companion.getEmpty()) {
                    String $this$mapTo$iv$iv;
                    void $this$map$iv;
                    iterable = downloadedLanguages;
                    void var19_22 = $this$map$iv;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    Iterator iterator = $this$mapTo$iv$iv.iterator();
                    while (iterator.hasNext()) {
                        void p0;
                        Object item$iv$iv = iterator.next();
                        $this$mapTo$iv$iv = (String)item$iv$iv;
                        object4 = destination$iv$iv;
                        object4.add(LanguageMapper.toDbCode((String)p0));
                    }
                    Set value$iv2 = CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
                    $this$cache$iv2.updateRememberedValue(value$iv2);
                    object3 = value$iv2;
                } else {
                    object3 = it$iv;
                }
                destination$iv$iv = (Set)object3;
                downloadedCodes = destination$iv$iv;
                Composer invalid$iv232 = $composer;
                boolean invalid$iv32 = ($dirty & 0x380) == 256 || ($dirty & 0x200) != 0 && $composer.changed(cachedLanguages2);
                Iterator<String> it$iv2 = $this$cache$iv.rememberedValue();
                if (invalid$iv32 || it$iv2 == Composer.Companion.getEmpty()) {
                    Collection $this$mapTo$iv$iv;
                    void $this$map$iv;
                    Iterable invalid$iv32 = cachedLanguages2;
                    destination$iv$iv = $this$map$iv;
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    for (Object item$iv$iv : $this$mapTo$iv$iv) {
                        void p0;
                        object4 = (String)item$iv$iv;
                        $this$mapTo$iv$iv = destination$iv$iv2;
                        $this$mapTo$iv$iv.add(LanguageMapper.toDbCode((String)p0));
                    }
                    Set value$iv3 = CollectionsKt.toSet((Iterable)((List)destination$iv$iv2));
                    $this$cache$iv.updateRememberedValue((Object)value$iv3);
                    object2 = value$iv3;
                } else {
                    object2 = it$iv2;
                }
                cachedCodes = $this$cache$iv2 = (Set)object2;
                List<String> $this$indexOfFirst$iv = languages;
                int index$iv = 0;
                it$iv2 = $this$indexOfFirst$iv.iterator();
                while (it$iv2.hasNext()) {
                    String iterator;
                    String it = iterator = it$iv2.next();
                    if (Intrinsics.areEqual((Object)LanguageMapper.toDbCode(it), (Object)currentCode)) {
                        n6 = index$iv;
                        break block38;
                    }
                    ++index$iv;
                }
                n6 = -1;
            }
            int initial = RangesKt.coerceAtLeast((int)n6, (int)0);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = new FocusRequester();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                focusRequester = value$iv;
            } else {
                focusRequester = value$iv;
            }
            $this$cache$iv = focusRequester;
            FocusRequester focus = $this$cache$iv;
            Boolean bl = focusSelected;
            Integer n7 = initial;
            Object object4 = !((Collection)languages).isEmpty();
            $this$cache$iv = $composer;
            boolean invalid$iv42 = ($dirty & 0x1C00) == 2048 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(languages));
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv42 || it$iv == Composer.Companion.getEmpty()) {
                Object item$iv$iv;
                it$iv = object4;
                Integer n8 = n7;
                Boolean invalid$iv42 = bl;
                item$iv$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(focusSelected, languages, focus, null){
                    private int label;
                    private /* synthetic */ boolean $focusSelected;
                    private /* synthetic */ List<String> $languages;
                    private /* synthetic */ FocusRequester $focus;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$focusSelected = var1_1;
                        this.$languages = var2_2;
                        this.$focus = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        if (this.$focusSelected && !((Collection)this.$languages).isEmpty()) {
                            FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)this.$focus, (int)0, (int)1, null);
                        }
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                bl = invalid$iv42;
                n7 = n8;
                object4 = it$iv;
                Object value$iv4 = item$iv$iv;
                $this$cache$iv.updateRememberedValue(value$iv4);
                object = value$iv4;
            } else {
                object = it$iv;
            }
            $this$cache$iv = (Function2)object;
            EffectsKt.LaunchedEffect((Object)bl, (Object)n7, (Object)object4, (Function2)$this$cache$iv, (Composer)$composer, (int)(0xE & $dirty >> 9));
            Iterable $this$forEachIndexed$iv = languages;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                Object object5;
                void $this$cache$iv3;
                Function0 code;
                if (($this$forEachIndexed$iv = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (String)item$iv;
                int index232 = $this$forEachIndexed$iv;
                String canonicalCode = LanguageMapper.toDbCode((String)code);
                AnimeLanguage animeLanguage = AnimeLanguage.Companion.fromCode(canonicalCode);
                if (animeLanguage == null) {
                    animeLanguage = AnimeLanguage.SUBTITULADO;
                }
                AnimeLanguage language = animeLanguage;
                boolean selected = Intrinsics.areEqual((Object)canonicalCode, (Object)currentCode);
                long l = language.getPrimaryColor-0d7_KjU();
                Object object6 = focusSelected && index232 == initial ? FocusRequesterModifierKt.focusRequester((Modifier)((Modifier)Modifier.Companion), (FocusRequester)focus) : (Modifier)Modifier.Companion;
                Boolean bl2 = selected;
                boolean bl3 = false;
                Composer index232 = $composer;
                boolean invalid$iv5 = ($dirty & 0x70000) == 131072 | $composer.changed((Object)code);
                Object it$iv3 = $this$cache$iv3.rememberedValue();
                if (invalid$iv5 || it$iv3 == Composer.Companion.getEmpty()) {
                    Boolean bl4 = bl2;
                    it$iv3 = object6;
                    long l2 = l;
                    code = () -> LanguageSelectionDialogKt.PlayerLanguageOptions$lambda$5$0$0(onSelectLanguage, (String)code);
                    l = l2;
                    object6 = it$iv3;
                    bl2 = bl4;
                    bl3 = false;
                    value$iv = code;
                    $this$cache$iv3.updateRememberedValue((Object)value$iv);
                    object5 = value$iv;
                } else {
                    object5 = it$iv3;
                }
                iterable = (Function0)object5;
                PlayerPanelStyleKt.PlayerPanelRow-ZPw9REg(l, object6, bl2, bl3, (Function0<Unit>)iterable, (Function3<? super RowScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1301090535, (boolean)true, (arg_0, arg_1, arg_2) -> LanguageSelectionDialogKt.PlayerLanguageOptions$lambda$5$1(language, downloadedCodes, canonicalCode, cachedCodes, selected, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 196608, 8);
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
            List<String> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageSelectionDialogKt.PlayerLanguageOptions$lambda$6(list, (String)var1_1, (Set)var2_2, (boolean)var3_3, downloadedLanguages, onSelectLanguage, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-176978058, startOffset=1276, endOffset=1446)
    private static final Unit LanguageSelectionDialog$lambda$0(List $availableLanguages, String $currentLanguage, Set $cachedLanguages, boolean $focusSelected, Set $downloadedLanguages, Function1 $onLanguageSelected, ColumnScope $this$PlayerSelectionCard, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$PlayerSelectionCard, (String)"$this$PlayerSelectionCard");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            void var3_3;
            void var2_2;
            void var1_1;
            List list;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-176978058, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog.<anonymous> (LanguageSelectionDialog.kt:32)");
            }
            LanguageSelectionDialogKt.PlayerLanguageOptions(list, (String)var1_1, (Set<String>)var2_2, (boolean)var3_3, $downloadedLanguages, (Function1<? super String, Unit>)$onLanguageSelected, $composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LanguageSelectionDialog$lambda$1(String $currentLanguage, List $availableLanguages, Set $cachedLanguages, Function1 $onLanguageSelected, Function0 $onDismiss, Modifier $modifier, boolean $focusSelected, Set $downloadedLanguages, int $$changed, int $$default, Composer $composer, int $force) {
        block33: {
            int n;
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            Function0 function0;
            Modifier modifier;
            boolean bl;
            Set set;
            Composer composer;
            int n2;
            int n3;
            block32: {
                int n4;
                int n5;
                block31: {
                    block30: {
                        block29: {
                            int n6;
                            int n7;
                            block28: {
                                block27: {
                                    block26: {
                                        int n8;
                                        int n9;
                                        block25: {
                                            block24: {
                                                n3 = $$default;
                                                n2 = RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1));
                                                composer = $composer;
                                                set = $downloadedLanguages;
                                                bl = $focusSelected;
                                                modifier = $modifier;
                                                function0 = $onDismiss;
                                                string2 = $currentLanguage;
                                                Intrinsics.checkNotNullParameter((Object)string2, (String)"currentLanguage");
                                                Intrinsics.checkNotNullParameter((Object)var1_1, (String)"availableLanguages");
                                                Intrinsics.checkNotNullParameter((Object)var2_2, (String)"cachedLanguages");
                                                Intrinsics.checkNotNullParameter((Object)var3_3, (String)"onLanguageSelected");
                                                Intrinsics.checkNotNullParameter((Object)function0, (String)"onDismiss");
                                                composer = composer.startRestartGroup(-889201318);
                                                n = n2;
                                                if ((n2 & 6) == 0) {
                                                    n |= composer.changed((Object)string2) ? 4 : 2;
                                                }
                                                if ((n2 & 0x30) == 0) {
                                                    n |= ((n2 & 0x40) == 0 ? composer.changed((Object)var1_1) : composer.changedInstance((Object)var1_1)) ? 32 : 16;
                                                }
                                                if ((n2 & 0x180) == 0) {
                                                    n |= ((n2 & 0x200) == 0 ? composer.changed((Object)var2_2) : composer.changedInstance((Object)var2_2)) ? 256 : 128;
                                                }
                                                if ((n2 & 0xC00) == 0) {
                                                    n |= composer.changedInstance((Object)var3_3) ? 2048 : 1024;
                                                }
                                                if ((n2 & 0x6000) == 0) {
                                                    n |= composer.changedInstance((Object)function0) ? 16384 : 8192;
                                                }
                                                if ((n3 & 0x20) == 0) break block24;
                                                n9 = n;
                                                n8 = 196608;
                                                break block25;
                                            }
                                            if ((n2 & 0x30000) != 0) break block26;
                                            n9 = n;
                                            n8 = composer.changed((Object)modifier) ? 131072 : 65536;
                                        }
                                        n = n9 | n8;
                                    }
                                    if ((n3 & 0x40) == 0) break block27;
                                    n7 = n;
                                    n6 = 0x180000;
                                    break block28;
                                }
                                if ((n2 & 0x180000) != 0) break block29;
                                n7 = n;
                                n6 = composer.changed(bl) ? 0x100000 : 524288;
                            }
                            n = n7 | n6;
                        }
                        if ((n3 & 0x80) == 0) break block30;
                        n5 = n;
                        n4 = 0xC00000;
                        break block31;
                    }
                    if ((n2 & 0xC00000) != 0) break block32;
                    n5 = n;
                    n4 = ((n2 & 0x1000000) == 0 ? composer.changed((Object)set) : composer.changedInstance((Object)set)) ? 0x800000 : 0x400000;
                }
                n = n5 | n4;
            }
            if (composer.shouldExecute((n & 0x492493) != 0x492492, n & 1)) {
                if ((n3 & 0x20) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((n3 & 0x40) != 0) {
                    bl = false;
                }
                if ((n3 & 0x80) != 0) {
                    set = SetsKt.emptySet();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-889201318, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.LanguageSelectionDialog (LanguageSelectionDialog.kt:30)");
                }
                ServerSelectionDialogKt.PlayerSelectionCard("Seleccionar Idioma", "Se conserva el punto donde vas", (Function0<Unit>)function0, modifier, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-176978058, (boolean)true, (arg_0, arg_1, arg_2) -> LanguageSelectionDialogKt.LanguageSelectionDialog$lambda$0((List)var1_1, string2, (Set)var2_2, bl, set, (Function1)var3_3, arg_0, arg_1, arg_2), (Composer)composer, (int)54)), composer, 0x6036 | 0x380 & n >> 6 | 0x1C00 & n >> 6);
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block33;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageSelectionDialogKt.LanguageSelectionDialog$lambda$1(string2, (List)var1_1, (Set)var2_2, (Function1)var3_3, function0, modifier, bl, set, n2, n3, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerLanguageOptions$lambda$5$0$0(Function1 $onSelectLanguage, String $code) {
        void var1_1;
        $onSelectLanguage.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1301090535, startOffset=2814, endOffset=3421)
    private static final Unit PlayerLanguageOptions$lambda$5$1(AnimeLanguage $language, Set $downloadedCodes, String $canonicalCode, Set $cachedCodes, boolean $selected, RowScope $this$PlayerPanelRow, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$PlayerPanelRow, (String)"$this$PlayerPanelRow");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$PlayerPanelRow) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var2_2;
            void var3_3;
            void var1_1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1301090535, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerLanguageOptions.<anonymous>.<anonymous> (LanguageSelectionDialog.kt:65)");
            }
            LanguageFlagIconKt.LanguageFlagIcon-mkeQTyY($language, null, Dp.constructor-impl((float)38.0f), Dp.constructor-impl((float)26.0f), Dp.constructor-impl((float)5.0f), $composer, 28032, 2);
            PlayerPanelStyleKt.PanelRowText($language.getDisplayName(), $language.getShortName(), RowScope.weight$default((RowScope)$this$PlayerPanelRow, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), $composer, 0, 0);
            if (var1_1.contains($canonicalCode)) {
                $composer.startReplaceGroup(-1291486550);
                PlayerPanelStyleKt.PanelBadge-RPmYEkk("Descargado", DownloadedLanguageGreen, $composer, 54);
                $composer.endReplaceGroup();
            } else if (var3_3.contains(var2_2)) {
                $composer.startReplaceGroup(-1291363604);
                IconKt.Icon-ww6aTOc((ImageVector)BoltKt.getBolt((Icons.Rounded)Icons.Rounded.INSTANCE), (String)"Idioma preparado", (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)19.0f)), (long)PlayerPanelStyleKt.getPlayerPanelGold(), (Composer)$composer, (int)432, (int)0);
                PlayerPanelStyleKt.PanelBadge-RPmYEkk("Listo", PlayerPanelStyleKt.getPlayerPanelGold(), $composer, 6);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1291195429);
                $composer.endReplaceGroup();
            }
            if ($selected) {
                AnimeLanguage animeLanguage;
                $composer.startReplaceGroup(512538770);
                PlayerPanelStyleKt.PanelBadge-RPmYEkk("En uso", animeLanguage.getPrimaryColor-0d7_KjU(), $composer, 6);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1291125989);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerLanguageOptions$lambda$6(List $languages, String $currentLanguage, Set $cachedLanguages, boolean $focusSelected, Set $downloadedLanguages, Function1 $onSelectLanguage, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        LanguageSelectionDialogKt.PlayerLanguageOptions($languages, (String)var1_1, (Set<String>)var2_2, (boolean)var3_3, $downloadedLanguages, (Function1<? super String, Unit>)$onSelectLanguage, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

