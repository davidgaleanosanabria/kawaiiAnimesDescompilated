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
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SettingsGroups.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsGroups.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroups;", "", "<init>", "()V", "build", "", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroup;", "input", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsInput;", "commands", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsCommands;", "christmas", "settings", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "player", "preferences", "network", "cache", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nSettingsGroups.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsGroups.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroups\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n1745#2:203\n1820#2,3:204\n1745#2:208\n1820#2,3:209\n1745#2:212\n1820#2,3:213\n1745#2:216\n1820#2,3:217\n1#3:207\n*S KotlinDebug\n*F\n+ 1 SettingsGroups.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroups\n*L\n94#1:203\n94#1:204,3\n119#1:208\n119#1:209,3\n133#1:212\n133#1:213,3\n173#1:216\n173#1:217,3\n*E\n"})
public final class SettingsGroups {
    public static final SettingsGroups INSTANCE = new SettingsGroups();

    @JvmField
    private static int $stable;

    private SettingsGroups() {
    }

    private static SettingsGroup christmas(AppSettings settings, SettingsCommands commands) {
        ImageVector acUnit = AcUnitKt.getAcUnit(Icons.INSTANCE.getDefault());
        SettingRow.Toggle[] toggleArr = new SettingRow.Toggle[3];
        toggleArr[0] = new SettingRow.Toggle("christmas-effects", "Efectos navideños", "Nieve, cielo estrellado y detalles de diciembre. Desactívalo si tu equipo va lento", settings.getChristmasEffectsEnabled(), commands.getChristmasEffects(), false, 32);
        toggleArr[1] = new SettingRow.Toggle("christmas-snow-animated", "Nieve en movimiento", "Al desactivarla, los copos quedan quietos", settings.getChristmasEffectsEnabled() && settings.getChristmasSnowAnimated(), commands.getChristmasSnowAnimated(), settings.getChristmasEffectsEnabled());
        toggleArr[2] = new SettingRow.Toggle("show-bible-verses", "Mostrar citas bíblicas", "Versículos y referencias en los saludos de diciembre y en Perfil", settings.getShowBibleVerses(), commands.getShowBibleVerses(), false, 32);
        return new SettingsGroup("Temporada navideña", acUnit, CollectionsKt.listOf(toggleArr), null, 8);
    }

    private static SettingsGroup player(AppSettings settings, SettingsCommands commands) {
        AppSettings.Companion companion = AppSettings.INSTANCE;
        List<Integer> countdown_options = AppSettings.Companion.getCOUNTDOWN_OPTIONS();
        ImageVector playCircle = PlayCircleKt.getPlayCircle(Icons.INSTANCE.getDefault());
        SettingRow[] settingRowArr = new SettingRow[3];
        settingRowArr[0] = new SettingRow.Toggle("autoplay", "Reproducir siguiente automáticamente", "Reproduce el siguiente episodio cuando termina el actual", settings.getAutoPlayNextEpisode(), commands.getAutoPlay(), false, 32);
        settingRowArr[1] = new SettingRow.Toggle("countdown", "Mostrar cuenta regresiva", "Muestra la cuenta regresiva antes de reproducir el siguiente episodio", settings.getShowCountdownOverlay(), commands.getCountdown(), settings.getAutoPlayNextEpisode());
        List<Integer> $this$map$iv = countdown_options;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            int it = ((Number) item$iv$iv).intValue();
            destination$iv$iv.add(it + " s");
        }
        settingRowArr[2] = new SettingRow.Choice("countdown-duration", "Duración de cuenta regresiva", "Segundos de espera antes de pasar al siguiente episodio", (List) destination$iv$iv, RangesKt.coerceAtLeast(countdown_options.indexOf(Integer.valueOf(settings.getCountdownDurationSeconds())), 0), (v2) -> {
            return player$lambda$1(r9, r10, v2);
        }, settings.getAutoPlayNextEpisode() && settings.getShowCountdownOverlay());
        return new SettingsGroup("Reproductor", playCircle, CollectionsKt.listOf(settingRowArr), null, 8);
    }

    private static final Unit player$lambda$1(SettingsCommands $commands, List $durations, int it) {
        $commands.getCountdownDuration().invoke($durations.get(it));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x0146  */
    private static SettingsGroup preferences(SettingsInput input, SettingsCommands commands) {
        String str;
        String str2;
        ServerAccessPolicy serverAccessPolicy = ServerAccessPolicy.INSTANCE;
        List<String> listAvailableSettingOptions = ServerAccessPolicy.availableSettingOptions(input.getCanUsePremiumServer());
        List servers = CollectionsKt.plus(CollectionsKt.listOf(""), CollectionsKt.drop(listAvailableSettingOptions, 1));
        String it = input.getSettings().getPreferredServer();
        String str3 = listAvailableSettingOptions.contains(it) ? it : null;
        if (str3 == null) {
            str3 = "";
        }
        String selected = str3;
        AppSettings.Companion companion = AppSettings.INSTANCE;
        List<String> language_options = AppSettings.Companion.getLANGUAGE_OPTIONS();
        String selectedLanguage = AppSettings.INSTANCE.validPreferredLanguage(input.getSettings().getPreferredLanguage());
        ImageVector tune = TuneKt.getTune(Icons.INSTANCE.getDefault());
        SettingRow.Choice[] choiceArr = new SettingRow.Choice[2];
        if (selectedLanguage.length() == 0) {
            str = "Recuerda automáticamente el último idioma elegido en cada anime";
        } else {
            AppSettings.Companion companion2 = AppSettings.INSTANCE;
            str = "Prioriza " + AppSettings.Companion.preferredLanguageLabel(selectedLanguage) + " si está disponible";
        }
        List<String> $this$map$iv = language_options;
        String str4 = str;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String code = (String) item$iv$iv;
            switch (code) {
                case "0":
                    str2 = "Subtitulado";
                    break;
                case "1":
                    str2 = "Latino";
                    break;
                case "2":
                    str2 = "Castellano";
                    break;
                default:
                    str2 = "Por serie";
                    break;
            }
            destination$iv$iv.add(str2);
        }
        choiceArr[0] = new SettingRow.Choice("language", "Idioma preferido", str4, (List) destination$iv$iv, RangesKt.coerceAtLeast(language_options.indexOf(selectedLanguage), 0), (v2) -> {
            return preferences$lambda$2(r9, r10, v2);
        }, false, 64);
        List $this$map$iv2 = servers;
        String str5 = selected.length() == 0 ? "Sin preferencia: se elige automáticamente" : "Se intenta primero " + selected;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String str6 = (String) item$iv$iv2;
            destination$iv$iv2.add(str6.length() == 0 ? "Automático" : str6);
        }
        choiceArr[1] = new SettingRow.Choice("server", "Servidor preferido", str5, (List) destination$iv$iv2, RangesKt.coerceAtLeast(servers.indexOf(selected), 0), (v2) -> {
            return preferences$lambda$4(r9, r10, v2);
        }, false, 64);
        return new SettingsGroup("Preferencias", tune, CollectionsKt.listOf(choiceArr), null, 8);
    }

    private static final Unit preferences$lambda$2(SettingsCommands $commands, List $languages, int it) {
        $commands.getPreferredLanguage().invoke($languages.get(it));
        return Unit.INSTANCE;
    }

    private static final Unit preferences$lambda$4(SettingsCommands $commands, List $servers, int it) {
        $commands.getPreferredServer().invoke($servers.get(it));
        return Unit.INSTANCE;
    }

    private static SettingsGroup network(SettingsInput input, SettingsCommands commands) {
        AppSettings.Companion companion = AppSettings.INSTANCE;
        List<String> dns_providers = AppSettings.Companion.getDNS_PROVIDERS();
        AppSettings settings = input.getSettings();
        ImageVector wifi = WifiKt.getWifi(Icons.INSTANCE.getDefault());
        SettingRow[] settingRowArr = new SettingRow[2];
        settingRowArr[0] = new SettingRow.Toggle("doh", "DNS sobre HTTPS (DoH)", input.getDohSupported() ? "Evita bloqueos de tu proveedor. Actívalo si algunos servidores no cargan en tu red" : "No disponible en esta plataforma", input.getDohSupported() && settings.getEnableDoH(), commands.getDoh(), input.getDohSupported());
        settingRowArr[1] = new SettingRow.Choice("dns", "Proveedor DNS", "Servidor que resuelve los nombres cuando DoH está activo", dns_providers, RangesKt.coerceAtLeast(dns_providers.indexOf(settings.getDnsProvider()), 0), (v2) -> {
            return network$lambda$0(r13, r14, v2);
        }, input.getDohSupported() && settings.getEnableDoH());
        return new SettingsGroup("Red", wifi, CollectionsKt.listOf(settingRowArr), null, 8);
    }

    private static final Unit network$lambda$0(SettingsCommands $commands, List $providers, int it) {
        $commands.getDnsProvider().invoke($providers.get(it));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x012f A[PHI: r0 r1 r2
  0x012f: PHI (r0v46 java.util.List) = (r0v45 java.util.List), (r0v53 java.util.List) binds: [B:13:0x0101, B:15:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012f: PHI (r1v24 java.lang.String) = (r1v23 java.lang.String), (r1v30 java.lang.String) binds: [B:13:0x0101, B:15:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012f: PHI (r2v16 java.lang.String) = (r2v15 java.lang.String), (r2v19 java.lang.String) binds: [B:13:0x0101, B:15:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x019f A[PHI: r0 r1 r2
  0x019f: PHI (r0v14 java.util.List) = (r0v13 java.util.List), (r0v32 java.util.List) binds: [B:24:0x0171, B:26:0x019b] A[DONT_GENERATE, DONT_INLINE]
  0x019f: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v18 java.lang.String) binds: [B:24:0x0171, B:26:0x019b] A[DONT_GENERATE, DONT_INLINE]
  0x019f: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v9 java.lang.String) binds: [B:24:0x0171, B:26:0x019b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x020d A[PHI: r0 r1 r2
  0x020d: PHI (r0v20 java.lang.String) = (r0v19 java.lang.String), (r0v27 java.lang.String) binds: [B:34:0x01e7, B:36:0x0209] A[DONT_GENERATE, DONT_INLINE]
  0x020d: PHI (r1v8 androidx.compose.ui.graphics.vector.ImageVector) = (r1v7 androidx.compose.ui.graphics.vector.ImageVector), (r1v14 androidx.compose.ui.graphics.vector.ImageVector) binds: [B:34:0x01e7, B:36:0x0209] A[DONT_GENERATE, DONT_INLINE]
  0x020d: PHI (r2v5 java.util.List) = (r2v4 java.util.List), (r2v8 java.util.List) binds: [B:34:0x01e7, B:36:0x0209] A[DONT_GENERATE, DONT_INLINE]] */
    private static SettingsGroup cache(SettingsInput input, SettingsCommands commands) {
        String str;
        String str2;
        String str3;
        AppSettings settings = input.getSettings();
        CacheBudget.Companion companion = CacheBudget.INSTANCE;
        CacheBudget budget = CacheBudget.Companion.fromMb(settings.getTotalCacheSizeMb());
        CacheUsage usage = input.getCacheUsage();
        AppSettings.Companion companion2 = AppSettings.INSTANCE;
        List<Integer> cache_options_mb = AppSettings.Companion.getCACHE_OPTIONS_MB();
        List $this$cache_u24lambda_u240 = CollectionsKt.createListBuilder();
        if (input.getSupportsEpisodeCache()) {
            List<Integer> $this$map$iv = cache_options_mb;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                int p0 = ((Number) item$iv$iv).intValue();
                destination$iv$iv.add(AppCacheManagerKt.cacheSizeLabel(p0));
            }
            $this$cache_u24lambda_u240.add(new SettingRow.Choice("cache-limit", "Límite total de caché", "Compartido entre vídeo (80 %) e imágenes (20 %)", (List) destination$iv$iv, RangesKt.coerceAtLeast(cache_options_mb.indexOf(Integer.valueOf(settings.getTotalCacheSizeMb())), 0), (v2) -> {
                return cache$lambda$0$0(r6, r7, v2);
            }, !input.getCacheBusy()));
            List list = $this$cache_u24lambda_u240;
            String str4 = "cache-episodes";
            String str5 = "Caché de episodios";
            if (usage != null) {
                String str6 = AppCacheManagerKt.cacheUsageLabel(usage.getEpisodeBytes()) + " de " + AppCacheManagerKt.cacheUsageLabel(budget.getVideoBytes());
                list = list;
                str4 = "cache-episodes";
                str5 = "Caché de episodios";
                str3 = str6;
                if (str3 == null) {
                    str3 = "Calculando espacio…";
                }
            } else {
                str3 = "Calculando espacio…";
            }
            String str7 = str4;
            list.add(new SettingRow.Action(str7, str5, str3, "Limpiar", commands.getAskClearEpisodes(), !input.getCacheBusy()));
        }
        List list2 = $this$cache_u24lambda_u240;
        String str8 = "cache-images";
        String str9 = "Caché de imágenes";
        if (usage != null) {
            String str10 = AppCacheManagerKt.cacheUsageLabel(usage.getAppBytes()) + " de " + AppCacheManagerKt.cacheUsageLabel(budget.getImageBytes());
            list2 = list2;
            str8 = "cache-images";
            str9 = "Caché de imágenes";
            str = str10;
            if (str == null) {
                str = "Calculando espacio…";
            }
        } else {
            str = "Calculando espacio…";
        }
        String str11 = str8;
        list2.add(new SettingRow.Action(str11, str9, str, "Limpiar", commands.getAskClearImages(), !input.getCacheBusy()));
        List rows = CollectionsKt.build($this$cache_u24lambda_u240);
        String str12 = "Caché y almacenamiento";
        ImageVector storage = StorageKt.getStorage(Icons.INSTANCE.getDefault());
        List list3 = rows;
        if (usage != null) {
            String str13 = "Caché total usada: " + AppCacheManagerKt.cacheUsageLabel(usage.getTotalBytes()) + " de " + AppCacheManagerKt.cacheSizeLabel(settings.getTotalCacheSizeMb()) + ". ";
            str12 = "Caché y almacenamiento";
            storage = storage;
            list3 = list3;
            str2 = str13;
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = "";
        }
        return new SettingsGroup(str12, storage, list3, str2 + "No incluye la instalación, el catálogo ni las descargas, y no borra tu cuenta ni tu historial.");
    }

    private static final Unit cache$lambda$0$0(SettingsCommands $commands, List $limits, int it) {
        $commands.getCacheLimit().invoke($limits.get(it));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:103:0x06c7 A[PHI: r1 r2 r3
  0x06c7: PHI (r1v115 java.util.List) = (r1v114 java.util.List), (r1v122 java.util.List) binds: [B:99:0x069c, B:101:0x06c3] A[DONT_GENERATE, DONT_INLINE]
  0x06c7: PHI (r2v54 java.lang.String) = (r2v53 java.lang.String), (r2v60 java.lang.String) binds: [B:99:0x069c, B:101:0x06c3] A[DONT_GENERATE, DONT_INLINE]
  0x06c7: PHI (r3v40 java.lang.String) = (r3v39 java.lang.String), (r3v43 java.lang.String) binds: [B:99:0x069c, B:101:0x06c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:114:0x0730 A[PHI: r1 r2 r3
  0x0730: PHI (r1v83 java.util.List) = (r1v82 java.util.List), (r1v101 java.util.List) binds: [B:110:0x0705, B:112:0x072c] A[DONT_GENERATE, DONT_INLINE]
  0x0730: PHI (r2v32 java.lang.String) = (r2v31 java.lang.String), (r2v48 java.lang.String) binds: [B:110:0x0705, B:112:0x072c] A[DONT_GENERATE, DONT_INLINE]
  0x0730: PHI (r3v25 java.lang.String) = (r3v24 java.lang.String), (r3v33 java.lang.String) binds: [B:110:0x0705, B:112:0x072c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x07ad A[PHI: r1 r2 r3
  0x07ad: PHI (r1v89 java.lang.String) = (r1v88 java.lang.String), (r1v96 java.lang.String) binds: [B:120:0x077e, B:122:0x07a9] A[DONT_GENERATE, DONT_INLINE]
  0x07ad: PHI (r2v38 androidx.compose.ui.graphics.vector.ImageVector) = (r2v37 androidx.compose.ui.graphics.vector.ImageVector), (r2v44 androidx.compose.ui.graphics.vector.ImageVector) binds: [B:120:0x077e, B:122:0x07a9] A[DONT_GENERATE, DONT_INLINE]
  0x07ad: PHI (r3v29 java.util.List) = (r3v28 java.util.List), (r3v32 java.util.List) binds: [B:120:0x077e, B:122:0x07a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x02c6  */
    public static List<SettingsGroup> build(SettingsInput input, SettingsCommands commands) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(commands, "commands");
        List $this$build_u24lambda_u240 = CollectionsKt.createListBuilder();
        AppSettings settings = input.getSettings();
        AppSettings.Companion companion = AppSettings.INSTANCE;
        List<Integer> countdown_options = AppSettings.Companion.getCOUNTDOWN_OPTIONS();
        ImageVector playCircle = PlayCircleKt.getPlayCircle(Icons.INSTANCE.getDefault());
        SettingRow[] settingRowArr = new SettingRow[3];
        settingRowArr[0] = new SettingRow.Toggle("autoplay", "Reproducir siguiente automáticamente", "Reproduce el siguiente episodio cuando termina el actual", settings.getAutoPlayNextEpisode(), commands.getAutoPlay(), false, 32);
        settingRowArr[1] = new SettingRow.Toggle("countdown", "Mostrar cuenta regresiva", "Muestra la cuenta regresiva antes de reproducir el siguiente episodio", settings.getShowCountdownOverlay(), commands.getCountdown(), settings.getAutoPlayNextEpisode());
        List<Integer> list = countdown_options;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Number) it.next()).intValue() + " s");
        }
        settingRowArr[2] = new SettingRow.Choice("countdown-duration", "Duración de cuenta regresiva", "Segundos de espera antes de pasar al siguiente episodio", arrayList, RangesKt.coerceAtLeast(countdown_options.indexOf(Integer.valueOf(settings.getCountdownDurationSeconds())), 0), (v2) -> {
            return player$lambda$1(r10, r11, v2);
        }, settings.getAutoPlayNextEpisode() && settings.getShowCountdownOverlay());
        $this$build_u24lambda_u240.add(new SettingsGroup("Reproductor", playCircle, CollectionsKt.listOf(settingRowArr), null, 8));
        ServerAccessPolicy serverAccessPolicy = ServerAccessPolicy.INSTANCE;
        List<String> listAvailableSettingOptions = ServerAccessPolicy.availableSettingOptions(input.getCanUsePremiumServer());
        List listPlus = CollectionsKt.plus(CollectionsKt.listOf(""), CollectionsKt.drop(listAvailableSettingOptions, 1));
        String preferredServer = input.getSettings().getPreferredServer();
        String str6 = listAvailableSettingOptions.contains(preferredServer) ? preferredServer : null;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = str6;
        AppSettings.Companion companion2 = AppSettings.INSTANCE;
        List<String> language_options = AppSettings.Companion.getLANGUAGE_OPTIONS();
        String strValidPreferredLanguage = AppSettings.INSTANCE.validPreferredLanguage(input.getSettings().getPreferredLanguage());
        ImageVector tune = TuneKt.getTune(Icons.INSTANCE.getDefault());
        SettingRow.Choice[] choiceArr = new SettingRow.Choice[2];
        if (strValidPreferredLanguage.length() == 0) {
            str = "Recuerda automáticamente el último idioma elegido en cada anime";
        } else {
            AppSettings.Companion companion3 = AppSettings.INSTANCE;
            str = "Prioriza " + AppSettings.Companion.preferredLanguageLabel(strValidPreferredLanguage) + " si está disponible";
        }
        List<String> list2 = language_options;
        String str8 = str;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            switch ((String) it2.next()) {
                case "0":
                    str5 = "Subtitulado";
                    break;
                case "1":
                    str5 = "Latino";
                    break;
                case "2":
                    str5 = "Castellano";
                    break;
                default:
                    str5 = "Por serie";
                    break;
            }
            arrayList2.add(str5);
        }
        choiceArr[0] = new SettingRow.Choice("language", "Idioma preferido", str8, arrayList2, RangesKt.coerceAtLeast(language_options.indexOf(strValidPreferredLanguage), 0), (v2) -> {
            return preferences$lambda$2(r10, r11, v2);
        }, false, 64);
        List<String> list3 = listPlus;
        String str9 = str7.length() == 0 ? "Sin preferencia: se elige automáticamente" : "Se intenta primero " + str7;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (String str10 : list3) {
            arrayList3.add(str10.length() == 0 ? "Automático" : str10);
        }
        choiceArr[1] = new SettingRow.Choice("server", "Servidor preferido", str9, arrayList3, RangesKt.coerceAtLeast(listPlus.indexOf(str7), 0), (v2) -> {
            return preferences$lambda$4(r10, r11, v2);
        }, false, 64);
        $this$build_u24lambda_u240.add(new SettingsGroup("Preferencias", tune, CollectionsKt.listOf(choiceArr), null, 8));
        AppSettings.Companion companion4 = AppSettings.INSTANCE;
        List<String> dns_providers = AppSettings.Companion.getDNS_PROVIDERS();
        AppSettings settings2 = input.getSettings();
        ImageVector wifi = WifiKt.getWifi(Icons.INSTANCE.getDefault());
        SettingRow[] settingRowArr2 = new SettingRow[2];
        settingRowArr2[0] = new SettingRow.Toggle("doh", "DNS sobre HTTPS (DoH)", input.getDohSupported() ? "Evita bloqueos de tu proveedor. Actívalo si algunos servidores no cargan en tu red" : "No disponible en esta plataforma", input.getDohSupported() && settings2.getEnableDoH(), commands.getDoh(), input.getDohSupported());
        settingRowArr2[1] = new SettingRow.Choice("dns", "Proveedor DNS", "Servidor que resuelve los nombres cuando DoH está activo", dns_providers, RangesKt.coerceAtLeast(dns_providers.indexOf(settings2.getDnsProvider()), 0), (v2) -> {
            return network$lambda$0(r14, r15, v2);
        }, input.getDohSupported() && settings2.getEnableDoH());
        $this$build_u24lambda_u240.add(new SettingsGroup("Red", wifi, CollectionsKt.listOf(settingRowArr2), null, 8));
        if (input.getShowChristmasSettings()) {
            AppSettings settings3 = input.getSettings();
            ImageVector acUnit = AcUnitKt.getAcUnit(Icons.INSTANCE.getDefault());
            SettingRow.Toggle[] toggleArr = new SettingRow.Toggle[3];
            toggleArr[0] = new SettingRow.Toggle("christmas-effects", "Efectos navideños", "Nieve, cielo estrellado y detalles de diciembre. Desactívalo si tu equipo va lento", settings3.getChristmasEffectsEnabled(), commands.getChristmasEffects(), false, 32);
            toggleArr[1] = new SettingRow.Toggle("christmas-snow-animated", "Nieve en movimiento", "Al desactivarla, los copos quedan quietos", settings3.getChristmasEffectsEnabled() && settings3.getChristmasSnowAnimated(), commands.getChristmasSnowAnimated(), settings3.getChristmasEffectsEnabled());
            toggleArr[2] = new SettingRow.Toggle("show-bible-verses", "Mostrar citas bíblicas", "Versículos y referencias en los saludos de diciembre y en Perfil", settings3.getShowBibleVerses(), commands.getShowBibleVerses(), false, 32);
            $this$build_u24lambda_u240.add(new SettingsGroup("Temporada navideña", acUnit, CollectionsKt.listOf(toggleArr), null, 8));
        }
        AppSettings settings4 = input.getSettings();
        CacheBudget.Companion companion5 = CacheBudget.INSTANCE;
        CacheBudget cacheBudgetFromMb = CacheBudget.Companion.fromMb(settings4.getTotalCacheSizeMb());
        CacheUsage cacheUsage = input.getCacheUsage();
        AppSettings.Companion companion6 = AppSettings.INSTANCE;
        List<Integer> cache_options_mb = AppSettings.Companion.getCACHE_OPTIONS_MB();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (input.getSupportsEpisodeCache()) {
            List<Integer> list4 = cache_options_mb;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it3 = list4.iterator();
            while (it3.hasNext()) {
                arrayList4.add(AppCacheManagerKt.cacheSizeLabel(((Number) it3.next()).intValue()));
            }
            listCreateListBuilder.add(new SettingRow.Choice("cache-limit", "Límite total de caché", "Compartido entre vídeo (80 %) e imágenes (20 %)", arrayList4, RangesKt.coerceAtLeast(cache_options_mb.indexOf(Integer.valueOf(settings4.getTotalCacheSizeMb())), 0), (v2) -> {
                return cache$lambda$0$0(r7, r8, v2);
            }, !input.getCacheBusy()));
            List list5 = listCreateListBuilder;
            String str11 = "cache-episodes";
            String str12 = "Caché de episodios";
            if (cacheUsage != null) {
                String str13 = AppCacheManagerKt.cacheUsageLabel(cacheUsage.getEpisodeBytes()) + " de " + AppCacheManagerKt.cacheUsageLabel(cacheBudgetFromMb.getVideoBytes());
                list5 = list5;
                str11 = "cache-episodes";
                str12 = "Caché de episodios";
                str4 = str13;
                if (str4 == null) {
                    str4 = "Calculando espacio…";
                }
            } else {
                str4 = "Calculando espacio…";
            }
            String str14 = str11;
            list5.add(new SettingRow.Action(str14, str12, str4, "Limpiar", commands.getAskClearEpisodes(), !input.getCacheBusy()));
        }
        List list6 = listCreateListBuilder;
        String str15 = "cache-images";
        String str16 = "Caché de imágenes";
        if (cacheUsage != null) {
            String str17 = AppCacheManagerKt.cacheUsageLabel(cacheUsage.getAppBytes()) + " de " + AppCacheManagerKt.cacheUsageLabel(cacheBudgetFromMb.getImageBytes());
            list6 = list6;
            str15 = "cache-images";
            str16 = "Caché de imágenes";
            str2 = str17;
            if (str2 == null) {
                str2 = "Calculando espacio…";
            }
        } else {
            str2 = "Calculando espacio…";
        }
        Function0<Unit> askClearImages = commands.getAskClearImages();
        boolean z = !input.getCacheBusy();
        String str18 = str15;
        list6.add(new SettingRow.Action(str18, str16, str2, "Limpiar", askClearImages, z));
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        String str19 = "Caché y almacenamiento";
        ImageVector storage = StorageKt.getStorage(Icons.INSTANCE.getDefault());
        List list7 = listBuild;
        if (cacheUsage != null) {
            String str20 = "Caché total usada: " + AppCacheManagerKt.cacheUsageLabel(cacheUsage.getTotalBytes()) + " de " + AppCacheManagerKt.cacheSizeLabel(settings4.getTotalCacheSizeMb()) + ". ";
            str19 = "Caché y almacenamiento";
            storage = storage;
            list7 = list7;
            str3 = str20;
            if (str3 == null) {
                str3 = "";
            }
        } else {
            str3 = "";
        }
        String str21 = str19;
        $this$build_u24lambda_u240.add(new SettingsGroup(str21, storage, list7, str3 + "No incluye la instalación, el catálogo ni las descargas, y no borra tu cuenta ni tu historial."));
        return CollectionsKt.build($this$build_u24lambda_u240);
    }
}
