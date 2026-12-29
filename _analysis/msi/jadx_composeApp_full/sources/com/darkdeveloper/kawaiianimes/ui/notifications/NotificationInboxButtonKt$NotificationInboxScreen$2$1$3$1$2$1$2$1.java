package com.darkdeveloper.kawaiianimes.ui.notifications;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.darkdeveloper.kawaiianimes.db.NotificationEntry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationInboxButton.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/notifications/NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$2$1 implements Function1<SemanticsPropertyReceiver, Unit> {
    private /* synthetic */ NotificationEntry $message;

    NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$2$1(NotificationEntry $message) {
        this.$message = $message;
    }

    private void invoke(SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, this.$message.getTitle() + ", " + (this.$message.is_read() ? "leída" : "sin leer"));
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) p1;
        Intrinsics.checkNotNullParameter(semanticsPropertyReceiver, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, this.$message.getTitle() + ", " + (this.$message.is_read() ? "leída" : "sin leer"));
        return Unit.INSTANCE;
    }
}
