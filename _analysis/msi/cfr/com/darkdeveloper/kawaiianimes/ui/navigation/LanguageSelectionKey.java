/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey$;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u0005\u0010\nJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00d6\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u00d6\u0081\u0004J)\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001b\u0002\b \u00a2\u0006\u0002\b\u001fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u00ca\u0001\u0002\b$\u00ca\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006#"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "animeId", "", "episodeNumber", "<init>", "(II)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAnimeId", "()I", "getEpisodeNumber", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class LanguageSelectionKey
implements AppNavKey {
    public static final Companion Companion = new Companion(0);
    private final int animeId;
    private final int episodeNumber;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public LanguageSelectionKey(int animeId, int episodeNumber) {
        void var2_2;
        void var1_1;
        this.animeId = var1_1;
        this.episodeNumber = var2_2;
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    public final int getEpisodeNumber() {
        return this.episodeNumber;
    }

    private int component1() {
        return this.animeId;
    }

    private int component2() {
        return this.episodeNumber;
    }

    /*
     * WARNING - void declaration
     */
    private static LanguageSelectionKey copy(int animeId, int episodeNumber) {
        void var1_1;
        int n;
        return new LanguageSelectionKey(n, (int)var1_1);
    }

    private static /* synthetic */ LanguageSelectionKey copy$default$227ff8fc(LanguageSelectionKey languageSelectionKey, int n, int n2, int n3) {
        if ((n3 & 1) != 0) {
            n = languageSelectionKey.animeId;
        }
        if ((n3 & 2) != 0) {
            n2 = languageSelectionKey.episodeNumber;
        }
        int n4 = n;
        n = n2;
        int n5 = n4;
        return new LanguageSelectionKey(n5, n);
    }

    public final String toString() {
        return "LanguageSelectionKey(animeId=" + this.animeId + ", episodeNumber=" + this.episodeNumber + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.animeId);
        n = n * 31 + Integer.hashCode(this.episodeNumber);
        return n;
    }

    public final boolean equals(Object other) {
        LanguageSelectionKey languageSelectionKey;
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanguageSelectionKey)) {
            return false;
        }
        languageSelectionKey = languageSelectionKey;
        if (this.animeId != languageSelectionKey.animeId) {
            return false;
        }
        return this.episodeNumber == languageSelectionKey.episodeNumber;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(LanguageSelectionKey self, CompositeEncoder output, SerialDescriptor serialDesc) {
        LanguageSelectionKey languageSelectionKey;
        void var2_2;
        void var1_1;
        output.encodeIntElement(serialDesc, 0, self.animeId);
        var1_1.encodeIntElement((SerialDescriptor)var2_2, 1, languageSelectionKey.episodeNumber);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ LanguageSelectionKey(int seen0, int animeId, int episodeNumber) {
        void var3_3;
        void var2_2;
        if (3 != (3 & seen0)) {
            void var1_1;
            PluginExceptionsKt.throwMissingFieldException((int)var1_1, (int)3, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.animeId = var2_2;
        this.episodeNumber = var3_3;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<LanguageSelectionKey> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

