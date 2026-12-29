package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SyncDtos.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto$$serializer.class */
@Deprecated(message = "This synthesized declaration should not be used directly", level = DeprecationLevel.HIDDEN)
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014Ê\u0001\u0018\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\n\b\u0019\u0012\u0006\b\n0\u001a8\u001bÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, d2 = {"com/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/SyncListsDeltaDto;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "KawaiiAnimesKMP:composeApp", "Lkotlin/Deprecated;", "message", "This synthesized declaration should not be used directly", "level", "Lkotlin/DeprecationLevel;", "HIDDEN", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* synthetic */ class SyncListsDeltaDto$$serializer implements GeneratedSerializer<SyncListsDeltaDto> {
    public static final SyncListsDeltaDto$$serializer INSTANCE = new SyncListsDeltaDto$$serializer();
    private static final SerialDescriptor descriptor;

    @JvmField
    public static final int $stable = 0;

    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    private SyncListsDeltaDto$$serializer() {
    }

    public final void serialize(Encoder encoder, SyncListsDeltaDto value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        SyncListsDeltaDto.write$Self$KawaiiAnimesKMP_composeApp(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
    /* JADX INFO: renamed from: deserialize, reason: merged with bridge method [inline-methods] */
    public final SyncListsDeltaDto m211deserialize(Decoder decoder) throws UnknownFieldException {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        boolean z = true;
        int i = 0;
        ListDeltaDto listDeltaDto = null;
        ListDeltaDto listDeltaDto2 = null;
        ListDeltaDto listDeltaDto3 = null;
        ListDeltaDto listDeltaDto4 = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        String str = null;
        boolean zDecodeBooleanElement = false;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = SyncListsDeltaDto.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            listDeltaDto = (ListDeltaDto) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, ListDeltaDto$$serializer.INSTANCE, (Object) null);
            listDeltaDto2 = (ListDeltaDto) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, ListDeltaDto$$serializer.INSTANCE, (Object) null);
            listDeltaDto3 = (ListDeltaDto) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, ListDeltaDto$$serializer.INSTANCE, (Object) null);
            listDeltaDto4 = (ListDeltaDto) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, ListDeltaDto$$serializer.INSTANCE, (Object) null);
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), (Object) null);
            list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), (Object) null);
            list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), (Object) null);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, (Object) null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
            i = 511;
        } else {
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        listDeltaDto = (ListDeltaDto) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, ListDeltaDto$$serializer.INSTANCE, listDeltaDto);
                        i |= 1;
                        break;
                    case 1:
                        listDeltaDto2 = (ListDeltaDto) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, ListDeltaDto$$serializer.INSTANCE, listDeltaDto2);
                        i |= 2;
                        break;
                    case 2:
                        listDeltaDto3 = (ListDeltaDto) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, ListDeltaDto$$serializer.INSTANCE, listDeltaDto3);
                        i |= 4;
                        break;
                    case 3:
                        listDeltaDto4 = (ListDeltaDto) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, ListDeltaDto$$serializer.INSTANCE, listDeltaDto4);
                        i |= 8;
                        break;
                    case 4:
                        list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), list);
                        i |= 16;
                        break;
                    case 5:
                        list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), list2);
                        i |= 32;
                        break;
                    case 6:
                        list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), list3);
                        i |= 64;
                        break;
                    case 7:
                        str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str);
                        i |= 128;
                        break;
                    case 8:
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
                        i |= 256;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new SyncListsDeltaDto(i, listDeltaDto, listDeltaDto2, listDeltaDto3, listDeltaDto4, list, list2, list3, str, zDecodeBooleanElement);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = SyncListsDeltaDto.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(ListDeltaDto$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ListDeltaDto$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ListDeltaDto$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(ListDeltaDto$$serializer.INSTANCE), lazyArr[4].getValue(), lazyArr[5].getValue(), lazyArr[6].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE};
    }

    public final /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }

    static {
        SerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.darkdeveloper.kawaiianimes.data.remote.dto.SyncListsDeltaDto", INSTANCE, 9);
        pluginGeneratedSerialDescriptor.addElement("f", true);
        pluginGeneratedSerialDescriptor.addElement("w", true);
        pluginGeneratedSerialDescriptor.addElement("v", true);
        pluginGeneratedSerialDescriptor.addElement("wl", true);
        pluginGeneratedSerialDescriptor.addElement("pr", true);
        pluginGeneratedSerialDescriptor.addElement("pd", true);
        pluginGeneratedSerialDescriptor.addElement("progressDeletions", true);
        pluginGeneratedSerialDescriptor.addElement("nextCursor", true);
        pluginGeneratedSerialDescriptor.addElement("hasMore", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }
}
