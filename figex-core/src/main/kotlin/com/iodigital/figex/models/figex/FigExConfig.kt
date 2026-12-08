package com.iodigital.figex.models.figex

import com.iodigital.figex.models.Contextable
import kotlinx.serialization.Polymorphic
import kotlinx.serialization.Serializable

@Serializable
data class FigExConfig(
    val figmaFileKey: String,
    val modeAliases: Map<String, String> = emptyMap(),
    val collectionAliases: Map<String, String> = emptyMap(),
    val exports: List<@Polymorphic Export>,
    val templates: Map<String, String> = emptyMap(),
) {
    @Serializable
    sealed class Export {

        @Serializable
        data class Values(
            val templatePath: String,
            val destinationPath: String = "",
            val destinationPaths: List<String> = emptyList(),
            val defaultMode: String? = null,
            val filter: String = "true",
            val templateVariables: Map<String, String> = emptyMap(),
            val fileNames: String? = null,
            val clearDestination: Boolean = false,
            val collections: List<String> = emptyList(),
        ) : Export()

        @Serializable
        data class Icons(
            val componentPrefix: String = "",
            val destinationPath: String = "",
            val destinationPaths: List<String> = emptyList(),
            val clearDestination: Boolean = false,
            val filter: String = "true",
            val fileNames: String = "{{ full_name }}",
            val format: FigExIconFormat,
            val rasterScales: List<Scale>? = null,
            val useAndroidRasterScales: Boolean = false,
            val useAbsoluteBounds: Boolean = false,
            val useXcodeAssetCompanionFile: Boolean = false,
            val companionFileName: String? = null,
            val companionFileTemplatePath: String? = null,
        ) : Export() {
            companion object {
                val androidScales = listOf(
                    Scale(1f, "drawable-mdpi/"),
                    Scale(1.5f, "drawable-hdpi/"),
                    Scale(2f, "drawable-xhdpi/"),
                    Scale(3f, "drawable-xxhdpi/"),
                    Scale(4f, "drawable-xxxhdpi/"),
                )

                internal const val COMPANION_FILENAME_XCODE_ASSETS = "Contents.json"
            }

            @Serializable
            data class Scale(
                val scale: Float,
                val namePrefix: String = "",
                val nameSuffix: String = "",
            ) : Contextable {
                override fun toContext() = mapOf(
                    "scale" to scale,
                    "namePrefix" to namePrefix,
                    "nameSuffix" to nameSuffix
                )
            }
        }
    }
}