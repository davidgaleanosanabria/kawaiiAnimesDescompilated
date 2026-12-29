package com.darkdeveloper.kawaiianimes.data.session;

import defpackage.vd4;
import defpackage.y5a;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ String E;

    public /* synthetic */ a(String str, byte b) {
        this.D = b;
        this.E = str;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        boolean zV0;
        byte b = this.D;
        String str = this.E;
        StoredAccount storedAccount = (StoredAccount) obj;
        switch (b) {
            case 0:
                storedAccount.getClass();
                zV0 = y5a.v0(storedAccount.getEmail(), str, true);
                break;
            default:
                storedAccount.getClass();
                zV0 = y5a.v0(storedAccount.getEmail(), str, true);
                break;
        }
        return Boolean.valueOf(zV0);
    }
}
