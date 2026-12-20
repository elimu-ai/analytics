package ai.elimu.analytics.util

import android.content.Context
import android.media.AudioManager
import org.json.JSONObject
import timber.log.Timber

/**
 * Adds the current audio volume of the device to the `additionalData` of reported events,
 * so that it can be measured if audio volume affects learning.
 */
object AudioVolumeHelper {

    const val KEY_AUDIO_VOLUME = "audio_volume"

    /**
     * @return The current media volume as a percentage in the range [0, 100], or `null` if it could not be determined.
     */
    @JvmStatic
    fun getAudioVolumePercentage(context: Context): Int? {
        return try {
            val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager
            val maxVolume = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
            if (maxVolume <= 0) {
                return null
            }
            val currentVolume = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC)
            (currentVolume * 100) / maxVolume
        } catch (e: Exception) {
            Timber.w(e, "Could not determine audio volume")
            null
        }
    }

    /**
     * @param additionalData The JSON string reported by the app that sent the event, or `null`.
     * @return The same JSON with `audio_volume` added. If `additionalData` is `null` or invalid JSON,
     * it is returned unchanged.
     */
    @JvmStatic
    fun addAudioVolume(context: Context, additionalData: String?): String? {
        val audioVolume = getAudioVolumePercentage(context) ?: return additionalData
        return try {
            val jsonObject = if (additionalData.isNullOrEmpty()) JSONObject() else JSONObject(additionalData)
            jsonObject.put(KEY_AUDIO_VOLUME, audioVolume)
            jsonObject.toString()
        } catch (e: Exception) {
            Timber.w(e, "Could not add audio_volume to additionalData")
            additionalData
        }
    }
}
