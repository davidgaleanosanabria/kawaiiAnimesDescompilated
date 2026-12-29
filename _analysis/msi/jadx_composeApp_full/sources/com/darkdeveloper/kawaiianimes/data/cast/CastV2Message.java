package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: CastV2Message.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/CastV2Message.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nÊ\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001c"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/CastV2Message;", "", "source", "", "destination", "namespace", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSource", "()Ljava/lang/String;", "getDestination", "getNamespace", "getPayload", "encode", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class CastV2Message {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final String source;
    private final String destination;
    private final String namespace;
    private final String payload;

    @JvmField
    private static int $stable;
    private static final int PROTOCOL_VERSION = 0;
    private static final int PAYLOAD_STRING = 0;
    private static int MAX_FRAME_BYTES = 1048576;

    private String component1() {
        return this.source;
    }

    private String component2() {
        return this.destination;
    }

    private String component3() {
        return this.namespace;
    }

    private String component4() {
        return this.payload;
    }

    private static CastV2Message copy(String source, String destination, String namespace, String payload) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new CastV2Message(source, destination, namespace, payload);
    }

    public final String toString() {
        return "CastV2Message(source=" + this.source + ", destination=" + this.destination + ", namespace=" + this.namespace + ", payload=" + this.payload + ")";
    }

    public final int hashCode() {
        return (((((this.source.hashCode() * 31) + this.destination.hashCode()) * 31) + this.namespace.hashCode()) * 31) + this.payload.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastV2Message)) {
            return false;
        }
        CastV2Message castV2Message = (CastV2Message) other;
        return Intrinsics.areEqual(this.source, castV2Message.source) && Intrinsics.areEqual(this.destination, castV2Message.destination) && Intrinsics.areEqual(this.namespace, castV2Message.namespace) && Intrinsics.areEqual(this.payload, castV2Message.payload);
    }

    public CastV2Message(String source, String destination, String namespace, String payload) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.source = source;
        this.destination = destination;
        this.namespace = namespace;
        this.payload = payload;
    }

    public final String getSource() {
        return this.source;
    }

    private String getDestination() {
        return this.destination;
    }

    public final String getNamespace() {
        return this.namespace;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final byte[] encode() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Companion.access$writeVarintField(INSTANCE, out, 1, 0);
        Companion.access$writeStringField(INSTANCE, out, 2, this.source);
        Companion.access$writeStringField(INSTANCE, out, 3, this.destination);
        Companion.access$writeStringField(INSTANCE, out, 4, this.namespace);
        Companion.access$writeVarintField(INSTANCE, out, 5, 0);
        Companion.access$writeStringField(INSTANCE, out, 6, this.payload);
        byte[] byteArray = out.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX INFO: compiled from: CastV2Message.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/CastV2Message$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J$\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0014\u0010\u0018\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u001c\u0010\u001b\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u001c\u0010\u001d\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/CastV2Message$Companion;", "", "<init>", "()V", "PROTOCOL_VERSION", "", "PAYLOAD_STRING", "MAX_FRAME_BYTES", "write", "", "stream", "Ljava/io/OutputStream;", "message", "Lcom/darkdeveloper/kawaiianimes/data/cast/CastV2Message;", "read", "Ljava/io/InputStream;", "decode", "body", "", "readVarint", "Lkotlin/Pair;", "", "bytes", "start", "writeVarint", "Ljava/io/ByteArrayOutputStream;", "value", "writeVarintField", "field", "writeStringField", "", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nCastV2Message.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastV2Message.kt\ncom/darkdeveloper/kawaiianimes/data/cast/CastV2Message$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1#2:116\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static void write(OutputStream stream, CastV2Message message) throws IOException {
            Intrinsics.checkNotNullParameter(stream, "stream");
            Intrinsics.checkNotNullParameter(message, "message");
            byte[] body = message.encode();
            byte[] header = {(byte) (body.length >>> 24), (byte) (body.length >>> 16), (byte) (body.length >>> 8), (byte) body.length};
            stream.write(header);
            stream.write(body);
            stream.flush();
        }

        public final CastV2Message read(InputStream stream) throws IOException {
            Intrinsics.checkNotNullParameter(stream, "stream");
            DataInputStream input = new DataInputStream(stream);
            int length = input.readInt();
            if (length < 0 || length > 1048576) {
                throw new EOFException("Trama Cast inválida: " + length);
            }
            byte[] p0 = new byte[length];
            input.readFully(p0);
            Intrinsics.checkNotNullParameter(p0, "body");
            String str = "";
            String str2 = "";
            String str3 = "";
            String str4 = "";
            int iIntValue = 0;
            while (true) {
                int i = iIntValue;
                if (i < p0.length) {
                    Pair<Long, Integer> varint = readVarint(p0, i);
                    long jLongValue = ((Number) varint.component1()).longValue();
                    int iIntValue2 = ((Number) varint.component2()).intValue();
                    int i2 = (int) (jLongValue >>> 3);
                    switch ((int) (jLongValue & 7)) {
                        case 0:
                            iIntValue = ((Number) readVarint(p0, iIntValue2).getSecond()).intValue();
                            break;
                        case 1:
                        default:
                            throw new EOFException("Tipo de campo Cast no admitido");
                        case 2:
                            Pair<Long, Integer> varint2 = readVarint(p0, iIntValue2);
                            long jLongValue2 = ((Number) varint2.component1()).longValue();
                            int iIntValue3 = ((Number) varint2.component2()).intValue();
                            int i3 = iIntValue3 + ((int) jLongValue2);
                            if (jLongValue2 < 0 || i3 > p0.length) {
                                throw new EOFException("Campo Cast truncado");
                            }
                            String str5 = new String(p0, iIntValue3, (int) jLongValue2, Charsets.UTF_8);
                            switch (i2) {
                                case 2:
                                    str = str5;
                                    break;
                                case 3:
                                    str2 = str5;
                                    break;
                                case 4:
                                    str3 = str5;
                                    break;
                                case 6:
                                    str4 = str5;
                                    break;
                            }
                            iIntValue = i3;
                            break;
                    }
                } else {
                    return new CastV2Message(str, str2, str3, str4);
                }
            }
        }

        private CastV2Message decode(byte[] body) throws EOFException {
            Intrinsics.checkNotNullParameter(body, "body");
            String source = "";
            String destination = "";
            String namespace = "";
            String payload = "";
            int iIntValue = 0;
            while (true) {
                int offset = iIntValue;
                if (offset < body.length) {
                    Pair<Long, Integer> varint = readVarint(body, offset);
                    long tag = ((Number) varint.component1()).longValue();
                    int offset2 = ((Number) varint.component2()).intValue();
                    int field = (int) (tag >>> 3);
                    switch ((int) (tag & 7)) {
                        case 0:
                            iIntValue = ((Number) readVarint(body, offset2).getSecond()).intValue();
                            break;
                        case 1:
                        default:
                            throw new EOFException("Tipo de campo Cast no admitido");
                        case 2:
                            Pair<Long, Integer> varint2 = readVarint(body, offset2);
                            long size = ((Number) varint2.component1()).longValue();
                            int afterSize = ((Number) varint2.component2()).intValue();
                            int end = afterSize + ((int) size);
                            if (size < 0 || end > body.length) {
                                throw new EOFException("Campo Cast truncado");
                            }
                            String text = new String(body, afterSize, (int) size, Charsets.UTF_8);
                            switch (field) {
                                case 2:
                                    source = text;
                                    break;
                                case 3:
                                    destination = text;
                                    break;
                                case 4:
                                    namespace = text;
                                    break;
                                case 6:
                                    payload = text;
                                    break;
                            }
                            iIntValue = end;
                            break;
                    }
                } else {
                    return new CastV2Message(source, destination, namespace, payload);
                }
            }
        }

        private static Pair<Long, Integer> readVarint(byte[] bytes, int start) throws EOFException {
            long result = 0;
            int offset = start;
            for (int shift = 0; offset < bytes.length && shift <= 63; shift += 7) {
                int i = offset;
                offset++;
                byte b = bytes[i];
                result |= ((long) (b & 127)) << shift;
                if ((b & 128) == 0) {
                    return TuplesKt.to(Long.valueOf(result), Integer.valueOf(offset));
                }
            }
            throw new EOFException("Varint Cast truncado");
        }

        private static void writeVarint(ByteArrayOutputStream $this$writeVarint, int value) {
            int i = value;
            while (true) {
                int remaining = i;
                if ((remaining & (-128)) != 0) {
                    $this$writeVarint.write((remaining & 127) | 128);
                    i = remaining >>> 7;
                } else {
                    $this$writeVarint.write(remaining);
                    return;
                }
            }
        }

        private final void writeVarintField(ByteArrayOutputStream $this$writeVarintField, int field, int value) {
            writeVarint($this$writeVarintField, field << 3);
            writeVarint($this$writeVarintField, value);
        }

        private final void writeStringField(ByteArrayOutputStream $this$writeStringField, int field, String value) {
            byte[] bytes = value.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            writeVarint($this$writeStringField, (field << 3) | 2);
            writeVarint($this$writeStringField, bytes.length);
            $this$writeStringField.write(bytes);
        }

        public static final /* synthetic */ void access$writeVarintField(Companion $this, ByteArrayOutputStream $receiver, int field, int value) {
            writeVarint($receiver, field << 3);
            writeVarint($receiver, 0);
        }

        public static final /* synthetic */ void access$writeStringField(Companion $this, ByteArrayOutputStream $receiver, int field, String value) {
            byte[] bytes = value.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            writeVarint($receiver, (field << 3) | 2);
            writeVarint($receiver, bytes.length);
            $receiver.write(bytes);
        }
    }

    private static /* synthetic */ CastV2Message copy$default$629a99e2(CastV2Message castV2Message, String str, String str2, String str3, String str4, int i) {
        if ((i & 1) != 0) {
            str = castV2Message.source;
        }
        if ((i & 2) != 0) {
            str2 = castV2Message.destination;
        }
        if ((i & 4) != 0) {
            str3 = castV2Message.namespace;
        }
        if ((i & 8) != 0) {
            str4 = castV2Message.payload;
        }
        String str5 = str;
        String str6 = str2;
        String str7 = str3;
        String str8 = str4;
        Intrinsics.checkNotNullParameter(str5, "source");
        Intrinsics.checkNotNullParameter(str6, "destination");
        Intrinsics.checkNotNullParameter(str7, "namespace");
        Intrinsics.checkNotNullParameter(str8, "payload");
        return new CastV2Message(str5, str6, str7, str8);
    }
}
