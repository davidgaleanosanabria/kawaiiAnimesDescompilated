/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/components/ConfirmContent;", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "accent", "Landroidx/compose/ui/graphics/Color;", "heading", "", "subject", "detail", "confirmLabel", "cancelLabel", "<init>", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getAccent-0d7_KjU", "()J", "J", "getHeading", "()Ljava/lang/String;", "getSubject", "getDetail", "getConfirmLabel", "getCancelLabel", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ConfirmContent {
    private final ImageVector icon;
    private final long accent;
    private final String heading;
    private final String subject;
    private final String detail;
    private final String confirmLabel;
    private final String cancelLabel;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    private ConfirmContent(ImageVector icon, long accent, String heading, String subject, String detail, String confirmLabel, String cancelLabel) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        Intrinsics.checkNotNullParameter((Object)heading, (String)"heading");
        Intrinsics.checkNotNullParameter((Object)detail, (String)"detail");
        Intrinsics.checkNotNullParameter((Object)confirmLabel, (String)"confirmLabel");
        Intrinsics.checkNotNullParameter((Object)cancelLabel, (String)"cancelLabel");
        this.icon = var1_1;
        this.accent = var2_2;
        this.heading = heading;
        this.subject = subject;
        this.detail = detail;
        this.confirmLabel = confirmLabel;
        this.cancelLabel = cancelLabel;
    }

    public /* synthetic */ ConfirmContent(ImageVector imageVector, long l, String string2, String string3, String string4, String string5, String string6, int n) {
        string6 = "Cancelar";
        this(imageVector, l, string2, string3, string4, string5, string6, 0);
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    public final long getAccent-0d7_KjU() {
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

    public final String getCancelLabel() {
        return this.cancelLabel;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ConfirmContent(ImageVector icon, long accent, String heading, String subject, String detail, String confirmLabel, String cancelLabel, byte by) {
        this((ImageVector)var1_1, (long)var2_2, heading, subject, detail, confirmLabel, cancelLabel);
        void var2_2;
        void var1_1;
    }
}

