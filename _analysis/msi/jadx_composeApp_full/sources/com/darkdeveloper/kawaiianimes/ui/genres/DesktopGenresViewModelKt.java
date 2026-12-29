package com.darkdeveloper.kawaiianimes.ui.genres;

import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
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
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

/* JADX INFO: compiled from: DesktopGenresViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModelKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"desktopGenresModule", "Lorg/koin/core/module/Module;", "getDesktopGenresModule", "()Lorg/koin/core/module/Module;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDesktopGenresViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopGenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModelKt\n+ 2 Scope.kt\norg/koin/core/scope/Scope\n+ 3 Module.kt\norg/koin/core/module/Module\n+ 4 Module.kt\norg/koin/core/module/ModuleKt\n+ 5 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n+ 6 ModuleExt.kt\norg/koin/core/module/dsl/ModuleExtKt\n*L\n1#1,84:1\n149#2,5:85\n149#2,5:90\n105#3,6:95\n111#3,5:122\n153#3,10:132\n163#3,2:158\n214#4,6:101\n220#4:121\n229#4:142\n230#4:157\n150#5,14:107\n150#5,14:143\n33#6,5:127\n*S KotlinDebug\n*F\n+ 1 DesktopGenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModelKt\n*L\n81#1:85,5\n82#1:90,5\n81#1:95,6\n81#1:122,5\n82#1:132,10\n82#1:158,2\n81#1:101,6\n81#1:121\n82#1:142\n82#1:157\n81#1:107,14\n82#1:143,14\n82#1:127,5\n*E\n"})
public final class DesktopGenresViewModelKt {
    private static final Module desktopGenresModule = ModuleDSLKt.module$default(false, DesktopGenresViewModelKt::desktopGenresModule$lambda$0, 1, (Object) null);

    public static final Module getDesktopGenresModule() {
        return desktopGenresModule;
    }

    private static final GenreCountSource desktopGenresModule$lambda$0$0(Scope $this$single, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$single, "$this$single");
        Intrinsics.checkNotNullParameter(it, "it");
        return new SqlGenreCountSource((KawaiiDatabase) $this$single.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), (Qualifier) null, (Function0) null));
    }

    private static final Unit desktopGenresModule$lambda$0(Module $this$module) {
        Intrinsics.checkNotNullParameter($this$module, "$this$module");
        Function2 definition$iv$iv = DesktopGenresViewModelKt::desktopGenresModule$lambda$0$0;
        Qualifier scopeQualifier$iv$iv = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition(scopeQualifier$iv$iv, Reflection.getOrCreateKotlinClass(GenreCountSource.class), (Qualifier) null, definition$iv$iv, kind$iv$iv$iv, secondaryTypes$iv$iv$iv, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory singleInstanceFactory = new SingleInstanceFactory(def$iv$iv);
        $this$module.indexPrimaryType(singleInstanceFactory);
        if ($this$module.get_createdAtStart()) {
            $this$module.prepareForCreationAtStart(singleInstanceFactory);
        }
        new KoinDefinition($this$module, singleInstanceFactory);
        Function2 definition$iv = DesktopGenresViewModelKt::desktopGenresModule$lambda$0$1;
        Qualifier scopeQualifier$iv$iv$iv = ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind$iv$iv$iv$iv$iv = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv = new BeanDefinition(scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(DesktopGenresViewModel.class), (Qualifier) null, definition$iv, kind$iv$iv$iv$iv$iv, secondaryTypes$iv$iv$iv$iv$iv, (Boolean) null, 64, (DefaultConstructorMarker) null);
        InstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        $this$module.indexPrimaryType(factoryInstanceFactory);
        new KoinDefinition($this$module, factoryInstanceFactory);
        return Unit.INSTANCE;
    }

    private static final DesktopGenresViewModel desktopGenresModule$lambda$0$1(Scope $this$viewModel, ParametersHolder it) {
        Intrinsics.checkNotNullParameter($this$viewModel, "$this$viewModel");
        Intrinsics.checkNotNullParameter(it, "it");
        return new DesktopGenresViewModel((GenreCountSource) $this$viewModel.get(Reflection.getOrCreateKotlinClass(GenreCountSource.class), (Qualifier) null, (Function0) null), null, 2);
    }
}
