package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopConfirmModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/ConfirmContent.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014Ê\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/components/ConfirmContent;", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "accent", "Landroidx/compose/ui/graphics/Color;", "heading", "", "subject", "detail", "confirmLabel", "cancelLabel", "<init>", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getAccent-0d7_KjU", "()J", "J", "getHeading", "()Ljava/lang/String;", "getSubject", "getDetail", "getConfirmLabel", "getCancelLabel", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class ConfirmContent {
    private final ImageVector icon;
    private final long accent;
    private final String heading;
    private final String subject;
    private final String detail;
    private final String confirmLabel;
    private final String cancelLabel;

    @JvmField
    public static final int $stable = 0;

    public /* synthetic */ ConfirmContent(ImageVector icon, long accent, String heading, String subject, String detail, String confirmLabel, String cancelLabel, byte b) {
        this(icon, accent, heading, subject, detail, confirmLabel, cancelLabel);
    }

    private ConfirmContent(ImageVector icon, long accent, String heading, String subject, String detail, String confirmLabel, String cancelLabel) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(confirmLabel, "confirmLabel");
        Intrinsics.checkNotNullParameter(cancelLabel, "cancelLabel");
        this.icon = icon;
        this.accent = accent;
        this.heading = heading;
        this.subject = subject;
        this.detail = detail;
        this.confirmLabel = confirmLabel;
        this.cancelLabel = cancelLabel;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: getAccent-0d7_KjU, reason: not valid java name */
    public final long m958getAccent0d7_KjU() {
        return this.accent;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final String getSubject() {
        return this.subject;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getConfirmLabel() {
        return this.confirmLabel;
    }

    public /* synthetic */ ConfirmContent(ImageVector imageVector, long j, String str, String str2, String str3, String str4, String str5, int i) {
        this(imageVector, j, str, str2, str3, str4, "Cancelar", (byte) 0);
    }

    public final String getCancelLabel() {
        return this.cancelLabel;
    }
}
