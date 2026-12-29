package com.darkdeveloper.kawaiianimes.ui.notifications;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import com.darkdeveloper.kawaiianimes.db.NotificationEntry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: NotificationInboxButton.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/notifications/NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$3$2$1$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$3$2$1$2 implements Function2<Composer, Integer, Unit> {
    private /* synthetic */ NotificationEntry $message;

    NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$3$2$1$2(NotificationEntry $message) {
        this.$message = $message;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1452166167, startOffset = 13412, endOffset = 13547)
    @Composable
    private void invoke(Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1452166167, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NotificationInboxButton.kt:255)");
        }
        IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Eliminar " + this.$message.getTitle(), (Modifier) null, 0L, $composer, 0, 12);
        if (ComposerKt.isTraceInProgress()) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        Composer composer = (Composer) p1;
        int iIntValue = ((Number) p2).intValue();
        if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1452166167, iIntValue, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NotificationInboxButton.kt:255)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Eliminar " + this.$message.getTitle(), (Modifier) null, 0L, composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
