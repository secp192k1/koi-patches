package dev.alphexo.patches.pixellab.license

import app.revanced.patcher.patch.bytecodePatch
import dev.alphexo.util.returnEarly

@Suppress("unused")
val disableLicenseCheckPatch = bytecodePatch("Disable license check") {
    compatibleWith("com.imaginstudio.imagetools.pixellab")

    apply {
        runChecksMethod.returnEarly()
    }
}
