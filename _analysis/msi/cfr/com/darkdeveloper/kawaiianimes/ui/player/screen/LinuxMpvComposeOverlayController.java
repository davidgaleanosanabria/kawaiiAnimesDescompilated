/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.ui.ImageComposeScene
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.input.pointer.PointerButton
 *  androidx.compose.ui.input.pointer.PointerButtons
 *  androidx.compose.ui.input.pointer.PointerEventType
 *  androidx.compose.ui.input.pointer.PointerKeyboardModifiers
 *  androidx.compose.ui.input.pointer.PointerType
 *  androidx.compose.ui.unit.Density
 *  com.sun.jna.Memory
 *  com.sun.jna.Pointer
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.skia.ColorAlphaType
 *  org.jetbrains.skia.ColorType
 *  org.jetbrains.skia.Image
 *  org.jetbrains.skia.ImageInfo
 *  org.jetbrains.skia.Pixmap
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.ImageComposeScene;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerButton;
import androidx.compose.ui.input.pointer.PointerButtons;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerKeyboardModifiers;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.unit.Density;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayController;
import com.darkdeveloper.kawaiianimes.ui.player.screen.LinuxMpvComposeOverlayKt;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.skia.ColorAlphaType;
import org.jetbrains.skia.ColorType;
import org.jetbrains.skia.Image;
import org.jetbrains.skia.ImageInfo;
import org.jetbrains.skia.Pixmap;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u001d\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001f\u001a\u00020 J6\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u00172\u0011\u0010\"\u001a\r\u0012\u0004\u0012\u00020 0#\u00a2\u0006\u0002\b$H\u0007b\f\b&\u0012\b\b'\u0012\u0004\b\b((\u00a2\u0006\u0002\u0010%J\u001f\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002\u00a2\u0006\u0004\b.\u0010/J\b\u00100\u001a\u00020 H\u0002J\b\u00101\u001a\u00020 H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u001e\u00a8\u00062"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayController;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "platformPlayer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;", "inputComponent", "Ljava/awt/Component;", "width", "", "height", "density", "Landroidx/compose/ui/unit/Density;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;Ljava/awt/Component;IILandroidx/compose/ui/unit/Density;)V", "scene", "Landroidx/compose/ui/ImageComposeScene;", "imageInfo", "Lorg/jetbrains/skia/ImageInfo;", "overlayMemory", "Lcom/sun/jna/Memory;", "renderRequested", "Ljava/util/concurrent/atomic/AtomicBoolean;", "keepOverlay", "", "overlayPublished", "closed", "frameTimer", "Ljavax/swing/Timer;", "pointerListener", "com/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayController$pointerListener$1", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayController$pointerListener$1;", "start", "", "update", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[0[0]]", "dispatchPointer", "type", "Landroidx/compose/ui/input/pointer/PointerEventType;", "event", "Ljava/awt/event/MouseEvent;", "dispatchPointer-Ox4nMn8", "(ILjava/awt/event/MouseEvent;)V", "renderIfNeeded", "close", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nLinuxMpvComposeOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinuxMpvComposeOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayController\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,271:1\n30#2:272\n53#3,3:273\n*S KotlinDebug\n*F\n+ 1 LinuxMpvComposeOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/LinuxMpvComposeOverlayController\n*L\n181#1:272\n181#1:273,3\n*E\n"})
final class LinuxMpvComposeOverlayController
implements AutoCloseable {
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
    private final pointerListener.1 pointerListener;

    /*
     * WARNING - void declaration
     */
    public LinuxMpvComposeOverlayController(PlatformPlayer platformPlayer, Component inputComponent, int width, int height, Density density) {
        void var2_2;
        void var3_3;
        Timer timer;
        Intrinsics.checkNotNullParameter((Object)platformPlayer, (String)"platformPlayer");
        Intrinsics.checkNotNullParameter((Object)inputComponent, (String)"inputComponent");
        Intrinsics.checkNotNullParameter((Object)density, (String)"density");
        this.platformPlayer = timer;
        this.inputComponent = inputComponent;
        this.width = var3_3;
        this.height = height;
        this.scene = new ImageComposeScene(this.width, this.height, density, null, null, 24, null);
        this.imageInfo = new ImageInfo(this.width, this.height, ColorType.BGRA_8888, ColorAlphaType.PREMUL);
        this.overlayMemory = new Memory((long)this.width * (long)this.height << 2);
        this.renderRequested = new AtomicBoolean(true);
        Timer $this$frameTimer_u24lambda_u241 = timer = new Timer(16, arg_0 -> LinuxMpvComposeOverlayController.frameTimer$lambda$0(this, arg_0));
        LinuxMpvComposeOverlayController linuxMpvComposeOverlayController = this;
        $this$frameTimer_u24lambda_u241.setRepeats(true);
        var2_2.setCoalesce(true);
        linuxMpvComposeOverlayController.frameTimer = timer;
        this.pointerListener = new MouseAdapter(this){
            private /* synthetic */ LinuxMpvComposeOverlayController this$0;
            {
                void var1_1;
                this.this$0 = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final void mousePressed(MouseEvent event) {
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                LinuxMpvComposeOverlayController.access$dispatchPointer-Ox4nMn8(this.this$0, PointerEventType.Companion.getPress-7fucELk(), (MouseEvent)var1_1);
            }

            /*
             * WARNING - void declaration
             */
            public final void mouseReleased(MouseEvent event) {
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                LinuxMpvComposeOverlayController.access$dispatchPointer-Ox4nMn8(this.this$0, PointerEventType.Companion.getRelease-7fucELk(), (MouseEvent)var1_1);
            }

            /*
             * WARNING - void declaration
             */
            public final void mouseDragged(MouseEvent event) {
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                LinuxMpvComposeOverlayController.access$dispatchPointer-Ox4nMn8(this.this$0, PointerEventType.Companion.getMove-7fucELk(), (MouseEvent)var1_1);
            }

            /*
             * WARNING - void declaration
             */
            public final void mouseMoved(MouseEvent event) {
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                if (LinuxMpvComposeOverlayController.access$getKeepOverlay$p(this.this$0)) {
                    void var1_1;
                    LinuxMpvComposeOverlayController.access$dispatchPointer-Ox4nMn8(this.this$0, PointerEventType.Companion.getMove-7fucELk(), (MouseEvent)var1_1);
                }
            }

            /*
             * WARNING - void declaration
             */
            public final void mouseEntered(MouseEvent event) {
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                LinuxMpvComposeOverlayController.access$dispatchPointer-Ox4nMn8(this.this$0, PointerEventType.Companion.getEnter-7fucELk(), (MouseEvent)var1_1);
            }

            /*
             * WARNING - void declaration
             */
            public final void mouseExited(MouseEvent event) {
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                LinuxMpvComposeOverlayController.access$dispatchPointer-Ox4nMn8(this.this$0, PointerEventType.Companion.getExit-7fucELk(), (MouseEvent)var1_1);
            }

            /*
             * WARNING - void declaration
             */
            public final void mouseWheelMoved(MouseWheelEvent event) {
                void var1_1;
                long l;
                float val2$iv$iv;
                Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                if (LinuxMpvComposeOverlayController.access$getClosed$p(this.this$0)) {
                    return;
                }
                ImageComposeScene imageComposeScene = LinuxMpvComposeOverlayController.access$getScene$p(this.this$0);
                int n = PointerEventType.Companion.getScroll-7fucELk();
                float f = event.getX();
                float y$iv = event.getY();
                long v1$iv$iv = Float.floatToRawIntBits(f);
                long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
                long l2 = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
                if (event.isShiftDown()) {
                    float f2 = (float)event.getPreciseWheelRotation();
                    f = f2;
                    f = f2;
                    v1$iv$iv = Float.floatToRawIntBits(f2);
                    v2$iv$iv = Float.floatToRawIntBits(0.0f);
                    l = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
                } else {
                    void var3_3;
                    val2$iv$iv = (float)event.getPreciseWheelRotation();
                    v1$iv$iv = Float.floatToRawIntBits(0.0f);
                    v2$iv$iv = Float.floatToRawIntBits((float)var3_3);
                    l = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
                }
                ImageComposeScene.sendPointerEvent-BGSDPeU$default((ImageComposeScene)imageComposeScene, (int)n, (long)l2, (long)l, (long)event.getWhen(), (int)PointerType.Companion.getMouse-T8wyACA(), (PointerButtons)PointerButtons.box-impl((int)LinuxMpvComposeOverlayKt.access$getComposeButtons(event)), (PointerKeyboardModifiers)PointerKeyboardModifiers.box-impl((int)LinuxMpvComposeOverlayKt.access$getComposeKeyboardModifiers(event)), (Object)var1_1, null, (int)256, null);
                LinuxMpvComposeOverlayController.access$getRenderRequested$p(this.this$0).set(true);
            }
        };
    }

    public final void start() {
        if (!SwingUtilities.isEventDispatchThread()) {
            String string2 = "ImageComposeScene debe iniciarse en el EDT de Compose Desktop";
            throw new IllegalStateException(string2.toString());
        }
        this.inputComponent.addMouseListener(this.pointerListener);
        this.inputComponent.addMouseMotionListener(this.pointerListener);
        this.inputComponent.addMouseWheelListener(this.pointerListener);
        this.frameTimer.start();
    }

    /*
     * WARNING - void declaration
     */
    @ComposableInferredTarget(scheme="[0[0]]")
    public final void update(boolean keepOverlay, Function2<? super Composer, ? super Integer, Unit> content) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(content, (String)"content");
        if (this.closed) {
            return;
        }
        this.keepOverlay = var1_1;
        this.scene.setContent((Function2)var2_2);
        this.renderRequested.set(true);
    }

    /*
     * WARNING - void declaration
     */
    private final void dispatchPointer-Ox4nMn8(int type2, MouseEvent event) {
        void var2_3;
        void var3_4;
        void var1_2;
        if (this.closed) {
            return;
        }
        float type2 = event.getX();
        float y$iv = event.getY();
        long v1$iv$iv = Float.floatToRawIntBits((float)var1_2);
        long v2$iv$iv = Float.floatToRawIntBits((float)var3_4);
        void v0 = var2_3;
        ImageComposeScene.sendPointerEvent-BGSDPeU$default((ImageComposeScene)this.scene, (int)type2, (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (long)0L, (long)event.getWhen(), (int)PointerType.Companion.getMouse-T8wyACA(), (PointerButtons)PointerButtons.box-impl((int)LinuxMpvComposeOverlayKt.access$getComposeButtons(event)), (PointerKeyboardModifiers)PointerKeyboardModifiers.box-impl((int)LinuxMpvComposeOverlayKt.access$getComposeKeyboardModifiers(event)), (Object)v0, (PointerButton)LinuxMpvComposeOverlayKt.access$getComposeChangedButton((MouseEvent)v0), (int)4, null);
        this.renderRequested.set(true);
    }

    /*
     * WARNING - void declaration
     */
    private final void renderIfNeeded() {
        Image image;
        block9: {
            if (this.closed || !this.renderRequested.getAndSet(false) && !this.scene.hasInvalidations()) {
                return;
            }
            image = this.scene.render(System.nanoTime());
            try {
                if (!this.keepOverlay && !this.overlayPublished) break block9;
                Pixmap pixmap = image.peekPixels();
                if (pixmap == null) {
                    String string2 = "Skia no expuso los p\u00edxeles raster del overlay Compose";
                    throw new IllegalStateException(string2.toString());
                }
                Pixmap pixmap2 = pixmap;
                try {
                    if (!pixmap2.readPixels(this.imageInfo, Pointer.nativeValue((Pointer)((Pointer)this.overlayMemory)), this.width << 2)) {
                        String string3 = "Skia no convirti\u00f3 " + image.getWidth() + "x" + image.getHeight() + " " + image.getColorType() + "/" + image.getAlphaType() + " a BGRA premultiplicado";
                        throw new IllegalStateException(string3.toString());
                    }
                }
                catch (Throwable throwable) {
                    void var2_5;
                    var2_5.close();
                    throw throwable;
                }
                pixmap2.close();
                this.overlayPublished = this.platformPlayer.updateLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp(this.overlayMemory, this.width, this.height);
            }
            catch (Throwable throwable) {
                void var1_1;
                var1_1.close();
                throw throwable;
            }
        }
        image.close();
        boolean bl = this.scene.hasInvalidations();
        if (bl) {
            this.renderRequested.set(true);
            return;
        }
        if (!this.keepOverlay && this.overlayPublished) {
            this.platformPlayer.clearLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp();
            this.overlayPublished = false;
        }
    }

    @Override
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
        boolean bl;
        Object object;
        block11: {
            object = this$0;
            if (((LinuxMpvComposeOverlayController)object).closed || !((LinuxMpvComposeOverlayController)object).renderRequested.getAndSet(false) && !((LinuxMpvComposeOverlayController)object).scene.hasInvalidations()) {
                return;
            }
            try (Image image = ((LinuxMpvComposeOverlayController)object).scene.render(System.nanoTime());){
                if (!((LinuxMpvComposeOverlayController)object).keepOverlay && !((LinuxMpvComposeOverlayController)object).overlayPublished) break block11;
                Pixmap pixmap = image.peekPixels();
                if (pixmap == null) {
                    object = "Skia no expuso los p\u00edxeles raster del overlay Compose";
                    throw new IllegalStateException(object.toString());
                }
                try (Pixmap pixmap2 = pixmap;){
                    if (!pixmap2.readPixels(((LinuxMpvComposeOverlayController)object).imageInfo, Pointer.nativeValue((Pointer)((Pointer)((LinuxMpvComposeOverlayController)object).overlayMemory)), ((LinuxMpvComposeOverlayController)object).width << 2)) {
                        object = "Skia no convirti\u00f3 " + image.getWidth() + "x" + image.getHeight() + " " + image.getColorType() + "/" + image.getAlphaType() + " a BGRA premultiplicado";
                        throw new IllegalStateException(object.toString());
                    }
                }
                ((LinuxMpvComposeOverlayController)object).overlayPublished = ((LinuxMpvComposeOverlayController)object).platformPlayer.updateLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp(((LinuxMpvComposeOverlayController)object).overlayMemory, ((LinuxMpvComposeOverlayController)object).width, ((LinuxMpvComposeOverlayController)object).height);
            }
        }
        if (bl = ((LinuxMpvComposeOverlayController)object).scene.hasInvalidations()) {
            ((LinuxMpvComposeOverlayController)object).renderRequested.set(true);
            return;
        }
        if (!((LinuxMpvComposeOverlayController)object).keepOverlay && ((LinuxMpvComposeOverlayController)object).overlayPublished) {
            ((LinuxMpvComposeOverlayController)object).platformPlayer.clearLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp();
            ((LinuxMpvComposeOverlayController)object).overlayPublished = false;
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$dispatchPointer-Ox4nMn8(LinuxMpvComposeOverlayController $this, int type, MouseEvent event) {
        LinuxMpvComposeOverlayController linuxMpvComposeOverlayController = $this;
        if (!linuxMpvComposeOverlayController.closed) {
            void var1_1;
            void var2_3;
            float f = var2_3.getX();
            float f2 = var2_3.getY();
            long l = Float.floatToRawIntBits(f);
            long l2 = Float.floatToRawIntBits(f2);
            void v0 = var2_3;
            ImageComposeScene.sendPointerEvent-BGSDPeU$default((ImageComposeScene)linuxMpvComposeOverlayController.scene, (int)var1_1, (long)Offset.constructor-impl((long)(l << 32 | l2 & 0xFFFFFFFFL)), (long)0L, (long)var2_3.getWhen(), (int)PointerType.Companion.getMouse-T8wyACA(), (PointerButtons)PointerButtons.box-impl((int)LinuxMpvComposeOverlayKt.access$getComposeButtons((MouseEvent)var2_3)), (PointerKeyboardModifiers)PointerKeyboardModifiers.box-impl((int)LinuxMpvComposeOverlayKt.access$getComposeKeyboardModifiers((MouseEvent)var2_3)), (Object)v0, (PointerButton)LinuxMpvComposeOverlayKt.access$getComposeChangedButton((MouseEvent)v0), (int)4, null);
            linuxMpvComposeOverlayController.renderRequested.set(true);
        }
    }

    public static final /* synthetic */ boolean access$getKeepOverlay$p(LinuxMpvComposeOverlayController $this) {
        return $this.keepOverlay;
    }

    public static final /* synthetic */ boolean access$getClosed$p(LinuxMpvComposeOverlayController $this) {
        return $this.closed;
    }

    public static final /* synthetic */ ImageComposeScene access$getScene$p(LinuxMpvComposeOverlayController $this) {
        return $this.scene;
    }

    public static final /* synthetic */ AtomicBoolean access$getRenderRequested$p(LinuxMpvComposeOverlayController $this) {
        return $this.renderRequested;
    }
}

