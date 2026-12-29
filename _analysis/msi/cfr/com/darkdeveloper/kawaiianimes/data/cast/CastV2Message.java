/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u00d6\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00ca\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001c"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/CastV2Message;", "", "source", "", "destination", "namespace", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSource", "()Ljava/lang/String;", "getDestination", "getNamespace", "getPayload", "encode", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class CastV2Message {
    public static final Companion Companion = new Companion(0);
    private final String source;
    private final String destination;
    private final String namespace;
    private final String payload;
    @JvmField
    private static int $stable;
    private static final int PROTOCOL_VERSION = 0;
    private static final int PAYLOAD_STRING = 0;
    private static int MAX_FRAME_BYTES = 0x100000;

    /*
     * WARNING - void declaration
     */
    public CastV2Message(String source, String destination, String namespace, String payload) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)source, (String)"source");
        Intrinsics.checkNotNullParameter((Object)destination, (String)"destination");
        Intrinsics.checkNotNullParameter((Object)namespace, (String)"namespace");
        Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
        this.source = var1_1;
        this.destination = var2_2;
        this.namespace = var3_3;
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

    /*
     * WARNING - void declaration
     */
    public final byte[] encode() {
        void var1_1;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.access$writeVarintField(Companion, out, 1, 0);
        com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.access$writeStringField(Companion, out, 2, this.source);
        com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.access$writeStringField(Companion, out, 3, this.destination);
        com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.access$writeStringField(Companion, out, 4, this.namespace);
        com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.access$writeVarintField(Companion, out, 5, 0);
        com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.access$writeStringField(Companion, out, 6, this.payload);
        byte[] byArray = var1_1.toByteArray();
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"toByteArray(...)");
        return byArray;
    }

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

    /*
     * WARNING - void declaration
     */
    private static CastV2Message copy(String source, String destination, String namespace, String payload) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)source, (String)"source");
        Intrinsics.checkNotNullParameter((Object)destination, (String)"destination");
        Intrinsics.checkNotNullParameter((Object)namespace, (String)"namespace");
        Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
        return new CastV2Message(string2, (String)var1_1, (String)var2_2, (String)var3_3);
    }

    private static /* synthetic */ CastV2Message copy$default$629a99e2(CastV2Message object, String string2, String string3, String string4, String string5, int n) {
        if ((n & 1) != 0) {
            string2 = ((CastV2Message)object).source;
        }
        if ((n & 2) != 0) {
            string3 = ((CastV2Message)object).destination;
        }
        if ((n & 4) != 0) {
            string4 = ((CastV2Message)object).namespace;
        }
        if ((n & 8) != 0) {
            string5 = ((CastV2Message)object).payload;
        }
        String string6 = string2;
        String string7 = string3;
        String string8 = string4;
        string4 = string5;
        string3 = string8;
        string2 = string7;
        object = string6;
        Intrinsics.checkNotNullParameter((Object)string6, (String)"source");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"destination");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"namespace");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"payload");
        return new CastV2Message((String)object, string2, string3, string4);
    }

    public final String toString() {
        return "CastV2Message(source=" + this.source + ", destination=" + this.destination + ", namespace=" + this.namespace + ", payload=" + this.payload + ")";
    }

    public final int hashCode() {
        int n = this.source.hashCode();
        n = n * 31 + this.destination.hashCode();
        n = n * 31 + this.namespace.hashCode();
        n = n * 31 + this.payload.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        CastV2Message castV2Message;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastV2Message)) {
            return false;
        }
        castV2Message = castV2Message;
        if (!Intrinsics.areEqual((Object)this.source, (Object)castV2Message.source)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.destination, (Object)castV2Message.destination)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.namespace, (Object)castV2Message.namespace)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.payload, (Object)castV2Message.payload);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J$\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0014\u0010\u0018\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u001c\u0010\u001b\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u001c\u0010\u001d\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/CastV2Message$Companion;", "", "<init>", "()V", "PROTOCOL_VERSION", "", "PAYLOAD_STRING", "MAX_FRAME_BYTES", "write", "", "stream", "Ljava/io/OutputStream;", "message", "Lcom/darkdeveloper/kawaiianimes/data/cast/CastV2Message;", "read", "Ljava/io/InputStream;", "decode", "body", "", "readVarint", "Lkotlin/Pair;", "", "bytes", "start", "writeVarint", "Ljava/io/ByteArrayOutputStream;", "value", "writeVarintField", "field", "writeStringField", "", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nCastV2Message.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastV2Message.kt\ncom/darkdeveloper/kawaiianimes/data/cast/CastV2Message$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1#2:116\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        public static void write(OutputStream stream, CastV2Message message) {
            OutputStream outputStream;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)stream, (String)"stream");
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            byte[] body = message.encode();
            byte[] byArray = new byte[4];
            byte[] byArray2 = byArray;
            byArray[0] = (byte)(body.length >>> 24);
            byArray2[1] = (byte)(body.length >>> 16);
            byArray2[2] = (byte)(body.length >>> 8);
            byArray2[3] = (byte)body.length;
            stream.write(byArray2);
            stream.write((byte[])var1_1);
            outputStream.flush();
        }

        /*
         * WARNING - void declaration
         */
        public final CastV2Message read(InputStream stream) {
            Object object;
            String string2;
            void var2_2;
            byte[] byArray;
            Intrinsics.checkNotNullParameter((Object)stream, (String)"stream");
            DataInputStream input = new DataInputStream(stream);
            int length = input.readInt();
            if (length < 0 || length > 0x100000) {
                throw new EOFException("Trama Cast inv\u00e1lida: " + length);
            }
            byte[] p0 = byArray = new byte[var2_2];
            input.readFully((byte[])string2);
            byte[] body = byArray;
            byArray = object;
            object = this;
            Intrinsics.checkNotNullParameter((Object)byArray, (String)"body");
            object = "";
            string2 = "";
            String string3 = "";
            String string4 = "";
            int n = 0;
            block10: while (n < byArray.length) {
                Pair<Long, Integer> pair = com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.readVarint(byArray, n);
                long l = ((Number)pair.component1()).longValue();
                n = ((Number)pair.component2()).intValue();
                int n2 = (int)(l >>> 3);
                switch ((int)(l & 7L)) {
                    case 0: {
                        n = ((Number)com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.readVarint(byArray, n).getSecond()).intValue();
                        continue block10;
                    }
                    case 2: {
                        Pair<Long, Integer> pair2 = com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.readVarint(byArray, n);
                        long l2 = ((Number)pair2.component1()).longValue();
                        int n3 = ((Number)pair2.component2()).intValue();
                        int n4 = n3 + (int)l2;
                        if (l2 < 0L || n4 > byArray.length) {
                            throw new EOFException("Campo Cast truncado");
                        }
                        String string5 = new String(byArray, n3, (int)l2, Charsets.UTF_8);
                        switch (n2) {
                            case 2: {
                                object = string5;
                                break;
                            }
                            case 3: {
                                string2 = string5;
                                break;
                            }
                            case 4: {
                                string3 = string5;
                                break;
                            }
                            case 6: {
                                string4 = string5;
                            }
                        }
                        n = n4;
                        continue block10;
                    }
                }
                throw new EOFException("Tipo de campo Cast no admitido");
            }
            return new CastV2Message((String)object, string2, string3, string4);
        }

        /*
         * WARNING - void declaration
         */
        private CastV2Message decode(byte[] body) {
            void var3_3;
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)body, (String)"body");
            String source = "";
            String destination = "";
            String namespace = "";
            String payload = "";
            int offset222 = 0;
            block10: while (offset222 < body.length) {
                Pair<Long, Integer> offset222 = com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.readVarint(body, offset222);
                long tag = ((Number)offset222.component1()).longValue();
                offset222 = ((Number)offset222.component2()).intValue();
                int field = (int)(tag >>> 3);
                switch ((int)(tag & 7L)) {
                    case 0: {
                        offset222 = ((Number)com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.readVarint(body, offset222).getSecond()).intValue();
                        continue block10;
                    }
                    case 2: {
                        Pair<Long, Integer> offset222 = com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.readVarint(body, offset222);
                        long size = ((Number)offset222.component1()).longValue();
                        int afterSize = ((Number)offset222.component2()).intValue();
                        int end = afterSize + (int)size;
                        if (size < 0L || end > body.length) {
                            throw new EOFException("Campo Cast truncado");
                        }
                        String text = new String(body, afterSize, (int)size, Charsets.UTF_8);
                        switch (field) {
                            case 2: {
                                source = text;
                                break;
                            }
                            case 3: {
                                destination = text;
                                break;
                            }
                            case 4: {
                                namespace = text;
                                break;
                            }
                            case 6: {
                                payload = text;
                            }
                        }
                        int n = end;
                        continue block10;
                    }
                }
                throw new EOFException("Tipo de campo Cast no admitido");
            }
            return new CastV2Message((String)var2_2, (String)var3_3, namespace, payload);
        }

        /*
         * WARNING - void declaration
         */
        private static Pair<Long, Integer> readVarint(byte[] bytes, int start2) {
            long result2 = 0L;
            int shift = 0;
            while (true) {
                void offset;
                if (offset >= bytes.length || shift > 63) {
                    throw new EOFException("Varint Cast truncado");
                }
                byte by = bytes[offset++];
                result2 |= (long)(by & 0x7F) << shift;
                if ((by & 0x80) == 0) {
                    return TuplesKt.to((Object)result2, (Object)((int)offset));
                }
                shift += 7;
            }
        }

        /*
         * WARNING - void declaration
         */
        private static void writeVarint(ByteArrayOutputStream $this$writeVarint, int value) {
            void var1_1;
            ByteArrayOutputStream byteArrayOutputStream;
            int remaining = value;
            while ((remaining & 0xFFFFFF80) != 0) {
                $this$writeVarint.write(remaining & 0x7F | 0x80);
                remaining >>>= 7;
            }
            byteArrayOutputStream.write((int)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        private final void writeVarintField(ByteArrayOutputStream $this$writeVarintField, int field, int value) {
            void var3_3;
            void var1_1;
            void var2_2;
            com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.writeVarint($this$writeVarintField, (int)(var2_2 << 3));
            com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.writeVarint((ByteArrayOutputStream)var1_1, (int)var3_3);
        }

        /*
         * WARNING - void declaration
         */
        private final void writeStringField(ByteArrayOutputStream $this$writeStringField, int field, String value) {
            void var3_3;
            void var1_1;
            void var2_2;
            byte[] byArray = value.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            byte[] bytes = byArray;
            com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.writeVarint($this$writeStringField, var2_2 << 3 | 2);
            com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.writeVarint($this$writeStringField, bytes.length);
            var1_1.write((byte[])var3_3);
        }

        /*
         * WARNING - void declaration
         */
        public static final /* synthetic */ void access$writeVarintField(Companion $this, ByteArrayOutputStream $receiver, int field, int value) {
            void var2_2;
            void var1_1;
            int n = 0;
            Companion companion = $this;
            com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.writeVarint((ByteArrayOutputStream)var1_1, (int)(var2_2 << 3));
            com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.writeVarint((ByteArrayOutputStream)var1_1, n);
        }

        /*
         * WARNING - void declaration
         */
        public static final /* synthetic */ void access$writeStringField(Companion $this, ByteArrayOutputStream $receiver, int field, String value) {
            void var2_2;
            void var1_1;
            void var3_3;
            Object object = $this;
            byte[] byArray = var3_3.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            object = byArray;
            com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.writeVarint((ByteArrayOutputStream)var1_1, var2_2 << 3 | 2);
            com.darkdeveloper.kawaiianimes.data.cast.CastV2Message$Companion.writeVarint((ByteArrayOutputStream)var1_1, ((Object)object).length);
            var1_1.write((byte[])object);
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

