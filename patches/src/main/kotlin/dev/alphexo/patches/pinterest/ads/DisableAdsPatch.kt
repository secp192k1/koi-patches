package dev.alphexo.patches.pinterest.ads

import app.revanced.patcher.extensions.addInstructions
import app.revanced.patcher.patch.bytecodePatch
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction

private val AD_FIELD_NAMES = setOf("adsCommonDisplay", "adsFormats")

@Suppress("unused")
val disableAdsPatch = bytecodePatch("Disable ads") {
    compatibleWith("com.pinterest")

    apply {
        pinCloseupConstructor.implementation!!.instructions
            .mapIndexedNotNull { index, instruction ->
                if (instruction.opcode != Opcode.IPUT_OBJECT) return@mapIndexedNotNull null
                val reference = (instruction as ReferenceInstruction).reference.toString()
                if (AD_FIELD_NAMES.none { reference.contains(it) }) return@mapIndexedNotNull null
                index to reference
            }
            .sortedByDescending { it.first }
            .forEach { (index, fieldReference) ->
                pinCloseupConstructor.addInstructions(
                    index + 1,
                    """
                        const/4 v0, 0x0
                        iput-object v0, p0, $fieldReference
                    """,
                )
            }
    }
}
