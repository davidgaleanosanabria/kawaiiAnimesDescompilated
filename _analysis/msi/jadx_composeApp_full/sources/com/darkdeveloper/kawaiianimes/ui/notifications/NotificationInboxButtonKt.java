package com.darkdeveloper.kawaiianimes.ui.notifications;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.NotificationsKt;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.BadgeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.db.NotificationEntry;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.time.Instant;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: NotificationInboxButton.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/notifications/NotificationInboxButtonKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000d\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a~\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052E\b\u0002\u0010\u0006\u001a?\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\b\fH\u0007b\u0002\b\fb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\r\u001a-\u0010\u0011\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007b\u0002\b\fb\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u0010\u0013\u001a=\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007b\u0002\b\fb\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0002\u0010\u001b\u001a\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\bH\u0002¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\bX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002²\u0006\u0010\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#X\u008a\u0084\u0002²\u0006\f\u0010%\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u008e\u0002²\u0006\f\u0010(\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020'X\u008a\u008e\u0002"}, d2 = {"NotificationInboxButton", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "button", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "unread", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "NotificationInboxRoute", "onBack", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "NotificationInboxScreen", "inbox", "Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox;", "ownerId", "(Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "notificationDate", "", "time", "KawaiiAnimesKMP:composeApp", "session", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "messages", "", "Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$SavedMessage;", "selectedId", "confirmDeleteAll", "", "error", "videoError"})
@SourceDebugExtension({"SMAP\nNotificationInboxButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationInboxButton.kt\ncom/darkdeveloper/kawaiianimes/ui/notifications/NotificationInboxButtonKt\n+ 2 Inject.kt\norg/koin/compose/InjectKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 13 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 15 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,305:1\n90#2:306\n88#2,4:307\n92#2:314\n90#2:318\n88#2,4:319\n92#2:326\n90#2:336\n88#2,4:337\n92#2:344\n90#2:348\n88#2,4:349\n92#2:356\n1128#3,3:311\n1131#3,3:315\n1128#3,3:323\n1131#3,3:327\n1047#3,6:330\n1128#3,3:341\n1131#3,3:345\n1128#3,3:353\n1131#3,3:357\n1047#3,6:360\n1047#3,6:366\n1047#3,6:372\n1047#3,6:378\n1047#3,3:391\n1050#3,3:395\n1047#3,6:401\n1047#3,6:407\n1047#3,6:413\n1047#3,6:436\n1047#3,6:566\n1047#3,6:576\n1047#3,6:582\n1047#3,6:620\n1047#3,6:630\n1047#3,6:636\n869#4:384\n866#4,6:385\n867#5:394\n75#6:398\n296#7,2:399\n85#8:419\n85#8:420\n85#8:421\n85#8:422\n117#8,2:423\n85#8:425\n85#8:426\n117#8,2:427\n85#8:429\n117#8,2:430\n85#8:432\n117#8,2:433\n142#9:435\n142#9:488\n142#9:520\n142#9:554\n142#9:563\n142#9:564\n142#9:565\n142#9:588\n169#10,13:442\n87#11:455\n84#11,9:456\n87#11:521\n83#11,10:522\n94#11:558\n94#11:575\n87#11:589\n85#11,8:590\n94#11:629\n81#12,6:465\n88#12,6:480\n81#12,6:498\n88#12,6:513\n81#12,6:532\n88#12,6:547\n96#12:557\n96#12:561\n96#12:574\n81#12,6:598\n88#12,6:613\n96#12:628\n402#13,9:471\n411#13:486\n402#13,9:504\n411#13:519\n402#13,9:538\n411#13:553\n412#13,2:555\n412#13,2:559\n412#13,2:572\n402#13,9:604\n411#13:619\n412#13,2:626\n1#14:487\n70#15:489\n68#15,8:490\n77#15:562\n*S KotlinDebug\n*F\n+ 1 NotificationInboxButton.kt\ncom/darkdeveloper/kawaiianimes/ui/notifications/NotificationInboxButtonKt\n*L\n80#1:306\n80#1:307,4\n80#1:314\n81#1:318\n81#1:319,4\n81#1:326\n101#1:336\n101#1:337,4\n101#1:344\n102#1:348\n102#1:349,4\n102#1:356\n80#1:311,3\n80#1:315,3\n81#1:323,3\n81#1:327,3\n84#1:330,6\n101#1:341,3\n101#1:345,3\n102#1:353,3\n102#1:357,3\n111#1:360,6\n113#1:366,6\n114#1:372,6\n115#1:378,6\n116#1:391,3\n116#1:395,3\n268#1:401,6\n270#1:407,6\n292#1:413,6\n152#1:436,6\n173#1:566,6\n284#1:576,6\n285#1:582,6\n276#1:620,6\n295#1:630,6\n299#1:636,6\n116#1:384\n116#1:385,6\n116#1:394\n117#1:398\n266#1:399,2\n82#1:419\n85#1:420\n103#1:421\n268#1:422\n268#1:423,2\n112#1:425\n113#1:426\n113#1:427,2\n114#1:429\n114#1:430,2\n115#1:432\n115#1:433,2\n92#1:435\n160#1:488\n164#1:520\n165#1:554\n170#1:563\n171#1:564\n172#1:565\n272#1:588\n174#1:442,13\n159#1:455\n159#1:456,9\n163#1:521\n163#1:522,10\n163#1:558\n159#1:575\n272#1:589\n272#1:590,8\n272#1:629\n159#1:465,6\n159#1:480,6\n162#1:498,6\n162#1:513,6\n163#1:532,6\n163#1:547,6\n163#1:557\n162#1:561\n159#1:574\n272#1:598,6\n272#1:613,6\n272#1:628\n159#1:471,9\n159#1:486\n162#1:504,9\n162#1:519\n163#1:538,9\n163#1:553\n163#1:555,2\n162#1:559,2\n159#1:572,2\n272#1:604,9\n272#1:619\n272#1:626,2\n162#1:489\n162#1:490,8\n162#1:562\n*E\n"})
public final class NotificationInboxButtonKt {
    private static final Unit NotificationInboxRoute$lambda$1(Function0 $onBack, int $$changed, Composer $composer, int $force) {
        NotificationInboxRoute($onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit NotificationInboxScreen$lambda$18(NotificationInbox $inbox, long $ownerId, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        NotificationInboxScreen($inbox, $ownerId, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final SessionState NotificationInboxButton$lambda$0(State<? extends SessionState> state) {
        return (SessionState) state.getValue();
    }

    private static final long NotificationInboxButton$lambda$2(State<Long> state) {
        return ((Number) state.getValue()).longValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -510286822, startOffset = 4162, endOffset = 4217)
    @Composable
    private static final Unit NotificationInboxButton$lambda$3$0(State $unread$delegate, RowScope $this$Badge, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Badge, "$this$Badge");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-510286822, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButton.<anonymous>.<anonymous> (NotificationInboxButton.kt:88)");
            }
            TextKt.Text-Nvy7gAk(NotificationInboxButton$lambda$2($unread$delegate) > 99 ? "99+" : String.valueOf(NotificationInboxButton$lambda$2($unread$delegate)), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1301274834, startOffset = 4138, endOffset = 4219)
    @Composable
    private static final Unit NotificationInboxButton$lambda$3(State $unread$delegate, BoxScope $this$BadgedBox, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$BadgedBox, "$this$BadgedBox");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1301274834, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButton.<anonymous> (NotificationInboxButton.kt:88)");
            }
            if (NotificationInboxButton$lambda$2($unread$delegate) > 0) {
                $composer.startReplaceGroup(689632975);
                BadgeKt.Badge-eopBjH0((Modifier) null, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-510286822, true, (v1, v2, v3) -> {
                    return NotificationInboxButton$lambda$3$0(r5, v1, v2, v3);
                }, $composer, 54), $composer, 3072, 7);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-96155632);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -67185776, startOffset = 4227, endOffset = 4493)
    @Composable
    private static final Unit NotificationInboxButton$lambda$4(Function4 $button, Function0 $onClick, State $unread$delegate, BoxScope $this$BadgedBox, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$BadgedBox, "$this$BadgedBox");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-67185776, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButton.<anonymous> (NotificationInboxButton.kt:90)");
            }
            if ($button != null) {
                $composer.startReplaceGroup(-141020313);
                $button.invoke(Long.valueOf(NotificationInboxButton$lambda$2($unread$delegate)), $onClick, $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-141018959);
                IconButtonKt.IconButton($onClick, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1550033618, true, (v1, v2) -> {
                    return NotificationInboxButton$lambda$4$0(r8, v1, v2);
                }, $composer, 54), $composer, 1572912, 60);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1550033618, startOffset = 4357, endOffset = 4487)
    @Composable
    private static final Unit NotificationInboxButton$lambda$4$0(State $unread$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1550033618, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButton.<anonymous>.<anonymous> (NotificationInboxButton.kt:92)");
            }
            IconKt.Icon-ww6aTOc(NotificationsKt.getNotifications(Icons.INSTANCE.getDefault()), "Notificaciones, " + NotificationInboxButton$lambda$2($unread$delegate) + " sin leer", (Modifier) null, 0L, $composer, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final SessionState NotificationInboxRoute$lambda$0(State<? extends SessionState> state) {
        return (SessionState) state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -429958249, startOffset = 4924, endOffset = 15557)
    @Composable
    private static void NotificationInboxScreen(NotificationInbox inbox, long ownerId, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Intrinsics.checkNotNullParameter(inbox, "inbox");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-429958249);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(inbox) : $composer2.changedInstance(inbox) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(ownerId) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ($composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-429958249, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen (NotificationInboxButton.kt:109)");
            }
            boolean invalid$iv = (($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changed(inbox))) | (($dirty & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = inbox.observeMessages(ownerId);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Flow messagesFlow = (Flow) obj;
            $composer2.startMovableGroup(-873010595, Long.valueOf(ownerId));
            State messages$delegate = FlowExtKt.collectAsStateWithLifecycle(messagesFlow, CollectionsKt.emptyList(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 48, 14);
            $composer2.endMovableGroup();
            boolean invalid$iv2 = ($dirty & 112) == 32;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            MutableState selectedId$delegate = (MutableState) obj2;
            boolean invalid$iv3 = ($dirty & 112) == 32;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            MutableState confirmDeleteAll$delegate = (MutableState) obj3;
            boolean invalid$iv4 = ($dirty & 112) == 32;
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            MutableState error$delegate = (MutableState) obj4;
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                obj5 = value$iv$iv;
            } else {
                obj5 = it$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) obj5;
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalUriHandler();
            UriHandler uriHandler = (UriHandler) $composer2.consume(this_$iv);
            ScaffoldKt.Scaffold-TvnljyQ(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), ComposableLambdaKt.rememberComposableLambda(-2110544293, true, (v3, v4) -> {
                return NotificationInboxScreen$lambda$11(r3, r4, r5, v3, v4);
            }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(2146316710, true, (v6, v7, v8) -> {
                return NotificationInboxScreen$lambda$12(r11, r12, r13, r14, r15, r16, v6, v7, v8);
            }, $composer2, 54), $composer2, 805306422, 508);
            Iterator<T> it = NotificationInboxScreen$lambda$1(messages$delegate).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj6 = null;
                    break;
                }
                Object element$iv = it.next();
                if (Intrinsics.areEqual(((NotificationInbox.SavedMessage) element$iv).getEntry().getId(), NotificationInboxScreen$lambda$3(selectedId$delegate))) {
                    obj6 = element$iv;
                    break;
                }
            }
            NotificationInbox.SavedMessage saved = (NotificationInbox.SavedMessage) obj6;
            if (saved == null) {
                $composer2.startReplaceGroup(-1284911256);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1284911255);
                NotificationEntry message = saved.getEntry();
                boolean invalid$iv5 = $composer2.changed(message.getId());
                Object it$iv5 = $composer2.rememberedValue();
                if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv5);
                    obj7 = value$iv5;
                } else {
                    obj7 = it$iv5;
                }
                MutableState videoError$delegate = (MutableState) obj7;
                boolean invalid$iv6 = $composer2.changed(selectedId$delegate);
                Object it$iv6 = $composer2.rememberedValue();
                if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = () -> {
                        return NotificationInboxScreen$lambda$14$3$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    obj8 = value$iv6;
                } else {
                    obj8 = it$iv6;
                }
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj8, ComposableLambdaKt.rememberComposableLambda(-538711664, true, (v1, v2) -> {
                    return NotificationInboxScreen$lambda$14$4(r3, v1, v2);
                }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1314797842, true, (v6, v7) -> {
                    return NotificationInboxScreen$lambda$14$5(r5, r6, r7, r8, r9, r10, v6, v7);
                }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(-1126659948, true, (v1, v2) -> {
                    return NotificationInboxScreen$lambda$14$6(r7, v1, v2);
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-199905195, true, (v4, v5) -> {
                    return NotificationInboxScreen$lambda$14$7(r8, r9, r10, r11, v4, v5);
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592, 0, 16276);
                $composer2.endReplaceGroup();
            }
            if (NotificationInboxScreen$lambda$6(confirmDeleteAll$delegate)) {
                $composer2.startReplaceGroup(-872692615);
                boolean invalid$iv7 = $composer2.changed(confirmDeleteAll$delegate);
                Object it$iv7 = $composer2.rememberedValue();
                if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv7 = () -> {
                        return NotificationInboxScreen$lambda$15$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    obj9 = value$iv7;
                } else {
                    obj9 = it$iv7;
                }
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1850448554, true, (v5, v6) -> {
                    return NotificationInboxScreen$lambda$16(r3, r4, r5, r6, r7, v5, v6);
                }, $composer2, 54);
                Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-115538200, true, (v1, v2) -> {
                    return NotificationInboxScreen$lambda$17(r5, v1, v2);
                }, $composer2, 54);
                ComposableSingletons$NotificationInboxButtonKt composableSingletons$NotificationInboxButtonKt = ComposableSingletons$NotificationInboxButtonKt.INSTANCE;
                Function2<Composer, Integer, Unit> function2 = ComposableSingletons$NotificationInboxButtonKt.f67lambda$2081524954;
                ComposableSingletons$NotificationInboxButtonKt composableSingletons$NotificationInboxButtonKt2 = ComposableSingletons$NotificationInboxButtonKt.INSTANCE;
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj9, function2RememberComposableLambda, (Modifier) null, function2RememberComposableLambda2, (Function2) null, function2, ComposableSingletons$NotificationInboxButtonKt.lambda$1230448965, (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592, 0, 16276);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1283173333);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return NotificationInboxScreen$lambda$18(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final List<NotificationInbox.SavedMessage> NotificationInboxScreen$lambda$1(State<? extends List<NotificationInbox.SavedMessage>> state) {
        return (List) state.getValue();
    }

    private static final String NotificationInboxScreen$lambda$3(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean NotificationInboxScreen$lambda$6(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void NotificationInboxScreen$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final String NotificationInboxScreen$lambda$9(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NotificationInboxScreen$perform(CoroutineScope scope, MutableState<String> mutableState, Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new NotificationInboxButtonKt$NotificationInboxScreen$perform$1(function1, mutableState, null), 3, (Object) null);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2110544293, startOffset = 5866, endOffset = 7199)
    @Composable
    private static final Unit NotificationInboxScreen$lambda$11(Function0 $onBack, MutableState $confirmDeleteAll$delegate, State $messages$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2110544293, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous> (NotificationInboxButton.kt:129)");
            }
            TopAppBarColors topAppBarColors = TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnError-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnError-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnError-0d7_KjU(), 0L, $composer, 1572864, 32);
            ComposableSingletons$NotificationInboxButtonKt composableSingletons$NotificationInboxButtonKt = ComposableSingletons$NotificationInboxButtonKt.INSTANCE;
            AppBarKt.TopAppBar-gNPyAyM(ComposableSingletons$NotificationInboxButtonKt.lambda$956112407, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(82446805, true, (v1, v2) -> {
                return NotificationInboxScreen$lambda$11$0(r4, v1, v2);
            }, $composer, 54), ComposableLambdaKt.rememberComposableLambda(-777502964, true, (v2, v3, v4) -> {
                return NotificationInboxScreen$lambda$11$1(r5, r6, v2, v3, v4);
            }, $composer, 54), 0.0f, (WindowInsets) null, topAppBarColors, (TopAppBarScrollBehavior) null, (PaddingValues) null, $composer, 3462, 434);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 82446805, startOffset = 6748, endOffset = 6916)
    @Composable
    private static final Unit NotificationInboxScreen$lambda$11$0(Function0 $onBack, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(82446805, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous>.<anonymous> (NotificationInboxButton.kt:146)");
            }
            ComposableSingletons$NotificationInboxButtonKt composableSingletons$NotificationInboxButtonKt = ComposableSingletons$NotificationInboxButtonKt.INSTANCE;
            IconButtonKt.IconButton($onBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$NotificationInboxButtonKt.f64lambda$1877231241, $composer, 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit NotificationInboxScreen$lambda$11$1$0$0(MutableState $confirmDeleteAll$delegate) {
        NotificationInboxScreen$lambda$7($confirmDeleteAll$delegate, true);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -777502964, startOffset = 6944, endOffset = 7174)
    @Composable
    private static final Unit NotificationInboxScreen$lambda$11$1(MutableState $confirmDeleteAll$delegate, State $messages$delegate, RowScope $this$TopAppBar, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$TopAppBar, "$this$TopAppBar");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-777502964, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous>.<anonymous> (NotificationInboxButton.kt:151)");
            }
            if (!(!NotificationInboxScreen$lambda$1($messages$delegate).isEmpty())) {
                $composer.startReplaceGroup(168037110);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(143962831);
                boolean invalid$iv = $composer.changed($confirmDeleteAll$delegate);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return NotificationInboxScreen$lambda$11$1$0$0(r0);
                    };
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                ComposableSingletons$NotificationInboxButtonKt composableSingletons$NotificationInboxButtonKt = ComposableSingletons$NotificationInboxButtonKt.INSTANCE;
                ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$NotificationInboxButtonKt.lambda$1044563556, $composer, 805306368, 510);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Object NotificationInboxScreen$lambda$12$0$2$0$0(NotificationInbox.SavedMessage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getEntry().getId();
    }

    private static final Unit NotificationInboxScreen$lambda$12$0$2$0(State $messages$delegate, final MutableState $selectedId$delegate, final CoroutineScope $scope, final MutableState $error$delegate, final NotificationInbox $inbox, final long $ownerId, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final List<NotificationInbox.SavedMessage> listNotificationInboxScreen$lambda$1 = NotificationInboxScreen$lambda$1($messages$delegate);
        final Function1 key$iv = NotificationInboxButtonKt::NotificationInboxScreen$lambda$12$0$2$0$0;
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButtonKt$NotificationInboxScreen$lambda$12$0$2$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyColumn.items(listNotificationInboxScreen$lambda$1.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButtonKt$NotificationInboxScreen$lambda$12$0$2$0$$inlined$items$default$2
            private Object invoke(int index) {
                return key$iv.invoke(listNotificationInboxScreen$lambda$1.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return key$iv.invoke(listNotificationInboxScreen$lambda$1.get(((Number) p1).intValue()));
            }
        } : null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButtonKt$NotificationInboxScreen$lambda$12$0$2$0$$inlined$items$default$3
            private Object invoke(int index) {
                return contentType$iv.invoke(listNotificationInboxScreen$lambda$1.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke(listNotificationInboxScreen$lambda$1.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButtonKt$NotificationInboxScreen$lambda$12$0$2$0$$inlined$items$default$4
            @FunctionKeyMeta(key = 802480018, startOffset = 8961, endOffset = 8999)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                BorderStroke borderStroke;
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                }
                NotificationInbox.SavedMessage saved = (NotificationInbox.SavedMessage) listNotificationInboxScreen$lambda$1.get(it);
                $composer.startReplaceGroup(-703818626);
                NotificationEntry message = saved.getEntry();
                NotificationInbox.EpisodeNotice episode = saved.getEpisode();
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, $composer, 24576, 14);
                if (message.is_read()) {
                    $composer.startReplaceGroup(-703653832);
                    $composer.endReplaceGroup();
                    borderStroke = null;
                } else {
                    $composer.startReplaceGroup(-299792759);
                    BorderStroke borderStroke2 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
                    $composer.endReplaceGroup();
                    borderStroke = borderStroke2;
                }
                CardKt.Card(modifierFillMaxWidth$default, (Shape) null, cardColors, (CardElevation) null, borderStroke, ComposableLambdaKt.rememberComposableLambda(-1692744333, true, new NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1($selectedId$delegate, message, $scope, $error$delegate, $inbox, $ownerId, saved, episode), $composer, 54), $composer, 196614, 10);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                BorderStroke borderStroke;
                LazyItemScope lazyItemScope = (LazyItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, i, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                    }
                    NotificationInbox.SavedMessage savedMessage = (NotificationInbox.SavedMessage) listNotificationInboxScreen$lambda$1.get(iIntValue);
                    composer.startReplaceGroup(-703818626);
                    NotificationEntry entry = savedMessage.getEntry();
                    NotificationInbox.EpisodeNotice episode = savedMessage.getEpisode();
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainerHigh-0d7_KjU(), 0L, 0L, 0L, composer, 24576, 14);
                    if (entry.is_read()) {
                        composer.startReplaceGroup(-703653832);
                        composer.endReplaceGroup();
                        borderStroke = null;
                    } else {
                        composer.startReplaceGroup(-299792759);
                        BorderStroke borderStroke2 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, 6).getPrimary-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
                        composer.endReplaceGroup();
                        borderStroke = borderStroke2;
                    }
                    CardKt.Card(modifierFillMaxWidth$default, (Shape) null, cardColors, (CardElevation) null, borderStroke, ComposableLambdaKt.rememberComposableLambda(-1692744333, true, new NotificationInboxButtonKt$NotificationInboxScreen$2$1$3$1$2$1($selectedId$delegate, entry, $scope, $error$delegate, $inbox, $ownerId, savedMessage, episode), composer, 54), composer, 196614, 10);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    private static final void NotificationInboxScreen$lambda$14$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit NotificationInboxScreen$lambda$14$3$0(MutableState $selectedId$delegate) {
        $selectedId$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1126659948, startOffset = 13981, endOffset = 14004)
    @Composable
    private static final Unit NotificationInboxScreen$lambda$14$6(NotificationEntry $message, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1126659948, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous>.<anonymous> (NotificationInboxButton.kt:270)");
            }
            TextKt.Text-Nvy7gAk($message.getTitle(), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit NotificationInboxScreen$lambda$14$7$0$0$0$0(ColumnScope $this_Column, UriHandler $uriHandler, String $url, MutableState $videoError$delegate) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            $uriHandler.openUri($url);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        $videoError$delegate.setValue(Boolean.valueOf(Result.isFailure-impl(obj)));
        return Unit.INSTANCE;
    }

    private static final Unit NotificationInboxScreen$lambda$14$4$0$0(MutableState $selectedId$delegate) {
        $selectedId$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -538711664, startOffset = 14743, endOffset = 14809)
    @Composable
    private static final Unit NotificationInboxScreen$lambda$14$4(MutableState $selectedId$delegate, Composer $composer, int $changed) {
        Object obj;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-538711664, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous>.<anonymous> (NotificationInboxButton.kt:283)");
            }
            boolean invalid$iv = $composer.changed($selectedId$delegate);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return NotificationInboxScreen$lambda$14$4$0$0(r0);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$NotificationInboxButtonKt composableSingletons$NotificationInboxButtonKt = ComposableSingletons$NotificationInboxButtonKt.INSTANCE;
            ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$NotificationInboxButtonKt.f65lambda$549706291, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1314797842, startOffset = 14839, endOffset = 14997)
    @Composable
    private static final Unit NotificationInboxScreen$lambda$14$5(MutableState $selectedId$delegate, CoroutineScope $scope, MutableState $error$delegate, NotificationInbox $inbox, NotificationEntry $message, long $ownerId, Composer $composer, int $changed) {
        Object obj;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1314797842, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous>.<anonymous> (NotificationInboxButton.kt:284)");
            }
            boolean invalid$iv = $composer.changed($selectedId$delegate) | $composer.changedInstance($scope) | $composer.changed($error$delegate) | $composer.changedInstance($inbox) | $composer.changedInstance($message) | $composer.changed($ownerId);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return NotificationInboxScreen$lambda$14$5$0$0(r0, r1, r2, r3, r4, r5);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$NotificationInboxButtonKt composableSingletons$NotificationInboxButtonKt = ComposableSingletons$NotificationInboxButtonKt.INSTANCE;
            ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$NotificationInboxButtonKt.lambda$1303803215, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit NotificationInboxScreen$lambda$14$5$0$0(MutableState $selectedId$delegate, NotificationInbox $inbox, NotificationEntry $message, long $ownerId, CoroutineScope $scope, MutableState $error$delegate) {
        $selectedId$delegate.setValue(null);
        NotificationInboxScreen$perform($scope, $error$delegate, new NotificationInboxButtonKt$NotificationInboxScreen$4$3$1$1$1($inbox, $message, $ownerId, null));
        return Unit.INSTANCE;
    }

    private static final Unit NotificationInboxScreen$lambda$15$0(MutableState $confirmDeleteAll$delegate) {
        NotificationInboxScreen$lambda$7($confirmDeleteAll$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1850448554, startOffset = 15297, endOffset = 15447)
    @Composable
    private static final Unit NotificationInboxScreen$lambda$16(MutableState $confirmDeleteAll$delegate, CoroutineScope $scope, MutableState $error$delegate, NotificationInbox $inbox, long $ownerId, Composer $composer, int $changed) {
        Object obj;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1850448554, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous> (NotificationInboxButton.kt:294)");
            }
            boolean invalid$iv = $composer.changed($confirmDeleteAll$delegate) | $composer.changedInstance($scope) | $composer.changed($error$delegate) | $composer.changedInstance($inbox) | $composer.changed($ownerId);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return NotificationInboxScreen$lambda$16$0$0(r0, r1, r2, r3, r4);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$NotificationInboxButtonKt composableSingletons$NotificationInboxButtonKt = ComposableSingletons$NotificationInboxButtonKt.INSTANCE;
            ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$NotificationInboxButtonKt.lambda$1700287693, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit NotificationInboxScreen$lambda$16$0$0(MutableState $confirmDeleteAll$delegate, NotificationInbox $inbox, long $ownerId, CoroutineScope $scope, MutableState $error$delegate) {
        NotificationInboxScreen$lambda$7($confirmDeleteAll$delegate, false);
        NotificationInboxScreen$perform($scope, $error$delegate, new NotificationInboxButtonKt$NotificationInboxScreen$6$1$1$1($inbox, $ownerId, null));
        return Unit.INSTANCE;
    }

    private static final Unit NotificationInboxScreen$lambda$17$0$0(MutableState $confirmDeleteAll$delegate) {
        NotificationInboxScreen$lambda$7($confirmDeleteAll$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -115538200, startOffset = 15473, endOffset = 15548)
    @Composable
    private static final Unit NotificationInboxScreen$lambda$17(MutableState $confirmDeleteAll$delegate, Composer $composer, int $changed) {
        Object obj;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-115538200, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous> (NotificationInboxButton.kt:298)");
            }
            boolean invalid$iv = $composer.changed($confirmDeleteAll$delegate);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return NotificationInboxScreen$lambda$17$0$0(r0);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ComposableSingletons$NotificationInboxButtonKt composableSingletons$NotificationInboxButtonKt = ComposableSingletons$NotificationInboxButtonKt.INSTANCE;
            ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$NotificationInboxButtonKt.f66lambda$265699061, $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String notificationDate(long time) {
        return StringsKt.replace$default(StringsKt.take(Instant.Companion.fromEpochMilliseconds(time).toString(), 16), 'T', ' ', false, 4, (Object) null) + " UTC";
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:46:0x0100  */
    /* JADX WARN: Code duplicated, block: B:48:0x010b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0166  */
    /* JADX WARN: Code duplicated, block: B:54:0x0171  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:59:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01df  */
    /* JADX WARN: Code duplicated, block: B:68:0x0207  */
    /* JADX WARN: Code duplicated, block: B:70:0x0212  */
    /* JADX WARN: Code duplicated, block: B:75:0x029d  */
    /* JADX WARN: Code duplicated, block: B:78:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:81:0x02c0 A[RETURN] */
    @FunctionKeyMeta(key = 157539914, startOffset = 3493, endOffset = 4495)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    private static void NotificationInboxButton(Function0<Unit> function0, Modifier modifier, Function4<? super Long, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function4, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Scope scope$iv;
        boolean invalid$iv$iv;
        Object obj;
        NotificationInbox inbox;
        Scope scope$iv2;
        boolean invalid$iv$iv2;
        Object obj2;
        SessionState sessionState;
        SessionState.LoggedIn loggedIn;
        long id;
        long ownerId;
        boolean invalid$iv;
        Object obj3;
        User user;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(157539914);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if ((i & 4) != 0) {
                if (($changed & 384) == 0) {
                    i4 = $dirty;
                    if ($composer2.changedInstance(function4)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                }
                if (($dirty & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 4) != 0) {
                        function4 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(157539914, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButton (NotificationInboxButton.kt:78)");
                    }
                    scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                    invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                    Object it$iv$iv = $composer2.rememberedValue();
                    if (!invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                        Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                        $composer2.updateRememberedValue(value$iv$iv);
                        obj = value$iv$iv;
                    } else {
                        obj = it$iv$iv;
                    }
                    inbox = (NotificationInbox) obj;
                    scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
                    invalid$iv$iv2 = $composer2.changed((Object) null) | $composer2.changed(scope$iv2);
                    Object it$iv$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv$iv2 || it$iv$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv$iv2 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                        $composer2.updateRememberedValue(value$iv$iv2);
                        obj2 = value$iv$iv2;
                    } else {
                        obj2 = it$iv$iv2;
                    }
                    sessionState = (SessionState) FlowExtKt.collectAsStateWithLifecycle(((SessionManager) obj2).getSessionState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7).getValue();
                    if (sessionState instanceof SessionState.LoggedIn) {
                        loggedIn = (SessionState.LoggedIn) sessionState;
                    } else {
                        loggedIn = null;
                    }
                    if (loggedIn != null) {
                        user = loggedIn.getUser();
                        if (user != null) {
                            id = user.getId();
                        } else {
                            id = 0;
                        }
                    } else {
                        id = 0;
                    }
                    ownerId = id;
                    invalid$iv = $composer2.changed(inbox) | $composer2.changed(ownerId);
                    Object it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = inbox.unreadCount(ownerId);
                        $composer2.updateRememberedValue(value$iv);
                        obj3 = value$iv;
                    } else {
                        obj3 = it$iv;
                    }
                    Flow countFlow = (Flow) obj3;
                    $composer2.startMovableGroup(1072018852, Long.valueOf(ownerId));
                    State unread$delegate = FlowExtKt.collectAsStateWithLifecycle(countFlow, 0L, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 48, 14);
                    $composer2.endMovableGroup();
                    Function4<? super Long, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function5 = function4;
                    BadgeKt.BadgedBox(ComposableLambdaKt.rememberComposableLambda(1301274834, true, (v1, v2, v3) -> {
                        return NotificationInboxButton$lambda$3(r2, v1, v2, v3);
                    }, $composer2, 54), modifier, ComposableLambdaKt.rememberComposableLambda(-67185776, true, (v3, v4, v5) -> {
                        return NotificationInboxButton$lambda$4(r4, r5, r6, v3, v4, v5);
                    }, $composer2, 54), $composer2, 390 | (112 & $dirty), 0);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier2 = modifier;
                    Function4<? super Long, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function6 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                        return NotificationInboxButton$lambda$5(r1, r2, r3, r4, r5, v5, v6);
                    });
                }
            }
            i4 = $dirty;
            i5 = 384;
            $dirty = i4 | i5;
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    function4 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(157539914, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButton (NotificationInboxButton.kt:78)");
                }
                scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                Object it$iv$iv3 = $composer2.rememberedValue();
                if (invalid$iv$iv) {
                    Object value$iv$iv3 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv3);
                    obj = value$iv$iv3;
                } else {
                    Object value$iv$iv4 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv4);
                    obj = value$iv$iv4;
                }
                inbox = (NotificationInbox) obj;
                scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
                invalid$iv$iv2 = $composer2.changed((Object) null) | $composer2.changed(scope$iv2);
                Object it$iv$iv4 = $composer2.rememberedValue();
                if (invalid$iv$iv2) {
                    Object value$iv$iv5 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv5);
                    obj2 = value$iv$iv5;
                } else {
                    Object value$iv$iv6 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv6);
                    obj2 = value$iv$iv6;
                }
                sessionState = (SessionState) FlowExtKt.collectAsStateWithLifecycle(((SessionManager) obj2).getSessionState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7).getValue();
                if (sessionState instanceof SessionState.LoggedIn) {
                    loggedIn = (SessionState.LoggedIn) sessionState;
                } else {
                    loggedIn = null;
                }
                if (loggedIn != null) {
                    user = loggedIn.getUser();
                    if (user != null) {
                        id = user.getId();
                    } else {
                        id = 0;
                    }
                } else {
                    id = 0;
                }
                ownerId = id;
                invalid$iv = $composer2.changed(inbox) | $composer2.changed(ownerId);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv2 = inbox.unreadCount(ownerId);
                    $composer2.updateRememberedValue(value$iv2);
                    obj3 = value$iv2;
                } else {
                    Object value$iv3 = inbox.unreadCount(ownerId);
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                }
                Flow countFlow2 = (Flow) obj3;
                $composer2.startMovableGroup(1072018852, Long.valueOf(ownerId));
                State unread$delegate2 = FlowExtKt.collectAsStateWithLifecycle(countFlow2, 0L, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 48, 14);
                $composer2.endMovableGroup();
                Function4<? super Long, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function7 = function4;
                BadgeKt.BadgedBox(ComposableLambdaKt.rememberComposableLambda(1301274834, true, (v1, v2, v3) -> {
                    return NotificationInboxButton$lambda$3(r2, v1, v2, v3);
                }, $composer2, 54), modifier, ComposableLambdaKt.rememberComposableLambda(-67185776, true, (v3, v4, v5) -> {
                    return NotificationInboxButton$lambda$4(r4, r5, r6, v3, v4, v5);
                }, $composer2, 54), $composer2, 390 | (112 & $dirty), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                Function4<? super Long, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function8 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return NotificationInboxButton$lambda$5(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if ((i & 4) != 0) {
            if (($changed & 384) == 0) {
                i4 = $dirty;
                if ($composer2.changedInstance(function4)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    function4 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(157539914, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButton (NotificationInboxButton.kt:78)");
                }
                scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                Object it$iv$iv5 = $composer2.rememberedValue();
                if (invalid$iv$iv) {
                    Object value$iv$iv7 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv7);
                    obj = value$iv$iv7;
                } else {
                    Object value$iv$iv8 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv8);
                    obj = value$iv$iv8;
                }
                inbox = (NotificationInbox) obj;
                scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
                invalid$iv$iv2 = $composer2.changed((Object) null) | $composer2.changed(scope$iv2);
                Object it$iv$iv6 = $composer2.rememberedValue();
                if (invalid$iv$iv2) {
                    Object value$iv$iv9 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv9);
                    obj2 = value$iv$iv9;
                } else {
                    Object value$iv$iv10 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv10);
                    obj2 = value$iv$iv10;
                }
                sessionState = (SessionState) FlowExtKt.collectAsStateWithLifecycle(((SessionManager) obj2).getSessionState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7).getValue();
                if (sessionState instanceof SessionState.LoggedIn) {
                    loggedIn = (SessionState.LoggedIn) sessionState;
                } else {
                    loggedIn = null;
                }
                if (loggedIn != null) {
                    user = loggedIn.getUser();
                    if (user != null) {
                        id = user.getId();
                    } else {
                        id = 0;
                    }
                } else {
                    id = 0;
                }
                ownerId = id;
                invalid$iv = $composer2.changed(inbox) | $composer2.changed(ownerId);
                Object it$iv3 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv4 = inbox.unreadCount(ownerId);
                    $composer2.updateRememberedValue(value$iv4);
                    obj3 = value$iv4;
                } else {
                    Object value$iv5 = inbox.unreadCount(ownerId);
                    $composer2.updateRememberedValue(value$iv5);
                    obj3 = value$iv5;
                }
                Flow countFlow3 = (Flow) obj3;
                $composer2.startMovableGroup(1072018852, Long.valueOf(ownerId));
                State unread$delegate3 = FlowExtKt.collectAsStateWithLifecycle(countFlow3, 0L, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 48, 14);
                $composer2.endMovableGroup();
                Function4<? super Long, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function9 = function4;
                BadgeKt.BadgedBox(ComposableLambdaKt.rememberComposableLambda(1301274834, true, (v1, v2, v3) -> {
                    return NotificationInboxButton$lambda$3(r2, v1, v2, v3);
                }, $composer2, 54), modifier, ComposableLambdaKt.rememberComposableLambda(-67185776, true, (v3, v4, v5) -> {
                    return NotificationInboxButton$lambda$4(r4, r5, r6, v3, v4, v5);
                }, $composer2, 54), $composer2, 390 | (112 & $dirty), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                Function4<? super Long, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function10 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return NotificationInboxButton$lambda$5(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i4 = $dirty;
        i5 = 384;
        $dirty = i4 | i5;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 4) != 0) {
                function4 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(157539914, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButton (NotificationInboxButton.kt:78)");
            }
            scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
            invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
            Object it$iv$iv7 = $composer2.rememberedValue();
            if (invalid$iv$iv) {
                Object value$iv$iv11 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv11);
                obj = value$iv$iv11;
            } else {
                Object value$iv$iv12 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv12);
                obj = value$iv$iv12;
            }
            inbox = (NotificationInbox) obj;
            scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
            invalid$iv$iv2 = $composer2.changed((Object) null) | $composer2.changed(scope$iv2);
            Object it$iv$iv8 = $composer2.rememberedValue();
            if (invalid$iv$iv2) {
                Object value$iv$iv13 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv13);
                obj2 = value$iv$iv13;
            } else {
                Object value$iv$iv14 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv14);
                obj2 = value$iv$iv14;
            }
            sessionState = (SessionState) FlowExtKt.collectAsStateWithLifecycle(((SessionManager) obj2).getSessionState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7).getValue();
            if (sessionState instanceof SessionState.LoggedIn) {
                loggedIn = (SessionState.LoggedIn) sessionState;
            } else {
                loggedIn = null;
            }
            if (loggedIn != null) {
                user = loggedIn.getUser();
                if (user != null) {
                    id = user.getId();
                } else {
                    id = 0;
                }
            } else {
                id = 0;
            }
            ownerId = id;
            invalid$iv = $composer2.changed(inbox) | $composer2.changed(ownerId);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv6 = inbox.unreadCount(ownerId);
                $composer2.updateRememberedValue(value$iv6);
                obj3 = value$iv6;
            } else {
                Object value$iv7 = inbox.unreadCount(ownerId);
                $composer2.updateRememberedValue(value$iv7);
                obj3 = value$iv7;
            }
            Flow countFlow4 = (Flow) obj3;
            $composer2.startMovableGroup(1072018852, Long.valueOf(ownerId));
            State unread$delegate4 = FlowExtKt.collectAsStateWithLifecycle(countFlow4, 0L, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 48, 14);
            $composer2.endMovableGroup();
            Function4<? super Long, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function11 = function4;
            BadgeKt.BadgedBox(ComposableLambdaKt.rememberComposableLambda(1301274834, true, (v1, v2, v3) -> {
                return NotificationInboxButton$lambda$3(r2, v1, v2, v3);
            }, $composer2, 54), modifier, ComposableLambdaKt.rememberComposableLambda(-67185776, true, (v3, v4, v5) -> {
                return NotificationInboxButton$lambda$4(r4, r5, r6, v3, v4, v5);
            }, $composer2, 54), $composer2, 390 | (112 & $dirty), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            Function4<? super Long, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function12 = function4;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return NotificationInboxButton$lambda$5(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0160  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 158171891, startOffset = 4509, endOffset = 4870)
    @Composable
    public static final void NotificationInboxRoute(Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        long id;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(158171891);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(158171891, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxRoute (NotificationInboxButton.kt:99)");
            }
            Scope scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
            boolean invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
            Object it$iv$iv = $composer2.rememberedValue();
            if (invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv);
                obj = value$iv$iv;
            } else {
                obj = it$iv$iv;
            }
            NotificationInbox inbox = (NotificationInbox) obj;
            Scope scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
            boolean invalid$iv$iv2 = $composer2.changed((Object) null) | $composer2.changed(scope$iv2);
            Object it$iv$iv2 = $composer2.rememberedValue();
            if (invalid$iv$iv2 || it$iv$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv$iv2 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv2);
                obj2 = value$iv$iv2;
            } else {
                obj2 = it$iv$iv2;
            }
            SessionState sessionState = (SessionState) FlowExtKt.collectAsStateWithLifecycle(((SessionManager) obj2).getSessionState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7).getValue();
            SessionState.LoggedIn loggedIn = sessionState instanceof SessionState.LoggedIn ? (SessionState.LoggedIn) sessionState : null;
            if (loggedIn != null) {
                User user = loggedIn.getUser();
                if (user != null) {
                    id = user.getId();
                } else {
                    id = 0;
                }
            } else {
                id = 0;
            }
            long ownerId = id;
            NotificationInboxScreen(inbox, ownerId, function0, $composer2, NotificationInbox.$stable | (896 & ($dirty << 6)));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return NotificationInboxRoute$lambda$1(r1, r2, v2, v3);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2146316710, startOffset = 7207, endOffset = 13707)
    @Composable
    private static final Unit NotificationInboxScreen$lambda$12(State $messages$delegate, MutableState $selectedId$delegate, CoroutineScope $scope, MutableState $error$delegate, NotificationInbox $inbox, long $ownerId, PaddingValues padding, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(padding, "padding");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(padding) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2146316710, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous> (NotificationInboxButton.kt:158)");
            }
            Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            String it = (String) ((State) $error$delegate).getValue();
            if (it == null) {
                $composer.startReplaceGroup(-1796381132);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1796381131);
                TextKt.Text-Nvy7gAk(it, PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 48, 0, 262136);
                Unit unit = Unit.INSTANCE;
                $composer.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            if (NotificationInboxScreen$lambda$1($messages$delegate).isEmpty()) {
                $composer.startReplaceGroup(-1796241786);
                Modifier modifier$iv2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Modifier modifier$iv3 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, 54);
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
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.EmptyBox, null, Dp.constructor-impl(132.0f), $composer, 390, 2);
                TextKt.Text-Nvy7gAk("No tienes notificaciones", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                $composer.endNode();
                $composer.endNode();
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-612113322);
                Modifier modifier = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), 0.0f, 2, (Object) null);
                LazyListState lazyListState = null;
                PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(16.0f), 1, (Object) null);
                boolean z = false;
                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(16.0f));
                Alignment.Horizontal horizontal = null;
                FlingBehavior flingBehavior = null;
                boolean z2 = false;
                OverscrollEffect overscrollEffect = null;
                LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
                boolean invalid$iv = $composer.changed($messages$delegate) | $composer.changed($selectedId$delegate) | $composer.changedInstance($scope) | $composer.changed($error$delegate) | $composer.changedInstance($inbox) | $composer.changed($ownerId);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (v6) -> {
                        return NotificationInboxScreen$lambda$12$0$2$0(r0, r1, r2, r3, r4, r5, v6);
                    };
                    modifier = modifier;
                    lazyListState = null;
                    paddingValues = paddingValues;
                    z = false;
                    vertical = vertical;
                    horizontal = null;
                    flingBehavior = null;
                    z2 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                LazyDslKt.LazyColumn(modifier, lazyListState, paddingValues, z, vertical, horizontal, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer, 24966, 0, 1002);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -199905195, startOffset = 14025, endOffset = 14713)
    @Composable
    private static final Unit NotificationInboxScreen$lambda$14$7(NotificationEntry $message, NotificationInbox.SavedMessage $saved, MutableState $videoError$delegate, UriHandler $uriHandler, Composer $composer, int $changed) {
        Object obj;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-199905195, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxScreen.<anonymous>.<anonymous> (NotificationInboxButton.kt:271)");
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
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
            ColumnScope $this$NotificationInboxScreen_u24lambda_u2414_u247_u240 = ColumnScopeInstance.INSTANCE;
            if (!StringsKt.isBlank($message.getBody())) {
                $composer.startReplaceGroup(718689853);
                TextKt.Text-Nvy7gAk($message.getBody(), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(804566263);
                $composer.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(notificationDate($message.getSent_at()), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelSmall(), $composer, 0, 0, 131070);
            String url = $saved.getVideoUrl();
            if (url == null) {
                $composer.startReplaceGroup(804710443);
            } else {
                $composer.startReplaceGroup(804710444);
                boolean invalid$iv = $composer.changed($videoError$delegate) | $composer.changedInstance($uriHandler) | $composer.changed(url);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return NotificationInboxScreen$lambda$14$7$0$0$0$0(r0, r1, r2, r3);
                    };
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                ComposableSingletons$NotificationInboxButtonKt composableSingletons$NotificationInboxButtonKt = ComposableSingletons$NotificationInboxButtonKt.INSTANCE;
                ButtonKt.Button((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$NotificationInboxButtonKt.lambda$1333181917, $composer, 805306368, 510);
                if (((Boolean) ((State) $videoError$delegate).getValue()).booleanValue()) {
                    $composer.startReplaceGroup(-883209030);
                    TextKt.Text-Nvy7gAk("No se pudo abrir el video.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262138);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-883090827);
                    $composer.endReplaceGroup();
                }
            }
            $composer.endReplaceGroup();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0077  */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:26:0x0094  */
    /* JADX WARN: Code duplicated, block: B:27:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:46:0x0115  */
    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    /* JADX WARN: Code duplicated, block: B:52:0x017b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0186  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:59:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:68:0x021c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0227  */
    /* JADX WARN: Code duplicated, block: B:75:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c2  */
    private static final Unit NotificationInboxButton$lambda$5(Function0 $onClick, Modifier $modifier, Function4 $button, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Scope scopeCurrentKoinScope;
        boolean zChanged;
        Object obj;
        NotificationInbox notificationInbox;
        Scope scopeCurrentKoinScope2;
        boolean zChanged2;
        Object obj2;
        SessionState sessionState;
        SessionState.LoggedIn loggedIn;
        long id;
        long j;
        boolean zChanged3;
        Object obj3;
        User user;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Function4 function4 = $button;
        Modifier modifier = $modifier;
        Intrinsics.checkNotNullParameter($onClick, "onClick");
        Composer composerStartRestartGroup = $composer.startRestartGroup(157539914);
        int i5 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i5 |= composerStartRestartGroup.changedInstance($onClick) ? 4 : 2;
        }
        if (($$default & 2) == 0) {
            if ((iUpdateChangedFlags & 48) == 0) {
                i = i5;
                i2 = composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            if (($$default & 4) != 0) {
                if ((iUpdateChangedFlags & 384) == 0) {
                    i3 = i5;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i4 = 256;
                    } else {
                        i4 = 128;
                    }
                }
                if ((i5 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                    if (($$default & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (($$default & 4) != 0) {
                        function4 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(157539914, i5, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButton (NotificationInboxButton.kt:78)");
                    }
                    scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
                    zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        Object obj4 = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                        composerStartRestartGroup.updateRememberedValue(obj4);
                        obj = obj4;
                    } else {
                        obj = objRememberedValue;
                    }
                    notificationInbox = (NotificationInbox) obj;
                    scopeCurrentKoinScope2 = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
                    zChanged2 = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope2);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Object obj5 = Scope.get$default(scopeCurrentKoinScope2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                        composerStartRestartGroup.updateRememberedValue(obj5);
                        obj2 = obj5;
                    } else {
                        obj2 = objRememberedValue2;
                    }
                    sessionState = (SessionState) FlowExtKt.collectAsStateWithLifecycle(((SessionManager) obj2).getSessionState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7).getValue();
                    if (sessionState instanceof SessionState.LoggedIn) {
                        loggedIn = (SessionState.LoggedIn) sessionState;
                    } else {
                        loggedIn = null;
                    }
                    if (loggedIn != null) {
                        user = loggedIn.getUser();
                        if (user != null) {
                            id = user.getId();
                        } else {
                            id = 0;
                        }
                    } else {
                        id = 0;
                    }
                    j = id;
                    zChanged3 = composerStartRestartGroup.changed(notificationInbox) | composerStartRestartGroup.changed(j);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                        Flow<Long> flowUnreadCount = notificationInbox.unreadCount(j);
                        composerStartRestartGroup.updateRememberedValue(flowUnreadCount);
                        obj3 = flowUnreadCount;
                    } else {
                        obj3 = objRememberedValue3;
                    }
                    composerStartRestartGroup.startMovableGroup(1072018852, Long.valueOf(j));
                    State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle((Flow) obj3, 0L, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 48, 14);
                    composerStartRestartGroup.endMovableGroup();
                    Function4 function5 = function4;
                    BadgeKt.BadgedBox(ComposableLambdaKt.rememberComposableLambda(1301274834, true, (v1, v2, v3) -> {
                        return NotificationInboxButton$lambda$3(r2, v1, v2, v3);
                    }, composerStartRestartGroup, 54), modifier, ComposableLambdaKt.rememberComposableLambda(-67185776, true, (v3, v4, v5) -> {
                        return NotificationInboxButton$lambda$4(r4, r5, r6, v3, v4, v5);
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 390 | (112 & i5), 0);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier2 = modifier;
                    Function4 function6 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                        return NotificationInboxButton$lambda$5(r1, r2, r3, r4, r5, v5, v6);
                    });
                }
                return Unit.INSTANCE;
            }
            i3 = i5;
            i4 = 384;
            i5 = i3 | i4;
            if ((i5 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                if (($$default & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (($$default & 4) != 0) {
                    function4 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(157539914, i5, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButton (NotificationInboxButton.kt:78)");
                }
                scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
                zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    Object obj6 = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(obj6);
                    obj = obj6;
                } else {
                    Object obj7 = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(obj7);
                    obj = obj7;
                }
                notificationInbox = (NotificationInbox) obj;
                scopeCurrentKoinScope2 = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
                zChanged2 = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope2);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    Object obj8 = Scope.get$default(scopeCurrentKoinScope2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(obj8);
                    obj2 = obj8;
                } else {
                    Object obj9 = Scope.get$default(scopeCurrentKoinScope2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(obj9);
                    obj2 = obj9;
                }
                sessionState = (SessionState) FlowExtKt.collectAsStateWithLifecycle(((SessionManager) obj2).getSessionState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7).getValue();
                if (sessionState instanceof SessionState.LoggedIn) {
                    loggedIn = (SessionState.LoggedIn) sessionState;
                } else {
                    loggedIn = null;
                }
                if (loggedIn != null) {
                    user = loggedIn.getUser();
                    if (user != null) {
                        id = user.getId();
                    } else {
                        id = 0;
                    }
                } else {
                    id = 0;
                }
                j = id;
                zChanged3 = composerStartRestartGroup.changed(notificationInbox) | composerStartRestartGroup.changed(j);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChanged3) {
                    Flow<Long> flowUnreadCount2 = notificationInbox.unreadCount(j);
                    composerStartRestartGroup.updateRememberedValue(flowUnreadCount2);
                    obj3 = flowUnreadCount2;
                } else {
                    Flow<Long> flowUnreadCount3 = notificationInbox.unreadCount(j);
                    composerStartRestartGroup.updateRememberedValue(flowUnreadCount3);
                    obj3 = flowUnreadCount3;
                }
                composerStartRestartGroup.startMovableGroup(1072018852, Long.valueOf(j));
                State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle((Flow) obj3, 0L, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 48, 14);
                composerStartRestartGroup.endMovableGroup();
                Function4 function7 = function4;
                BadgeKt.BadgedBox(ComposableLambdaKt.rememberComposableLambda(1301274834, true, (v1, v2, v3) -> {
                    return NotificationInboxButton$lambda$3(r2, v1, v2, v3);
                }, composerStartRestartGroup, 54), modifier, ComposableLambdaKt.rememberComposableLambda(-67185776, true, (v3, v4, v5) -> {
                    return NotificationInboxButton$lambda$4(r4, r5, r6, v3, v4, v5);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 390 | (112 & i5), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                Function4 function8 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return NotificationInboxButton$lambda$5(r1, r2, r3, r4, r5, v5, v6);
                });
            }
            return Unit.INSTANCE;
        }
        i = i5;
        i2 = 48;
        i5 = i | i2;
        if (($$default & 4) != 0) {
            if ((iUpdateChangedFlags & 384) == 0) {
                i3 = i5;
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
            }
            if ((i5 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                if (($$default & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (($$default & 4) != 0) {
                    function4 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(157539914, i5, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButton (NotificationInboxButton.kt:78)");
                }
                scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
                zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    Object obj10 = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(obj10);
                    obj = obj10;
                } else {
                    Object obj11 = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(obj11);
                    obj = obj11;
                }
                notificationInbox = (NotificationInbox) obj;
                scopeCurrentKoinScope2 = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
                zChanged2 = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope2);
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    Object obj12 = Scope.get$default(scopeCurrentKoinScope2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(obj12);
                    obj2 = obj12;
                } else {
                    Object obj13 = Scope.get$default(scopeCurrentKoinScope2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(obj13);
                    obj2 = obj13;
                }
                sessionState = (SessionState) FlowExtKt.collectAsStateWithLifecycle(((SessionManager) obj2).getSessionState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7).getValue();
                if (sessionState instanceof SessionState.LoggedIn) {
                    loggedIn = (SessionState.LoggedIn) sessionState;
                } else {
                    loggedIn = null;
                }
                if (loggedIn != null) {
                    user = loggedIn.getUser();
                    if (user != null) {
                        id = user.getId();
                    } else {
                        id = 0;
                    }
                } else {
                    id = 0;
                }
                j = id;
                zChanged3 = composerStartRestartGroup.changed(notificationInbox) | composerStartRestartGroup.changed(j);
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (zChanged3) {
                    Flow<Long> flowUnreadCount4 = notificationInbox.unreadCount(j);
                    composerStartRestartGroup.updateRememberedValue(flowUnreadCount4);
                    obj3 = flowUnreadCount4;
                } else {
                    Flow<Long> flowUnreadCount5 = notificationInbox.unreadCount(j);
                    composerStartRestartGroup.updateRememberedValue(flowUnreadCount5);
                    obj3 = flowUnreadCount5;
                }
                composerStartRestartGroup.startMovableGroup(1072018852, Long.valueOf(j));
                State stateCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle((Flow) obj3, 0L, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 48, 14);
                composerStartRestartGroup.endMovableGroup();
                Function4 function9 = function4;
                BadgeKt.BadgedBox(ComposableLambdaKt.rememberComposableLambda(1301274834, true, (v1, v2, v3) -> {
                    return NotificationInboxButton$lambda$3(r2, v1, v2, v3);
                }, composerStartRestartGroup, 54), modifier, ComposableLambdaKt.rememberComposableLambda(-67185776, true, (v3, v4, v5) -> {
                    return NotificationInboxButton$lambda$4(r4, r5, r6, v3, v4, v5);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 390 | (112 & i5), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                Function4 function10 = function4;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return NotificationInboxButton$lambda$5(r1, r2, r3, r4, r5, v5, v6);
                });
            }
            return Unit.INSTANCE;
        }
        i3 = i5;
        i4 = 384;
        i5 = i3 | i4;
        if ((i5 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
            if (($$default & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (($$default & 4) != 0) {
                function4 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(157539914, i5, -1, "com.darkdeveloper.kawaiianimes.ui.notifications.NotificationInboxButton (NotificationInboxButton.kt:78)");
            }
            scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
            zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                Object obj14 = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                composerStartRestartGroup.updateRememberedValue(obj14);
                obj = obj14;
            } else {
                Object obj15 = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(NotificationInbox.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                composerStartRestartGroup.updateRememberedValue(obj15);
                obj = obj15;
            }
            notificationInbox = (NotificationInbox) obj;
            scopeCurrentKoinScope2 = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
            zChanged2 = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope2);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                Object obj16 = Scope.get$default(scopeCurrentKoinScope2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                composerStartRestartGroup.updateRememberedValue(obj16);
                obj2 = obj16;
            } else {
                Object obj17 = Scope.get$default(scopeCurrentKoinScope2, Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                composerStartRestartGroup.updateRememberedValue(obj17);
                obj2 = obj17;
            }
            sessionState = (SessionState) FlowExtKt.collectAsStateWithLifecycle(((SessionManager) obj2).getSessionState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7).getValue();
            if (sessionState instanceof SessionState.LoggedIn) {
                loggedIn = (SessionState.LoggedIn) sessionState;
            } else {
                loggedIn = null;
            }
            if (loggedIn != null) {
                user = loggedIn.getUser();
                if (user != null) {
                    id = user.getId();
                } else {
                    id = 0;
                }
            } else {
                id = 0;
            }
            j = id;
            zChanged3 = composerStartRestartGroup.changed(notificationInbox) | composerStartRestartGroup.changed(j);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                Flow<Long> flowUnreadCount6 = notificationInbox.unreadCount(j);
                composerStartRestartGroup.updateRememberedValue(flowUnreadCount6);
                obj3 = flowUnreadCount6;
            } else {
                Flow<Long> flowUnreadCount7 = notificationInbox.unreadCount(j);
                composerStartRestartGroup.updateRememberedValue(flowUnreadCount7);
                obj3 = flowUnreadCount7;
            }
            composerStartRestartGroup.startMovableGroup(1072018852, Long.valueOf(j));
            State stateCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle((Flow) obj3, 0L, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 48, 14);
            composerStartRestartGroup.endMovableGroup();
            Function4 function11 = function4;
            BadgeKt.BadgedBox(ComposableLambdaKt.rememberComposableLambda(1301274834, true, (v1, v2, v3) -> {
                return NotificationInboxButton$lambda$3(r2, v1, v2, v3);
            }, composerStartRestartGroup, 54), modifier, ComposableLambdaKt.rememberComposableLambda(-67185776, true, (v3, v4, v5) -> {
                return NotificationInboxButton$lambda$4(r4, r5, r6, v3, v4, v5);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 390 | (112 & i5), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            Function4 function12 = function4;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return NotificationInboxButton$lambda$5(r1, r2, r3, r4, r5, v5, v6);
            });
        }
        return Unit.INSTANCE;
    }
}
