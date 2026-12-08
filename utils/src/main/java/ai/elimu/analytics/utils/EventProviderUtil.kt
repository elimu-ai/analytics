package ai.elimu.analytics.utils

import ai.elimu.analytics.utils.converter.CursorToLetterSoundAssessmentEventGsonConverter
import ai.elimu.analytics.utils.converter.CursorToLiteracyAssessmentEventGsonConverter
import ai.elimu.analytics.utils.converter.CursorToNumberAssessmentEventGsonConverter
import ai.elimu.analytics.utils.converter.CursorToNumberLearningEventGsonConverter
import ai.elimu.analytics.utils.converter.CursorToNumeracyAssessmentEventGsonConverter
import ai.elimu.analytics.utils.converter.CursorToVideoLearningEventGsonConverter
import ai.elimu.analytics.utils.converter.CursorToWordAssessmentEventGsonConverter
import ai.elimu.analytics.utils.converter.CursorToWordLearningEventGsonConverter
import ai.elimu.model.v2.enums.analytics.ContentType
import ai.elimu.model.v2.enums.content.LiteracySkill
import ai.elimu.model.v2.enums.content.NumeracySkill
import ai.elimu.model.v2.gson.analytics.LetterSoundAssessmentEventGson
import ai.elimu.model.v2.gson.analytics.LiteracyAssessmentEventGson
import ai.elimu.model.v2.gson.analytics.NumberAssessmentEventGson
import ai.elimu.model.v2.gson.analytics.NumberLearningEventGson
import ai.elimu.model.v2.gson.analytics.NumeracyAssessmentEventGson
import ai.elimu.model.v2.gson.analytics.VideoLearningEventGson
import ai.elimu.model.v2.gson.analytics.WordAssessmentEventGson
import ai.elimu.model.v2.gson.analytics.WordLearningEventGson
import ai.elimu.model.v2.gson.content.LetterSoundGson
import ai.elimu.model.v2.gson.content.WordGson
import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.core.net.toUri

object EventProviderUtil {
    
    private const val TAG = "EventProviderUtil"

    fun getLiteracyAssessmentEventGsons(literacySkill: LiteracySkill, contentIds: List<Long>, contentType: ContentType, context: Context, analyticsApplicationId: String): List<LiteracyAssessmentEventGson> {
        Log.i(TAG, "getLiteracyAssessmentEventGsons")

        val contentIdsAsString = contentIds.joinToString(",")
        Log.i(TAG, "contentIdsAsString: ${contentIdsAsString}")

        val assessmentEventGsons: MutableList<LiteracyAssessmentEventGson> = ArrayList()

        val assessmentEventsUri = ("content://${analyticsApplicationId}.provider.literacy_assessment_event_provider/events/${literacySkill}/${contentIdsAsString}/${contentType}").toUri()
        Log.i(TAG, "assessmentEventsUri: ${assessmentEventsUri}")

        val assessmentEventsCursor = context.contentResolver.query(assessmentEventsUri, null, null, null, null)
        Log.i(TAG, "assessmentEventsCursor: ${assessmentEventsCursor}")
        if (assessmentEventsCursor == null) {
            Log.e(TAG, "assessmentEventsCursor == null")
            Toast.makeText(context, "assessmentEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "assessmentEventsCursor.count: " + assessmentEventsCursor.count)
            if (assessmentEventsCursor.count == 0) {
                Log.e(TAG, "assessmentEventsCursor.count == 0")
            } else {
                var isLast: Boolean = false
                while (!isLast) {
                    assessmentEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val assessmentEventGson = CursorToLiteracyAssessmentEventGsonConverter.getLiteracyAssessmentEventGson(assessmentEventsCursor)

                    assessmentEventGsons.add(assessmentEventGson)

                    isLast = assessmentEventsCursor.isLast
                }

                assessmentEventsCursor.close()
                Log.i(TAG, "assessmentEventsCursor.isClosed: " + assessmentEventsCursor.isClosed)
            }
        }
        Log.i(TAG, "assessmentEventGsons.size: " + assessmentEventGsons.size)

        return assessmentEventGsons
    }

    fun getNumeracyAssessmentEventGsons(numeracySkill: NumeracySkill, numberValues: List<Int>, context: Context, analyticsApplicationId: String): List<NumeracyAssessmentEventGson> {
        Log.i(TAG, "getNumeracyAssessmentEventGsons")

        val numberValuesAsString = numberValues.joinToString(",")
        Log.i(TAG, "numberValuesAsString: ${numberValuesAsString}")

        val assessmentEventGsons: MutableList<NumeracyAssessmentEventGson> = ArrayList()

        val assessmentEventsUri = ("content://${analyticsApplicationId}.provider.numeracy_assessment_event_provider/events/${numeracySkill}/${numberValuesAsString}").toUri()
        Log.i(TAG, "assessmentEventsUri: ${assessmentEventsUri}")

        val assessmentEventsCursor = context.contentResolver.query(assessmentEventsUri, null, null, null, null)
        Log.i(TAG, "assessmentEventsCursor: ${assessmentEventsCursor}")
        if (assessmentEventsCursor == null) {
            Log.e(TAG, "assessmentEventsCursor == null")
            Toast.makeText(context, "assessmentEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "assessmentEventsCursor.count: " + assessmentEventsCursor.count)
            if (assessmentEventsCursor.count == 0) {
                Log.e(TAG, "assessmentEventsCursor.count == 0")
            } else {
                var isLast: Boolean = false
                while (!isLast) {
                    assessmentEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val assessmentEventGson = CursorToNumeracyAssessmentEventGsonConverter.getNumeracyAssessmentEventGson(assessmentEventsCursor)

                    assessmentEventGsons.add(assessmentEventGson)

                    isLast = assessmentEventsCursor.isLast
                }

                assessmentEventsCursor.close()
                Log.i(TAG, "assessmentEventsCursor.isClosed: " + assessmentEventsCursor.isClosed)
            }
        }
        Log.i(TAG, "assessmentEventGsons.size: " + assessmentEventGsons.size)

        return assessmentEventGsons
    }

    @Deprecated("Replaced by getLiteracyAssessmentEventGsons")
    fun getLetterSoundAssessmentEventGsons(context: Context, analyticsApplicationId: String): List<LetterSoundAssessmentEventGson> {
        Log.i(TAG, "getLetterSoundAssessmentEventGsons")

        val letterSoundAssessmentEventGsons: MutableList<LetterSoundAssessmentEventGson> = ArrayList()

        val letterSoundAssessmentEventsUri = "content://${analyticsApplicationId}.provider.letter_sound_assessment_event_provider/events".toUri()
        Log.i(TAG, "letterSoundAssessmentEventsUri: ${letterSoundAssessmentEventsUri}")
        val letterSoundAssessmentEventsCursor = context.contentResolver.query(letterSoundAssessmentEventsUri, null, null, null, null)
        Log.i(TAG, "letterSoundAssessmentEventsCursor: ${letterSoundAssessmentEventsCursor}")
        if (letterSoundAssessmentEventsCursor == null) {
            Log.e(TAG, "letterSoundAssessmentEventsCursor == null")
            Toast.makeText(context, "letterSoundAssessmentEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "letterSoundAssessmentEventsCursor.count: " + letterSoundAssessmentEventsCursor.count)
            if (letterSoundAssessmentEventsCursor.count == 0) {
                Log.e(TAG, "letterSoundAssessmentEventsCursor.count == 0")
            } else {
                var isLast: Boolean = false
                while (!isLast) {
                    letterSoundAssessmentEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val letterSoundAssessmentEventGson = CursorToLetterSoundAssessmentEventGsonConverter.getLetterSoundAssessmentEventGson(letterSoundAssessmentEventsCursor)

                    letterSoundAssessmentEventGsons.add(letterSoundAssessmentEventGson)

                    isLast = letterSoundAssessmentEventsCursor.isLast
                }

                letterSoundAssessmentEventsCursor.close()
                Log.i(TAG, "letterSoundAssessmentEventsCursor.isClosed: " + letterSoundAssessmentEventsCursor.isClosed)
            }
        }
        Log.i(TAG, "letterSoundAssessmentEventGsons.size: " + letterSoundAssessmentEventGsons.size)

        return letterSoundAssessmentEventGsons
    }

    @Deprecated("Replaced by getLiteracyAssessmentEventGsons")
    fun getLetterSoundAssessmentEventGsonsByLetterSound(letterSoundGson: LetterSoundGson, context: Context, analyticsApplicationId: String): List<LetterSoundAssessmentEventGson> {
        Log.i(TAG, "getLetterSoundAssessmentEventGsonsByLetterSound")

        val letterSoundAssessmentEventGsons: MutableList<LetterSoundAssessmentEventGson> = ArrayList()

        val letterSoundAssessmentEventsUri = ("content://${analyticsApplicationId}.provider.letter_sound_assessment_event_provider/events/by-letter-sound-id/" + letterSoundGson.id).toUri()
        Log.i(TAG, "letterSoundAssessmentEventsUri: ${letterSoundAssessmentEventsUri}")
        val letterSoundAssessmentEventsCursor = context.contentResolver.query(letterSoundAssessmentEventsUri, null, null, null, null)
        Log.i(TAG, "letterSoundAssessmentEventsCursor: ${letterSoundAssessmentEventsCursor}")
        if (letterSoundAssessmentEventsCursor == null) {
            Log.e(TAG, "letterSoundAssessmentEventsCursor == null")
            Toast.makeText(context, "letterSoundAssessmentEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "letterSoundAssessmentEventsCursor.count: " + letterSoundAssessmentEventsCursor.count)
            if (letterSoundAssessmentEventsCursor.count == 0) {
                Log.e(TAG, "letterSoundAssessmentEventsCursor.count == 0")
            } else {
                var isLast: Boolean = false
                while (!isLast) {
                    letterSoundAssessmentEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val letterSoundAssessmentEventGson = CursorToLetterSoundAssessmentEventGsonConverter.getLetterSoundAssessmentEventGson(letterSoundAssessmentEventsCursor)

                    letterSoundAssessmentEventGsons.add(letterSoundAssessmentEventGson)

                    isLast = letterSoundAssessmentEventsCursor.isLast
                }

                letterSoundAssessmentEventsCursor.close()
                Log.i(TAG, "letterSoundAssessmentEventsCursor.isClosed: " + letterSoundAssessmentEventsCursor.isClosed)
            }
        }
        Log.i(TAG, "letterSoundAssessmentEventGsons.size: " + letterSoundAssessmentEventGsons.size)

        return letterSoundAssessmentEventGsons
    }

    fun getWordLearningEventGsons(context: Context, analyticsApplicationId: String): List<WordLearningEventGson> {
        Log.i(TAG, "getWordLearningEventGsons")

        val wordLearningEventGsons: MutableList<WordLearningEventGson> = ArrayList()

        val wordLearningEventsUri =
            "content://$analyticsApplicationId.provider.word_learning_event_provider/events".toUri()
        Log.i(
            TAG,
            "wordLearningEventsUri: $wordLearningEventsUri"
        )
        val wordLearningEventsCursor =
            context.contentResolver.query(wordLearningEventsUri, null, null, null, null)
        Log.i(
            TAG,
            "wordLearningEventsCursor: $wordLearningEventsCursor"
        )
        if (wordLearningEventsCursor == null) {
            Log.e(TAG, "wordLearningEventsCursor == null")
            Toast.makeText(context, "wordLearningEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "wordLearningEventsCursor.getCount(): " + wordLearningEventsCursor.count
            )
            if (wordLearningEventsCursor.count == 0) {
                Log.e(
                    TAG,
                    "wordLearningEventsCursor.getCount() == 0"
                )
            } else {
                var isLast = false
                while (!isLast) {
                    wordLearningEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val wordLearningEventGson =
                        CursorToWordLearningEventGsonConverter.getWordLearningEventGson(
                            wordLearningEventsCursor
                        )

                    wordLearningEventGsons.add(wordLearningEventGson)

                    isLast = wordLearningEventsCursor.isLast
                }

                wordLearningEventsCursor.close()
                Log.i(
                    TAG,
                    "wordLearningEventsCursor.isClosed(): " + wordLearningEventsCursor.isClosed
                )
            }
        }
        Log.i(
            TAG,
            "wordLearningEventGsons.size(): " + wordLearningEventGsons.size
        )

        return wordLearningEventGsons
    }

    fun getIdsOfWordsInWordLearningEvents(context: Context, analyticsApplicationId: String): Set<Long> {
        Log.i(TAG, "getIdsOfWordsInWordLearningEvents")

        val wordIdsSet: MutableSet<Long> = HashSet()

        val wordLearningEventsUri =
            "content://$analyticsApplicationId.provider.word_learning_event_provider/events".toUri()
        Log.i(
            TAG,
            "wordLearningEventsUri: $wordLearningEventsUri"
        )
        val wordLearningEventsCursor =
            context.contentResolver.query(wordLearningEventsUri, null, null, null, null)
        Log.i(
            TAG,
            "wordLearningEventsCursor: $wordLearningEventsCursor"
        )
        if (wordLearningEventsCursor == null) {
            Log.e(TAG, "wordLearningEventsCursor == null")
            Toast.makeText(context, "wordLearningEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "wordLearningEventsCursor.getCount(): " + wordLearningEventsCursor.count
            )
            if (wordLearningEventsCursor.count == 0) {
                Log.e(
                    TAG,
                    "wordLearningEventsCursor.getCount() == 0"
                )
            } else {
                var isLast = false
                while (!isLast) {
                    wordLearningEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val wordLearningEventGson =
                        CursorToWordLearningEventGsonConverter.getWordLearningEventGson(
                            wordLearningEventsCursor
                        )

                    wordIdsSet.add(wordLearningEventGson.wordId)

                    isLast = wordLearningEventsCursor.isLast
                }

                wordLearningEventsCursor.close()
                Log.i(
                    TAG,
                    "wordLearningEventsCursor.isClosed(): " + wordLearningEventsCursor.isClosed
                )
            }
        }
        Log.i(TAG, "wordIdsSet.size(): " + wordIdsSet.size)

        return wordIdsSet
    }

    @Deprecated("Replaced by getLiteracyAssessmentEventGsons")
    fun getWordAssessmentEventGsons(context: Context, analyticsApplicationId: String): List<WordAssessmentEventGson> {
        Log.i(TAG, "getWordAssessmentEventGsons")

        val wordAssessmentEventGsons: MutableList<WordAssessmentEventGson> = ArrayList()

        val wordAssessmentEventsUri =
            "content://$analyticsApplicationId.provider.word_assessment_event_provider/events".toUri()
        Log.i(
            TAG,
            "wordAssessmentEventsUri: $wordAssessmentEventsUri"
        )
        val wordAssessmentEventsCursor =
            context.contentResolver.query(wordAssessmentEventsUri, null, null, null, null)
        Log.i(
            TAG,
            "wordAssessmentEventsCursor: $wordAssessmentEventsCursor"
        )
        if (wordAssessmentEventsCursor == null) {
            Log.e(TAG, "wordAssessmentEventsCursor == null")
            Toast.makeText(context, "wordAssessmentEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "wordAssessmentEventsCursor.getCount(): " + wordAssessmentEventsCursor.count
            )
            if (wordAssessmentEventsCursor.count == 0) {
                Log.e(
                    TAG,
                    "wordAssessmentEventsCursor.getCount() == 0"
                )
            } else {
                var isLast = false
                while (!isLast) {
                    wordAssessmentEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val wordAssessmentEventGson =
                        CursorToWordAssessmentEventGsonConverter.getWordAssessmentEventGson(
                            wordAssessmentEventsCursor
                        )

                    wordAssessmentEventGsons.add(wordAssessmentEventGson)

                    isLast = wordAssessmentEventsCursor.isLast
                }

                wordAssessmentEventsCursor.close()
                Log.i(
                    TAG,
                    "wordAssessmentEventsCursor.isClosed(): " + wordAssessmentEventsCursor.isClosed
                )
            }
        }
        Log.i(
            TAG,
            "wordAssessmentEventGsons.size(): " + wordAssessmentEventGsons.size
        )

        return wordAssessmentEventGsons
    }

    @Deprecated("Replaced by getLiteracyAssessmentEventGsons")
    fun getWordAssessmentEventGsonsByWord(wordGson: WordGson, context: Context, analyticsApplicationId: String): List<WordAssessmentEventGson> {
        Log.i(TAG, "getWordAssessmentEventGsonsByWord")

        val wordAssessmentEventGsons: MutableList<WordAssessmentEventGson> = ArrayList()

        val wordAssessmentEventsUri =
            ("content://" + analyticsApplicationId + ".provider.word_assessment_event_provider/events/by-word-id/" + wordGson.id).toUri()
        Log.i(
            TAG,
            "wordAssessmentEventsUri: $wordAssessmentEventsUri"
        )
        val wordAssessmentEventsCursor =
            context.contentResolver.query(wordAssessmentEventsUri, null, null, null, null)
        Log.i(
            TAG,
            "wordAssessmentEventsCursor: $wordAssessmentEventsCursor"
        )
        if (wordAssessmentEventsCursor == null) {
            Log.e(TAG, "wordAssessmentEventsCursor == null")
            Toast.makeText(context, "wordAssessmentEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "wordAssessmentEventsCursor.getCount(): " + wordAssessmentEventsCursor.count
            )
            if (wordAssessmentEventsCursor.count == 0) {
                Log.e(
                    TAG,
                    "wordAssessmentEventsCursor.getCount() == 0"
                )
            } else {
                var isLast = false
                while (!isLast) {
                    wordAssessmentEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val wordAssessmentEventGson =
                        CursorToWordAssessmentEventGsonConverter.getWordAssessmentEventGson(
                            wordAssessmentEventsCursor
                        )

                    wordAssessmentEventGsons.add(wordAssessmentEventGson)

                    isLast = wordAssessmentEventsCursor.isLast
                }

                wordAssessmentEventsCursor.close()
                Log.i(
                    TAG,
                    "wordAssessmentEventsCursor.isClosed(): " + wordAssessmentEventsCursor.isClosed
                )
            }
        }
        Log.i(
            TAG,
            "wordAssessmentEventGsons.size(): " + wordAssessmentEventGsons.size
        )

        return wordAssessmentEventGsons
    }

    fun getVideoLearningEventGSONs(context: Context, analyticsApplicationId: String): List<VideoLearningEventGson> {
        Log.i(TAG, "getVideoLearningEventGSONs")

        val videoLearningEventGSONs: MutableList<VideoLearningEventGson> = ArrayList()

        val videoLearningEventsUri =
            "content://$analyticsApplicationId.provider.video_learning_event_provider/events".toUri()
        Log.i(
            TAG,
            "videoLearningEventsUri: $videoLearningEventsUri"
        )
        val videoLearningEventsCursor =
            context.contentResolver.query(videoLearningEventsUri, null, null, null, null)
        Log.i(
            TAG,
            "videoLearningEventsCursor: $videoLearningEventsCursor"
        )
        if (videoLearningEventsCursor == null) {
            Log.e(TAG, "videoLearningEventsCursor == null")
            Toast.makeText(context, "videoLearningEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "videoLearningEventsCursor.getCount(): " + videoLearningEventsCursor.count
            )
            if (videoLearningEventsCursor.count == 0) {
                Log.e(
                    TAG,
                    "videoLearningEventsCursor.getCount() == 0"
                )
            } else {
                var isLast = false
                while (!isLast) {
                    videoLearningEventsCursor.moveToNext()

                    // Convert from Room to GSON
                    val videoLearningEventGSON =
                        CursorToVideoLearningEventGsonConverter.getVideoLearningEventGSON(
                            videoLearningEventsCursor
                        )

                    videoLearningEventGSONs.add(videoLearningEventGSON)

                    isLast = videoLearningEventsCursor.isLast
                }

                videoLearningEventsCursor.close()
                Log.i(
                    TAG,
                    "videoLearningEventsCursor.isClosed(): " + videoLearningEventsCursor.isClosed
                )
            }
        }
        Log.i(
            TAG,
            "videoLearningEventGSONs.size(): " + videoLearningEventGSONs.size
        )

        return videoLearningEventGSONs
    }

    @Deprecated("Replaced by getNumeracyAssessmentEventGsons")
    fun getNumberAssessmentEventGsons(context: Context, analyticsApplicationId: String): List<NumberAssessmentEventGson> {
        Log.i(TAG, "getNumberAssessmentEventGsons")

        val numberAssessmentEventGsons: MutableList<NumberAssessmentEventGson> = ArrayList()

        val numberAssessmentEventsUri = "content://$analyticsApplicationId.provider.number_assessment_event_provider/events".toUri()
        Log.i(TAG, "numberAssessmentEventsUri: $numberAssessmentEventsUri")
        val numberAssessmentEventsCursor = context.contentResolver.query(numberAssessmentEventsUri, null, null, null, null)
        Log.i(TAG, "numberAssessmentEventsCursor: $numberAssessmentEventsCursor")
        if (numberAssessmentEventsCursor == null) {
            Log.e(TAG, "numberAssessmentEventsCursor == null")
            Toast.makeText(context, "numberAssessmentEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(TAG, "numberAssessmentEventsCursor.getCount(): " + numberAssessmentEventsCursor.count)
            if (numberAssessmentEventsCursor.count == 0) {
                Log.e(TAG, "numberAssessmentEventsCursor.getCount() == 0")
            } else {
                var isLast = false
                while (!isLast) {
                    numberAssessmentEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val numberAssessmentEventGson = CursorToNumberAssessmentEventGsonConverter.getGson(numberAssessmentEventsCursor)

                    numberAssessmentEventGsons.add(numberAssessmentEventGson)

                    isLast = numberAssessmentEventsCursor.isLast
                }

                numberAssessmentEventsCursor.close()
                Log.i(TAG, "numberAssessmentEventsCursor.isClosed(): " + numberAssessmentEventsCursor.isClosed)
            }
        }
        Log.i(TAG, "numberAssessmentEventGsons.size(): " + numberAssessmentEventGsons.size)

        return numberAssessmentEventGsons
    }

    fun getNumberLearningEventGSONs(context: Context, analyticsApplicationId: String): List<NumberLearningEventGson> {
        Log.i(TAG, "getNumberLearningEventGSONs")

        val numberLearningEventGSONs: MutableList<NumberLearningEventGson> = ArrayList()

        val numberLearningEventsUri =
            "content://$analyticsApplicationId.provider.number_learning_event_provider/events".toUri()
        Log.i(
            TAG,
            "numberLearningEventsUri: $numberLearningEventsUri"
        )
        val numberLearningEventsCursor =
            context.contentResolver.query(numberLearningEventsUri, null, null, null, null)
        Log.i(
            TAG,
            "numberLearningEventsCursor: $numberLearningEventsCursor"
        )
        if (numberLearningEventsCursor == null) {
            Log.e(TAG, "numberLearningEventsCursor == null")
            Toast.makeText(context, "numberLearningEventsCursor == null", Toast.LENGTH_LONG).show()
        } else {
            Log.i(
                TAG,
                "numberLearningEventsCursor.getCount(): " + numberLearningEventsCursor.count
            )
            if (numberLearningEventsCursor.count == 0) {
                Log.e(
                    TAG,
                    "numberLearningEventsCursor.getCount() == 0"
                )
            } else {
                var isLast = false
                while (!isLast) {
                    numberLearningEventsCursor.moveToNext()

                    // Convert from Room to Gson
                    val numberLearningEventGson =
                        CursorToNumberLearningEventGsonConverter.getNumberLearningEventGson(
                            numberLearningEventsCursor
                        )

                    numberLearningEventGSONs.add(numberLearningEventGson)

                    isLast = numberLearningEventsCursor.isLast
                }

                numberLearningEventsCursor.close()
                Log.i(
                    TAG,
                    "numberLearningEventsCursor.isClosed(): " + numberLearningEventsCursor.isClosed
                )
            }
        }
        Log.i(
            TAG,
            "numberLearningEventsCursor.size(): " + numberLearningEventGSONs.size
        )

        return numberLearningEventGSONs
    }
}
