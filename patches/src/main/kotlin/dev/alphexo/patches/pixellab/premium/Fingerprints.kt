package dev.alphexo.patches.pixellab.premium

import app.revanced.patcher.*
import app.revanced.patcher.patch.BytecodePatchContext

internal val BytecodePatchContext.makePremiumMethod by gettingFirstMethodDeclaratively {
    definingClass("Lcom/imaginstudio/imagetools/pixellab/MainActivity;")
    name("makePremium")
    returnType("V")
    parameterTypes("Z")
}