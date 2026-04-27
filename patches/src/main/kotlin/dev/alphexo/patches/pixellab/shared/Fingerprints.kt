package dev.alphexo.patches.pixellab.shared

import app.revanced.patcher.*
import app.revanced.patcher.patch.BytecodePatchContext

internal val BytecodePatchContext.appDefaultClassDef by gettingFirstClassDef(
    "Lcom/imaginstudio/imagetools/pixellab/appDefault;"
)