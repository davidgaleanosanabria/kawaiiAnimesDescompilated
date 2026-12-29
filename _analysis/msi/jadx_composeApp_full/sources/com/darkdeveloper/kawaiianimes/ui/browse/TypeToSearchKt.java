package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TypeToSearch.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/TypeToSearchKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"typedCharacter", "", "Landroidx/compose/ui/input/key/KeyEvent;", "typedCharacter-ZmokQxo", "(Ljava/lang/Object;)Ljava/lang/Character;", "KawaiiAnimesKMP:composeApp"})
public final class TypeToSearchKt {
    /* JADX INFO: renamed from: typedCharacter-ZmokQxo, reason: not valid java name */
    public static final Character m943typedCharacterZmokQxo(Object $this$typedCharacter_u2dZmokQxo) {
        int code;
        Intrinsics.checkNotNullParameter($this$typedCharacter_u2dZmokQxo, "$this$typedCharacter");
        if (KeyEvent_desktopKt.isCtrlPressed-ZmokQxo($this$typedCharacter_u2dZmokQxo) || KeyEvent_desktopKt.isAltPressed-ZmokQxo($this$typedCharacter_u2dZmokQxo) || KeyEvent_desktopKt.isMetaPressed-ZmokQxo($this$typedCharacter_u2dZmokQxo) || (code = KeyEvent_desktopKt.getUtf16CodePoint-ZmokQxo($this$typedCharacter_u2dZmokQxo)) <= 0 || !Character.isLetterOrDigit(code)) {
            return null;
        }
        return Character.valueOf((char) code);
    }
}
