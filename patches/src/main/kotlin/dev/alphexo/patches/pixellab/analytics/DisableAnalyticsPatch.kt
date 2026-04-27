package dev.alphexo.patches.pixellab.analytics

import app.revanced.com.android.tools.smali.dexlib2.iface.value.MutableBooleanEncodedValue.Companion.toMutable
import app.revanced.patcher.extensions.addInstruction
import app.revanced.patcher.extensions.reference
import app.revanced.patcher.patch.PatchException
import app.revanced.patcher.patch.bytecodePatch
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.reference.FieldReference
import com.android.tools.smali.dexlib2.immutable.value.ImmutableBooleanEncodedValue
import dev.alphexo.patches.pixellab.shared.appDefaultClassDef
import dev.alphexo.util.indexOfFirstInstructionOrThrow

@Suppress("unused")
val disableAnalyticsPatch = bytecodePatch("Disable analytics") {
    compatibleWith("com.imaginstudio.imagetools.pixellab")

    apply {
        val targetField = appDefaultClassDef.staticFields.firstOrNull { field ->
            field.name == "analyticsEnabled" && field.type == "Z"
        } ?: throw PatchException("Could not find analyticsEnabled field")

        targetField.initialValue = ImmutableBooleanEncodedValue.forBoolean(false).toMutable()
    }
}
