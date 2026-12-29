package com.darkdeveloper.kawaiianimes.di;

import androidx.datastore.core.DataStore;
import com.darkdeveloper.kawaiianimes.data.ads.AdManager;
import com.darkdeveloper.kawaiianimes.data.cache.AppCacheManager;
import com.darkdeveloper.kawaiianimes.data.cache.DesktopAppCacheManager;
import com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager;
import com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer;
import com.darkdeveloper.kawaiianimes.data.download.HlsDownloader;
import com.darkdeveloper.kawaiianimes.data.firebase.NoOpFirebaseService;
import com.darkdeveloper.kawaiianimes.data.local.DataStoreFactoryKt;
import com.darkdeveloper.kawaiianimes.data.local.DataStoreFactory_desktopKt;
import com.darkdeveloper.kawaiianimes.data.network.DesktopNetworkMonitor;
import com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames;
import com.darkdeveloper.kawaiianimes.data.security.CatalogRequestSecurity;
import com.darkdeveloper.kawaiianimes.data.security.DesktopCatalogRequestSecurity;
import com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.domain.cast.CastManager;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository;
import com.darkdeveloper.kawaiianimes.domain.service.FirebaseService;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor;
import com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresViewModelKt;
import com.darkdeveloper.kawaiianimes.ui.home.HomeRefreshBus;
import com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractor;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import io.ktor.client.HttpClient;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.DefinitionBindingKt;
import org.koin.dsl.ModuleDSLKt;

/* JADX INFO: compiled from: PlatformModule.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/PlatformModule_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"platformModule", "Lorg/koin/core/module/Module;", "getPlatformModule", "()Lorg/koin/core/module/Module;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nPlatformModule.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformModule.desktop.kt\ncom/darkdeveloper/kawaiianimes/di/PlatformModule_desktopKt\n+ 2 Scope.kt\norg/koin/core/scope/Scope\n+ 3 Module.kt\norg/koin/core/module/Module\n+ 4 Module.kt\norg/koin/core/module/ModuleKt\n+ 5 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n*L\n1#1,58:1\n149#2,5:59\n149#2,5:64\n149#2,5:69\n149#2,5:74\n149#2,5:79\n149#2,5:84\n149#2,5:89\n105#3,6:94\n111#3,5:121\n105#3,6:126\n111#3,5:153\n105#3,6:158\n111#3,5:185\n105#3,6:190\n111#3,5:217\n105#3,6:222\n111#3,5:249\n105#3,6:254\n111#3,5:281\n105#3,6:286\n111#3,5:313\n105#3,6:318\n111#3,5:345\n105#3,6:350\n111#3,5:377\n105#3,6:382\n111#3,5:409\n105#3,6:414\n111#3,5:441\n105#3,6:446\n111#3,5:473\n105#3,6:478\n111#3,5:505\n105#3,6:510\n111#3,5:537\n214#4,6:100\n220#4:120\n214#4,6:132\n220#4:152\n214#4,6:164\n220#4:184\n214#4,6:196\n220#4:216\n214#4,6:228\n220#4:248\n214#4,6:260\n220#4:280\n214#4,6:292\n220#4:312\n214#4,6:324\n220#4:344\n214#4,6:356\n220#4:376\n214#4,6:388\n220#4:408\n214#4,6:420\n220#4:440\n214#4,6:452\n220#4:472\n214#4,6:484\n220#4:504\n214#4,6:516\n220#4:536\n150#5,14:106\n150#5,14:138\n150#5,14:170\n150#5,14:202\n150#5,14:234\n150#5,14:266\n150#5,14:298\n150#5,14:330\n150#5,14:362\n150#5,14:394\n150#5,14:426\n150#5,14:458\n150#5,14:490\n150#5,14:522\n*S KotlinDebug\n*F\n+ 1 PlatformModule.desktop.kt\ncom/darkdeveloper/kawaiianimes/di/PlatformModule_desktopKt\n*L\n39#1:59,5\n40#1:64,5\n42#1:69,5\n49#1:74,5\n50#1:79,5\n53#1:84,5\n56#1:89,5\n35#1:94,6\n35#1:121,5\n36#1:126,6\n36#1:153,5\n37#1:158,6\n37#1:185,5\n38#1:190,6\n38#1:217,5\n39#1:222,6\n39#1:249,5\n40#1:254,6\n40#1:281,5\n41#1:286,6\n41#1:313,5\n42#1:318,6\n42#1:345,5\n43#1:350,6\n43#1:377,5\n46#1:382,6\n46#1:409,5\n49#1:414,6\n49#1:441,5\n50#1:446,6\n50#1:473,5\n53#1:478,6\n53#1:505,5\n56#1:510,6\n56#1:537,5\n35#1:100,6\n35#1:120\n36#1:132,6\n36#1:152\n37#1:164,6\n37#1:184\n38#1:196,6\n38#1:216\n39#1:228,6\n39#1:248\n40#1:260,6\n40#1:280\n41#1:292,6\n41#1:312\n42#1:324,6\n42#1:344\n43#1:356,6\n43#1:376\n46#1:388,6\n46#1:408\n49#1:420,6\n49#1:440\n50#1:452,6\n50#1:472\n53#1:484,6\n53#1:504\n56#1:516,6\n56#1:536\n35#1:106,14\n36#1:138,14\n37#1:170,14\n38#1:202,14\n39#1:234,14\n40#1:266,14\n41#1:298,14\n42#1:330,14\n43#1:362,14\n46#1:394,14\n49#1:426,14\n50#1:458,14\n53#1:490,14\n56#1:522,14\n*E\n"})
public final class PlatformModule_desktopKt {
    private static final Module platformModule = ModuleDSLKt.module$default(false, PlatformModule_desktopKt::platformModule$lambda$0, 1, (Object) null);

    public static final Module getPlatformModule() {
        return platformModule;
    }

    private static final Unit platformModule$lambda$0(Module $this$module) {
        Intrinsics.checkNotNullParameter($this$module, "$this$module");
        $this$module.includes(new Module[]{DesktopGenresViewModelKt.getDesktopGenresModule()});
        Function2 definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$0;
        Qualifier scopeQualifier$iv$iv = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv, Reflection.getOrCreateKotlinClass(HomeRefreshBus.class), (Qualifier) null, definition$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory = new SingleInstanceFactory(def$iv$iv);
        $this$module.indexPrimaryType(singleInstanceFactory);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition($this$module, singleInstanceFactory);
        Function2 definition$iv$iv2 = PlatformModule_desktopKt::platformModule$lambda$0$1;
        Qualifier scopeQualifier$iv$iv2 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv2 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv2 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv2 = new BeanDefinition(scopeQualifier$iv$iv2, Reflection.getOrCreateKotlinClass(AppCacheManager.class), (Qualifier) null, definition$iv$iv2, kind$iv$iv$iv2, secondaryTypes$iv$iv$iv2, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory2 = new SingleInstanceFactory(def$iv$iv2);
        $this$module.indexPrimaryType(singleInstanceFactory2);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory2);
        }
        new KoinDefinition($this$module, singleInstanceFactory2);
        Function2 definition$iv$iv3 = PlatformModule_desktopKt::platformModule$lambda$0$2;
        Qualifier scopeQualifier$iv$iv3 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv3 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv3 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv3 = new BeanDefinition(scopeQualifier$iv$iv3, Reflection.getOrCreateKotlinClass(DesktopNetworkMonitor.class), (Qualifier) null, definition$iv$iv3, kind$iv$iv$iv3, secondaryTypes$iv$iv$iv3, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory3 = new SingleInstanceFactory(def$iv$iv3);
        $this$module.indexPrimaryType(singleInstanceFactory3);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory3);
        }
        DefinitionBindingKt.bind(new KoinDefinition($this$module, singleInstanceFactory3), Reflection.getOrCreateKotlinClass(NetworkMonitor.class));
        Function2 definition$iv$iv4 = PlatformModule_desktopKt::platformModule$lambda$0$3;
        Qualifier scopeQualifier$iv$iv4 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv4 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv4 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv4 = new BeanDefinition(scopeQualifier$iv$iv4, Reflection.getOrCreateKotlinClass(PlatformPlayer.class), (Qualifier) null, definition$iv$iv4, kind$iv$iv$iv4, secondaryTypes$iv$iv$iv4, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory4 = new SingleInstanceFactory(def$iv$iv4);
        $this$module.indexPrimaryType(singleInstanceFactory4);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory4);
        }
        new KoinDefinition($this$module, singleInstanceFactory4);
        Function2 definition$iv$iv5 = PlatformModule_desktopKt::platformModule$lambda$0$4;
        Qualifier scopeQualifier$iv$iv5 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv5 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv5 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv5 = new BeanDefinition(scopeQualifier$iv$iv5, Reflection.getOrCreateKotlinClass(HlsProxyServer.class), (Qualifier) null, definition$iv$iv5, kind$iv$iv$iv5, secondaryTypes$iv$iv$iv5, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory5 = new SingleInstanceFactory(def$iv$iv5);
        $this$module.indexPrimaryType(singleInstanceFactory5);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory5);
        }
        new KoinDefinition($this$module, singleInstanceFactory5);
        Function2 definition$iv$iv6 = PlatformModule_desktopKt::platformModule$lambda$0$5;
        Qualifier scopeQualifier$iv$iv6 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv6 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv6 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv6 = new BeanDefinition(scopeQualifier$iv$iv6, Reflection.getOrCreateKotlinClass(DesktopCastManager.class), (Qualifier) null, definition$iv$iv6, kind$iv$iv$iv6, secondaryTypes$iv$iv$iv6, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory6 = new SingleInstanceFactory(def$iv$iv6);
        $this$module.indexPrimaryType(singleInstanceFactory6);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory6);
        }
        DefinitionBindingKt.bind(new KoinDefinition($this$module, singleInstanceFactory6), Reflection.getOrCreateKotlinClass(CastManager.class));
        Function2 definition$iv$iv7 = PlatformModule_desktopKt::platformModule$lambda$0$6;
        Qualifier scopeQualifier$iv$iv7 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv7 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv7 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv7 = new BeanDefinition(scopeQualifier$iv$iv7, Reflection.getOrCreateKotlinClass(DataStore.class), (Qualifier) null, definition$iv$iv7, kind$iv$iv$iv7, secondaryTypes$iv$iv$iv7, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory7 = new SingleInstanceFactory(def$iv$iv7);
        $this$module.indexPrimaryType(singleInstanceFactory7);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory7);
        }
        new KoinDefinition($this$module, singleInstanceFactory7);
        Function2 definition$iv$iv8 = PlatformModule_desktopKt::platformModule$lambda$0$7;
        Qualifier scopeQualifier$iv$iv8 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv8 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv8 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv8 = new BeanDefinition(scopeQualifier$iv$iv8, Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), (Qualifier) null, definition$iv$iv8, kind$iv$iv$iv8, secondaryTypes$iv$iv$iv8, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory8 = new SingleInstanceFactory(def$iv$iv8);
        $this$module.indexPrimaryType(singleInstanceFactory8);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory8);
        }
        new KoinDefinition($this$module, singleInstanceFactory8);
        Function2 definition$iv$iv9 = PlatformModule_desktopKt::platformModule$lambda$0$8;
        Qualifier scopeQualifier$iv$iv9 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv9 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv9 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv9 = new BeanDefinition(scopeQualifier$iv$iv9, Reflection.getOrCreateKotlinClass(AdManager.class), (Qualifier) null, definition$iv$iv9, kind$iv$iv$iv9, secondaryTypes$iv$iv$iv9, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory9 = new SingleInstanceFactory(def$iv$iv9);
        $this$module.indexPrimaryType(singleInstanceFactory9);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory9);
        }
        new KoinDefinition($this$module, singleInstanceFactory9);
        Function2 definition$iv$iv10 = PlatformModule_desktopKt::platformModule$lambda$0$9;
        Qualifier scopeQualifier$iv$iv10 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv10 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv10 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv10 = new BeanDefinition(scopeQualifier$iv$iv10, Reflection.getOrCreateKotlinClass(NoOpFirebaseService.class), (Qualifier) null, definition$iv$iv10, kind$iv$iv$iv10, secondaryTypes$iv$iv$iv10, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory10 = new SingleInstanceFactory(def$iv$iv10);
        $this$module.indexPrimaryType(singleInstanceFactory10);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory10);
        }
        DefinitionBindingKt.bind(new KoinDefinition($this$module, singleInstanceFactory10), Reflection.getOrCreateKotlinClass(FirebaseService.class));
        Function2 definition$iv$iv11 = PlatformModule_desktopKt::platformModule$lambda$0$10;
        Qualifier scopeQualifier$iv$iv11 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv11 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv11 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv11 = new BeanDefinition(scopeQualifier$iv$iv11, Reflection.getOrCreateKotlinClass(DesktopSecureTokenStore.class), (Qualifier) null, definition$iv$iv11, kind$iv$iv$iv11, secondaryTypes$iv$iv$iv11, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory11 = new SingleInstanceFactory(def$iv$iv11);
        $this$module.indexPrimaryType(singleInstanceFactory11);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory11);
        }
        DefinitionBindingKt.bind(new KoinDefinition($this$module, singleInstanceFactory11), Reflection.getOrCreateKotlinClass(SecureTokenStore.class));
        Function2 definition$iv$iv12 = PlatformModule_desktopKt::platformModule$lambda$0$11;
        Qualifier scopeQualifier$iv$iv12 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv12 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv12 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv12 = new BeanDefinition(scopeQualifier$iv$iv12, Reflection.getOrCreateKotlinClass(DesktopCatalogRequestSecurity.class), (Qualifier) null, definition$iv$iv12, kind$iv$iv$iv12, secondaryTypes$iv$iv$iv12, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory12 = new SingleInstanceFactory(def$iv$iv12);
        $this$module.indexPrimaryType(singleInstanceFactory12);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory12);
        }
        DefinitionBindingKt.bind(new KoinDefinition($this$module, singleInstanceFactory12), Reflection.getOrCreateKotlinClass(CatalogRequestSecurity.class));
        Function2 definition$iv$iv13 = PlatformModule_desktopKt::platformModule$lambda$0$12;
        Qualifier scopeQualifier$iv$iv13 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv13 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv13 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv13 = new BeanDefinition(scopeQualifier$iv$iv13, Reflection.getOrCreateKotlinClass(HlsDownloader.class), (Qualifier) null, definition$iv$iv13, kind$iv$iv$iv13, secondaryTypes$iv$iv$iv13, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory13 = new SingleInstanceFactory(def$iv$iv13);
        $this$module.indexPrimaryType(singleInstanceFactory13);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory13);
        }
        new KoinDefinition($this$module, singleInstanceFactory13);
        Function2 definition$iv$iv14 = PlatformModule_desktopKt::platformModule$lambda$0$13;
        Qualifier scopeQualifier$iv$iv14 = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv14 = Kind.Singleton;
        List secondaryTypes$iv$iv$iv14 = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv14 = new BeanDefinition(scopeQualifier$iv$iv14, Reflection.getOrCreateKotlinClass(DesktopDownloadRepository.class), (Qualifier) null, definition$iv$iv14, kind$iv$iv$iv14, secondaryTypes$iv$iv$iv14, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory14 = new SingleInstanceFactory(def$iv$iv14);
        $this$module.indexPrimaryType(singleInstanceFactory14);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory14);
        }
        DefinitionBindingKt.bind(new KoinDefinition($this$module, singleInstanceFactory14), Reflection.getOrCreateKotlinClass(DownloadRepository.class));
        return Unit.INSTANCE;
    }

    private static final HomeRefreshBus platformModule$lambda$0$0(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new HomeRefreshBus();
    }

    private static final AppCacheManager platformModule$lambda$0$1(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DesktopAppCacheManager();
    }

    private static final DesktopNetworkMonitor platformModule$lambda$0$2(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DesktopNetworkMonitor();
    }

    private static final PlatformPlayer platformModule$lambda$0$3(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new PlatformPlayer();
    }

    private static final HlsProxyServer platformModule$lambda$0$4(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new HlsProxyServer(0, ((StreamingHttpClient) $this$single.get(Reflection.getOrCreateKotlinClass(StreamingHttpClient.class), (Qualifier) null, (Function0) null)).getClient(), null, null, 13);
    }

    private static final DesktopCastManager platformModule$lambda$0$5(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DesktopCastManager((HlsProxyServer) $this$single.get(Reflection.getOrCreateKotlinClass(HlsProxyServer.class), (Qualifier) null, (Function0) null), null, null, null, null, null, null, null, 254);
    }

    private static final DataStore platformModule$lambda$0$6(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return DataStoreFactoryKt.createDataStore(DataStoreFactory_desktopKt.dataStorePath());
    }

    private static final RemoteProfileFrames platformModule$lambda$0$7(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new RemoteProfileFrames((HttpClient) $this$single.get(Reflection.getOrCreateKotlinClass(HttpClient.class), (Qualifier) null, (Function0) null), DataStoreFactory_desktopKt.dataStorePath() + "/profile-frames", null, 4);
    }

    private static final AdManager platformModule$lambda$0$8(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new AdManager();
    }

    private static final NoOpFirebaseService platformModule$lambda$0$9(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new NoOpFirebaseService();
    }

    private static final DesktopSecureTokenStore platformModule$lambda$0$10(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DesktopSecureTokenStore((DataStore) $this$single.get(Reflection.getOrCreateKotlinClass(DataStore.class), (Qualifier) null, (Function0) null), null, null, null, 0L, 30);
    }

    private static final DesktopCatalogRequestSecurity platformModule$lambda$0$11(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DesktopCatalogRequestSecurity((HttpClient) $this$single.get(Reflection.getOrCreateKotlinClass(HttpClient.class), (Qualifier) null, (Function0) null), (SecureTokenStore) $this$single.get(Reflection.getOrCreateKotlinClass(SecureTokenStore.class), (Qualifier) null, (Function0) null), null, null, 12);
    }

    private static final HlsDownloader platformModule$lambda$0$12(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new HlsDownloader(((StreamingHttpClient) $this$single.get(Reflection.getOrCreateKotlinClass(StreamingHttpClient.class), (Qualifier) null, (Function0) null)).getClient());
    }

    private static final DesktopDownloadRepository platformModule$lambda$0$13(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DesktopDownloadRepository((KawaiiDatabase) $this$single.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, (Function0) null), (HlsDownloader) $this$single.get(Reflection.getOrCreateKotlinClass(HlsDownloader.class), (Qualifier) null, (Function0) null), (PlayerRepository) $this$single.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), (Qualifier) null, (Function0) null), (StreamExtractor) $this$single.get(Reflection.getOrCreateKotlinClass(StreamExtractor.class), (Qualifier) null, (Function0) null), (PremiumEntitlementAuthorizer) $this$single.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), (Qualifier) null, (Function0) null), (SessionManager) $this$single.get(Reflection.getOrCreateKotlinClass(SessionManager.class), (Qualifier) null, (Function0) null), null, 64);
    }
}
