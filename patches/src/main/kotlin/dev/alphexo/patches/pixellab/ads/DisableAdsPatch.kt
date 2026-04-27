package dev.alphexo.patches.pixellab.ads

import app.revanced.patcher.patch.bytecodePatch
import dev.alphexo.util.returnEarly

@Suppress("unused")
val disableAdsPatch = bytecodePatch("Disable ads") {
    compatibleWith("com.imaginstudio.imagetools.pixellab")

    apply {
        initializeMobileAdsSdkMethod.returnEarly()
        showInterstitialMethod.returnEarly()
        loadAdMethod.returnEarly()
    }
}
