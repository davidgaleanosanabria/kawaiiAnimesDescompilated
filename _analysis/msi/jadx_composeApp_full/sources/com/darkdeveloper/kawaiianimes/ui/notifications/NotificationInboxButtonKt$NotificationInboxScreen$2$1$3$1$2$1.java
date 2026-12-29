package com.darkdeveloper.kawaiianimes.ui.notifications;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox;
import com.darkdeveloper.kawaiianimes.db.NotificationEntry;
import com.darkdeveloper.kawaiianimes.ui.components.ImagePlaceholderKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NotificationInboxButton.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/notifications/NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
@SourceDebugExtension({"SMAP\nNotificationInboxButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationInboxButton.kt\ncom/darkdeveloper/kawaiianimes/ui/notifications/NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,305:1\n1047#2,6:306\n1047#2,6:313\n1047#2,6:417\n142#3:312\n142#3:319\n142#3:348\n142#3:349\n142#3:350\n142#3:351\n142#3:383\n99#4,6:320\n99#4:384\n95#4,10:385\n106#4:426\n106#4:434\n81#5,6:326\n88#5,6:341\n81#5,6:361\n88#5,6:376\n81#5,6:395\n88#5,6:410\n96#5:425\n96#5:429\n96#5:433\n402#6,9:332\n411#6:347\n402#6,9:367\n411#6:382\n402#6,9:401\n411#6:416\n412#6,2:423\n412#6,2:427\n412#6,2:431\n87#7:352\n85#7,8:353\n94#7:430\n*S KotlinDebug\n*F\n+ 1 NotificationInboxButton.kt\ncom/darkdeveloper/kawaiianimes/ui/notifications/NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1\n*L\n184#1:306,6\n187#1:313,6\n255#1:417,6\n187#1:312\n190#1:319\n198#1:348\n199#1:349\n203#1:350\n204#1:351\n236#1:383\n183#1:320,6\n235#1:384\n235#1:385,10\n235#1:426\n183#1:434\n183#1:326,6\n183#1:341,6\n202#1:361,6\n202#1:376,6\n235#1:395,6\n235#1:410,6\n235#1:425\n202#1:429\n183#1:433\n183#1:332,9\n183#1:347\n202#1:367,9\n202#1:382\n235#1:401,9\n235#1:416\n235#1:423,2\n202#1:427,2\n183#1:431,2\n202#1:352\n202#1:353,8\n202#1:430\n*E\n"})
final class NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    private /* synthetic */ MutableState<String> $selectedId$delegate;
    private /* synthetic */ NotificationEntry $message;
    private /* synthetic */ CoroutineScope $scope;
    private /* synthetic */ MutableState<String> $error$delegate;
    private /* synthetic */ NotificationInbox $inbox;
    private /* synthetic */ long $ownerId;
    private /* synthetic */ NotificationInbox.SavedMessage $saved;
    private /* synthetic */ NotificationInbox.EpisodeNotice $episode;

    NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1(MutableState<String> mutableState, NotificationEntry $message, CoroutineScope $scope, MutableState<String> mutableState2, NotificationInbox $inbox, long $ownerId, NotificationInbox.SavedMessage $saved, NotificationInbox.EpisodeNotice $episode) {
        this.$selectedId$delegate = mutableState;
        this.$message = $message;
        this.$scope = $scope;
        this.$error$delegate = mutableState2;
        this.$inbox = $inbox;
        this.$ownerId = $ownerId;
        this.$saved = $saved;
        this.$episode = $episode;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1692744333, startOffset = 8658, endOffset = 13659)
    @Composable
    private void invoke(ColumnScope $this$Card, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        TextAutoSize textAutoSize;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1692744333, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NotificationInboxButton.kt:182)");
        }
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
        boolean z = false;
        String str = null;
        Role role = null;
        MutableInteractionSource mutableInteractionSource = null;
        boolean invalid$iv = $composer.changed(this.$selectedId$delegate) | $composer.changedInstance(this.$message) | $composer.changedInstance(this.$scope) | $composer.changed(this.$error$delegate) | $composer.changedInstance(this.$inbox) | $composer.changed(this.$ownerId);
        NotificationEntry notificationEntry = this.$message;
        MutableState<String> mutableState = this.$selectedId$delegate;
        NotificationInbox notificationInbox = this.$inbox;
        long j = this.$ownerId;
        CoroutineScope coroutineScope = this.$scope;
        MutableState<String> mutableState2 = this.$error$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = (Function0) new NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$1$1(notificationEntry, mutableState, notificationInbox, j, coroutineScope, mutableState2);
            modifierFillMaxWidth$default = modifierFillMaxWidth$default;
            z = false;
            str = null;
            role = null;
            mutableInteractionSource = null;
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Modifier modifier = PaddingKt.padding-qDBjuR0(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, z, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null), Dp.constructor-impl(6.0f), Dp.constructor-impl(6.0f), Dp.constructor-impl(4.0f), Dp.constructor-impl(6.0f));
        boolean z2 = false;
        boolean invalid$iv2 = $composer.changedInstance(this.$message);
        NotificationEntry notificationEntry2 = this.$message;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = (Function1) new NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$2$1(notificationEntry2);
            modifier = modifier;
            z2 = false;
            $composer.updateRememberedValue(value$iv2);
            obj2 = value$iv2;
        } else {
            obj2 = it$iv2;
        }
        Modifier modifier$iv = SemanticsModifierKt.semantics$default(modifier, z2, (Function1) obj2, 1, (Object) null);
        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
        NotificationInbox.SavedMessage savedMessage = this.$saved;
        NotificationEntry notificationEntry3 = this.$message;
        NotificationInbox.EpisodeNotice episodeNotice = this.$episode;
        CoroutineScope coroutineScope2 = this.$scope;
        MutableState<String> mutableState3 = this.$error$delegate;
        NotificationInbox notificationInbox2 = this.$inbox;
        long j2 = this.$ownerId;
        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 54);
        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
        Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            $composer.createNode(factory$iv$iv$iv);
        } else {
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
        RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
        String poster = savedMessage.getPosterPath();
        if (poster == null) {
            $composer.startReplaceGroup(-1424085516);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(-1424085515);
            ImagePlaceholderKt.AnimeImage(poster, "Portada de " + notificationEntry3.getTitle(), ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(68.0f), Dp.constructor-impl(102.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), false, "https://image.tmdb.org/t/p/w154", $composer, 24576, 8);
            Unit unit = Unit.INSTANCE;
            $composer.endReplaceGroup();
            Unit unit2 = Unit.INSTANCE;
        }
        Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.Companion, 1.0f, false, 2, (Object) null), savedMessage.getPosterPath() == null ? Dp.constructor-impl(6.0f) : Dp.constructor-impl(0.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null);
        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
        Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            $composer.createNode(factory$iv$iv$iv2);
        } else {
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
        String title = notificationEntry3.getTitle();
        TextStyle titleSmall = MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleSmall();
        FontWeight medium = notificationEntry3.is_read() ? FontWeight.Companion.getMedium() : FontWeight.Companion.getBold();
        if (episodeNotice != null) {
            $composer.startReplaceGroup(-1778183094);
            TextAutoSize textAutoSize2 = TextAutoSize.Companion.StepBased-vU-0ePk$default(TextAutoSize.Companion, TextUnitKt.getSp(12), MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleSmall().getFontSize-XSAIIZE(), 0L, 4, (Object) null);
            $composer.endReplaceGroup();
            textAutoSize = textAutoSize2;
        } else {
            $composer.startReplaceGroup(711105860);
            $composer.endReplaceGroup();
            textAutoSize = null;
        }
        TextKt.Text-Nvy7gAk(title, (Modifier) null, 0L, textAutoSize, 0L, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, episodeNotice == null ? 2 : 1, 0, (Function1) null, titleSmall, $composer, 0, 384, 110518);
        if (episodeNotice == null) {
            $composer.startReplaceGroup(711352528);
            if (!StringsKt.isBlank(notificationEntry3.getBody())) {
                $composer.startReplaceGroup(711456967);
                TextKt.Text-Nvy7gAk(notificationEntry3.getBody(), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer, 0, 24960, 241662);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(711558089);
                $composer.endReplaceGroup();
            }
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(711621794);
            TextKt.Text-Nvy7gAk(episodeNotice.getAnimeName(), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodyMedium(), $composer, 0, 24960, 110590);
            TextKt.Text-Nvy7gAk("Episodio " + episodeNotice.getNumber(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurfaceVariant-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelMedium(), $composer, 0, 24576, 114682);
            $composer.endReplaceGroup();
        }
        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
        Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
        Modifier modifier$iv3 = Modifier.Companion;
        MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, 54);
        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
        Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            $composer.createNode(factory$iv$iv$iv3);
        } else {
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
        RowScope $this$invoke_u24lambda_u242_u241_u240 = RowScopeInstance.INSTANCE;
        TextKt.Text-Nvy7gAk(NotificationInboxButtonKt.notificationDate(notificationEntry3.getSent_at()), RowScope.weight$default($this$invoke_u24lambda_u242_u241_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurfaceVariant-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelSmall(), $composer, 0, 0, 131064);
        if (notificationEntry3.is_read()) {
            $composer.startReplaceGroup(799520365);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(798975261);
            long j3 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
            Shape circleShape = RoundedCornerShapeKt.getCircleShape();
            ComposableSingletons$NotificationInboxButtonKt composableSingletons$NotificationInboxButtonKt = ComposableSingletons$NotificationInboxButtonKt.INSTANCE;
            SurfaceKt.Surface-T9BRK9s((Modifier) null, circleShape, j3, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableSingletons$NotificationInboxButtonKt.lambda$519518463, $composer, User32.WS_CAPTION, 121);
            $composer.endReplaceGroup();
        }
        boolean invalid$iv3 = $composer.changedInstance(coroutineScope2) | $composer.changed(mutableState3) | $composer.changedInstance(notificationInbox2) | $composer.changedInstance(notificationEntry3) | $composer.changed(j2);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv3 = (Function0) new NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$3$2$1$1$1(notificationInbox2, notificationEntry3, j2, coroutineScope2, mutableState3);
            $composer.updateRememberedValue(value$iv3);
            obj3 = value$iv3;
        } else {
            obj3 = it$iv3;
        }
        IconButtonKt.IconButton((Function0) obj3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1452166167, true, new NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$3$2$1$2(notificationEntry3), $composer, 54), $composer, 1572864, 62);
        $composer.endNode();
        $composer.endNode();
        $composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        Object obj;
        Object obj2;
        TextAutoSize textAutoSize;
        Object obj3;
        Composer composer = (Composer) p2;
        int iIntValue = ((Number) p3).intValue();
        Intrinsics.checkNotNullParameter((ColumnScope) p1, "$this$Card");
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1692744333, iIntValue, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NotificationInboxButton.kt:182)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            boolean z = false;
            String str = null;
            Role role = null;
            MutableInteractionSource mutableInteractionSource = null;
            boolean zChanged = composer.changed(this.$selectedId$delegate) | composer.changedInstance(this.$message) | composer.changedInstance(this.$scope) | composer.changed(this.$error$delegate) | composer.changedInstance(this.$inbox) | composer.changed(this.$ownerId);
            NotificationEntry notificationEntry = this.$message;
            MutableState<String> mutableState = this.$selectedId$delegate;
            NotificationInbox notificationInbox = this.$inbox;
            long j = this.$ownerId;
            CoroutineScope coroutineScope = this.$scope;
            MutableState<String> mutableState2 = this.$error$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$1$1 notificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$1$1 = new NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$1$1(notificationEntry, mutableState, notificationInbox, j, coroutineScope, mutableState2);
                modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                z = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                composer.updateRememberedValue(notificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$1$1);
                obj = notificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$1$1;
            } else {
                obj = objRememberedValue;
            }
            Modifier modifier = PaddingKt.padding-qDBjuR0(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, z, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null), Dp.constructor-impl(6.0f), Dp.constructor-impl(6.0f), Dp.constructor-impl(4.0f), Dp.constructor-impl(6.0f));
            boolean z2 = false;
            boolean zChangedInstance = composer.changedInstance(this.$message);
            NotificationEntry notificationEntry2 = this.$message;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
                NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$2$1 notificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$2$1 = new NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$2$1(notificationEntry2);
                modifier = modifier;
                z2 = false;
                composer.updateRememberedValue(notificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$2$1);
                obj2 = notificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$2$1;
            } else {
                obj2 = objRememberedValue2;
            }
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifier, z2, (Function1) obj2, 1, (Object) null);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            NotificationInbox.SavedMessage savedMessage = this.$saved;
            NotificationEntry notificationEntry3 = this.$message;
            NotificationInbox.EpisodeNotice episodeNotice = this.$episode;
            CoroutineScope coroutineScope2 = this.$scope;
            MutableState<String> mutableState3 = this.$error$delegate;
            NotificationInbox notificationInbox2 = this.$inbox;
            long j2 = this.$ownerId;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, centerVertically, composer, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierSemantics$default);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composer2 = Updater.constructor-impl(composer);
            Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope = RowScopeInstance.INSTANCE;
            String posterPath = savedMessage.getPosterPath();
            if (posterPath == null) {
                composer.startReplaceGroup(-1424085516);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1424085515);
                ImagePlaceholderKt.AnimeImage(posterPath, "Portada de " + notificationEntry3.getTitle(), ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(68.0f), Dp.constructor-impl(102.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), false, "https://image.tmdb.org/t/p/w154", composer, 24576, 8);
                Unit unit = Unit.INSTANCE;
                composer.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            Modifier modifier2 = PaddingKt.padding-qDBjuR0$default(RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), savedMessage.getPosterPath() == null ? Dp.constructor-impl(6.0f) : Dp.constructor-impl(0.0f), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f)), Alignment.Companion.getStart(), composer, 6);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifier2);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composer3 = Updater.constructor-impl(composer);
            Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer3, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            String title = notificationEntry3.getTitle();
            TextStyle titleSmall = MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleSmall();
            FontWeight medium = notificationEntry3.is_read() ? FontWeight.Companion.getMedium() : FontWeight.Companion.getBold();
            if (episodeNotice != null) {
                composer.startReplaceGroup(-1778183094);
                TextAutoSize textAutoSize2 = TextAutoSize.Companion.StepBased-vU-0ePk$default(TextAutoSize.Companion, TextUnitKt.getSp(12), MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleSmall().getFontSize-XSAIIZE(), 0L, 4, (Object) null);
                composer.endReplaceGroup();
                textAutoSize = textAutoSize2;
            } else {
                composer.startReplaceGroup(711105860);
                composer.endReplaceGroup();
                textAutoSize = null;
            }
            TextKt.Text-Nvy7gAk(title, (Modifier) null, 0L, textAutoSize, 0L, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, episodeNotice == null ? 2 : 1, 0, (Function1) null, titleSmall, composer, 0, 384, 110518);
            if (episodeNotice == null) {
                composer.startReplaceGroup(711352528);
                if (!StringsKt.isBlank(notificationEntry3.getBody())) {
                    composer.startReplaceGroup(711456967);
                    TextKt.Text-Nvy7gAk(notificationEntry3.getBody(), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, composer, 0, 24960, 241662);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(711558089);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(711621794);
                TextKt.Text-Nvy7gAk(episodeNotice.getAnimeName(), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodyMedium(), composer, 0, 24960, 110590);
                TextKt.Text-Nvy7gAk("Episodio " + episodeNotice.getNumber(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelMedium(), composer, 0, 24576, 114682);
                composer.endReplaceGroup();
            }
            Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            Modifier modifier3 = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontal2, centerVertically2, composer, 54);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifier3);
            Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composer4 = Updater.constructor-impl(composer);
            Updater.set-impl(composer4, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer4, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer4, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
            TextKt.Text-Nvy7gAk(NotificationInboxButtonKt.notificationDate(notificationEntry3.getSent_at()), RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), composer, 0, 0, 131064);
            if (notificationEntry3.is_read()) {
                composer.startReplaceGroup(799520365);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(798975261);
                long j3 = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getPrimary-0d7_KjU();
                Shape circleShape = RoundedCornerShapeKt.getCircleShape();
                ComposableSingletons$NotificationInboxButtonKt composableSingletons$NotificationInboxButtonKt = ComposableSingletons$NotificationInboxButtonKt.INSTANCE;
                SurfaceKt.Surface-T9BRK9s((Modifier) null, circleShape, j3, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableSingletons$NotificationInboxButtonKt.lambda$519518463, composer, User32.WS_CAPTION, 121);
                composer.endReplaceGroup();
            }
            boolean zChangedInstance2 = composer.changedInstance(coroutineScope2) | composer.changed(mutableState3) | composer.changedInstance(notificationInbox2) | composer.changedInstance(notificationEntry3) | composer.changed(j2);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$3$2$1$1$1 notificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$3$2$1$1$1 = new NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$3$2$1$1$1(notificationInbox2, notificationEntry3, j2, coroutineScope2, mutableState3);
                composer.updateRememberedValue(notificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$3$2$1$1$1);
                obj3 = notificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$3$2$1$1$1;
            } else {
                obj3 = objRememberedValue3;
            }
            IconButtonKt.IconButton((Function0) obj3, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1452166167, true, new NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1$3$2$1$2(notificationEntry3), composer, 54), composer, 1572864, 62);
            composer.endNode();
            composer.endNode();
            composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
