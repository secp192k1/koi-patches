package dev.alphexo.patches.pixellab.premium

import app.revanced.patcher.extensions.addInstruction
import app.revanced.patcher.extensions.reference
import app.revanced.patcher.instruction
import app.revanced.patcher.patch.PatchException
import app.revanced.patcher.patch.bytecodePatch
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.ReferenceInstruction
import com.android.tools.smali.dexlib2.iface.reference.FieldReference
import dev.alphexo.patches.pixellab.shared.appDefaultClassDef
import dev.alphexo.util.indexOfFirstInstructionOrThrow

@Suppress("unused")
val enablePremiumPatch = bytecodePatch("Enable premium") {
    compatibleWith("com.imaginstudio.imagetools.pixellab")

    apply {
        val clinit = appDefaultClassDef.directMethods
            .firstOrNull { it.name == "<clinit>" }
            ?: throw PatchException("<clinit> not found in appDefault")

        clinit.indexOfFirstInstructionOrThrow {
            opcode == Opcode.SPUT_BOOLEAN && reference.let { it is FieldReference && it.name == "isPremium" }
        }.let { index ->
            clinit.addInstruction(index, "const/4 v0, 0x1")
        }

        makePremiumMethod.addInstruction(0, "const/4 p1, 0x1")
    }
}
