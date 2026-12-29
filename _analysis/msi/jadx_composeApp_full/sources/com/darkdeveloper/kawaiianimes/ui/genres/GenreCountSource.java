package com.darkdeveloper.kawaiianimes.ui.genres;

import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: DesktopGenresViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreCountSource.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreCountSource;", "", "observeGenreLists", "Lkotlinx/coroutines/flow/Flow;", "", "", "KawaiiAnimesKMP:composeApp"})
public interface GenreCountSource {
    Flow<List<String>> observeGenreLists();
}
