package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public enum qr3 implements jb5 {
    PUBLIC_ERROR_CODE_UNSPECIFIED(0),
    PUBLIC_ERROR_CODE_TIMEOUT(2),
    PUBLIC_ERROR_CODE_INIT_UNKNOWN(52000),
    PUBLIC_ERROR_CODE_INIT_NOT_FOUND(52001),
    PUBLIC_ERROR_CODE_INIT_MISMATCHED_PLATFORM(52002),
    PUBLIC_ERROR_CODE_INIT_PROTO(52003),
    PUBLIC_ERROR_CODE_INIT_INTERNAL_SYSTEM(52004),
    PUBLIC_ERROR_CODE_INIT_NETWORK(52005),
    PUBLIC_ERROR_CODE_INIT_FILE_SYSTEM(52006),
    PUBLIC_ERROR_CODE_INIT_MISSING_CONTEXT(52007),
    PUBLIC_ERROR_CODE_LOAD_NO_FILL(52100),
    PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED(52101),
    PUBLIC_ERROR_CODE_LOAD_PLACEMENT_NOT_FOUND(52102),
    PUBLIC_ERROR_CODE_LOAD_PROTO(52103),
    PUBLIC_ERROR_CODE_LOAD_UNSUPPORTED_PLACEMENT(52104),
    PUBLIC_ERROR_CODE_LOAD_NETWORK(52105),
    PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM(52106),
    PUBLIC_ERROR_CODE_LOAD_ADVIEWER(52107),
    PUBLIC_ERROR_CODE_SHOW_EXPIRED(52200),
    PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN(52201),
    PUBLIC_ERROR_CODE_SHOW_INTERNAL(52202),
    UNRECOGNIZED(-1);

    public final int D;

    qr3(int i) {
        this.D = i;
    }

    public static qr3 b(int i) {
        if (i == 0) {
            return PUBLIC_ERROR_CODE_UNSPECIFIED;
        }
        if (i == 2) {
            return PUBLIC_ERROR_CODE_TIMEOUT;
        }
        switch (i) {
            case 52000:
                return PUBLIC_ERROR_CODE_INIT_UNKNOWN;
            case 52001:
                return PUBLIC_ERROR_CODE_INIT_NOT_FOUND;
            case 52002:
                return PUBLIC_ERROR_CODE_INIT_MISMATCHED_PLATFORM;
            case 52003:
                return PUBLIC_ERROR_CODE_INIT_PROTO;
            case 52004:
                return PUBLIC_ERROR_CODE_INIT_INTERNAL_SYSTEM;
            case 52005:
                return PUBLIC_ERROR_CODE_INIT_NETWORK;
            case 52006:
                return PUBLIC_ERROR_CODE_INIT_FILE_SYSTEM;
            case 52007:
                return PUBLIC_ERROR_CODE_INIT_MISSING_CONTEXT;
            default:
                switch (i) {
                    case 52100:
                        return PUBLIC_ERROR_CODE_LOAD_NO_FILL;
                    case 52101:
                        return PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED;
                    case 52102:
                        return PUBLIC_ERROR_CODE_LOAD_PLACEMENT_NOT_FOUND;
                    case 52103:
                        return PUBLIC_ERROR_CODE_LOAD_PROTO;
                    case 52104:
                        return PUBLIC_ERROR_CODE_LOAD_UNSUPPORTED_PLACEMENT;
                    case 52105:
                        return PUBLIC_ERROR_CODE_LOAD_NETWORK;
                    case 52106:
                        return PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM;
                    case 52107:
                        return PUBLIC_ERROR_CODE_LOAD_ADVIEWER;
                    default:
                        switch (i) {
                            case 52200:
                                return PUBLIC_ERROR_CODE_SHOW_EXPIRED;
                            case 52201:
                                return PUBLIC_ERROR_CODE_SHOW_ALREADY_SHOWN;
                            case 52202:
                                return PUBLIC_ERROR_CODE_SHOW_INTERNAL;
                            default:
                                return null;
                        }
                }
        }
    }

    @Override // defpackage.jb5
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.D;
        }
        fi3.j("Can't get the number of an unknown enum value.");
        return 0;
    }
}
