/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.koin.core.definition.BeanDefinition
 *  org.koin.core.definition.Kind
 *  org.koin.core.definition.KoinDefinition
 *  org.koin.core.instance.FactoryInstanceFactory
 *  org.koin.core.instance.InstanceFactory
 *  org.koin.core.instance.SingleInstanceFactory
 *  org.koin.core.module.Module
 *  org.koin.core.parameter.ParametersHolder
 *  org.koin.core.qualifier.Qualifier
 *  org.koin.core.registry.ScopeRegistry
 *  org.koin.core.scope.Scope
 *  org.koin.dsl.ModuleDSLKt
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresViewModel;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreCountSource;
import com.darkdeveloper.kawaiianimes.ui.genres.SqlGenreCountSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"desktopGenresModule", "Lorg/koin/core/module/Module;", "getDesktopGenresModule", "()Lorg/koin/core/module/Module;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDesktopGenresViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopGenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModelKt\n+ 2 Scope.kt\norg/koin/core/scope/Scope\n+ 3 Module.kt\norg/koin/core/module/Module\n+ 4 Module.kt\norg/koin/core/module/ModuleKt\n+ 5 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n+ 6 ModuleExt.kt\norg/koin/core/module/dsl/ModuleExtKt\n*L\n1#1,84:1\n149#2,5:85\n149#2,5:90\n105#3,6:95\n111#3,5:122\n153#3,10:132\n163#3,2:158\n214#4,6:101\n220#4:121\n229#4:142\n230#4:157\n150#5,14:107\n150#5,14:143\n33#6,5:127\n*S KotlinDebug\n*F\n+ 1 DesktopGenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresViewModelKt\n*L\n81#1:85,5\n82#1:90,5\n81#1:95,6\n81#1:122,5\n82#1:132,10\n82#1:158,2\n81#1:101,6\n81#1:121\n82#1:142\n82#1:157\n81#1:107,14\n82#1:143,14\n82#1:127,5\n*E\n"})
public final class DesktopGenresViewModelKt {
    private static final Module desktopGenresModule = ModuleDSLKt.module$default((boolean)false, DesktopGenresViewModelKt::desktopGenresModule$lambda$0, (int)1, null);

    public static final Module getDesktopGenresModule() {
        return desktopGenresModule;
    }

    /*
     * WARNING - void declaration
     */
    private static final GenreCountSource desktopGenresModule$lambda$0$0(Scope $this$single, ParametersHolder it) {
        Scope scope;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$single, (String)"$this$single");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new SqlGenreCountSource((KawaiiDatabase)scope.get(Reflection.getOrCreateKotlinClass(KawaiiDatabase.class), null, null));
    }

    /*
     * WARNING - void declaration
     */
    private static final DesktopGenresViewModel desktopGenresModule$lambda$0$1(Scope $this$viewModel, ParametersHolder it) {
        Scope scope;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$viewModel, (String)"$this$viewModel");
        Intrinsics.checkNotNullParameter((Object)var1_1, (String)"it");
        return new DesktopGenresViewModel((GenreCountSource)scope.get(Reflection.getOrCreateKotlinClass(GenreCountSource.class), null, null), null, 2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit desktopGenresModule$lambda$0(Module $this$module) {
        Module module;
        Module this_$iv$iv$iv;
        void var3_3;
        void definition$iv$iv$iv$iv$iv;
        void var2_2;
        Function2 this_$iv$iv;
        Module $this$iv;
        void kind$iv$iv$iv;
        void definition$iv$iv$iv;
        Kind scopeQualifier$iv$iv$iv;
        Intrinsics.checkNotNullParameter((Object)$this$module, (String)"$this$module");
        Module module2 = $this$module;
        Function2 definition$iv$iv = DesktopGenresViewModelKt::desktopGenresModule$lambda$0$0;
        Qualifier scopeQualifier$iv$iv = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        Kind kind = Kind.Singleton;
        List secondaryTypes$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv = new BeanDefinition((Qualifier)scopeQualifier$iv$iv$iv, Reflection.getOrCreateKotlinClass(GenreCountSource.class), null, (Function2)definition$iv$iv$iv, (Kind)kind$iv$iv$iv, secondaryTypes$iv$iv$iv, null, 64, null);
        SingleInstanceFactory factory$iv = new SingleInstanceFactory(def$iv$iv);
        $this$iv.indexPrimaryType((InstanceFactory)factory$iv);
        if ($this$iv.get_createdAtStart()) {
            $this$iv.prepareForCreationAtStart(factory$iv);
        }
        new KoinDefinition($this$iv, (InstanceFactory)factory$iv);
        $this$iv = $this$module;
        Module definition$iv = DesktopGenresViewModelKt::desktopGenresModule$lambda$0$1;
        definition$iv$iv = definition$iv;
        definition$iv = this_$iv$iv;
        this_$iv$iv = definition$iv$iv;
        Qualifier scopeQualifier$iv$iv$iv2 = (Qualifier)ScopeRegistry.Companion.getRootScopeQualifier();
        scopeQualifier$iv$iv$iv = Kind.Factory;
        List secondaryTypes$iv$iv$iv$iv$iv = CollectionsKt.emptyList();
        BeanDefinition def$iv$iv$iv$iv = new BeanDefinition((Qualifier)var2_2, Reflection.getOrCreateKotlinClass(DesktopGenresViewModel.class), null, (Function2)definition$iv$iv$iv$iv$iv, (Kind)var3_3, secondaryTypes$iv$iv$iv$iv$iv, null, 64, null);
        FactoryInstanceFactory factory$iv$iv$iv = new FactoryInstanceFactory(def$iv$iv$iv$iv);
        this_$iv$iv$iv.indexPrimaryType((InstanceFactory)factory$iv$iv$iv);
        new KoinDefinition(module, (InstanceFactory)module2);
        return Unit.INSTANCE;
    }
}

