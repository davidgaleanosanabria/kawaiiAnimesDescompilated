/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.AcUnitKt
 *  androidx.compose.material.icons.filled.PlayCircleKt
 *  androidx.compose.material.icons.filled.StorageKt
 *  androidx.compose.material.icons.filled.TuneKt
 *  androidx.compose.material.icons.filled.WifiKt
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AcUnitKt;
import androidx.compose.material.icons.filled.PlayCircleKt;
import androidx.compose.material.icons.filled.StorageKt;
import androidx.compose.material.icons.filled.TuneKt;
import androidx.compose.material.icons.filled.WifiKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.darkdeveloper.kawaiianimes.data.cache.AppCacheManagerKt;
import com.darkdeveloper.kawaiianimes.data.cache.CacheBudget;
import com.darkdeveloper.kawaiianimes.data.cache.CacheUsage;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.model.ServerAccessPolicy;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingRow;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsCommands;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsGroup;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsInput;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroups;", "", "<init>", "()V", "build", "", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroup;", "input", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsInput;", "commands", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsCommands;", "christmas", "settings", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "player", "preferences", "network", "cache", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nSettingsGroups.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsGroups.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroups\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n1745#2:203\n1820#2,3:204\n1745#2:208\n1820#2,3:209\n1745#2:212\n1820#2,3:213\n1745#2:216\n1820#2,3:217\n1#3:207\n*S KotlinDebug\n*F\n+ 1 SettingsGroups.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroups\n*L\n94#1:203\n94#1:204,3\n119#1:208\n119#1:209,3\n133#1:212\n133#1:213,3\n173#1:216\n173#1:217,3\n*E\n"})
public final class SettingsGroups {
    public static final SettingsGroups INSTANCE = new SettingsGroups();
    @JvmField
    private static int $stable;

    private SettingsGroups() {
    }

    /*
     * WARNING - void declaration
     */
    public static List<SettingsGroup> build(SettingsInput input, SettingsCommands commands2) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Function0<Unit> function0;
        void v8;
        Object object5;
        Object object6;
        List list;
        block38: {
            block37: {
                Object object7;
                Object object8;
                Object object9;
                Object object10;
                Object object11;
                Object object12;
                Object object13;
                Object object14;
                Object object15;
                Object object16;
                Object object17;
                Object object18;
                Object object19;
                block36: {
                    block35: {
                        Object object20;
                        Object object21;
                        block32: {
                            Object object22;
                            String string2;
                            Object object23;
                            Object object24;
                            Object object25;
                            Object object26;
                            block34: {
                                block33: {
                                    Object object27;
                                    Intrinsics.checkNotNullParameter((Object)input, (String)"input");
                                    Intrinsics.checkNotNullParameter((Object)commands2, (String)"commands");
                                    List $this$build_u24lambda_u240 = list = CollectionsKt.createListBuilder();
                                    object6 = commands2;
                                    AppSettings appSettings = input.getSettings();
                                    object5 = AppSettings.Companion.getCOUNTDOWN_OPTIONS();
                                    Object[] objectArray = new SettingRow[3];
                                    object19 = objectArray;
                                    objectArray[0] = new SettingRow.Toggle("autoplay", "Reproducir siguiente autom\u00e1ticamente", "Reproduce el siguiente episodio cuando termina el actual", appSettings.getAutoPlayNextEpisode(), ((SettingsCommands)object6).getAutoPlay(), false, 32);
                                    object19[1] = new SettingRow.Toggle("countdown", "Mostrar cuenta regresiva", "Muestra la cuenta regresiva antes de reproducir el siguiente episodio", appSettings.getShowCountdownOverlay(), ((SettingsCommands)object6).getCountdown(), appSettings.getAutoPlayNextEpisode());
                                    object18 = (Iterable)object5;
                                    Object object28 = "Segundos de espera antes de pasar al siguiente episodio";
                                    List<Integer> list2 = "Duraci\u00f3n de cuenta regresiva";
                                    Object object29 = "countdown-duration";
                                    object17 = object19;
                                    Object object30 = PlayCircleKt.getPlayCircle((Icons.Filled)Icons.INSTANCE.getDefault());
                                    object21 = "Reproductor";
                                    Object object31 = object18;
                                    object16 = (Object[])new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)object18, (int)10));
                                    object18 = object31.iterator();
                                    while (object18.hasNext()) {
                                        object15 = object18.next();
                                        int n = ((Number)object15).intValue();
                                        object27 = object16;
                                        object27.add(n + " s");
                                    }
                                    object27 = (List)object16;
                                    boolean bl = appSettings.getAutoPlayNextEpisode() && appSettings.getShowCountdownOverlay();
                                    object31 = arg_0 -> SettingsGroups.player$lambda$1((SettingsCommands)object6, object5, arg_0);
                                    int n = RangesKt.coerceAtLeast((int)object5.indexOf(appSettings.getCountdownDurationSeconds()), (int)0);
                                    object14 = object27;
                                    object13 = object28;
                                    object15 = list2;
                                    object6 = object29;
                                    object17[2] = new SettingRow.Choice((String)object6, (String)object15, (String)object13, (List<String>)object14, n, (Function1<? super Integer, Unit>)object31, bl);
                                    object31 = CollectionsKt.listOf((Object[])object19);
                                    object15 = object30;
                                    object20 = object21;
                                    list.add(new SettingsGroup((String)object20, (ImageVector)object15, (List)object31, null, 8));
                                    object6 = commands2;
                                    object12 = input;
                                    object5 = ServerAccessPolicy.availableSettingOptions(((SettingsInput)object12).getCanUsePremiumServer());
                                    object19 = CollectionsKt.plus((Collection)CollectionsKt.listOf((Object)""), (Iterable)CollectionsKt.drop((Iterable)((Iterable)object5), (int)1));
                                    list2 = ((SettingsInput)object12).getSettings().getPreferredServer();
                                    object31 = list2;
                                    Object object32 = object5.contains(object31) ? list2 : null;
                                    if (object32 == null) {
                                        object32 = "";
                                    }
                                    object18 = object32;
                                    list2 = AppSettings.Companion.getLANGUAGE_OPTIONS();
                                    object31 = AppSettings.Companion.validPreferredLanguage(((SettingsInput)object12).getSettings().getPreferredLanguage());
                                    object16 = new SettingRow.Choice[2];
                                    object17 = list2;
                                    object13 = ((CharSequence)object31).length() == 0 ? "Recuerda autom\u00e1ticamente el \u00faltimo idioma elegido en cada anime" : "Prioriza " + AppSettings.Companion.preferredLanguageLabel((String)object31) + " si est\u00e1 disponible";
                                    object14 = "Idioma preferido";
                                    object12 = "language";
                                    Object[] objectArray2 = object16;
                                    object27 = TuneKt.getTune((Icons.Filled)Icons.INSTANCE.getDefault());
                                    object28 = "Preferencias";
                                    object15 = object17;
                                    object20 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)object17, (int)10));
                                    object21 = object15.iterator();
                                    while (object21.hasNext()) {
                                        object30 = object21.next();
                                        object17 = (String)object30;
                                        object15 = object20;
                                        object15.add(switch (object17) {
                                            case "0" -> "Subtitulado";
                                            case "1" -> "Latino";
                                            case "2" -> "Castellano";
                                            default -> "Por serie";
                                        });
                                    }
                                    object15 = (List)object20;
                                    int n2 = RangesKt.coerceAtLeast((int)list2.indexOf(object31), (int)0);
                                    list2 = arg_0 -> SettingsGroups.preferences$lambda$2((SettingsCommands)object6, list2, arg_0);
                                    int n3 = n2;
                                    object20 = object13;
                                    object21 = object14;
                                    object30 = object12;
                                    objectArray2[0] = new SettingRow.Choice((String)object30, (String)object21, (String)object20, (List)object15, n3, (Function1)list2, false, 64);
                                    object17 = (Iterable)object19;
                                    object13 = ((CharSequence)object18).length() == 0 ? "Sin preferencia: se elige autom\u00e1ticamente" : "Se intenta primero " + (String)object18;
                                    object14 = "Servidor preferido";
                                    object12 = "server";
                                    objectArray2 = object16;
                                    object15 = object17;
                                    object20 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)object17, (int)10));
                                    object21 = object15.iterator();
                                    while (object21.hasNext()) {
                                        object30 = object21.next();
                                        object17 = (String)object30;
                                        object15 = object20;
                                        object29 = (CharSequence)object17;
                                        object15.add((String)(object29.length() == 0 ? "Autom\u00e1tico" : object29));
                                    }
                                    object15 = (List)object20;
                                    Object object33 = object12;
                                    list2 = arg_0 -> SettingsGroups.preferences$lambda$4((SettingsCommands)object6, (List)object19, arg_0);
                                    n3 = RangesKt.coerceAtLeast((int)object19.indexOf(object18), (int)0);
                                    object12 = object15;
                                    object6 = object13;
                                    object19 = object14;
                                    object17 = object33;
                                    objectArray2[1] = new SettingRow.Choice((String)object17, (String)object19, (String)object6, (List)object12, n3, (Function1)list2, false, 64);
                                    object12 = CollectionsKt.listOf((Object[])object16);
                                    object6 = object27;
                                    object5 = object28;
                                    $this$build_u24lambda_u240.add(new SettingsGroup((String)object5, (ImageVector)object6, (List)object12, null, 8));
                                    object6 = commands2;
                                    object12 = input;
                                    object5 = AppSettings.Companion.getDNS_PROVIDERS();
                                    object19 = ((SettingsInput)object12).getSettings();
                                    Object[] objectArray3 = new SettingRow[2];
                                    object18 = objectArray3;
                                    objectArray3[0] = new SettingRow.Toggle("doh", "DNS sobre HTTPS (DoH)", ((SettingsInput)object12).getDohSupported() ? "Evita bloqueos de tu proveedor. Act\u00edvalo si algunos servidores no cargan en tu red" : "No disponible en esta plataforma", ((SettingsInput)object12).getDohSupported() && ((AppSettings)object19).getEnableDoH(), ((SettingsCommands)object6).getDoh(), ((SettingsInput)object12).getDohSupported());
                                    List<String> list3 = object5;
                                    object18[1] = new SettingRow.Choice("dns", "Proveedor DNS", "Servidor que resuelve los nombres cuando DoH est\u00e1 activo", list3, RangesKt.coerceAtLeast((int)list3.indexOf(((AppSettings)object19).getDnsProvider()), (int)0), (Function1<? super Integer, Unit>)((Function1)arg_0 -> SettingsGroups.network$lambda$0((SettingsCommands)object6, object5, arg_0)), ((SettingsInput)object12).getDohSupported() && ((AppSettings)object19).getEnableDoH());
                                    $this$build_u24lambda_u240.add(new SettingsGroup("Red", WifiKt.getWifi((Icons.Filled)Icons.INSTANCE.getDefault()), CollectionsKt.listOf((Object[])object18), null, 8));
                                    if (input.getShowChristmasSettings()) {
                                        object6 = commands2;
                                        object12 = input.getSettings();
                                        Object[] objectArray4 = new SettingRow.Toggle[3];
                                        object5 = objectArray4;
                                        objectArray4[0] = new SettingRow.Toggle("christmas-effects", "Efectos navide\u00f1os", "Nieve, cielo estrellado y detalles de diciembre. Desact\u00edvalo si tu equipo va lento", ((AppSettings)object12).getChristmasEffectsEnabled(), ((SettingsCommands)object6).getChristmasEffects(), false, 32);
                                        object5[1] = new SettingRow.Toggle("christmas-snow-animated", "Nieve en movimiento", "Al desactivarla, los copos quedan quietos", ((AppSettings)object12).getChristmasEffectsEnabled() && ((AppSettings)object12).getChristmasSnowAnimated(), ((SettingsCommands)object6).getChristmasSnowAnimated(), ((AppSettings)object12).getChristmasEffectsEnabled());
                                        object5[2] = new SettingRow.Toggle("show-bible-verses", "Mostrar citas b\u00edblicas", "Vers\u00edculos y referencias en los saludos de diciembre y en Perfil", ((AppSettings)object12).getShowBibleVerses(), ((SettingsCommands)object6).getShowBibleVerses(), false, 32);
                                        $this$build_u24lambda_u240.add(new SettingsGroup("Temporada navide\u00f1a", AcUnitKt.getAcUnit((Icons.Filled)Icons.INSTANCE.getDefault()), CollectionsKt.listOf((Object[])object5), null, 8));
                                    }
                                    v8 = object26;
                                    object6 = object11;
                                    object12 = function0;
                                    object5 = ((SettingsInput)object12).getSettings();
                                    object19 = CacheBudget.Companion.fromMb(((AppSettings)object5).getTotalCacheSizeMb());
                                    object18 = ((SettingsInput)object12).getCacheUsage();
                                    list2 = AppSettings.Companion.getCACHE_OPTIONS_MB();
                                    object16 = CollectionsKt.createListBuilder();
                                    object17 = object16;
                                    if (!((SettingsInput)object12).getSupportsEpisodeCache()) break block32;
                                    object15 = list2;
                                    object20 = "Compartido entre v\u00eddeo (80 %) e im\u00e1genes (20 %)";
                                    function0 = "L\u00edmite total de cach\u00e9";
                                    object21 = "cache-limit";
                                    object30 = object17;
                                    object11 = object15;
                                    object29 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)object15, (int)10));
                                    object28 = object11.iterator();
                                    while (object28.hasNext()) {
                                        object27 = object28.next();
                                        int n4 = ((Number)object27).intValue();
                                        Object object34 = object29;
                                        object34.add(AppCacheManagerKt.cacheSizeLabel(n4));
                                    }
                                    object25 = (List)object29;
                                    boolean bl2 = !((SettingsInput)object12).getCacheBusy();
                                    object11 = arg_0 -> SettingsGroups.cache$lambda$0$0(object6, list2, arg_0);
                                    int n5 = RangesKt.coerceAtLeast((int)list2.indexOf(((AppSettings)object5).getTotalCacheSizeMb()), (int)0);
                                    object15 = object20;
                                    object20 = function0;
                                    object30.add(new SettingRow.Choice((String)object21, (String)object20, (String)object15, (List<String>)object25, n5, (Function1<? super Integer, Unit>)object11, bl2));
                                    object24 = object17;
                                    object23 = "cache-episodes";
                                    string2 = "Cach\u00e9 de episodios";
                                    object22 = object18;
                                    if (object22 == null) break block33;
                                    object11 = object22;
                                    String string3 = string2;
                                    object21 = object23;
                                    object30 = object24;
                                    object20 = AppCacheManagerKt.cacheUsageLabel(((CacheUsage)object11).getEpisodeBytes()) + " de " + AppCacheManagerKt.cacheUsageLabel(((CacheBudget)object19).getVideoBytes());
                                    object24 = object30;
                                    object23 = object21;
                                    string2 = string3;
                                    object22 = object20;
                                    if (object22 != null) break block34;
                                }
                                object22 = "Calculando espacio\u2026";
                            }
                            boolean bl = !((SettingsInput)object12).getCacheBusy();
                            function0 = ((SettingsCommands)object6).getAskClearEpisodes();
                            object11 = "Limpiar";
                            object26 = object22;
                            String string4 = string2;
                            object25 = object23;
                            object24.add(new SettingRow.Action((String)object25, string4, (String)object26, (String)object11, function0, bl));
                        }
                        object10 = object17;
                        object9 = "cache-images";
                        object8 = "Cach\u00e9 de im\u00e1genes";
                        object7 = object18;
                        if (object7 == null) break block35;
                        object11 = object7;
                        function0 = object8;
                        object21 = object9;
                        Object object35 = object10;
                        object20 = AppCacheManagerKt.cacheUsageLabel(((CacheUsage)object11).getAppBytes()) + " de " + AppCacheManagerKt.cacheUsageLabel(((CacheBudget)object19).getImageBytes());
                        object10 = object35;
                        object9 = object21;
                        object8 = function0;
                        object7 = object20;
                        if (object7 != null) break block36;
                    }
                    object7 = "Calculando espacio\u2026";
                }
                boolean bl = !((SettingsInput)object12).getCacheBusy();
                object6 = ((SettingsCommands)object6).getAskClearImages();
                object19 = "Limpiar";
                object17 = object7;
                function0 = object8;
                object11 = object9;
                object10.add(new SettingRow.Action((String)object11, (String)function0, (String)object17, (String)object19, (Function0<Unit>)object6, bl));
                List list4 = CollectionsKt.build((List)object16);
                object4 = "Cach\u00e9 y almacenamiento";
                object3 = StorageKt.getStorage((Icons.Filled)Icons.INSTANCE.getDefault());
                object2 = list4;
                object = object18;
                if (object == null) break block37;
                object18 = object;
                object15 = object2;
                object13 = object3;
                object14 = object4;
                object6 = "Cach\u00e9 total usada: " + AppCacheManagerKt.cacheUsageLabel(((CacheUsage)object18).getTotalBytes()) + " de " + AppCacheManagerKt.cacheSizeLabel(((AppSettings)object5).getTotalCacheSizeMb()) + ". ";
                object4 = object14;
                object3 = object13;
                object2 = object15;
                object = object6;
                if (object != null) break block38;
            }
            object = "";
        }
        function0 = (String)object + "No incluye la instalaci\u00f3n, el cat\u00e1logo ni las descargas, y no borra tu cuenta ni tu historial.";
        List list5 = object2;
        object6 = object3;
        object5 = object4;
        v8.add(new SettingsGroup((String)object5, (ImageVector)object6, list5, (String)function0));
        return CollectionsKt.build((List)list);
    }

    /*
     * WARNING - void declaration
     */
    private static SettingsGroup christmas(AppSettings settings, SettingsCommands commands2) {
        void var1_1;
        AppSettings appSettings;
        Object[] objectArray = new SettingRow.Toggle[3];
        Object[] objectArray2 = objectArray;
        objectArray[0] = new SettingRow.Toggle("christmas-effects", "Efectos navide\u00f1os", "Nieve, cielo estrellado y detalles de diciembre. Desact\u00edvalo si tu equipo va lento", settings.getChristmasEffectsEnabled(), commands2.getChristmasEffects(), false, 32);
        objectArray2[1] = new SettingRow.Toggle("christmas-snow-animated", "Nieve en movimiento", "Al desactivarla, los copos quedan quietos", settings.getChristmasEffectsEnabled() && settings.getChristmasSnowAnimated(), commands2.getChristmasSnowAnimated(), settings.getChristmasEffectsEnabled());
        objectArray2[2] = new SettingRow.Toggle("show-bible-verses", "Mostrar citas b\u00edblicas", "Vers\u00edculos y referencias en los saludos de diciembre y en Perfil", appSettings.getShowBibleVerses(), var1_1.getShowBibleVerses(), false, 32);
        return new SettingsGroup("Temporada navide\u00f1a", AcUnitKt.getAcUnit((Icons.Filled)Icons.INSTANCE.getDefault()), CollectionsKt.listOf((Object[])objectArray2), null, 8);
    }

    /*
     * WARNING - void declaration
     */
    private static SettingsGroup player(AppSettings settings, SettingsCommands commands2) {
        void var2_4;
        Function1 function1;
        AppSettings appSettings;
        Collection<CallSite> collection;
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        List<Integer> durations = AppSettings.Companion.getCOUNTDOWN_OPTIONS();
        Object[] objectArray = new SettingRow[3];
        Object[] objectArray2 = objectArray;
        objectArray[0] = new SettingRow.Toggle("autoplay", "Reproducir siguiente autom\u00e1ticamente", "Reproduce el siguiente episodio cuando termina el actual", settings.getAutoPlayNextEpisode(), commands2.getAutoPlay(), false, 32);
        objectArray2[1] = new SettingRow.Toggle("countdown", "Mostrar cuenta regresiva", "Muestra la cuenta regresiva antes de reproducir el siguiente episodio", settings.getShowCountdownOverlay(), commands2.getCountdown(), settings.getAutoPlayNextEpisode());
        Collection<CallSite> collection2 = (Collection<CallSite>)durations;
        String string2 = "Segundos de espera antes de pasar al siguiente episodio";
        String string3 = "Duraci\u00f3n de cuenta regresiva";
        String string4 = "countdown-duration";
        Object[] objectArray3 = objectArray2;
        ImageVector imageVector = PlayCircleKt.getPlayCircle((Icons.Filled)Icons.INSTANCE.getDefault());
        String string5 = "Reproductor";
        Object object = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        for (Object item$iv$iv2 : $this$mapTo$iv$iv) {
            void it;
            int item$iv$iv2 = ((Number)item$iv$iv2).intValue();
            collection = destination$iv$iv;
            collection.add((CallSite)((Object)((int)it + " s")));
        }
        collection = (List)destination$iv$iv;
        String string6 = string5;
        boolean bl = settings.getAutoPlayNextEpisode() && appSettings.getShowCountdownOverlay();
        function1 = arg_0 -> SettingsGroups.player$lambda$1((SettingsCommands)function1, (List)var2_4, arg_0);
        int n = RangesKt.coerceAtLeast((int)durations.indexOf(settings.getCountdownDurationSeconds()), (int)0);
        collection2 = collection;
        object = string2;
        String string7 = string3;
        string5 = string4;
        objectArray3[2] = new SettingRow.Choice(string5, string7, (String)object, (List<String>)collection2, n, (Function1<? super Integer, Unit>)function1, bl);
        List list = CollectionsKt.listOf((Object[])objectArray2);
        function1 = imageVector;
        String string8 = string6;
        return new SettingsGroup(string8, (ImageVector)function1, list, null, 8);
    }

    /*
     * WARNING - void declaration
     */
    private static SettingsGroup preferences(SettingsInput input, SettingsCommands commands2) {
        void var2_2;
        Collection<String> collection;
        Function1 function1;
        String code;
        Collection<String> collection2;
        Object item$iv$iv;
        Object $this$mapTo$iv$iv;
        void $this$map$iv;
        Object object;
        List<String> available = ServerAccessPolicy.availableSettingOptions(input.getCanUsePremiumServer());
        List servers = CollectionsKt.plus((Collection)CollectionsKt.listOf((Object)""), (Iterable)CollectionsKt.drop((Iterable)available, (int)1));
        Object object2 = input.getSettings().getPreferredServer();
        Object it = object2;
        Object object3 = available.contains(it) ? object2 : null;
        if (object3 == null) {
            object3 = "";
        }
        String selected = object3;
        List<String> languages = AppSettings.Companion.getLANGUAGE_OPTIONS();
        String selectedLanguage = AppSettings.Companion.validPreferredLanguage(object.getSettings().getPreferredLanguage());
        object = new SettingRow.Choice[2];
        Object object4 = languages;
        Object object5 = ((CharSequence)selectedLanguage).length() == 0 ? "Recuerda autom\u00e1ticamente el \u00faltimo idioma elegido en cada anime" : "Prioriza " + AppSettings.Companion.preferredLanguageLabel(selectedLanguage) + " si est\u00e1 disponible";
        String string2 = "Idioma preferido";
        String string3 = "language";
        Object[] objectArray = object;
        ImageVector imageVector = TuneKt.getTune((Icons.Filled)Icons.INSTANCE.getDefault());
        String string4 = "Preferencias";
        Iterator iterator = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
        while ($this$mapTo$iv$iv.hasNext()) {
            item$iv$iv = $this$mapTo$iv$iv.next();
            item$iv$iv = (String)item$iv$iv;
            collection2 = destination$iv$iv;
            int n = -1;
            switch (code.hashCode()) {
                case 48: {
                    if (code.equals("0")) {
                        n = 1;
                    }
                    break;
                }
                case 49: {
                    if (code.equals("1")) {
                        n = 2;
                    }
                    break;
                }
                case 50: {
                    if (code.equals("2")) {
                        n = 3;
                    }
                    break;
                }
            }
            collection2.add(switch (n) {
                case 1 -> "Subtitulado";
                case 2 -> "Latino";
                case 3 -> "Castellano";
                default -> "Por serie";
            });
        }
        collection2 = (List)destination$iv$iv;
        String string5 = string4;
        object2 = arg_0 -> SettingsGroups.preferences$lambda$2(commands2, languages, arg_0);
        int n = RangesKt.coerceAtLeast((int)languages.indexOf(selectedLanguage), (int)0);
        destination$iv$iv = collection2;
        $this$mapTo$iv$iv = object5;
        code = string2;
        string4 = string3;
        objectArray[0] = new SettingRow.Choice(string4, code, (String)$this$mapTo$iv$iv, (List)destination$iv$iv, n, (Function1)object2, false, 64);
        destination$iv$iv = servers;
        object5 = ((CharSequence)selected).length() == 0 ? "Sin preferencia: se elige autom\u00e1ticamente" : "Se intenta primero " + selected;
        string2 = "Servidor preferido";
        string3 = "server";
        objectArray = object;
        string4 = string5;
        $this$mapTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        iterator = $this$mapTo$iv$iv.iterator();
        while (iterator.hasNext()) {
            void it2;
            item$iv$iv = iterator.next();
            item$iv$iv = (String)item$iv$iv;
            collection2 = destination$iv$iv;
            CharSequence charSequence = (CharSequence)it2;
            collection2.add((String)(charSequence.length() == 0 ? "Autom\u00e1tico" : charSequence));
        }
        collection2 = (List)destination$iv$iv;
        function1 = arg_0 -> SettingsGroups.preferences$lambda$4((SettingsCommands)function1, (List)collection, arg_0);
        int n2 = RangesKt.coerceAtLeast((int)servers.indexOf(var2_2), (int)0);
        collection = collection2;
        object2 = object5;
        String string6 = string2;
        object4 = string3;
        objectArray[1] = new SettingRow.Choice((String)object4, string6, (String)object2, (List)collection, n2, function1, false, 64);
        object = CollectionsKt.listOf((Object[])object);
        function1 = imageVector;
        String string7 = string4;
        return new SettingsGroup(string7, (ImageVector)function1, (List)object, null, 8);
    }

    /*
     * WARNING - void declaration
     */
    private static SettingsGroup network(SettingsInput input, SettingsCommands commands2) {
        void var3_3;
        SettingsInput settingsInput;
        void var2_2;
        void var1_1;
        List<String> providers = AppSettings.Companion.getDNS_PROVIDERS();
        AppSettings settings = input.getSettings();
        Object[] objectArray = new SettingRow[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = new SettingRow.Toggle("doh", "DNS sobre HTTPS (DoH)", input.getDohSupported() ? "Evita bloqueos de tu proveedor. Act\u00edvalo si algunos servidores no cargan en tu red" : "No disponible en esta plataforma", input.getDohSupported() && settings.getEnableDoH(), commands2.getDoh(), input.getDohSupported());
        List<String> list = providers;
        objectArray2[1] = new SettingRow.Choice("dns", "Proveedor DNS", "Servidor que resuelve los nombres cuando DoH est\u00e1 activo", list, RangesKt.coerceAtLeast((int)list.indexOf(settings.getDnsProvider()), (int)0), (Function1<? super Integer, Unit>)((Function1)arg_0 -> SettingsGroups.network$lambda$0((SettingsCommands)var1_1, (List)var2_2, arg_0)), settingsInput.getDohSupported() && var3_3.getEnableDoH());
        return new SettingsGroup("Red", WifiKt.getWifi((Icons.Filled)Icons.INSTANCE.getDefault()), CollectionsKt.listOf((Object[])objectArray2), null, 8);
    }

    /*
     * WARNING - void declaration
     */
    private static SettingsGroup cache(SettingsInput input2, SettingsCommands commands2) {
        ImageVector imageVector;
        String string2;
        Object object;
        List list;
        Object object2;
        Object object3;
        Object object4;
        String string3;
        block13: {
            block12: {
                Object object5;
                String string4;
                String string5;
                List list2;
                Function0<Unit> function0;
                List list3;
                CacheUsage usage2;
                block11: {
                    block10: {
                        Object object6;
                        CacheUsage it;
                        Object object7;
                        String string6;
                        Object object8;
                        List $this$cache_u24lambda_u240;
                        block7: {
                            Object object9;
                            Object object10;
                            String string7;
                            Object object11;
                            boolean bl;
                            block9: {
                                block8: {
                                    Collection<String> collection;
                                    Object $this$mapTo$iv$iv;
                                    void $this$map$iv;
                                    AppSettings settings = input2.getSettings();
                                    CacheBudget budget = CacheBudget.Companion.fromMb(settings.getTotalCacheSizeMb());
                                    usage2 = input2.getCacheUsage();
                                    List<Integer> limits = AppSettings.Companion.getCACHE_OPTIONS_MB();
                                    $this$cache_u24lambda_u240 = list3 = CollectionsKt.createListBuilder();
                                    if (!input2.getSupportsEpisodeCache()) break block7;
                                    function0 = limits;
                                    String string8 = "Compartido entre v\u00eddeo (80 %) e im\u00e1genes (20 %)";
                                    object8 = "L\u00edmite total de cach\u00e9";
                                    string6 = "cache-limit";
                                    object7 = $this$cache_u24lambda_u240;
                                    void var13_19 = $this$map$iv;
                                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                    $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                                    while ($this$mapTo$iv$iv.hasNext()) {
                                        void p0;
                                        Object item$iv$iv22 = $this$mapTo$iv$iv.next();
                                        int item$iv$iv22 = ((Number)item$iv$iv22).intValue();
                                        collection = destination$iv$iv;
                                        collection.add(AppCacheManagerKt.cacheSizeLabel((int)p0));
                                    }
                                    collection = (List)destination$iv$iv;
                                    List list4 = object7;
                                    String string9 = string6;
                                    String string10 = object8;
                                    bl = !input2.getCacheBusy();
                                    function0 = arg_0 -> SettingsGroups.cache$lambda$0$0(commands2, limits, arg_0);
                                    int n = RangesKt.coerceAtLeast((int)limits.indexOf(settings.getTotalCacheSizeMb()), (int)0);
                                    object8 = collection;
                                    string6 = string8;
                                    object7 = string10;
                                    $this$mapTo$iv$iv = string9;
                                    list4.add(new SettingRow.Choice((String)$this$mapTo$iv$iv, (String)object7, string6, (List<String>)object8, n, (Function1<? super Integer, Unit>)function0, bl));
                                    object11 = $this$cache_u24lambda_u240;
                                    string7 = "cache-episodes";
                                    object10 = "Cach\u00e9 de episodios";
                                    object9 = usage2;
                                    if (object9 == null) break block8;
                                    $this$mapTo$iv$iv = object9;
                                    object8 = object10;
                                    string6 = string7;
                                    object7 = object11;
                                    String string11 = AppCacheManagerKt.cacheUsageLabel(it.getEpisodeBytes()) + " de " + AppCacheManagerKt.cacheUsageLabel(budget.getVideoBytes());
                                    object11 = object7;
                                    string7 = string6;
                                    object10 = object8;
                                    object9 = string11;
                                    if (object9 != null) break block9;
                                }
                                object9 = "Calculando espacio\u2026";
                            }
                            bl = !input2.getCacheBusy();
                            function0 = commands2.getAskClearEpisodes();
                            object6 = "Limpiar";
                            object8 = object9;
                            string6 = object10;
                            object7 = string7;
                            object11.add(new SettingRow.Action((String)object7, string6, (String)object8, (String)object6, function0, bl));
                        }
                        list2 = $this$cache_u24lambda_u240;
                        string5 = "cache-images";
                        string4 = "Cach\u00e9 de im\u00e1genes";
                        object5 = usage2;
                        if (object5 == null) break block10;
                        it = object5;
                        object8 = string4;
                        string6 = string5;
                        object7 = list2;
                        object6 = AppCacheManagerKt.cacheUsageLabel(it.getAppBytes()) + " de " + AppCacheManagerKt.cacheUsageLabel(((CacheBudget)((Object)string3)).getImageBytes());
                        list2 = object7;
                        string5 = string6;
                        string4 = object8;
                        object5 = object6;
                        if (object5 != null) break block11;
                    }
                    object5 = "Calculando espacio\u2026";
                }
                boolean input2 = !input2.getCacheBusy();
                object4 = object4.getAskClearImages();
                string3 = "Limpiar";
                Object object12 = object5;
                String string12 = string4;
                function0 = string5;
                list2.add(new SettingRow.Action((String)function0, string12, (String)object12, string3, (Function0<Unit>)object4, input2));
                Object rows = CollectionsKt.build((List)list3);
                object3 = "Cach\u00e9 y almacenamiento";
                object2 = StorageKt.getStorage((Icons.Filled)Icons.INSTANCE.getDefault());
                list = rows;
                object = usage2;
                if (object == null) break block12;
                rows = object;
                List list5 = list;
                string3 = object2;
                object4 = object3;
                string2 = "Cach\u00e9 total usada: " + AppCacheManagerKt.cacheUsageLabel(((CacheUsage)((Object)string2)).getTotalBytes()) + " de " + AppCacheManagerKt.cacheSizeLabel(imageVector.getTotalCacheSizeMb()) + ". ";
                object3 = object4;
                object2 = string3;
                list = list5;
                object = string2;
                if (object != null) break block13;
            }
            object = "";
        }
        string2 = (String)object + "No incluye la instalaci\u00f3n, el cat\u00e1logo ni las descargas, y no borra tu cuenta ni tu historial.";
        object4 = list;
        imageVector = object2;
        string3 = object3;
        return new SettingsGroup(string3, imageVector, (List<? extends SettingRow>)object4, string2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit player$lambda$1(SettingsCommands $commands, List $durations, int it) {
        void var2_2;
        void var1_1;
        $commands.getCountdownDuration().invoke(var1_1.get((int)var2_2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit preferences$lambda$2(SettingsCommands $commands, List $languages, int it) {
        void var2_2;
        void var1_1;
        $commands.getPreferredLanguage().invoke(var1_1.get((int)var2_2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit preferences$lambda$4(SettingsCommands $commands, List $servers, int it) {
        void var2_2;
        void var1_1;
        $commands.getPreferredServer().invoke(var1_1.get((int)var2_2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit network$lambda$0(SettingsCommands $commands, List $providers, int it) {
        void var2_2;
        void var1_1;
        $commands.getDnsProvider().invoke(var1_1.get((int)var2_2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit cache$lambda$0$0(SettingsCommands $commands, List $limits, int it) {
        void var2_2;
        void var1_1;
        $commands.getCacheLimit().invoke(var1_1.get((int)var2_2));
        return Unit.INSTANCE;
    }
}

