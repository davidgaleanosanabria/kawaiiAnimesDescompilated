package com.darkdeveloper.kawaiianimes.ui.common;

import java.awt.Toolkit;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.StringSelection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClipboardUtils.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/common/ClipboardUtils_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"copyToClipboard", "", "text", "", "KawaiiAnimesKMP:composeApp"})
public final class ClipboardUtils_desktopKt {
    private static void copyToClipboard(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(text), (ClipboardOwner) null);
    }
}
