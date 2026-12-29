package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.ImageComposeScene;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerButton;
import androidx.compose.ui.input.pointer.PointerButtons;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerEvent_skikoKt;
import androidx.compose.ui.input.pointer.PointerKeyboardModifiers;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.unit.Density;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.skia.ColorAlphaType;
import org.jetbrains.skia.ColorType;
import org.jetbrains.skia.Image;
import org.jetbrains.skia.ImageInfo;
import org.jetbrains.skia.Pixmap;

/* JADX INFO: compiled from: LinuxMpvComposeOverlay.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayController.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u001d\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001f\u001a\u00020 J6\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u00172\u0011\u0010\"\u001a\r\u0012\u0004\u0012\u00020 0#¢\u0006\u0002\b$H\u0007b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0002\u0010%J\u001f\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\b\u00100\u001a\u00020 H\u0002J\b\u00101\u001a\u00020 H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001e¨\u00062"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayController;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "platformPlayer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;", "inputComponent", "Ljava/awt/Component;", "width", "", "height", "density", "Landroidx/compose/ui/unit/Density;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;Ljava/awt/Component;IILandroidx/compose/ui/unit/Density;)V", "scene", "Landroidx/compose/ui/ImageComposeScene;", "imageInfo", "Lorg/jetbrains/skia/ImageInfo;", "overlayMemory", "Lcom/sun/jna/Memory;", "renderRequested", "Ljava/util/concurrent/atomic/AtomicBoolean;", "keepOverlay", "", "overlayPublished", "closed", "frameTimer", "Ljavax/swing/Timer;", "pointerListener", "com/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayController$pointerListener$1", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayController$pointerListener$1;", "start", "", "update", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[0[0]]", "dispatchPointer", "type", "Landroidx/compose/ui/input/pointer/PointerEventType;", "event", "Ljava/awt/event/MouseEvent;", "dispatchPointer-Ox4nMn8", "(ILjava/awt/event/MouseEvent;)V", "renderIfNeeded", "close", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nLinuxMpvComposeOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinuxMpvComposeOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayController\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,271:1\n30#2:272\n53#3,3:273\n*S KotlinDebug\n*F\n+ 1 LinuxMpvComposeOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayController\n*L\n181#1:272\n181#1:273,3\n*E\n"})
final class LinuxMpvComposeOverlayController implements AutoCloseable {
    private final PlatformPlayer platformPlayer;
    private final Component inputComponent;
    private final int width;
    private final int height;
    private final ImageComposeScene scene;
    private final ImageInfo imageInfo;
    private final Memory overlayMemory;
    private final AtomicBoolean renderRequested;
    private boolean keepOverlay;
    private boolean overlayPublished;
    private boolean closed;
    private final Timer frameTimer;
    private final LinuxMpvComposeOverlayController$pointerListener$1 pointerListener;

    /* JADX WARN: Type inference failed for: r1v15, types: [com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayController$pointerListener$1] */
    public LinuxMpvComposeOverlayController(PlatformPlayer platformPlayer, Component inputComponent, int width, int height, Density density) {
        Intrinsics.checkNotNullParameter(platformPlayer, "platformPlayer");
        Intrinsics.checkNotNullParameter(inputComponent, "inputComponent");
        Intrinsics.checkNotNullParameter(density, "density");
        this.platformPlayer = platformPlayer;
        this.inputComponent = inputComponent;
        this.width = width;
        this.height = height;
        this.scene = new ImageComposeScene(this.width, this.height, density, (CoroutineContext) null, (Function2) null, 24, (DefaultConstructorMarker) null);
        this.imageInfo = new ImageInfo(this.width, this.height, ColorType.BGRA_8888, ColorAlphaType.PREMUL);
        this.overlayMemory = new Memory((((long) this.width) * ((long) this.height)) << 2);
        this.renderRequested = new AtomicBoolean(true);
        Timer $this$frameTimer_u24lambda_u241 = new Timer(16, (v1) -> {
            frameTimer$lambda$0(r4, v1);
        });
        $this$frameTimer_u24lambda_u241.setRepeats(true);
        $this$frameTimer_u24lambda_u241.setCoalesce(true);
        this.frameTimer = $this$frameTimer_u24lambda_u241;
        this.pointerListener = new MouseAdapter() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayController$pointerListener$1
            public final void mousePressed(MouseEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                LinuxMpvComposeOverlayController.m1509access$dispatchPointerOx4nMn8(this.this$0, PointerEventType.Companion.getPress-7fucELk(), event);
            }

            public final void mouseReleased(MouseEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                LinuxMpvComposeOverlayController.m1509access$dispatchPointerOx4nMn8(this.this$0, PointerEventType.Companion.getRelease-7fucELk(), event);
            }

            public final void mouseDragged(MouseEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                LinuxMpvComposeOverlayController.m1509access$dispatchPointerOx4nMn8(this.this$0, PointerEventType.Companion.getMove-7fucELk(), event);
            }

            public final void mouseMoved(MouseEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.this$0.keepOverlay) {
                    LinuxMpvComposeOverlayController.m1509access$dispatchPointerOx4nMn8(this.this$0, PointerEventType.Companion.getMove-7fucELk(), event);
                }
            }

            public final void mouseEntered(MouseEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                LinuxMpvComposeOverlayController.m1509access$dispatchPointerOx4nMn8(this.this$0, PointerEventType.Companion.getEnter-7fucELk(), event);
            }

            public final void mouseExited(MouseEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                LinuxMpvComposeOverlayController.m1509access$dispatchPointerOx4nMn8(this.this$0, PointerEventType.Companion.getExit-7fucELk(), event);
            }

            /* JADX WARN: Failed to inline method: com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayKt.access$getComposeButtons(java.awt.event.MouseEvent):int */
            /* JADX WARN: Unknown register number '(r18v0 'event' java.awt.event.MouseEvent A[D('event' java.awt.event.MouseEvent)])' in method call: com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayKt.access$getComposeButtons(java.awt.event.MouseEvent):int */
            public final void mouseWheelMoved(MouseWheelEvent event) {
                long j;
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.this$0.closed) {
                    return;
                }
                ImageComposeScene imageComposeScene = this.this$0.scene;
                int i = PointerEventType.Companion.getScroll-7fucELk();
                float x$iv = event.getX();
                float y$iv = event.getY();
                long v1$iv$iv = Float.floatToRawIntBits(x$iv);
                long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                long j2 = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                if (event.isShiftDown()) {
                    long v1$iv$iv2 = Float.floatToRawIntBits((float) event.getPreciseWheelRotation());
                    long v2$iv$iv2 = Float.floatToRawIntBits(0.0f);
                    j = Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
                } else {
                    float val2$iv$iv = (float) event.getPreciseWheelRotation();
                    long v1$iv$iv3 = Float.floatToRawIntBits(0.0f);
                    long v2$iv$iv3 = Float.floatToRawIntBits(val2$iv$iv);
                    j = Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L));
                }
                MouseEvent mouseEvent = (MouseEvent) event;
                ImageComposeScene.sendPointerEvent-BGSDPeU$default(imageComposeScene, i, j2, j, event.getWhen(), PointerType.Companion.getMouse-T8wyACA(), PointerButtons.box-impl(LinuxMpvComposeOverlayKt.access$getComposeButtons((MouseEvent) event)), PointerKeyboardModifiers.box-impl(PointerEvent_skikoKt.PointerKeyboardModifiers$default(mouseEvent.isControlDown(), mouseEvent.isMetaDown(), mouseEvent.isAltDown(), mouseEvent.isShiftDown(), mouseEvent.isAltGraphDown(), false, false, false, false, false, 992, (Object) null)), event, (PointerButton) null, 256, (Object) null);
                this.this$0.renderRequested.set(true);
            }
        };
    }

    public final void start() {
        if (!SwingUtilities.isEventDispatchThread()) {
            throw new IllegalStateException("ImageComposeScene debe iniciarse en el EDT de Compose Desktop".toString());
        }
        this.inputComponent.addMouseListener(this.pointerListener);
        this.inputComponent.addMouseMotionListener(this.pointerListener);
        this.inputComponent.addMouseWheelListener(this.pointerListener);
        this.frameTimer.start();
    }

    @ComposableInferredTarget(scheme = "[0[0]]")
    public final void update(boolean keepOverlay, Function2<? super Composer, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (this.closed) {
            return;
        }
        this.keepOverlay = keepOverlay;
        this.scene.setContent(content);
        this.renderRequested.set(true);
    }

    /* JADX INFO: renamed from: dispatchPointer-Ox4nMn8, reason: not valid java name */
    private final void m1508dispatchPointerOx4nMn8(int type, MouseEvent event) {
        if (this.closed) {
            return;
        }
        ImageComposeScene imageComposeScene = this.scene;
        float x$iv = event.getX();
        float y$iv = event.getY();
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        ImageComposeScene.sendPointerEvent-BGSDPeU$default(imageComposeScene, type, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 0L, event.getWhen(), PointerType.Companion.getMouse-T8wyACA(), PointerButtons.box-impl(PointerEvent_skikoKt.PointerButtons$default((event.getModifiersEx() & 1024) != 0 || (event.getID() == 501 && event.getButton() == 1), (event.getModifiersEx() & 4096) != 0 || (event.getID() == 501 && event.getButton() == 3), (event.getModifiersEx() & 2048) != 0 || (event.getID() == 501 && event.getButton() == 2), false, false, 24, (Object) null)), PointerKeyboardModifiers.box-impl(PointerEvent_skikoKt.PointerKeyboardModifiers$default(event.isControlDown(), event.isMetaDown(), event.isAltDown(), event.isShiftDown(), event.isAltGraphDown(), false, false, false, false, false, 992, (Object) null)), event, LinuxMpvComposeOverlayKt.access$getComposeChangedButton(event), 4, (Object) null);
        this.renderRequested.set(true);
    }

    private final void renderIfNeeded() {
        if (this.closed) {
            return;
        }
        if (this.renderRequested.getAndSet(false) || this.scene.hasInvalidations()) {
            Image image = this.scene.render(System.nanoTime());
            try {
                if (this.keepOverlay || this.overlayPublished) {
                    Pixmap pixmap = image.peekPixels();
                    if (pixmap == null) {
                        throw new IllegalStateException("Skia no expuso los píxeles raster del overlay Compose".toString());
                    }
                    try {
                        if (!pixmap.readPixels(this.imageInfo, Pointer.nativeValue(this.overlayMemory), this.width << 2)) {
                            throw new IllegalStateException(("Skia no convirtió " + image.getWidth() + "x" + image.getHeight() + " " + image.getColorType() + "/" + image.getAlphaType() + " a BGRA premultiplicado").toString());
                        }
                        pixmap.close();
                        this.overlayPublished = this.platformPlayer.updateLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp(this.overlayMemory, this.width, this.height);
                    } catch (Throwable th) {
                        pixmap.close();
                        throw th;
                    }
                }
                image.close();
                if (this.scene.hasInvalidations()) {
                    this.renderRequested.set(true);
                } else if (!this.keepOverlay && this.overlayPublished) {
                    this.platformPlayer.clearLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp();
                    this.overlayPublished = false;
                }
            } catch (Throwable th2) {
                image.close();
                throw th2;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.frameTimer.stop();
        this.inputComponent.removeMouseListener(this.pointerListener);
        this.inputComponent.removeMouseMotionListener(this.pointerListener);
        this.inputComponent.removeMouseWheelListener(this.pointerListener);
        if (this.overlayPublished) {
            this.platformPlayer.clearLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp();
        }
        this.overlayPublished = false;
        this.overlayMemory.close();
        this.scene.close();
    }

    private static final void frameTimer$lambda$0(LinuxMpvComposeOverlayController this$0, ActionEvent it) {
        if (this$0.closed) {
            return;
        }
        if (this$0.renderRequested.getAndSet(false) || this$0.scene.hasInvalidations()) {
            Image imageRender = this$0.scene.render(System.nanoTime());
            try {
                if (this$0.keepOverlay || this$0.overlayPublished) {
                    Pixmap pixmapPeekPixels = imageRender.peekPixels();
                    if (pixmapPeekPixels == null) {
                        throw new IllegalStateException("Skia no expuso los píxeles raster del overlay Compose".toString());
                    }
                    try {
                        if (!pixmapPeekPixels.readPixels(this$0.imageInfo, Pointer.nativeValue(this$0.overlayMemory), this$0.width << 2)) {
                            throw new IllegalStateException(("Skia no convirtió " + imageRender.getWidth() + "x" + imageRender.getHeight() + " " + imageRender.getColorType() + "/" + imageRender.getAlphaType() + " a BGRA premultiplicado").toString());
                        }
                        pixmapPeekPixels.close();
                        this$0.overlayPublished = this$0.platformPlayer.updateLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp(this$0.overlayMemory, this$0.width, this$0.height);
                    } catch (Throwable th) {
                        pixmapPeekPixels.close();
                        throw th;
                    }
                }
                imageRender.close();
                if (this$0.scene.hasInvalidations()) {
                    this$0.renderRequested.set(true);
                } else {
                    if (this$0.keepOverlay || !this$0.overlayPublished) {
                        return;
                    }
                    this$0.platformPlayer.clearLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp();
                    this$0.overlayPublished = false;
                }
            } catch (Throwable th2) {
                imageRender.close();
                throw th2;
            }
        }
    }

    /* JADX WARN: Failed to inline method: com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayKt.access$getComposeButtons(java.awt.event.MouseEvent):int */
    /* JADX WARN: Unknown register number '(r18v0 'event' java.awt.event.MouseEvent A[D('event' java.awt.event.MouseEvent)])' in method call: com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayKt.access$getComposeButtons(java.awt.event.MouseEvent):int */
    /* JADX INFO: renamed from: access$dispatchPointer-Ox4nMn8, reason: not valid java name */
    public static final /* synthetic */ void m1509access$dispatchPointerOx4nMn8(LinuxMpvComposeOverlayController $this, int type, MouseEvent event) {
        if ($this.closed) {
            return;
        }
        ImageComposeScene.sendPointerEvent-BGSDPeU$default($this.scene, type, Offset.constructor-impl((((long) Float.floatToRawIntBits(event.getX())) << 32) | (((long) Float.floatToRawIntBits(event.getY())) & 4294967295L)), 0L, event.getWhen(), PointerType.Companion.getMouse-T8wyACA(), PointerButtons.box-impl(LinuxMpvComposeOverlayKt.access$getComposeButtons(event)), PointerKeyboardModifiers.box-impl(PointerEvent_skikoKt.PointerKeyboardModifiers$default(event.isControlDown(), event.isMetaDown(), event.isAltDown(), event.isShiftDown(), event.isAltGraphDown(), false, false, false, false, false, 992, (Object) null)), event, LinuxMpvComposeOverlayKt.access$getComposeChangedButton(event), 4, (Object) null);
        $this.renderRequested.set(true);
    }
}
