/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Memory
 *  com.sun.jna.Native
 *  com.sun.jna.Pointer
 *  com.sun.jna.Structure
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.Charsets
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import com.darkdeveloper.kawaiianimes.ui.player.mpv.LibMpv;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvNamedValue;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvNode;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvNodeList;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvNodeValue;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import java.lang.runtime.SwitchBootstraps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u0010\u0010\n\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0002\u001a+\u0010\u000b\u001a\u00020\f*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000e\"\u00020\u0006\u00a2\u0006\u0002\u0010\u000f\u001a.\u0010\u0010\u001a\u00020\f*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u0012\u00a8\u0006\u0014"}, d2={"readNodeProperty", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNodeValue;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;", "ctx", "Lcom/sun/jna/Pointer;", "name", "", "decodeMpvNode", "node", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNode;", "decodeMpvNodeList", "command", "", "arguments", "", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;Lcom/sun/jna/Pointer;[Ljava/lang/String;)I", "commandNamed", "commandName", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvNamedValue;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nLibMpv.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LibMpv.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpvKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,456:1\n1#2:457\n1745#3:458\n1820#3,3:459\n2208#3,3:462\n2208#3,3:469\n2208#3,3:472\n12850#4:465\n13197#4,3:466\n*S KotlinDebug\n*F\n+ 1 LibMpv.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpvKt\n*L\n283#1:458\n283#1:459,3\n292#1:462,3\n318#1:469,3\n347#1:472,3\n312#1:465\n312#1:466,3\n*E\n"})
public final class LibMpvKt {
    /*
     * WARNING - void declaration
     */
    public static final MpvNodeValue readNodeProperty(LibMpv $this$readNodeProperty, Pointer ctx, String name) {
        void var2_3;
        void var1_1;
        MpvNode mpvNode;
        Intrinsics.checkNotNullParameter((Object)$this$readNodeProperty, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)ctx, (String)"ctx");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Object object = mpvNode = new MpvNode();
        mpvNode.write();
        MpvNode root = mpvNode;
        Pointer pointer = root.getPointer();
        Intrinsics.checkNotNullExpressionValue((Object)pointer, (String)"getPointer(...)");
        int n = $this$readNodeProperty.mpv_get_property((Pointer)var1_1, (String)var2_3, 6, pointer);
        if (n < 0) {
            return null;
        }
        try {
            object = LibMpvKt.decodeMpvNode(root);
        }
        catch (Throwable throwable) {
            LibMpv libMpv;
            void var3_7;
            Pointer pointer2 = var3_7.getPointer();
            Intrinsics.checkNotNullExpressionValue((Object)pointer2, (String)"getPointer(...)");
            libMpv.mpv_free_node_contents(pointer2);
            throw throwable;
        }
        Pointer pointer3 = root.getPointer();
        Intrinsics.checkNotNullExpressionValue((Object)pointer3, (String)"getPointer(...)");
        $this$readNodeProperty.mpv_free_node_contents(pointer3);
        return object;
    }

    public static final MpvNodeValue decodeMpvNode(MpvNode node) {
        Intrinsics.checkNotNullParameter((Object)((Object)node), (String)"node");
        node.read();
        switch (node.format) {
            case 1: {
                node.u.setType(Pointer.class);
                node.u.read();
                Pointer pointer = node.u.pointer;
                String string2 = pointer != null ? pointer.getString(0L) : null;
                if (string2 == null) {
                    string2 = "";
                }
                return new MpvNodeValue.Text(string2);
            }
            case 3: {
                node.u.setType(Integer.TYPE);
                node.u.read();
                return new MpvNodeValue.Flag(node.u.flag != 0);
            }
            case 4: {
                node.u.setType(Long.TYPE);
                node.u.read();
                return new MpvNodeValue.Integer(node.u.int64);
            }
            case 5: {
                node.u.setType(Double.TYPE);
                node.u.read();
                return new MpvNodeValue.Decimal(node.u.doubleValue);
            }
            case 7: 
            case 8: {
                MpvNode mpvNode;
                return LibMpvKt.decodeMpvNodeList(mpvNode);
            }
        }
        return MpvNodeValue.Empty.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final MpvNodeValue decodeMpvNodeList(MpvNode node) {
        Object object;
        int n;
        Iterator $this$mapTo$iv$iv;
        MpvNodeList mpvNodeList;
        node.u.setType(Pointer.class);
        node.u.read();
        Pointer pointer = node.u.pointer;
        if (pointer == null) {
            return MpvNodeValue.Empty.INSTANCE;
        }
        Pointer listPointer = pointer;
        MpvNodeList mpvNodeList2 = mpvNodeList = new MpvNodeList(listPointer);
        mpvNodeList.read();
        MpvNodeList list = mpvNodeList;
        int count = RangesKt.coerceIn((int)list.num, (int)0, (int)4096);
        Pointer valuesPointer = list.values;
        if (count == 0 || valuesPointer == null) {
            if (node.format == 8) {
                return new MpvNodeValue.MapValue(MapsKt.emptyMap());
            }
            return new MpvNodeValue.ArrayValue(CollectionsKt.emptyList());
        }
        long nodeSize = new MpvNode().size();
        Iterable $this$map$iv = (Iterable)RangesKt.until((int)0, (int)count);
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
        while ($this$mapTo$iv$iv.hasNext()) {
            void index;
            int item$iv$iv22;
            n = item$iv$iv22 = ((IntIterator)$this$mapTo$iv$iv).nextInt();
            Collection item$iv$iv22 = destination$iv$iv;
            Pointer pointer2 = valuesPointer.share((long)index * nodeSize);
            Intrinsics.checkNotNullExpressionValue((Object)pointer2, (String)"share(...)");
            item$iv$iv22.add(LibMpvKt.decodeMpvNode(new MpvNode(pointer2)));
        }
        List values = (List)destination$iv$iv;
        if (node.format != 8) {
            return new MpvNodeValue.ArrayValue(values);
        }
        Pointer pointer3 = list.keys;
        if (pointer3 == null) {
            return new MpvNodeValue.MapValue(MapsKt.emptyMap());
        }
        Pointer keysPointer = pointer3;
        Object mapped = new LinkedHashMap(count);
        Iterable $this$forEachIndexed$iv = values;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            void var2_5;
            if ((n = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MpvNodeValue value = (MpvNodeValue)item$iv;
            int index22 = n;
            Object index22 = keysPointer.getPointer((long)index22 * (long)Native.POINTER_SIZE);
            if (index22 == null || (index22 = index22.getString(0L)) == null) continue;
            Object key = index22;
            ((Map)mapped).put(mpvNodeList2, var2_5);
        }
        return new MpvNodeValue.MapValue((Map)object);
    }

    /*
     * WARNING - void declaration
     */
    public static final int command(LibMpv $this$command, Pointer ctx, String ... arguments) {
        void var1_1;
        LibMpv libMpv;
        void var2_2;
        Memory item$iv$iv;
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)$this$command, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)ctx, (String)"ctx");
        Intrinsics.checkNotNullParameter((Object)arguments, (String)"arguments");
        if (!(!(((String[])arguments).length == 0))) {
            String string2 = "Un comando mpv no puede estar vac\u00edo";
            throw new IllegalArgumentException(string2.toString());
        }
        Memory $this$map$iv = arguments;
        Object object = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(((String[])$this$map$iv).length);
        int n = ((void)$this$mapTo$iv$iv).length;
        for (int i = 0; i < n; ++i) {
            void argument;
            item$iv$iv = $this$mapTo$iv$iv[i];
            void var9_12 = item$iv$iv;
            Collection collection = destination$iv$iv;
            byte[] byArray = argument.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            item$iv$iv = $this$map$iv = new Memory((long)byArray.length + 1L);
            $this$map$iv.setString(0L, (String)argument, Charsets.UTF_8.name());
            collection.add($this$map$iv);
        }
        List encodedArguments = (List)destination$iv$iv;
        Memory pointers = new Memory(((long)((String[])arguments).length + 1L) * (long)Native.POINTER_SIZE);
        Iterable $this$forEachIndexed$iv = encodedArguments;
        int index$iv = 0;
        object = object.iterator();
        while (object.hasNext()) {
            void memory;
            Object item$iv = object.next();
            if ((n = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            item$iv$iv = (Memory)item$iv;
            int index = n;
            pointers.setPointer((long)index * (long)Native.POINTER_SIZE, (Pointer)memory);
        }
        pointers.setPointer((long)((void)var2_2).length * (long)Native.POINTER_SIZE, null);
        return libMpv.mpv_command((Pointer)var1_1, (Pointer)pointers);
    }

    /*
     * WARNING - void declaration
     */
    public static final int commandNamed(LibMpv $this$commandNamed, Pointer ctx, String commandName, Map<String, ? extends MpvNamedValue> arguments) {
        void var3_3;
        void var1_1;
        LibMpv libMpv;
        MpvNode mpvNode;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$commandNamed, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)ctx, (String)"ctx");
        Intrinsics.checkNotNullParameter((Object)commandName, (String)"commandName");
        Intrinsics.checkNotNullParameter(arguments, (String)"arguments");
        Pair[] pairArray = new Pair[1];
        Object object = pairArray;
        pairArray[0] = TuplesKt.to((Object)"name", (Object)new MpvNamedValue.Text(commandName));
        object = MapsKt.linkedMapOf((Pair[])object);
        LinkedHashMap linkedHashMap = object;
        ((HashMap)object).putAll(arguments);
        Object entries2 = object;
        Structure[] structureArray = new MpvNode().toArray(((HashMap)entries2).size());
        Intrinsics.checkNotNull((Object)structureArray, (String)"null cannot be cast to non-null type kotlin.Array<com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvNode>");
        MpvNode[] values = (MpvNode[])structureArray;
        Memory keyPointers = new Memory((long)((HashMap)entries2).size() * (long)Native.POINTER_SIZE);
        Object retainedStrings = new ArrayList(((HashMap)entries2).size() << 1);
        Set set = ((LinkedHashMap)entries2).entrySet();
        Intrinsics.checkNotNullExpressionValue(set, (String)"<get-entries>(...)");
        Iterable $this$forEachIndexed$iv = set;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            Memory memory;
            int n;
            if ((n = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            item$iv = (Map.Entry)item$iv;
            int index = n;
            Intrinsics.checkNotNull(item$iv);
            Object k = item$iv.getKey();
            Intrinsics.checkNotNullExpressionValue(k, (String)"component1(...)");
            String key = (String)k;
            Object v = item$iv.getValue();
            Intrinsics.checkNotNullExpressionValue(v, (String)"component2(...)");
            MpvNamedValue value = (MpvNamedValue)v;
            byte[] byArray = key.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            Memory memory2 = memory = new Memory((long)byArray.length + 1L);
            memory.setString(0L, key, Charsets.UTF_8.name());
            Memory keyMemory = memory;
            ((Collection)retainedStrings).add(keyMemory);
            keyPointers.setPointer((long)index * (long)Native.POINTER_SIZE, (Pointer)keyMemory);
            MpvNode node = values[index];
            switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{MpvNamedValue.Text.class, MpvNamedValue.Integer.class, MpvNamedValue.Flag.class}, (Object)value, 0)) {
                case 0: {
                    Memory memory3;
                    byte[] byArray2 = ((MpvNamedValue.Text)value).getValue().getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue((Object)byArray2, (String)"getBytes(...)");
                    Memory memory4 = memory3 = new Memory((long)byArray2.length + 1L);
                    memory3.setString(0L, ((MpvNamedValue.Text)value).getValue(), Charsets.UTF_8.name());
                    Memory textMemory = memory3;
                    ((Collection)retainedStrings).add(textMemory);
                    node.u.setType(Pointer.class);
                    node.u.pointer = (Pointer)textMemory;
                    node.format = 1;
                    break;
                }
                case 1: {
                    Memory textMemory;
                    node.u.setType(Long.TYPE);
                    node.u.int64 = ((MpvNamedValue.Integer)textMemory).getValue();
                    node.format = 4;
                    break;
                }
                case 2: {
                    Memory textMemory;
                    node.u.setType(Integer.TYPE);
                    node.u.flag = ((MpvNamedValue.Flag)textMemory).getValue() ? 1 : 0;
                    node.format = 3;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            node.write();
        }
        retainedStrings = new MpvNodeList();
        MpvNodeList $this$commandNamed_u24lambda_u242 = retainedStrings;
        ((MpvNodeList)((Object)retainedStrings)).num = var2_2.size();
        MpvNode mpvNode2 = (MpvNode)((Object)ArraysKt.firstOrNull((Object[])values));
        $this$commandNamed_u24lambda_u242.values = mpvNode2 != null ? mpvNode2.getPointer() : null;
        $this$commandNamed_u24lambda_u242.keys = (Pointer)keyPointers;
        $this$commandNamed_u24lambda_u242.write();
        Object list = retainedStrings;
        MpvNode $this$commandNamed_u24lambda_u243 = mpvNode = new MpvNode();
        mpvNode.u.setType(Pointer.class);
        $this$commandNamed_u24lambda_u243.u.pointer = list.getPointer();
        $this$commandNamed_u24lambda_u243.format = 8;
        $this$commandNamed_u24lambda_u243.write();
        MpvNode root = mpvNode;
        return libMpv.mpv_command_node((Pointer)var1_1, (MpvNode)var3_3, null);
    }
}

