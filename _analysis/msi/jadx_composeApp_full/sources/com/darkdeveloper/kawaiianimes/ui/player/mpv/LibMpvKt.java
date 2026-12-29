package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: LibMpv.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpvKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u0010\u0010\n\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0002\u001a+\u0010\u000b\u001a\u00020\f*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000e\"\u00020\u0006¢\u0006\u0002\u0010\u000f\u001a.\u0010\u0010\u001a\u00020\f*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u0012¨\u0006\u0014"}, d2 = {"readNodeProperty", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;", "ctx", "Lcom/sun/jna/Pointer;", "name", "", "decodeMpvNode", "node", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNode;", "decodeMpvNodeList", "command", "", "arguments", "", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;Lcom/sun/jna/Pointer;[Ljava/lang/String;)I", "commandNamed", "commandName", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNamedValue;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nLibMpv.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LibMpv.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpvKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,456:1\n1#2:457\n1745#3:458\n1820#3,3:459\n2208#3,3:462\n2208#3,3:469\n2208#3,3:472\n12850#4:465\n13197#4,3:466\n*S KotlinDebug\n*F\n+ 1 LibMpv.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpvKt\n*L\n283#1:458\n283#1:459,3\n292#1:462,3\n318#1:469,3\n347#1:472,3\n312#1:465\n312#1:466,3\n*E\n"})
public final class LibMpvKt {
    public static final MpvNodeValue readNodeProperty(LibMpv $this$readNodeProperty, Pointer ctx, String name) {
        Intrinsics.checkNotNullParameter($this$readNodeProperty, "<this>");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(name, "name");
        MpvNode root = new MpvNode();
        root.write();
        Pointer pointer = root.getPointer();
        Intrinsics.checkNotNullExpressionValue(pointer, "getPointer(...)");
        if ($this$readNodeProperty.mpv_get_property(ctx, name, 6, pointer) < 0) {
            return null;
        }
        try {
            return decodeMpvNode(root);
        } finally {
            Pointer pointer2 = root.getPointer();
            Intrinsics.checkNotNullExpressionValue(pointer2, "getPointer(...)");
            $this$readNodeProperty.mpv_free_node_contents(pointer2);
        }
    }

    public static final MpvNodeValue decodeMpvNode(MpvNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        node.read();
        switch (node.format) {
            case 1:
                node.u.setType(Pointer.class);
                node.u.read();
                Pointer pointer = node.u.pointer;
                String string = pointer != null ? pointer.getString(0L) : null;
                if (string == null) {
                    string = "";
                }
                return new MpvNodeValue.Text(string);
            case 2:
            case 6:
            default:
                return MpvNodeValue.Empty.INSTANCE;
            case 3:
                node.u.setType(Integer.TYPE);
                node.u.read();
                return new MpvNodeValue.Flag(node.u.flag != 0);
            case 4:
                node.u.setType(Long.TYPE);
                node.u.read();
                return new MpvNodeValue.Integer(node.u.int64);
            case 5:
                node.u.setType(Double.TYPE);
                node.u.read();
                return new MpvNodeValue.Decimal(node.u.doubleValue);
            case 7:
            case 8:
                return decodeMpvNodeList(node);
        }
    }

    private static final MpvNodeValue decodeMpvNodeList(MpvNode node) {
        String key;
        node.u.setType(Pointer.class);
        node.u.read();
        Pointer listPointer = node.u.pointer;
        if (listPointer == null) {
            return MpvNodeValue.Empty.INSTANCE;
        }
        MpvNodeList list = new MpvNodeList(listPointer);
        list.read();
        int count = RangesKt.coerceIn(list.num, 0, 4096);
        Pointer valuesPointer = list.values;
        if (count == 0 || valuesPointer == null) {
            return node.format == 8 ? new MpvNodeValue.MapValue(MapsKt.emptyMap()) : new MpvNodeValue.ArrayValue(CollectionsKt.emptyList());
        }
        long nodeSize = new MpvNode().size();
        Iterable $this$map$iv = RangesKt.until(0, count);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        IntIterator it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = it.nextInt();
            Pointer pointerShare = valuesPointer.share(((long) item$iv$iv) * nodeSize);
            Intrinsics.checkNotNullExpressionValue(pointerShare, "share(...)");
            destination$iv$iv.add(decodeMpvNode(new MpvNode(pointerShare)));
        }
        List values = (List) destination$iv$iv;
        if (node.format != 8) {
            return new MpvNodeValue.ArrayValue(values);
        }
        Pointer keysPointer = list.keys;
        if (keysPointer == null) {
            return new MpvNodeValue.MapValue(MapsKt.emptyMap());
        }
        LinkedHashMap mapped = new LinkedHashMap(count);
        List $this$forEachIndexed$iv = values;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index = index$iv;
            index$iv++;
            if (index < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MpvNodeValue value = (MpvNodeValue) item$iv;
            Pointer pointer = keysPointer.getPointer(((long) index) * ((long) Native.POINTER_SIZE));
            if (pointer != null && (key = pointer.getString(0L)) != null) {
                mapped.put(key, value);
            }
        }
        return new MpvNodeValue.MapValue(mapped);
    }

    public static final int command(LibMpv $this$command, Pointer ctx, String... arguments) {
        Intrinsics.checkNotNullParameter($this$command, "<this>");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (!(!(arguments.length == 0))) {
            throw new IllegalArgumentException("Un comando mpv no puede estar vacío".toString());
        }
        Collection destination$iv$iv = new ArrayList(arguments.length);
        for (String str : arguments) {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            Memory memory = new Memory(((long) bytes.length) + 1);
            memory.setString(0L, str, Charsets.UTF_8.name());
            destination$iv$iv.add(memory);
        }
        Iterable encodedArguments = (List) destination$iv$iv;
        Memory pointers = new Memory((((long) arguments.length) + 1) * ((long) Native.POINTER_SIZE));
        Iterable $this$forEachIndexed$iv = encodedArguments;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index = index$iv;
            index$iv++;
            if (index < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            pointers.setPointer(((long) index) * ((long) Native.POINTER_SIZE), (Memory) item$iv);
        }
        pointers.setPointer(((long) arguments.length) * ((long) Native.POINTER_SIZE), (Pointer) null);
        return $this$command.mpv_command(ctx, (Pointer) pointers);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int commandNamed(LibMpv $this$commandNamed, Pointer ctx, String commandName, Map<String, ? extends MpvNamedValue> map) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$commandNamed, "<this>");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(commandName, "commandName");
        Intrinsics.checkNotNullParameter(map, "arguments");
        LinkedHashMap entries = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("name", new MpvNamedValue.Text(commandName))});
        entries.putAll(map);
        Structure[] array = new MpvNode().toArray(entries.size());
        Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvNode>");
        MpvNode[] values = (MpvNode[]) array;
        Pointer memory = new Memory(((long) entries.size()) * ((long) Native.POINTER_SIZE));
        ArrayList retainedStrings = new ArrayList(entries.size() << 1);
        Iterable iterableEntrySet = entries.entrySet();
        Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
        Iterable $this$forEachIndexed$iv = iterableEntrySet;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index = index$iv;
            index$iv++;
            if (index < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry = (Map.Entry) item$iv;
            Intrinsics.checkNotNull(entry);
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            String key2 = (String) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            MpvNamedValue value2 = (MpvNamedValue) value;
            byte[] bytes = key2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            Pointer memory2 = new Memory(((long) bytes.length) + 1);
            memory2.setString(0L, key2, Charsets.UTF_8.name());
            retainedStrings.add(memory2);
            memory.setPointer(((long) index) * ((long) Native.POINTER_SIZE), memory2);
            MpvNode node = values[index];
            switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), MpvNamedValue.Text.class, MpvNamedValue.Integer.class, MpvNamedValue.Flag.class).dynamicInvoker().invoke(value2, 0) /* invoke-custom */) {
                case 0:
                    byte[] bytes2 = ((MpvNamedValue.Text) value2).getValue().getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    Pointer memory3 = new Memory(((long) bytes2.length) + 1);
                    memory3.setString(0L, ((MpvNamedValue.Text) value2).getValue(), Charsets.UTF_8.name());
                    retainedStrings.add(memory3);
                    node.u.setType(Pointer.class);
                    node.u.pointer = memory3;
                    node.format = 1;
                    break;
                case 1:
                    node.u.setType(Long.TYPE);
                    node.u.int64 = ((MpvNamedValue.Integer) value2).getValue();
                    node.format = 4;
                    break;
                case 2:
                    node.u.setType(Integer.TYPE);
                    node.u.flag = ((MpvNamedValue.Flag) value2).getValue() ? 1 : 0;
                    node.format = 3;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            node.write();
        }
        MpvNodeList $this$commandNamed_u24lambda_u242 = new MpvNodeList();
        $this$commandNamed_u24lambda_u242.num = entries.size();
        MpvNode mpvNode = (MpvNode) ArraysKt.firstOrNull(values);
        $this$commandNamed_u24lambda_u242.values = mpvNode != null ? mpvNode.getPointer() : null;
        $this$commandNamed_u24lambda_u242.keys = memory;
        $this$commandNamed_u24lambda_u242.write();
        MpvNode $this$commandNamed_u24lambda_u243 = new MpvNode();
        $this$commandNamed_u24lambda_u243.u.setType(Pointer.class);
        $this$commandNamed_u24lambda_u243.u.pointer = $this$commandNamed_u24lambda_u242.getPointer();
        $this$commandNamed_u24lambda_u243.format = 8;
        $this$commandNamed_u24lambda_u243.write();
        return $this$commandNamed.mpv_command_node(ctx, $this$commandNamed_u24lambda_u243, null);
    }
}
