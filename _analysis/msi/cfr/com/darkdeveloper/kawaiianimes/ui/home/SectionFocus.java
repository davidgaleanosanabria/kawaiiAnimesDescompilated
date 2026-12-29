/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.home.SectionKeys;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000e\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u000e\u00a2\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001e\u00ca\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006 "}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/home/SectionFocus;", "", "slot", "", "active", "", "scrollRequest", "Lkotlin/Pair;", "focusedIndex", "keyboardMode", "onFocus", "Lkotlin/Function0;", "", "onIndexChange", "Lkotlin/Function1;", "register", "Lcom/darkdeveloper/kawaiianimes/ui/home/SectionKeys;", "<init>", "(IZLkotlin/Pair;IZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getSlot", "()I", "getActive", "()Z", "getScrollRequest", "()Lkotlin/Pair;", "getFocusedIndex", "getKeyboardMode", "getOnFocus", "()Lkotlin/jvm/functions/Function0;", "getOnIndexChange", "()Lkotlin/jvm/functions/Function1;", "getRegister", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SectionFocus {
    private final int slot;
    private final boolean active;
    private final Pair<Integer, Integer> scrollRequest;
    private final int focusedIndex;
    private final boolean keyboardMode;
    private final Function0<Unit> onFocus;
    private final Function1<Integer, Unit> onIndexChange;
    private final Function1<SectionKeys, Unit> register;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public SectionFocus(int slot, boolean active, Pair<Integer, Integer> scrollRequest, int focusedIndex, boolean keyboardMode, Function0<Unit> onFocus, Function1<? super Integer, Unit> onIndexChange, Function1<? super SectionKeys, Unit> register2) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(onFocus, (String)"onFocus");
        Intrinsics.checkNotNullParameter(onIndexChange, (String)"onIndexChange");
        Intrinsics.checkNotNullParameter(register2, (String)"register");
        this.slot = var1_1;
        this.active = var2_2;
        this.scrollRequest = var3_3;
        this.focusedIndex = focusedIndex;
        this.keyboardMode = keyboardMode;
        this.onFocus = onFocus;
        this.onIndexChange = onIndexChange;
        this.register = register2;
    }

    public final int getSlot() {
        return this.slot;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final Pair<Integer, Integer> getScrollRequest() {
        return this.scrollRequest;
    }

    public final int getFocusedIndex() {
        return this.focusedIndex;
    }

    public final boolean getKeyboardMode() {
        return this.keyboardMode;
    }

    public final Function0<Unit> getOnFocus() {
        return this.onFocus;
    }

    public final Function1<Integer, Unit> getOnIndexChange() {
        return this.onIndexChange;
    }

    public final Function1<SectionKeys, Unit> getRegister() {
        return this.register;
    }
}

