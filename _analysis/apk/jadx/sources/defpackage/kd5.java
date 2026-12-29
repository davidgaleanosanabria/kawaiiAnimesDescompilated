package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class kd5 extends IOException {
    public boolean D;

    public static kd5 a() {
        return new kd5("Protocol message had invalid UTF-8.");
    }

    public static gd5 b() {
        return new gd5("Protocol message tag had invalid wire type.");
    }

    public static kd5 c() {
        return new kd5("CodedInputStream encountered a malformed varint.");
    }

    public static kd5 d() {
        return new kd5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static kd5 e() {
        return new kd5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
