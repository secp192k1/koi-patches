package dev.alphexo.patches.pinterest.ads

import app.revanced.patcher.*
import app.revanced.patcher.patch.BytecodePatchContext

internal val BytecodePatchContext.pinCloseupConstructor by gettingFirstMethodDeclaratively {
    definingClass("Lcom/pinterest/activity/pin/view/modules/PinCloseupBaseModule;")
    name("<init>")
}
