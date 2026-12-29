/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.datastore.core.DataStore
 *  io.ktor.client.HttpClient
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.koin.core.definition.BeanDefinition
 *  org.koin.core.definition.Kind
 *  org.koin.core.definition.KoinDefinition
 *  org.koin.core.instance.InstanceFactory
 *  org.koin.core.instance.SingleInstanceFactory
 *  org.koin.core.module.Module
 *  org.koin.core.parameter.ParametersHolder
 *  org.koin.core.qualifier.Qualifier
 *  org.koin.core.registry.ScopeRegistry
 *  org.koin.core.scope.Scope
 *  org.koin.dsl.DefinitionBindingKt
 *  org.koin.dsl.ModuleDSLKt
 */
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
import com.darkdeveloper.kawaiianimes.di.StreamingHttpClient;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"platformModule", "Lorg/koin/core/module/Module;", "getPlatformModule", "()Lorg/koin/core/module/Module;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nPlatformModule.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformModule.desktop.kt\ncom/darkdeveloper/kawaiianimes/di/PlatformModule_desktopKt\n+ 2 Scope.kt\norg/koin/core/scope/Scope\n+ 3 Module.kt\norg/koin/core/module/Module\n+ 4 Module.kt\norg/koin/core/module/ModuleKt\n+ 5 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n*L\n1#1,58:1\n149#2,5:59\n149#2,5:64\n149#2,5:69\n149#2,5:74\n149#2,5:79\n149#2,5:84\n149#2,5:89\n105#3,6:94\n111#3,5:121\n105#3,6:126\n111#3,5:153\n105#3,6:158\n111#3,5:185\n105#3,6:190\n111#3,5:217\n105#3,6:222\n111#3,5:249\n105#3,6:254\n111#3,5:281\n105#3,6:286\n111#3,5:313\n105#3,6:318\n111#3,5:345\n105#3,6:350\n111#3,5:377\n105#3,6:382\n111#3,5:409\n105#3,6:414\n111#3,5:441\n105#3,6:446\n111#3,5:473\n105#3,6:478\n111#3,5:505\n105#3,6:510\n111#3,5:537\n214#4,6:100\n220#4:120\n214#4,6:132\n220#4:152\n214#4,6:164\n220#4:184\n214#4,6:196\n220#4:216\n214#4,6:228\n220#4:248\n214#4,6:260\n220#4:280\n214#4,6:292\n220#4:312\n214#4,6:324\n220#4:344\n214#4,6:356\n220#4:376\n214#4,6:388\n220#4:408\n214#4,6:420\n220#4:440\n214#4,6:452\n220#4:472\n214#4,6:484\n220#4:504\n214#4,6:516\n220#4:536\n150#5,14:106\n150#5,14:138\n150#5,14:170\n150#5,14:202\n150#5,14:234\n150#5,14:266\n150#5,14:298\n150#5,14:330\n150#5,14:362\n150#5,14:394\n150#5,14:426\n150#5,14:458\n150#5,14:490\n150#5,14:522\n*S KotlinDebug\n*F\n+ 1 PlatformModule.desktop.kt\ncom/darkdeveloper/kawaiianimes/di/PlatformModule_desktopKt\n*L\n39#1:59,5\n40#1:64,5\n42#1:69,5\n49#1:74,5\n50#1:79,5\n53#1:84,5\n56#1:89,5\n35#1:94,6\n35#1:121,5\n36#1:126,6\n36#1:153,5\n37#1:158,6\n37#1:185,5\n38#1:190,6\n38#1:217,5\n39#1:222,6\n39#1:249,5\n40#1:254,6\n40#1:281,5\n41#1:286,6\n41#1:313,5\n42#1:318,6\n42#1:345,5\n43#1:350,6\n43#1:377,5\n46#1:382,6\n46#1:409,5\n49#1:414,6\n49#1:441,5\n50#1:446,6\n50#1:473,5\n53#1:478,6\n53#1:505,5\n56#1:510,6\n56#1:537,5\n35#1:100,6\n35#1:120\n36#1:132,6\n36#1:152\n37#1:164,6\n37#1:184\n38#1:196,6\n38#1:216\n39#1:228,6\n39#1:248\n40#1:260,6\n40#1:280\n41#1:292,6\n41#1:312\n42#1:324,6\n42#1:344\n43#1:356,6\n43#1:376\n46#1:388,6\n46#1:408\n49#1:420,6\n49#1:440\n50#1:452,6\n50#1:472\n53#1:484,6\n53#1:504\n56#1:516,6\n56#1:536\n35#1:106,14\n36#1:138,14\n37#1:170,14\n38#1:202,14\n39#1:234,14\n40#1:266,14\n41#1:298,14\n42#1:330,14\n43#1:362,14\n46#1:394,14\n49#1:426,14\n50#1:458,14\n53#1:490,14\n56#1:522,14\n*E\n"})
public final class PlatformModule_desktopKt {
    private static final Module platformModule = ModuleDSLKt.module$default((boolean)false, PlatformModule_desktopKt::platformModule$lambda$0, (int)1, null);

    public static final Module getPlatformModule() {
        return platformModule;
    }

    /*
     * WARNING - void declaration
     */
    private static final HomeRefreshBus platformModule$lambda$0$0(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new HomeRefreshBus();
    }

    /*
     * WARNING - void declaration
     */
    private static final AppCacheManager platformModule$lambda$0$1(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new DesktopAppCacheManager();
    }

    /*
     * WARNING - void declaration
     */
    private static final DesktopNetworkMonitor platformModule$lambda$0$2(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new DesktopNetworkMonitor();
    }

    /*
     * WARNING - void declaration
     */
    private static final PlatformPlayer platformModule$lambda$0$3(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new PlatformPlayer();
    }

    /*
     * WARNING - void declaration
     */
    private static final HlsProxyServer platformModule$lambda$0$4(Scope $this$single, ParametersHolder it) {
        Scope scope;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new HlsProxyServer(0, ((StreamingHttpClient)scope.get(Reflection.getOrCreateKotlinClass(StreamingHttpClient.class), null, null)).getClient(), null, null, 13);
    }

    /*
     * WARNING - void declaration
     */
    private static final DesktopCastManager platformModule$lambda$0$5(Scope $this$single, ParametersHolder it) {
        Scope scope;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new DesktopCastManager((HlsProxyServer)scope.get(Reflection.getOrCreateKotlinClass(HlsProxyServer.class), null, null), null, null, null, null, null, null, null, 254);
    }

    /*
     * WARNING - void declaration
     */
    private static final DataStore platformModule$lambda$0$6(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return DataStoreFactoryKt.createDataStore(DataStoreFactory_desktopKt.dataStorePath());
    }

    /*
     * WARNING - void declaration
     */
    private static final RemoteProfileFrames platformModule$lambda$0$7(Scope $this$single, ParametersHolder it) {
        Scope scope;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new RemoteProfileFrames((HttpClient)scope.get(Reflection.getOrCreateKotlinClass(HttpClient.class), null, null), DataStoreFactory_desktopKt.dataStorePath() + "/profile-frames", null, 4);
    }

    /*
     * WARNING - void declaration
     */
    private static final AdManager platformModule$lambda$0$8(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new AdManager();
    }

    /*
     * WARNING - void declaration
     */
    private static final NoOpFirebaseService platformModule$lambda$0$9(Scope $this$single, ParametersHolder it) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new NoOpFirebaseService();
    }

    /*
     * WARNING - void declaration
     */
    private static final DesktopSecureTokenStore platformModule$lambda$0$10(Scope $this$single, ParametersHolder it) {
        Scope scope;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new DesktopSecureTokenStore((DataStore)scope.get(Reflection.getOrCreateKotlinClass(DataStore.class), null, null), null, null, null, 0L, 30);
    }

    private static final DesktopCatalogRequestSecurity platformModule$lambda$0$11(Scope $this$single, ParametersHolder it) {
        Scope scope;
        Scope scope2;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)scope2, (String)"it");
        Scope scope3 = $this$single;
        scope2 = scope3;
        scope2 = scope;
        return new DesktopCatalogRequestSecurity((HttpClient)scope3.get(Reflection.getOrCreateKotlinClass(HttpClient.class), null, null), (SecureTokenStore)scope2.get(Reflection.getOrCreateKotlinClass(SecureTokenStore.class), null, null), null, null, 12);
    }

    /*
     * WARNING - void declaration
     */
    private static final HlsDownloader platformModule$lambda$0$12(Scope $this$single, ParametersHolder it) {
        Scope scope;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new HlsDownloader(((StreamingHttpClient)scope.get(Reflection.getOrCreateKotlinClass(StreamingHttpClient.class), null, null)).getClient());
    }

    private static final DesktopDownloadRepository platformModule$lambda$0$13(Scope $this$single, ParametersHolder it) {
        Scope scope;
        Scope scope2;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)scope2, (String)"it");
        Scope scope3 = $this$single;
        scope2 = scope3;
        Scope scope4 = $this$single;
        scope2 = scope4;
        Scope scope5 = $this$single;
        scope2 = scope5;
        Scope scope6 = $this$single;
        scope2 = scope6;
        Scope scope7 = $this$single;
        scope2 = scope7;
        scope2 = scope;
        return new DesktopDownloadRepository((KawaiiDatabase)scope3.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), null, null), (HlsDownloader)scope4.get(Reflection.getOrCreateKotlinClass(HlsDownloader.class), null, null), (PlayerRepository)scope5.get(Reflection.getOrCreateKotlinClass(PlayerRepository.class), null, null), (StreamExtractor)scope6.get(Reflection.getOrCreateKotlinClass(StreamExtractor.class), null, null), (PremiumEntitlementAuthorizer)scope7.get(Reflection.getOrCreateKotlinClass(PremiumEntitlementAuthorizer.class), null, null), (SessionManager)scope2.get(Reflection.getOrCreateKotlinClass(SessionManager.class), null, null), null, 64);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit platformModule$lambda$0(Module $this$module) {
        void var2_2;
        void var3_3;
        Module module;
        Module $this$iv;
        Kind kind$iv$iv$iv;
        void definition$iv$iv$iv;
        void scopeQualifier$iv$iv$iv;
        Intrinsics.checkNotNullParameter((Object)$this$module, (String)"$this$module");
        Module module2 = new Module[1];
        Module module3 = module2;
        module2[0] = DesktopGenresViewModelKt.getDesktopGenresModule();
        $this$module.includes((Module[])module3);
        module3 = $this$module;
        Function2 definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$0;
        Qualifier scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(HomeRefreshBus.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        SingleInstanceFactory factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$1;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(AppCacheManager.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$2;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(DesktopNetworkMonitor.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        DefinitionBindingKt.bind((KoinDefinition)new KoinDefinition($this$iv, (InstanceFactory)factory$iv), (KClass)Reflection.getOrCreateKotlinClass(NetworkMonitor.class));
        $this$iv = $this$module;
        definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$3;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(PlatformPlayer.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$4;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(HlsProxyServer.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$5;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(DesktopCastManager.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        DefinitionBindingKt.bind((KoinDefinition)new KoinDefinition($this$iv, (InstanceFactory)factory$iv), (KClass)Reflection.getOrCreateKotlinClass(CastManager.class));
        $this$iv = $this$module;
        definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$6;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(DataStore.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$7;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$8;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(AdManager.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$9;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(NoOpFirebaseService.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        DefinitionBindingKt.bind((KoinDefinition)new KoinDefinition($this$iv, (InstanceFactory)factory$iv), (KClass)Reflection.getOrCreateKotlinClass(FirebaseService.class));
        $this$iv = $this$module;
        definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$10;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(DesktopSecureTokenStore.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        DefinitionBindingKt.bind((KoinDefinition)new KoinDefinition($this$iv, (InstanceFactory)factory$iv), (KClass)Reflection.getOrCreateKotlinClass(SecureTokenStore.class));
        $this$iv = $this$module;
        definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$11;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(DesktopCatalogRequestSecurity.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        DefinitionBindingKt.bind((KoinDefinition)new KoinDefinition($this$iv, (InstanceFactory)factory$iv), (KClass)Reflection.getOrCreateKotlinClass(CatalogRequestSecurity.class));
        $this$iv = $this$module;
        definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$12;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(HlsDownloader.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = module;
        definition$iv$iv = PlatformModule_desktopKt::platformModule$lambda$0$13;
        scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        kind$iv$iv$iv = Kind.Singleton;
        secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        def$iv$iv = new BeanDefinition((Qualifier)var3_3, Reflection.getOrCreateKotlinClass(DesktopDownloadRepository.class), null, (Function2)definition$iv$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        DefinitionBindingKt.bind((KoinDefinition)new KoinDefinition(module3, (InstanceFactory)var2_2), (KClass)Reflection.getOrCreateKotlinClass(DownloadRepository.class));
        return Unit.INSTANCE;
    }
}

