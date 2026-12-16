package ai.elimu.analytics.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ai.elimu.analytics.dao.LiteracyAssessmentEventDao;
import ai.elimu.analytics.dao.LiteracyLearningEventDao;
import ai.elimu.analytics.dao.NumeracyAssessmentEventDao;
import ai.elimu.analytics.dao.NumeracyLearningEventDao;
import ai.elimu.analytics.db.converter.IntListConverter;
import ai.elimu.analytics.db.converter.LongCalendarConverter;
import ai.elimu.analytics.db.converter.LongListConverter;
import ai.elimu.analytics.db.converter.StringArrayConverter;
import ai.elimu.analytics.db.converter.StringListConverter;
import ai.elimu.analytics.entity.LiteracyAssessmentEvent;
import ai.elimu.analytics.entity.LiteracyLearningEvent;
import ai.elimu.analytics.entity.NumeracyAssessmentEvent;
import ai.elimu.analytics.entity.NumeracyLearningEvent;

@Database(version = 1, entities = {LiteracyAssessmentEvent.class, LiteracyLearningEvent.class, NumeracyAssessmentEvent.class, NumeracyLearningEvent.class})
@TypeConverters({IntListConverter.class, LongCalendarConverter.class, LongListConverter.class, StringArrayConverter.class, StringListConverter.class})
public abstract class RoomDb extends RoomDatabase {
    public abstract LiteracyAssessmentEventDao literacyAssessmentEventDao();
    public abstract LiteracyLearningEventDao literacyLearningEventDao();
    public abstract NumeracyAssessmentEventDao numeracyAssessmentEventDao();
    public abstract NumeracyLearningEventDao numeracyLearningEventDao();

    private static volatile RoomDb INSTANCE;

    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(4);

    public static RoomDb getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (RoomDb.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room
                            .databaseBuilder(
                                    context.getApplicationContext(),
                                    RoomDb.class,
                                    "analytics_db"
                            )
                            .fallbackToDestructiveMigration(true)
                            .build();
                }
            }
        }

        return INSTANCE;
    }
}
