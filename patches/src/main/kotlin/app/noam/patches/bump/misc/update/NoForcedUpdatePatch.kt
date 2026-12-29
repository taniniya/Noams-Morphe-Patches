package app.noam.patches.bump.misc.update

import app.morphe.patcher.patch.bytecodePatch
import app.noam.patches.bump.misc.settings.settingsPatch
import app.noam.patches.bump.shared.Constants
import app.noam.patches.bump.shared.wrapStreamDecoder

private const val FUNCTION1 = "Lkotlin/jvm/functions/Function1;"

@Suppress("unused")
val noForcedUpdatePatch = bytecodePatch(
    name = "強制アップデートなし",
    description = "アップデートを強制してアプリを使えなくすることはありません。amoのサーバーがこのバージョンを" +
        "受け付けなくなるまで使い続けられます。",
) {
    compatibleWith(Constants.COMPATIBILITY)

    dependsOn(settingsPatch)

    execute {
        // Bump asks the core "should we force an update?" through a stream; the answer it reads is always no.
        wrapStreamDecoder(
            "mobile_api_app_update", "CoreAppUpdateInternal_should_force_update",
            "${Constants.CORE_ANSWERS}->never($FUNCTION1)$FUNCTION1",
        )
    }
}
