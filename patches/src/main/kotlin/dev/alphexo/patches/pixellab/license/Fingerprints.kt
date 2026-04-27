package dev.alphexo.patches.pixellab.license

import app.revanced.patcher.*
import app.revanced.patcher.patch.BytecodePatchContext
import com.android.tools.smali.dexlib2.AccessFlags


internal val BytecodePatchContext.runChecksMethod by gettingFirstMethodDeclaratively {
    definingClass("Lcom/google/android/vending/licensing/LicenseChecker;")
    name("runChecks")
    returnType("V")
    accessFlags(AccessFlags.PRIVATE)
}
