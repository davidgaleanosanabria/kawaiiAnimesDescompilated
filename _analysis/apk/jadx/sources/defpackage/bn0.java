package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bn0 extends AudioDeviceCallback {
    public final /* synthetic */ en0 a;

    public bn0(en0 en0Var) {
        this.a = en0Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.c();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        en0 en0Var = this.a;
        if (iib.m(en0Var.i, audioDeviceInfoArr)) {
            en0Var.i = null;
        }
        en0Var.c();
    }
}
