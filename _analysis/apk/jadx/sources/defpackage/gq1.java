package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class gq1 {
    public static final byte[] CHAR_TO_TOKEN;
    public static final char[] ESCAPE_2_CHAR;
    public static final gq1 INSTANCE;

    static {
        gq1 gq1Var = new gq1();
        INSTANCE = gq1Var;
        ESCAPE_2_CHAR = new char[117];
        CHAR_TO_TOKEN = new byte[126];
        gq1Var.initEscape();
        gq1Var.initCharToToken();
    }

    private gq1() {
    }

    private final void initC2ESC(int i, char c) {
        if (c != 'u') {
            ESCAPE_2_CHAR[c] = (char) i;
        }
    }

    private final void initC2TC(int i, byte b) {
        CHAR_TO_TOKEN[i] = b;
    }

    private final void initCharToToken() {
        for (int i = 0; i < 33; i++) {
            initC2TC(i, s1.TC_INVALID);
        }
        initC2TC(9, (byte) 3);
        initC2TC(10, (byte) 3);
        initC2TC(13, (byte) 3);
        initC2TC(32, (byte) 3);
        initC2TC(s1.COMMA, (byte) 4);
        initC2TC(s1.COLON, (byte) 5);
        initC2TC(s1.BEGIN_OBJ, (byte) 6);
        initC2TC(s1.END_OBJ, (byte) 7);
        initC2TC(s1.BEGIN_LIST, (byte) 8);
        initC2TC(s1.END_LIST, (byte) 9);
        initC2TC(s1.STRING, (byte) 1);
        initC2TC(s1.STRING_ESC, (byte) 2);
    }

    private final void initEscape() {
        for (int i = 0; i < 32; i++) {
            initC2ESC(i, s1.UNICODE_ESC);
        }
        initC2ESC(8, 'b');
        initC2ESC(9, 't');
        initC2ESC(10, 'n');
        initC2ESC(12, 'f');
        initC2ESC(13, 'r');
        initC2ESC('/', '/');
        initC2ESC(s1.STRING, s1.STRING);
        initC2ESC(s1.STRING_ESC, s1.STRING_ESC);
    }

    private final void initC2TC(char c, byte b) {
        initC2TC((int) c, b);
    }

    private final void initC2ESC(char c, char c2) {
        initC2ESC((int) c, c2);
    }
}
