package dev.alphexo.patches.pixellab.ads

import app.revanced.patcher.*
import app.revanced.patcher.patch.BytecodePatchContext
import com.android.tools.smali.dexlib2.AccessFlags


internal val BytecodePatchContext.initializeMobileAdsSdkMethod by gettingFirstMethodDeclaratively {
    definingClass("Lcom/imaginstudio/imagetools/pixellab/MainActivity;")
    name("initializeMobileAdsSdk")
    returnType("V")
    accessFlags(AccessFlags.PRIVATE)
}

internal val BytecodePatchContext.showInterstitialMethod by gettingFirstMethodDeclaratively {
    definingClass("Lcom/imaginstudio/imagetools/pixellab/MainActivity;")
    name("showInterstitial")
    returnType("V")
}

internal val BytecodePatchContext.loadAdMethod by gettingFirstMethodDeclaratively {
    definingClass("Lcom/google/android/gms/ads/interstitial/InterstitialAd;")
    name("load")
    returnType("V")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
}