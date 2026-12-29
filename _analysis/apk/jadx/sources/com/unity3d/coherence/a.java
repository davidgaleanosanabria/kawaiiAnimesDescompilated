package com.unity3d.coherence;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends BroadcastReceiver {
    public final /* synthetic */ Coherence a;

    public a(Coherence coherence) {
        this.a = coherence;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.a.batteryIntent = intent;
    }
}
