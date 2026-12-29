/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2={"typedCharacter", "", "Landroidx/compose/ui/input/key/KeyEvent;", "typedCharacter-ZmokQxo", "(Ljava/lang/Object;)Ljava/lang/Character;", "KawaiiAnimesKMP:composeApp"})
public final class TypeToSearchKt {
    /*
     * WARNING - void declaration
     */
    public static final Character typedCharacter-ZmokQxo(Object $this$typedCharacter_u2dZmokQxo) {
        Intrinsics.checkNotNullParameter((Object)$this$typedCharacter_u2dZmokQxo, (String)"$this$typedCharacter");
        if (KeyEvent_desktopKt.isCtrlPressed-ZmokQxo((Object)$this$typedCharacter_u2dZmokQxo) || KeyEvent_desktopKt.isAltPressed-ZmokQxo((Object)$this$typedCharacter_u2dZmokQxo) || KeyEvent_desktopKt.isMetaPressed-ZmokQxo((Object)$this$typedCharacter_u2dZmokQxo)) {
            return null;
        }
        int code = KeyEvent_desktopKt.getUtf16CodePoint-ZmokQxo((Object)$this$typedCharacter_u2dZmokQxo);
        if (code > 0 && Character.isLetterOrDigit(code)) {
            void var0_1;
            return Character.valueOf((char)var0_1);
        }
        return null;
    }
}

