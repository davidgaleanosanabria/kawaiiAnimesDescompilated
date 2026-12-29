package com.darkdeveloper.kawaiianimes.ui.splash;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: SplashScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt$SplashScreen$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "SplashScreen.kt", l = {138}, nl = {243}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1", v = 2)
final class SplashScreenKt$SplashScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ boolean $startAnimation;
    private /* synthetic */ MutableState<Boolean> $introFinished$delegate;
    private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkAlpha;
    private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkScale;
    private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkOffset;
    private /* synthetic */ float $initialOffsetPx;
    private /* synthetic */ float $overshootOffsetPx;
    private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkRotation;
    private /* synthetic */ Animatable<Float, AnimationVector1D> $haloScale;
    private /* synthetic */ Animatable<Float, AnimationVector1D> $robotReveal;
    private /* synthetic */ Animatable<Float, AnimationVector1D> $robotFlightProgress;
    private /* synthetic */ Animatable<Float, AnimationVector1D> $hologramReveal;
    private /* synthetic */ Animatable<Float, AnimationVector1D> $wordmarkProgress;
    private /* synthetic */ Animatable<Float, AnimationVector1D> $shinePosition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SplashScreenKt$SplashScreen$1$1(boolean $startAnimation, MutableState<Boolean> mutableState, Animatable<Float, AnimationVector1D> animatable, Animatable<Float, AnimationVector1D> animatable2, Animatable<Float, AnimationVector1D> animatable3, float $initialOffsetPx, float $overshootOffsetPx, Animatable<Float, AnimationVector1D> animatable4, Animatable<Float, AnimationVector1D> animatable5, Animatable<Float, AnimationVector1D> animatable6, Animatable<Float, AnimationVector1D> animatable7, Animatable<Float, AnimationVector1D> animatable8, Animatable<Float, AnimationVector1D> animatable9, Animatable<Float, AnimationVector1D> animatable10, Continuation<? super SplashScreenKt$SplashScreen$1$1> continuation) {
        super(2, continuation);
        this.$startAnimation = $startAnimation;
        this.$introFinished$delegate = mutableState;
        this.$artworkAlpha = animatable;
        this.$artworkScale = animatable2;
        this.$artworkOffset = animatable3;
        this.$initialOffsetPx = $initialOffsetPx;
        this.$overshootOffsetPx = $overshootOffsetPx;
        this.$artworkRotation = animatable4;
        this.$haloScale = animatable5;
        this.$robotReveal = animatable6;
        this.$robotFlightProgress = animatable7;
        this.$hologramReveal = animatable8;
        this.$wordmarkProgress = animatable9;
        this.$shinePosition = animatable10;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new SplashScreenKt$SplashScreen$1$1(this.$startAnimation, this.$introFinished$delegate, this.$artworkAlpha, this.$artworkScale, this.$artworkOffset, this.$initialOffsetPx, this.$overshootOffsetPx, this.$artworkRotation, this.$haloScale, this.$robotReveal, this.$robotFlightProgress, this.$hologramReveal, this.$wordmarkProgress, this.$shinePosition, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.$startAnimation || SplashScreenKt.SplashScreen$lambda$14(this.$introFinished$delegate)) {
                    return Unit.INSTANCE;
                }
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(new AnonymousClass1(this.$artworkAlpha, this.$artworkScale, this.$artworkOffset, this.$initialOffsetPx, this.$overshootOffsetPx, this.$artworkRotation, this.$haloScale, this.$robotReveal, this.$robotFlightProgress, this.$hologramReveal, this.$wordmarkProgress, this.$shinePosition, null), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$introFinished$delegate.setValue(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SplashScreen.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt$SplashScreen$1$1$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SplashScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkAlpha;
        private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkScale;
        private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkOffset;
        private /* synthetic */ float $initialOffsetPx;
        private /* synthetic */ float $overshootOffsetPx;
        private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkRotation;
        private /* synthetic */ Animatable<Float, AnimationVector1D> $haloScale;
        private /* synthetic */ Animatable<Float, AnimationVector1D> $robotReveal;
        private /* synthetic */ Animatable<Float, AnimationVector1D> $robotFlightProgress;
        private /* synthetic */ Animatable<Float, AnimationVector1D> $hologramReveal;
        private /* synthetic */ Animatable<Float, AnimationVector1D> $wordmarkProgress;
        private /* synthetic */ Animatable<Float, AnimationVector1D> $shinePosition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Animatable<Float, AnimationVector1D> animatable, Animatable<Float, AnimationVector1D> animatable2, Animatable<Float, AnimationVector1D> animatable3, float $initialOffsetPx, float $overshootOffsetPx, Animatable<Float, AnimationVector1D> animatable4, Animatable<Float, AnimationVector1D> animatable5, Animatable<Float, AnimationVector1D> animatable6, Animatable<Float, AnimationVector1D> animatable7, Animatable<Float, AnimationVector1D> animatable8, Animatable<Float, AnimationVector1D> animatable9, Animatable<Float, AnimationVector1D> animatable10, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$artworkAlpha = animatable;
            this.$artworkScale = animatable2;
            this.$artworkOffset = animatable3;
            this.$initialOffsetPx = $initialOffsetPx;
            this.$overshootOffsetPx = $overshootOffsetPx;
            this.$artworkRotation = animatable4;
            this.$haloScale = animatable5;
            this.$robotReveal = animatable6;
            this.$robotFlightProgress = animatable7;
            this.$hologramReveal = animatable8;
            this.$wordmarkProgress = animatable9;
            this.$shinePosition = animatable10;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$artworkAlpha, this.$artworkScale, this.$artworkOffset, this.$initialOffsetPx, this.$overshootOffsetPx, this.$artworkRotation, this.$haloScale, this.$robotReveal, this.$robotFlightProgress, this.$hologramReveal, this.$wordmarkProgress, this.$shinePosition, continuation);
            anonymousClass1.L$0 = value;
            return anonymousClass1;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Job> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SplashScreen.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt$SplashScreen$1$1$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "SplashScreen.kt", l = {140}, nl = {144}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$1", v = 2)
        static final class C00551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkAlpha;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00551(Animatable<Float, AnimationVector1D> animatable, Continuation<? super C00551> continuation) {
                super(2, continuation);
                this.$artworkAlpha = animatable;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new C00551(this.$artworkAlpha, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (Animatable.animateTo$default(this.$artworkAlpha, Boxing.boxFloat(1.0f), AnimationSpecKt.tween$default(300, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), (Object) null, (Function1) null, (Continuation) this, 12, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            BuildersKt.launch$default($this$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C00551(this.$artworkAlpha, null), 3, (Object) null);
            BuildersKt.launch$default($this$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(this.$artworkScale, null), 3, (Object) null);
            BuildersKt.launch$default($this$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(this.$artworkOffset, this.$initialOffsetPx, this.$overshootOffsetPx, null), 3, (Object) null);
            BuildersKt.launch$default($this$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(this.$artworkRotation, null), 3, (Object) null);
            BuildersKt.launch$default($this$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass5(this.$haloScale, null), 3, (Object) null);
            BuildersKt.launch$default($this$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass6(this.$robotReveal, null), 3, (Object) null);
            BuildersKt.launch$default($this$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass7(this.$robotFlightProgress, null), 3, (Object) null);
            BuildersKt.launch$default($this$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass8(this.$hologramReveal, null), 3, (Object) null);
            BuildersKt.launch$default($this$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass9(this.$wordmarkProgress, null), 3, (Object) null);
            return BuildersKt.launch$default($this$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass10(this.$shinePosition, null), 3, (Object) null);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: SplashScreen.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt$SplashScreen$1$1$1$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "SplashScreen.kt", l = {146}, nl = {155}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$2", v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkScale;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Animatable<Float, AnimationVector1D> animatable, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$artworkScale = animatable;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass2(this.$artworkScale, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (Animatable.animateTo$default(this.$artworkScale, Boxing.boxFloat(1.0f), AnimationSpecKt.keyframes(AnonymousClass2::invokeSuspend$lambda$0), (Object) null, (Function1) null, (Continuation) this, 12, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            private static final Unit invokeSuspend$lambda$0(KeyframesSpec.KeyframesSpecConfig $this$keyframes) {
                $this$keyframes.setDurationMillis(1050);
                $this$keyframes.at(Float.valueOf(0.72f), 0);
                $this$keyframes.using($this$keyframes.at(Float.valueOf(1.04f), 720), EasingKt.getFastOutSlowInEasing());
                $this$keyframes.at(Float.valueOf(1.0f), 1050);
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: SplashScreen.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt$SplashScreen$1$1$1$3.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "SplashScreen.kt", l = {157}, nl = {166}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$3", v = 2)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkOffset;
            private /* synthetic */ float $initialOffsetPx;
            private /* synthetic */ float $overshootOffsetPx;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(Animatable<Float, AnimationVector1D> animatable, float $initialOffsetPx, float $overshootOffsetPx, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$artworkOffset = animatable;
                this.$initialOffsetPx = $initialOffsetPx;
                this.$overshootOffsetPx = $overshootOffsetPx;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass3(this.$artworkOffset, this.$initialOffsetPx, this.$overshootOffsetPx, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Animatable<Float, AnimationVector1D> animatable = this.$artworkOffset;
                        Float fBoxFloat = Boxing.boxFloat(0.0f);
                        float f = this.$initialOffsetPx;
                        float f2 = this.$overshootOffsetPx;
                        this.label = 1;
                        if (Animatable.animateTo$default(animatable, fBoxFloat, AnimationSpecKt.keyframes((v2) -> {
                            return invokeSuspend$lambda$0(r2, r3, v2);
                        }), (Object) null, (Function1) null, (Continuation) this, 12, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            private static final Unit invokeSuspend$lambda$0(float $initialOffsetPx, float $overshootOffsetPx, KeyframesSpec.KeyframesSpecConfig $this$keyframes) {
                $this$keyframes.setDurationMillis(1050);
                $this$keyframes.at(Float.valueOf($initialOffsetPx), 0);
                $this$keyframes.using($this$keyframes.at(Float.valueOf($overshootOffsetPx), 720), EasingKt.getFastOutSlowInEasing());
                $this$keyframes.at(Float.valueOf(0.0f), 1050);
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: SplashScreen.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt$SplashScreen$1$1$1$4.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "SplashScreen.kt", l = {168}, nl = {177}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$4", v = 2)
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkRotation;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(Animatable<Float, AnimationVector1D> animatable, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$artworkRotation = animatable;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass4(this.$artworkRotation, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (Animatable.animateTo$default(this.$artworkRotation, Boxing.boxFloat(0.0f), AnimationSpecKt.keyframes(AnonymousClass4::invokeSuspend$lambda$0), (Object) null, (Function1) null, (Continuation) this, 12, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            private static final Unit invokeSuspend$lambda$0(KeyframesSpec.KeyframesSpecConfig $this$keyframes) {
                $this$keyframes.setDurationMillis(1050);
                $this$keyframes.at(Float.valueOf(-2.5f), 0);
                $this$keyframes.using($this$keyframes.at(Float.valueOf(0.7f), 720), EasingKt.getFastOutSlowInEasing());
                $this$keyframes.at(Float.valueOf(0.0f), 1050);
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: SplashScreen.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt$SplashScreen$1$1$1$5.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "SplashScreen.kt", l = {179}, nl = {188}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$5", v = 2)
        static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Animatable<Float, AnimationVector1D> $haloScale;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(Animatable<Float, AnimationVector1D> animatable, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.$haloScale = animatable;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass5(this.$haloScale, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (Animatable.animateTo$default(this.$haloScale, Boxing.boxFloat(1.0f), AnimationSpecKt.keyframes(AnonymousClass5::invokeSuspend$lambda$0), (Object) null, (Function1) null, (Continuation) this, 12, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            private static final Unit invokeSuspend$lambda$0(KeyframesSpec.KeyframesSpecConfig $this$keyframes) {
                $this$keyframes.setDurationMillis(1100);
                $this$keyframes.at(Float.valueOf(0.64f), 0);
                $this$keyframes.using($this$keyframes.at(Float.valueOf(1.14f), 700), EasingKt.getFastOutSlowInEasing());
                $this$keyframes.at(Float.valueOf(1.0f), 1100);
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$6, reason: invalid class name */
        /* JADX INFO: compiled from: SplashScreen.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt$SplashScreen$1$1$1$6.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "SplashScreen.kt", l = {190}, nl = {198}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$6", v = 2)
        static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Animatable<Float, AnimationVector1D> $robotReveal;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass6(Animatable<Float, AnimationVector1D> animatable, Continuation<? super AnonymousClass6> continuation) {
                super(2, continuation);
                this.$robotReveal = animatable;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass6(this.$robotReveal, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (Animatable.animateTo$default(this.$robotReveal, Boxing.boxFloat(1.0f), AnimationSpecKt.tween(620, 120, EasingKt.getFastOutSlowInEasing()), (Object) null, (Function1) null, (Continuation) this, 12, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$7, reason: invalid class name */
        /* JADX INFO: compiled from: SplashScreen.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt$SplashScreen$1$1$1$7.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "SplashScreen.kt", l = {203}, nl = {211}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$7", v = 2)
        static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Animatable<Float, AnimationVector1D> $robotFlightProgress;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass7(Animatable<Float, AnimationVector1D> animatable, Continuation<? super AnonymousClass7> continuation) {
                super(2, continuation);
                this.$robotFlightProgress = animatable;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass7(this.$robotFlightProgress, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (Animatable.animateTo$default(this.$robotFlightProgress, Boxing.boxFloat(1.0f), AnimationSpecKt.tween(950, 80, EasingKt.getFastOutSlowInEasing()), (Object) null, (Function1) null, (Continuation) this, 12, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$8, reason: invalid class name */
        /* JADX INFO: compiled from: SplashScreen.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt$SplashScreen$1$1$1$8.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "SplashScreen.kt", l = {213}, nl = {221}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$8", v = 2)
        static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Animatable<Float, AnimationVector1D> $hologramReveal;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass8(Animatable<Float, AnimationVector1D> animatable, Continuation<? super AnonymousClass8> continuation) {
                super(2, continuation);
                this.$hologramReveal = animatable;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass8(this.$hologramReveal, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (Animatable.animateTo$default(this.$hologramReveal, Boxing.boxFloat(1.0f), AnimationSpecKt.tween(560, 250, EasingKt.getFastOutSlowInEasing()), (Object) null, (Function1) null, (Continuation) this, 12, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$9, reason: invalid class name */
        /* JADX INFO: compiled from: SplashScreen.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt$SplashScreen$1$1$1$9.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "SplashScreen.kt", l = {223}, nl = {231}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$9", v = 2)
        static final class AnonymousClass9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Animatable<Float, AnimationVector1D> $wordmarkProgress;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass9(Animatable<Float, AnimationVector1D> animatable, Continuation<? super AnonymousClass9> continuation) {
                super(2, continuation);
                this.$wordmarkProgress = animatable;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass9(this.$wordmarkProgress, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (Animatable.animateTo$default(this.$wordmarkProgress, Boxing.boxFloat(1.0f), AnimationSpecKt.tween(1050, 330, EasingKt.getFastOutSlowInEasing()), (Object) null, (Function1) null, (Continuation) this, 12, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$10, reason: invalid class name */
        /* JADX INFO: compiled from: SplashScreen.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt$SplashScreen$1$1$1$10.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "SplashScreen.kt", l = {233}, nl = {241}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt$SplashScreen$1$1$1$10", v = 2)
        static final class AnonymousClass10 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Animatable<Float, AnimationVector1D> $shinePosition;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass10(Animatable<Float, AnimationVector1D> animatable, Continuation<? super AnonymousClass10> continuation) {
                super(2, continuation);
                this.$shinePosition = animatable;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass10(this.$shinePosition, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (Animatable.animateTo$default(this.$shinePosition, Boxing.boxFloat(1.25f), AnimationSpecKt.tween(380, 1380, EasingKt.getFastOutSlowInEasing()), (Object) null, (Function1) null, (Continuation) this, 12, (Object) null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
