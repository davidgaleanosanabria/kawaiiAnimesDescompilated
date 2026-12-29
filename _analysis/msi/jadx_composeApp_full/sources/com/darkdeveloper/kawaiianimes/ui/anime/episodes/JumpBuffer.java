package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EpisodeBrowserLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/JumpBuffer.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00060\u0007j\u0002`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015Ê\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/JumpBuffer;", "", "windowMs", "", "<init>", "(J)V", "digits", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "lastMs", "push", "", "digit", "", "nowMs", "(CJ)Ljava/lang/Integer;", "clear", "", "pending", "", "getPending", "()Ljava/lang/String;", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class JumpBuffer {
    private static Companion Companion;
    private final long windowMs;
    private final StringBuilder digits;
    private long lastMs;

    @JvmField
    private static int $stable;
    private static long DEFAULT_WINDOW_MS = 1200;
    private static int MAX_DIGITS = 5;

    public JumpBuffer() {
        this(0L, 1);
    }

    static {
        new Companion((byte) 0);
    }

    private JumpBuffer(long windowMs) {
        this.windowMs = windowMs;
        this.digits = new StringBuilder();
    }

    public /* synthetic */ JumpBuffer(long j, int i) {
        this(1200L);
    }

    public final Integer push(char digit, long nowMs) {
        if (!Character.isDigit(digit)) {
            return null;
        }
        if ((this.digits.length() > 0) && nowMs - this.lastMs > this.windowMs) {
            StringsKt.clear(this.digits);
        }
        if (this.digits.length() >= 5) {
            StringsKt.clear(this.digits);
        }
        this.digits.append(digit);
        this.lastMs = nowMs;
        String string = this.digits.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.toIntOrNull(string);
    }

    public final void clear() {
        StringsKt.clear(this.digits);
    }

    public final String getPending() {
        String string = this.digits.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: compiled from: EpisodeBrowserLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/JumpBuffer$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/JumpBuffer$Companion;", "", "<init>", "()V", "DEFAULT_WINDOW_MS", "", "MAX_DIGITS", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }
}
