package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qk5 {
    public final /* synthetic */ byte a;

    static {
        int i = qw3.b;
    }

    public /* synthetic */ qk5(byte b) {
        this.a = b;
    }

    public final s2 a(ByteArrayInputStream byteArrayInputStream, qw3 qw3Var) throws jd5 {
        s2 s2Var;
        try {
            int i = byteArrayInputStream.read();
            if (i == -1) {
                s2Var = null;
            } else {
                if ((i & 128) != 0) {
                    i &= 127;
                    int i2 = 7;
                    while (true) {
                        if (i2 < 32) {
                            int i3 = byteArrayInputStream.read();
                            if (i3 == -1) {
                                throw jd5.a();
                            }
                            i |= (i3 & 127) << i2;
                            if ((i3 & 128) == 0) {
                                break;
                            }
                            i2 += 7;
                        } else {
                            while (true) {
                                if (i2 >= 64) {
                                    throw new jd5("CodedInputStream encountered a malformed varint.");
                                }
                                int i4 = byteArrayInputStream.read();
                                if (i4 == -1) {
                                    throw jd5.a();
                                }
                                if ((i4 & 128) == 0) {
                                    break;
                                }
                                i2 += 7;
                            }
                        }
                    }
                }
                pz1 pz1Var = new pz1(new p2(byteArrayInputStream, i, (byte) 0));
                s2Var = (s2) b(pz1Var, qw3Var);
                try {
                    pz1Var.a(0);
                } catch (jd5 e) {
                    e.D = s2Var;
                    throw e;
                }
            }
            if (s2Var == null || s2Var.a()) {
                return s2Var;
            }
            jd5 jd5Var = new jd5(new b72().getMessage());
            jd5Var.D = s2Var;
            throw jd5Var;
        } catch (IOException e2) {
            throw new jd5(e2.getMessage());
        }
    }

    public final Object b(pz1 pz1Var, qw3 qw3Var) {
        switch (this.a) {
            case 0:
                return new sk5(pz1Var);
            case 1:
                return new tk5(pz1Var);
            case 2:
                return new vk5(pz1Var, qw3Var);
            case 3:
                return new al5(pz1Var, qw3Var);
            case 4:
                return new zk5(pz1Var);
            case 5:
                return new hf8(pz1Var, qw3Var);
            case 6:
                return new ff8(pz1Var, qw3Var);
            case 7:
                return new ef8(pz1Var, qw3Var);
            case 8:
                return new kf8(pz1Var, qw3Var);
            case 9:
                return new lf8(pz1Var);
            case 10:
                return new nf8(pz1Var, qw3Var);
            case 11:
                return new pf8(pz1Var, qw3Var);
            case 12:
                return new tf8(pz1Var, qw3Var);
            case 13:
                return new vf8(pz1Var, qw3Var);
            case 14:
                return new yf8(pz1Var, qw3Var);
            case 15:
                return new ag8(pz1Var, qw3Var);
            case 16:
                return new eg8(pz1Var, qw3Var);
            case 17:
                return new gg8(pz1Var, qw3Var);
            case 18:
                return new ig8(pz1Var, qw3Var);
            case 19:
                return new mg8(pz1Var, qw3Var);
            case 20:
                return new lg8(pz1Var);
            case 21:
                return new og8(pz1Var);
            case 22:
                return new tg8(pz1Var, qw3Var);
            case 23:
                return new rg8(pz1Var, qw3Var);
            case 24:
                return new vg8(pz1Var, qw3Var);
            case 25:
                return new yg8(pz1Var, qw3Var);
            case 26:
                return new zg8(pz1Var, qw3Var);
            case 27:
                return new bh8(pz1Var, qw3Var);
            case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                return new fh8(pz1Var);
            default:
                return new gh8(pz1Var, qw3Var);
        }
    }
}
