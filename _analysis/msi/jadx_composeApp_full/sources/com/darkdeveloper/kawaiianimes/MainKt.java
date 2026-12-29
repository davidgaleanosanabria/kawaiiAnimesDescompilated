package com.darkdeveloper.kawaiianimes;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.graphics.DesktopImageConverters_desktopKt;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.window.ApplicationScope;
import androidx.compose.ui.window.Application_desktopKt;
import androidx.compose.ui.window.FrameWindowScope;
import androidx.compose.ui.window.WindowPlacement;
import androidx.compose.ui.window.WindowPosition;
import androidx.compose.ui.window.WindowState;
import androidx.compose.ui.window.WindowState_desktopKt;
import androidx.compose.ui.window.Window_desktopKt;
import co.touchlab.kermit.LogWriter;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.MessageStringFormatter;
import co.touchlab.kermit.PlatformLogWriterKt;
import co.touchlab.kermit.Severity;
import coil3.ImageLoader;
import coil3.PlatformContext;
import coil3.SingletonImageLoader;
import com.darkdeveloper.kawaiianimes.data.local.DriverFactory;
import com.darkdeveloper.kawaiianimes.di.CoilSetupKt;
import com.darkdeveloper.kawaiianimes.di.SharedModulesKt;
import com.darkdeveloper.kawaiianimes.ui.branding.SeasonalBranding_desktopKt;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import com.darkdeveloper.kawaiianimes.utils.DesktopWindowHelper;
import io.github.vinceglb.filekit.FileKit;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Window;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.JWindow;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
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

/* JADX INFO: compiled from: Main.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/MainKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u001a\u0006\u0010\u0005\u001a\u00020\u0006\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"LocalWindowState", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/window/WindowState;", "getLocalWindowState", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "main", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nMain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Main.kt\ncom/darkdeveloper/kawaiianimes/MainKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 Module.kt\norg/koin/core/module/Module\n+ 4 Module.kt\norg/koin/core/module/ModuleKt\n+ 5 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,205:1\n15309#2,2:206\n4253#2,12:240\n16144#2,2:254\n105#3,6:208\n111#3,5:235\n214#4,6:214\n220#4:234\n150#5,14:220\n296#6,2:252\n1047#7,6:256\n1047#7,6:262\n*S KotlinDebug\n*F\n+ 1 Main.kt\ncom/darkdeveloper/kawaiianimes/MainKt\n*L\n74#1:206,2\n157#1:240,12\n164#1:254,2\n139#1:208,6\n139#1:235,5\n139#1:214,6\n139#1:234\n139#1:220,14\n158#1:252,2\n148#1:256,6\n154#1:262,6\n*E\n"})
public final class MainKt {
    private static final ProvidableCompositionLocal<WindowState> LocalWindowState = CompositionLocalKt.staticCompositionLocalOf(MainKt::LocalWindowState$lambda$0);

    public static final ProvidableCompositionLocal<WindowState> getLocalWindowState() {
        return LocalWindowState;
    }

    private static final WindowState LocalWindowState$lambda$0() {
        throw new IllegalStateException("No WindowState provided — must be provided in Main.kt".toString());
    }

    private static final void main$lambda$0(Thread.UncaughtExceptionHandler $previousHandler, Thread thread, Throwable throwable) {
        boolean z;
        if (throwable instanceof ArrayIndexOutOfBoundsException) {
            Object[] stackTrace = ((ArrayIndexOutOfBoundsException) throwable).getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            Object[] $this$any$iv = stackTrace;
            int i = 0;
            int length = $this$any$iv.length;
            while (true) {
                if (i < length) {
                    String fileName = ((StackTraceElement) $this$any$iv[i]).getFileName();
                    boolean z2 = fileName != null && StringsKt.contains$default(fileName, "SwingPanel", false, 2, (Object) null);
                    if (z2) {
                        z = true;
                        break;
                    }
                    i++;
                } else {
                    z = false;
                    break;
                }
            }
            if (z) {
                return;
            }
        }
        if ($previousHandler != null) {
            $previousHandler.uncaughtException(thread, throwable);
        }
    }

    private static final ImageLoader main$lambda$2(PlatformContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CoilSetupKt.createKawaiiImageLoader(context);
    }

    private static final Unit main$lambda$3(KoinApplication $this$startKoin) {
        Intrinsics.checkNotNullParameter($this$startKoin, "$this$startKoin");
        $this$startKoin.modules(CollectionsKt.plus(SharedModulesKt.getSharedModules(), ModuleDSLKt.module$default(false, MainKt::main$lambda$3$0, 1, (Object) null)));
        return Unit.INSTANCE;
    }

    private static final DriverFactory main$lambda$3$0$0(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DriverFactory();
    }

    private static final Unit main$lambda$3$0(Module $this$module) {
        Intrinsics.checkNotNullParameter($this$module, "$this$module");
        Function2 definition$iv$iv = MainKt::main$lambda$3$0$0;
        Qualifier scopeQualifier$iv$iv = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv, Reflection.getOrCreateKotlinClass(DriverFactory.class), (Qualifier) null, definition$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory = new SingleInstanceFactory(def$iv$iv);
        $this$module.indexPrimaryType(singleInstanceFactory);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition($this$module, singleInstanceFactory);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 919646976, startOffset = 6104, endOffset = 8546)
    @Composable
    private static final Unit main$lambda$4(JWindow $splash, boolean $showChristmasTheme, ApplicationScope $this$application, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$application, "$this$application");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$application) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(919646976, $dirty, -1, "com.darkdeveloper.kawaiianimes.main.<anonymous> (Main.kt:144)");
            }
            WindowState windowState = WindowState_desktopKt.rememberWindowState-Y_qrr4g((WindowPlacement) null, false, (WindowPosition) null, 0L, $composer, 0, 15);
            Unit unit = Unit.INSTANCE;
            boolean invalid$iv = $composer.changedInstance($splash);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new MainKt$main$4$1$1($splash, null);
                unit = unit;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            EffectsKt.LaunchedEffect(unit, (Function2) obj, $composer, 6);
            BufferedImage bufferedImage = ImageIO.read(Thread.currentThread().getContextClassLoader().getResourceAsStream("icon.png"));
            Intrinsics.checkNotNullExpressionValue(bufferedImage, "read(...)");
            Painter bitmapPainter = new BitmapPainter(DesktopImageConverters_desktopKt.toComposeImageBitmap(bufferedImage), 0L, 0L, 6, (DefaultConstructorMarker) null);
            boolean invalid$iv2 = ($dirty & 14) == 4;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = () -> {
                    return main$lambda$4$1$0(r0);
                };
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Window_desktopKt.Window((Function0) obj2, windowState, false, "KawaiiAnimes", bitmapPainter, false, false, false, false, false, false, (Function1) null, (Function1) null, ComposableLambdaKt.rememberComposableLambda(-1069948178, true, (v2, v3, v4) -> {
                return main$lambda$4$2(r15, r16, v2, v3, v4);
            }, $composer, 54), $composer, 3072 | (BitmapPainter.$stable << 12), 3072, 8164);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit main$lambda$4$1$0(ApplicationScope $this_application) {
        Object obj;
        try {
            Window[] windows = Window.getWindows();
            Intrinsics.checkNotNullExpressionValue(windows, "getWindows(...)");
            Window[] windowArr = windows;
            Collection destination$iv$iv = new ArrayList();
            for (Window window : windowArr) {
                if (window instanceof Frame) {
                    destination$iv$iv.add(window);
                }
            }
            Iterator it = ((List) destination$iv$iv).iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    if (Intrinsics.areEqual(((Frame) element$iv).getTitle(), "KawaiiAnimes")) {
                        obj = element$iv;
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            Window window2 = (Frame) obj;
            if (window2 != null) {
                DesktopWindowHelper.INSTANCE.toggleBorderlessFullscreen(window2, false);
            }
            Object[] windows2 = Window.getWindows();
            Intrinsics.checkNotNullExpressionValue(windows2, "getWindows(...)");
            Object[] $this$forEach$iv = windows2;
            for (Object obj2 : $this$forEach$iv) {
                Window w = (Window) obj2;
                if (!Intrinsics.areEqual(w, window2)) {
                    w.setVisible(false);
                    w.dispose();
                }
            }
        } catch (Exception unused) {
        }
        $this_application.exitApplication();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1069948178, startOffset = 7532, endOffset = 8540)
    @Composable
    private static final Unit main$lambda$4$2(WindowState $windowState, boolean $showChristmasTheme, final FrameWindowScope $this$Window, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Window, "$this$Window");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$Window) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1069948178, $dirty, -1, "com.darkdeveloper.kawaiianimes.main.<anonymous>.<anonymous> (Main.kt:186)");
            }
            $this$Window.getWindow().addWindowListener(new WindowAdapter() { // from class: com.darkdeveloper.kawaiianimes.MainKt$main$4$3$1
                public final void windowOpened(WindowEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    DesktopWindowHelper.INSTANCE.applyDarkTitleBar((Window) $this$Window.getWindow());
                    $this$Window.getWindow().setBackground(Color.BLACK);
                    $this$Window.getWindow().getContentPane().setBackground(Color.BLACK);
                    $this$Window.getWindow().removeWindowListener((WindowListener) this);
                }
            });
            CompositionLocalKt.CompositionLocalProvider(LocalWindowState.provides($windowState), ComposableLambdaKt.rememberComposableLambda(1648436782, true, (v1, v2) -> {
                return main$lambda$4$2$0(r3, v1, v2);
            }, $composer, 54), $composer, 48);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1648436782, startOffset = 8455, endOffset = 8530)
    @Composable
    private static final Unit main$lambda$4$2$0(boolean $showChristmasTheme, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1648436782, $changed, -1, "com.darkdeveloper.kawaiianimes.main.<anonymous>.<anonymous>.<anonymous> (Main.kt:199)");
            }
            AppKt.App(null, null, null, $showChristmasTheme, false, false, $composer, 0, 55);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void main(String[] args) {
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        if (DesktopPlatform.isWindows()) {
            System.setProperty("compose.swing.render.on.graphics", "true");
        }
        System.setProperty("apple.awt.application.appearance", "NSAppearanceNameDarkAqua");
        DesktopPlatform desktopPlatform2 = DesktopPlatform.INSTANCE;
        if (DesktopPlatform.isMacOS()) {
            System.setProperty("compose.interop.blending", "true");
        }
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler((v1, v2) -> {
            main$lambda$0(r0, v1, v2);
        });
        JWindow jWindow = new JWindow();
        jWindow.setBackground(new Color(0, 0, 0, 0));
        try {
            URL resource = Thread.currentThread().getContextClassLoader().getResource("icon.png");
            if (resource != null) {
                final BufferedImage bufferedImage = ImageIO.read(resource);
                jWindow.setContentPane(new JPanel() { // from class: com.darkdeveloper.kawaiianimes.MainKt$main$splash$1$1
                    {
                        setOpaque(false);
                    }

                    protected final void paintComponent(Graphics g) {
                        Intrinsics.checkNotNullParameter(g, "g");
                        super.paintComponent(g);
                        int x = (getWidth() - 200) / 2;
                        int y = (getHeight() - 200) / 2;
                        g.drawImage(bufferedImage, x, y, 200, 200, (ImageObserver) null);
                        g.setColor(Color.WHITE);
                        g.setFont(new Font("SansSerif", 1, 14));
                        FontMetrics metrics = g.getFontMetrics(g.getFont());
                        int tx = (getWidth() - metrics.stringWidth("Cargando...")) / 2;
                        int ty = y + 200 + 30;
                        g.drawString("Cargando...", tx, ty);
                    }
                });
                jWindow.setSize(400, 400);
                jWindow.setLocationRelativeTo((Component) null);
                jWindow.setAlwaysOnTop(true);
                jWindow.setVisible(true);
            }
        } catch (Exception unused) {
        }
        boolean zAreEqual = Intrinsics.areEqual(System.getProperty("kawaii.env"), "dev");
        LogWriter logWriterPlatformLogWriter$default$636d0829 = PlatformLogWriterKt.platformLogWriter$default$636d0829((MessageStringFormatter) null, 1);
        Logger.Companion companion = Logger.Companion;
        LogWriter[] logWriterArr = new LogWriter[1];
        logWriterArr[0] = zAreEqual ? logWriterPlatformLogWriter$default$636d0829 : new SanitizingLogWriter(logWriterPlatformLogWriter$default$636d0829);
        companion.setLogWriters(logWriterArr);
        Logger.Companion companion2 = Logger.Companion;
        Severity severity = zAreEqual ? Severity.Debug : Severity.Warn;
        Intrinsics.checkNotNullParameter(severity, "severity");
        companion2.getMutableConfig().setMinSeverity(severity);
        boolean zIsChristmasSeasonNow = SeasonalBranding_desktopKt.isChristmasSeasonNow();
        SingletonImageLoader.setSafe(MainKt::main$lambda$2);
        FileKit.INSTANCE.init("KawaiiAnimes");
        DefaultContextExtKt.startKoin(MainKt::main$lambda$3);
        Application_desktopKt.application$default(false, ComposableLambdaKt.composableLambdaInstance(919646976, true, (v2, v3, v4) -> {
            return main$lambda$4(r3, r4, v2, v3, v4);
        }), 1, (Object) null);
    }
}
