/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.ProvidableCompositionLocal
 *  androidx.compose.runtime.ProvidedValue
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.graphics.DesktopImageConverters_desktopKt
 *  androidx.compose.ui.graphics.painter.BitmapPainter
 *  androidx.compose.ui.graphics.painter.Painter
 *  androidx.compose.ui.window.ApplicationScope
 *  androidx.compose.ui.window.Application_desktopKt
 *  androidx.compose.ui.window.FrameWindowScope
 *  androidx.compose.ui.window.WindowState
 *  androidx.compose.ui.window.WindowState_desktopKt
 *  androidx.compose.ui.window.Window_desktopKt
 *  co.touchlab.kermit.LogWriter
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Logger$Companion
 *  co.touchlab.kermit.PlatformLogWriterKt
 *  co.touchlab.kermit.Severity
 *  coil3.ImageLoader
 *  coil3.PlatformContext
 *  coil3.SingletonImageLoader
 *  io.github.vinceglb.filekit.FileKit
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.koin.core.KoinApplication
 *  org.koin.core.context.DefaultContextExtKt
 *  org.koin.core.definition.BeanDefinition
 *  org.koin.core.definition.Kind
 *  org.koin.core.definition.KoinDefinition
 *  org.koin.core.instance.InstanceFactory
 *  org.koin.core.instance.SingleInstanceFactory
 *  org.koin.core.module.Module
 *  org.koin.core.parameter.ParametersHolder
 *  org.koin.core.qualifier.Qualifier
 *  org.koin.core.registry.ScopeRegistry
 *  org.koin.core.scope.Scope
 *  org.koin.dsl.ModuleDSLKt
 */
package com.darkdeveloper.kawaiianimes;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.graphics.DesktopImageConverters_desktopKt;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.window.ApplicationScope;
import androidx.compose.ui.window.Application_desktopKt;
import androidx.compose.ui.window.FrameWindowScope;
import androidx.compose.ui.window.WindowState;
import androidx.compose.ui.window.WindowState_desktopKt;
import androidx.compose.ui.window.Window_desktopKt;
import co.touchlab.kermit.LogWriter;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.PlatformLogWriterKt;
import co.touchlab.kermit.Severity;
import coil3.ImageLoader;
import coil3.PlatformContext;
import coil3.SingletonImageLoader;
import com.darkdeveloper.kawaiianimes.AppKt;
import com.darkdeveloper.kawaiianimes.SanitizingLogWriter;
import com.darkdeveloper.kawaiianimes.data.local.DriverFactory;
import com.darkdeveloper.kawaiianimes.di.CoilSetupKt;
import com.darkdeveloper.kawaiianimes.di.SharedModulesKt;
import com.darkdeveloper.kawaiianimes.ui.branding.SeasonalBranding_desktopKt;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import com.darkdeveloper.kawaiianimes.utils.DesktopWindowHelper;
import io.github.vinceglb.filekit.FileKit;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Window;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.JWindow;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.core.KoinApplication;
import org.koin.core.context.DefaultContextExtKt;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u001a\u0006\u0010\u0005\u001a\u00020\u0006\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0007"}, d2={"LocalWindowState", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/window/WindowState;", "getLocalWindowState", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "main", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nMain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Main.kt\ncom/darkdeveloper/kawaiianimes/MainKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 Module.kt\norg/koin/core/module/Module\n+ 4 Module.kt\norg/koin/core/module/ModuleKt\n+ 5 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,205:1\n15309#2,2:206\n4253#2,12:240\n16144#2,2:254\n105#3,6:208\n111#3,5:235\n214#4,6:214\n220#4:234\n150#5,14:220\n296#6,2:252\n1047#7,6:256\n1047#7,6:262\n*S KotlinDebug\n*F\n+ 1 Main.kt\ncom/darkdeveloper/kawaiianimes/MainKt\n*L\n74#1:206,2\n157#1:240,12\n164#1:254,2\n139#1:208,6\n139#1:235,5\n139#1:214,6\n139#1:234\n139#1:220,14\n158#1:252,2\n148#1:256,6\n154#1:262,6\n*E\n"})
public final class MainKt {
    private static final ProvidableCompositionLocal<WindowState> LocalWindowState = CompositionLocalKt.staticCompositionLocalOf(MainKt::LocalWindowState$lambda$0);

    public static final ProvidableCompositionLocal<WindowState> getLocalWindowState() {
        return LocalWindowState;
    }

    public static /* synthetic */ void main(String[] args) {
        Object object;
        if (DesktopPlatform.INSTANCE.isWindows()) {
            System.setProperty("compose.swing.render.on.graphics", "true");
        }
        System.setProperty("apple.awt.application.appearance", "NSAppearanceNameDarkAqua");
        if (DesktopPlatform.INSTANCE.isMacOS()) {
            System.setProperty("compose.interop.blending", "true");
        }
        Object object2 = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler((arg_0, arg_1) -> MainKt.main$lambda$0((Thread.UncaughtExceptionHandler)object2, arg_0, arg_1));
        JWindow jWindow = new JWindow();
        object2 = jWindow;
        jWindow.setBackground(new Color(0, 0, 0, 0));
        try {
            object = Thread.currentThread().getContextClassLoader().getResource("icon.png");
            if (object != null) {
                object = ImageIO.read((URL)object);
                ((JWindow)object2).setContentPane(new JPanel((BufferedImage)object){
                    private /* synthetic */ BufferedImage $img;
                    {
                        void var1_1;
                        this.$img = var1_1;
                        this.setOpaque(false);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    protected final void paintComponent(Graphics g) {
                        void var3_5;
                        void var2_4;
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)g, (String)"g");
                        super.paintComponent(g);
                        int x = (this.getWidth() - 200) / 2;
                        int y = (this.getHeight() - 200) / 2;
                        g.drawImage(this.$img, x, y, 200, 200, null);
                        g.setColor(Color.WHITE);
                        g.setFont(new Font("SansSerif", 1, 14));
                        Graphics graphics = g;
                        FontMetrics metrics = graphics.getFontMetrics(graphics.getFont());
                        String text = "Cargando...";
                        int tx = (this.getWidth() - metrics.stringWidth(text)) / 2;
                        int ty = y + 200 + 30;
                        var1_1.drawString(text, (int)var2_4, (int)var3_5);
                    }
                });
                ((Window)object2).setSize(400, 400);
                ((Window)object2).setLocationRelativeTo(null);
                ((Window)object2).setAlwaysOnTop(true);
                ((Window)object2).setVisible(true);
            }
        }
        catch (Exception exception) {}
        object2 = jWindow;
        boolean bl = Intrinsics.areEqual((Object)System.getProperty("kawaii.env"), (Object)"dev");
        object = PlatformLogWriterKt.platformLogWriter$default$636d0829(null, (int)1);
        LogWriter[] logWriterArray = new LogWriter[1];
        LogWriter[] logWriterArray2 = logWriterArray;
        logWriterArray[0] = bl ? object : (LogWriter)new SanitizingLogWriter((LogWriter)object);
        Logger.Companion.setLogWriters(logWriterArray2);
        object = bl ? Severity.Debug : Severity.Warn;
        Logger.Companion companion = Logger.Companion;
        Intrinsics.checkNotNullParameter((Object)object, (String)"severity");
        companion.getMutableConfig().setMinSeverity((Severity)object);
        boolean bl2 = SeasonalBranding_desktopKt.isChristmasSeasonNow();
        SingletonImageLoader.setSafe(MainKt::main$lambda$2);
        FileKit.INSTANCE.init("KawaiiAnimes");
        DefaultContextExtKt.startKoin(MainKt::main$lambda$3);
        Application_desktopKt.application$default((boolean)false, (Function3)((Function3)ComposableLambdaKt.composableLambdaInstance((int)919646976, (boolean)true, (arg_0, arg_1, arg_2) -> MainKt.main$lambda$4((JWindow)object2, bl2, arg_0, arg_1, arg_2))), (int)1, null);
    }

    private static final WindowState LocalWindowState$lambda$0() {
        throw new IllegalStateException("No WindowState provided \u2014 must be provided in Main.kt".toString());
    }

    /*
     * WARNING - void declaration
     */
    private static final void main$lambda$0(Thread.UncaughtExceptionHandler $previousHandler, Thread thread, Throwable throwable) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        if (throwable instanceof ArrayIndexOutOfBoundsException) {
            boolean bl;
            block4: {
                StackTraceElement[] stackTraceElementArray = ((ArrayIndexOutOfBoundsException)throwable).getStackTrace();
                Intrinsics.checkNotNullExpressionValue((Object)stackTraceElementArray, (String)"getStackTrace(...)");
                for (Object object : (Object[])stackTraceElementArray) {
                    object = (StackTraceElement)object;
                    String string2 = ((StackTraceElement)object).getFileName();
                    boolean bl2 = string2 != null ? StringsKt.contains$default((CharSequence)string2, (CharSequence)"SwingPanel", (boolean)false, (int)2, null) : false;
                    if (!bl2) continue;
                    bl = true;
                    break block4;
                }
                bl = false;
            }
            if (bl) {
                return;
            }
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = uncaughtExceptionHandler;
        if (uncaughtExceptionHandler2 != null) {
            void var2_2;
            void var1_1;
            uncaughtExceptionHandler2.uncaughtException((Thread)var1_1, (Throwable)var2_2);
            return;
        }
    }

    private static final ImageLoader main$lambda$2(PlatformContext context) {
        PlatformContext platformContext;
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        return CoilSetupKt.createKawaiiImageLoader(platformContext);
    }

    /*
     * WARNING - void declaration
     */
    private static final DriverFactory main$lambda$3$0$0(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new DriverFactory();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit main$lambda$3$0(Module $this$module) {
        void var1_1;
        Module module;
        Module $this$iv;
        void definition$iv$iv$iv;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$module, (String)"$this$module");
        Function2 definition$iv$iv = MainKt::main$lambda$3$0$0;
        Qualifier scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition((Qualifier)var2_2, Reflection.getOrCreateKotlinClass(DriverFactory.class), null, (Function2)definition$iv$iv$iv, kind, secondaryTypes$iv$iv$iv, null, 64, null);
        SingleInstanceFactory factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition(module, (InstanceFactory)var1_1);
        return Unit.INSTANCE;
    }

    private static final Unit main$lambda$3(KoinApplication $this$startKoin) {
        KoinApplication koinApplication;
        Intrinsics.checkNotNullParameter((Object)$this$startKoin, (String)"$this$startKoin");
        koinApplication.modules(CollectionsKt.plus((Collection)SharedModulesKt.getSharedModules(), (Object)ModuleDSLKt.module$default((boolean)false, MainKt::main$lambda$3$0, (int)1, null)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit main$lambda$4$1$0(ApplicationScope $this_application) {
        ApplicationScope applicationScope;
        try {
            Object v1;
            block6: {
                Iterable element$iv$iv2;
                void $this$filterIsInstanceTo$iv$iv;
                Window[] windowArray = Window.getWindows();
                Intrinsics.checkNotNullExpressionValue((Object)windowArray, (String)"getWindows(...)");
                Object[] objectArray = windowArray;
                Object[] objectArray2 = objectArray;
                Collection destination$iv$iv = new ArrayList();
                for (Iterable element$iv$iv2 : $this$filterIsInstanceTo$iv$iv) {
                    if (!(element$iv$iv2 instanceof Frame)) continue;
                    destination$iv$iv.add(element$iv$iv2);
                }
                element$iv$iv2 = (List)destination$iv$iv;
                for (Object element$iv : element$iv$iv2) {
                    Frame frame = (Frame)element$iv;
                    if (!Intrinsics.areEqual((Object)frame.getTitle(), (Object)"KawaiiAnimes")) continue;
                    v1 = element$iv;
                    break block6;
                }
                v1 = null;
            }
            Frame mainWin = v1;
            if (mainWin != null) {
                DesktopWindowHelper.INSTANCE.toggleBorderlessFullscreen(mainWin, false);
            }
            Window[] windowArray = Window.getWindows();
            Intrinsics.checkNotNullExpressionValue((Object)windowArray, (String)"getWindows(...)");
            for (Object object : (Object[])windowArray) {
                Window w = (Window)object;
                if (Intrinsics.areEqual((Object)w, (Object)mainWin)) continue;
                w.setVisible(false);
                w.dispose();
            }
        }
        catch (Exception exception) {}
        applicationScope.exitApplication();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1648436782, startOffset=8455, endOffset=8530)
    private static final Unit main$lambda$4$2$0(boolean $showChristmasTheme, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)1648436782, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.main.<anonymous>.<anonymous>.<anonymous> (Main.kt:199)");
            }
            AppKt.App(null, null, null, bl, false, false, $composer, 0, 55);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1069948178, startOffset=7532, endOffset=8540)
    private static final Unit main$lambda$4$2(WindowState $windowState, boolean $showChristmasTheme, FrameWindowScope $this$Window, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Window, (String)"$this$Window");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$Window) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var1_1;
            WindowState windowState;
            void var2_2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1069948178, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.main.<anonymous>.<anonymous> (Main.kt:186)");
            }
            $this$Window.getWindow().addWindowListener((WindowListener)new WindowAdapter((FrameWindowScope)var2_2){
                private /* synthetic */ FrameWindowScope $this_Window;
                {
                    void var1_1;
                    this.$this_Window = var1_1;
                }

                public final void windowOpened(WindowEvent e) {
                    Intrinsics.checkNotNullParameter((Object)e, (String)"e");
                    DesktopWindowHelper.INSTANCE.applyDarkTitleBar((Window)this.$this_Window.getWindow());
                    this.$this_Window.getWindow().setBackground(Color.BLACK);
                    this.$this_Window.getWindow().getContentPane().setBackground(Color.BLACK);
                    this.$this_Window.getWindow().removeWindowListener((WindowListener)this);
                }
            });
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue)LocalWindowState.provides((Object)windowState), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1648436782, (boolean)true, (arg_0, arg_1) -> MainKt.main$lambda$4$2$0((boolean)var1_1, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)48);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_3;
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=919646976, startOffset=6104, endOffset=8546)
    private static final Unit main$lambda$4(JWindow $splash, boolean $showChristmasTheme, ApplicationScope $this$application, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$application, (String)"$this$application");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$application) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void var1_1;
            Object object;
            void $this$cache$iv;
            Object object2;
            JWindow jWindow;
            void $this$cache$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)919646976, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.main.<anonymous> (Main.kt:144)");
            }
            WindowState windowState = WindowState_desktopKt.rememberWindowState-Y_qrr4g(null, (boolean)false, null, (long)0L, (Composer)$composer, (int)0, (int)15);
            Unit unit = Unit.INSTANCE;
            Composer composer = $composer;
            boolean invalid$iv22 = $composer.changedInstance((Object)$splash);
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                unit = invalid$iv22 = unit;
                JWindow value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($splash, null){
                    private int label;
                    private /* synthetic */ JWindow $splash;
                    {
                        void var2_2;
                        void var1_1;
                        this.$splash = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.$splash.setVisible(false);
                        this.$splash.dispose();
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }
                };
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = jWindow;
            } else {
                object2 = it$iv;
            }
            jWindow = (Function2)object2;
            EffectsKt.LaunchedEffect((Object)unit, (Function2)jWindow, (Composer)$composer, (int)6);
            BufferedImage bufferedImage = ImageIO.read(Thread.currentThread().getContextClassLoader().getResourceAsStream("icon.png"));
            Intrinsics.checkNotNullExpressionValue((Object)bufferedImage, (String)"read(...)");
            jWindow = new BitmapPainter(DesktopImageConverters_desktopKt.toComposeImageBitmap((BufferedImage)bufferedImage), 0L, 0L, 6, null);
            Composer invalid$iv22 = $composer;
            boolean invalid$iv = ($dirty & 0xE) == 4;
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                void var2_2;
                Function0 value$iv = () -> MainKt.main$lambda$4$1$0($this$application);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = var2_2;
            } else {
                object = it$iv2;
            }
            composer = (Function0)object;
            Window_desktopKt.Window((Function0)composer, (WindowState)windowState, (boolean)false, (String)"KawaiiAnimes", (Painter)((Painter)jWindow), (boolean)false, (boolean)false, (boolean)false, (boolean)false, (boolean)false, (boolean)false, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1069948178, (boolean)true, (arg_0, arg_1, arg_2) -> MainKt.main$lambda$4$2(windowState, (boolean)var1_1, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)(0xC00 | BitmapPainter.$stable << 12), (int)3072, (int)8164);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_3;
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}

