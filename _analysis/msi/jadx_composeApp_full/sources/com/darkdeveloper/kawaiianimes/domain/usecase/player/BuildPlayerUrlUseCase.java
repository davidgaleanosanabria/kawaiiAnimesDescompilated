package com.darkdeveloper.kawaiianimes.domain.usecase.player;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Player;
import com.darkdeveloper.kawaiianimes.domain.model.Server;
import com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayerUseCases.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/usecase/player/BuildPlayerUrlUseCase.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086B¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\r"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/usecase/player/BuildPlayerUrlUseCase;", "", "repository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;)V", "invoke", "", "player", "Lcom/darkdeveloper/kawaiianimes/domain/model/Player;", "server", "Lcom/darkdeveloper/kawaiianimes/domain/model/Server;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Player;Lcom/darkdeveloper/kawaiianimes/domain/model/Server;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class BuildPlayerUrlUseCase {
    private final PlayerRepository repository;

    @JvmField
    private static int $stable;

    public BuildPlayerUrlUseCase(PlayerRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    private Object invoke(Player player, Server server, Continuation<? super String> continuation) {
        return this.repository.buildPlayerUrl$2baa7a65(player, server);
    }
}
