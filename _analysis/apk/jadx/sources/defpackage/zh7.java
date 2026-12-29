package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class zh7 implements rqb {
    public final /* synthetic */ byte a;
    public final Object[] b;

    public zh7(byte b, boolean z) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = new Object[]{Boolean.valueOf(z)};
                break;
            case 7:
                this.b = new Object[]{Boolean.valueOf(z)};
                break;
            default:
                this.b = new Object[]{Boolean.valueOf(z)};
                break;
        }
    }

    @Override // defpackage.rqb
    public final String a() {
        switch (this.a) {
            case 0:
                return "ADVIEWER";
            case 1:
                return "ADVIEWER";
            case 2:
                return "ADVIEWER";
            case 3:
                return "ADVIEWER";
            case 4:
                return "ADVIEWER";
            case 5:
                return "ADVIEWER";
            case 6:
                return "ADVIEWER";
            case 7:
                return "ADVIEWER";
            case 8:
                return "ADVIEWER";
            case 9:
                return "REQUEST";
            default:
                return "REQUEST";
        }
    }

    @Override // defpackage.rqb
    public final String getName() {
        switch (this.a) {
            case 0:
                return "ON_ACTIVITY_DESTROY";
            case 1:
                return "ON_ALLOWED_PII_CHANGE";
            case 2:
                return "ON_DOWNLOAD_PROGRESS";
            case 3:
                return "ON_FOCUS_CHANGE";
            case 4:
                return "ON_MUTE_CHANGE";
            case 5:
                return "ON_PRIVACY_FSM_CHANGE";
            case 6:
                return "ON_USER_CONSENT_CHANGE";
            case 7:
                return "ON_VISIBILITY_CHANGE";
            case 8:
                return "ON_VOLUME_CHANGE";
            case 9:
                return "COMPLETE";
            default:
                return "FAILED";
        }
    }

    @Override // defpackage.rqb
    public final Object[] getParameters() {
        byte b = this.a;
        return this.b;
    }

    public zh7() {
        this.a = (byte) 0;
        this.b = new Object[0];
    }

    public zh7(double d) {
        this.a = (byte) 8;
        this.b = new Object[]{Double.valueOf(d)};
    }

    public zh7(String str, byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new Object[]{str};
                break;
            case 6:
                this.b = new Object[]{str};
                break;
            default:
                this.b = new Object[]{str};
                break;
        }
    }

    public zh7(List list, byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = list.toArray(new Object[0]);
                break;
            default:
                this.b = list.toArray(new Object[0]);
                break;
        }
    }

    public zh7(String str, Integer num, long j, Long l, boolean z, String str2, String str3) {
        this.a = (byte) 2;
        this.b = new Object[]{str, num, Long.valueOf(j), l, Boolean.valueOf(z), str2, str3};
    }
}
