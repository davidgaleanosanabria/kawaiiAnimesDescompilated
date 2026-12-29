package com.darkdeveloper.kawaiianimes.ui.player.screen;

import kotlin.Metadata;

/* JADX INFO: compiled from: PlayerVerticalGestureControls.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGestureController.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&J\b\u0010\u000e\u001a\u00020\u0007H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGestureController;", "", "indicator", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerGestureIndicator;", "getIndicator", "()Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerGestureIndicator;", "startGesture", "", "gesture", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGesture;", "updateGesture", "dragAmount", "", "height", "finishGesture", "KawaiiAnimesKMP:composeApp"})
public interface PlayerVerticalGestureController {
    PlayerGestureIndicator getIndicator();

    void startGesture$14ee50bd();

    void updateGesture$2548a35();

    void finishGesture();
}
