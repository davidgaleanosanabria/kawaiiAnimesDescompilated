package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import com.sun.jna.NativeLong;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GlxContext.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/XVisualInfo.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\u00020\t8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e\u0092\u0002\u0002\b\u0007¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/XVisualInfo;", "Lcom/sun/jna/Structure;", "p", "Lcom/sun/jna/Pointer;", "<init>", "(Lcom/sun/jna/Pointer;)V", "visual", "Lkotlin/jvm/JvmField;", "visualid", "Lcom/sun/jna/NativeLong;", "screen", "", "depth", "c_class", "red_mask", "green_mask", "blue_mask", "colormap_size", "bits_per_rgb", "getFieldOrder", "", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class XVisualInfo extends Structure {

    @JvmField
    public Pointer visual;

    @JvmField
    public NativeLong visualid;

    @JvmField
    public int screen;

    @JvmField
    public int depth;

    @JvmField
    public int c_class;

    @JvmField
    public NativeLong red_mask;

    @JvmField
    public NativeLong green_mask;

    @JvmField
    public NativeLong blue_mask;

    @JvmField
    public int colormap_size;

    @JvmField
    public int bits_per_rgb;

    @JvmField
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XVisualInfo(Pointer p) {
        super(p);
        Intrinsics.checkNotNullParameter(p, "p");
        this.visualid = new NativeLong(0L);
        this.red_mask = new NativeLong(0L);
        this.green_mask = new NativeLong(0L);
        this.blue_mask = new NativeLong(0L);
    }

    protected final List<String> getFieldOrder() {
        return CollectionsKt.listOf(new String[]{"visual", "visualid", "screen", "depth", "c_class", "red_mask", "green_mask", "blue_mask", "colormap_size", "bits_per_rgb"});
    }
}
