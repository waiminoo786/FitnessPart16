package androidx.health.connect.client.impl.platform.records;

import androidx.health.connect.client.records.ActiveCaloriesBurnedRecord;
import androidx.health.connect.client.records.BasalBodyTemperatureRecord;
import androidx.health.connect.client.records.BasalMetabolicRateRecord;
import androidx.health.connect.client.records.BloodGlucoseRecord;
import androidx.health.connect.client.records.BloodPressureRecord;
import androidx.health.connect.client.records.BodyFatRecord;
import androidx.health.connect.client.records.BodyTemperatureRecord;
import androidx.health.connect.client.records.BodyWaterMassRecord;
import androidx.health.connect.client.records.BoneMassRecord;
import androidx.health.connect.client.records.CervicalMucusRecord;
import androidx.health.connect.client.records.CyclingPedalingCadenceRecord;
import androidx.health.connect.client.records.DistanceRecord;
import androidx.health.connect.client.records.ElevationGainedRecord;
import androidx.health.connect.client.records.ExerciseSessionRecord;
import androidx.health.connect.client.records.FloorsClimbedRecord;
import androidx.health.connect.client.records.HeartRateRecord;
import androidx.health.connect.client.records.HeartRateVariabilityRmssdRecord;
import androidx.health.connect.client.records.HeightRecord;
import androidx.health.connect.client.records.HydrationRecord;
import androidx.health.connect.client.records.IntermenstrualBleedingRecord;
import androidx.health.connect.client.records.LeanBodyMassRecord;
import androidx.health.connect.client.records.MenstruationFlowRecord;
import androidx.health.connect.client.records.MenstruationPeriodRecord;
import androidx.health.connect.client.records.NutritionRecord;
import androidx.health.connect.client.records.OvulationTestRecord;
import androidx.health.connect.client.records.OxygenSaturationRecord;
import androidx.health.connect.client.records.PowerRecord;
import androidx.health.connect.client.records.Record;
import androidx.health.connect.client.records.RespiratoryRateRecord;
import androidx.health.connect.client.records.RestingHeartRateRecord;
import androidx.health.connect.client.records.SexualActivityRecord;
import androidx.health.connect.client.records.SleepSessionRecord;
import androidx.health.connect.client.records.SpeedRecord;
import androidx.health.connect.client.records.StepsCadenceRecord;
import androidx.health.connect.client.records.StepsRecord;
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.health.connect.client.records.WeightRecord;
import androidx.health.connect.client.records.WheelchairPushesRecord;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* compiled from: RecordMappings.kt */
@Metadata(m5727d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"4\u0010\u0000\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u00060\u0005j\u0002`\u00060\u00040\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m5728d2 = {"SDK_TO_PLATFORM_RECORD_CLASS", "", "Lkotlin/reflect/KClass;", "Landroidx/health/connect/client/records/Record;", "Ljava/lang/Class;", "Landroid/health/connect/datatypes/Record;", "Landroidx/health/connect/client/impl/platform/records/PlatformRecord;", "getSDK_TO_PLATFORM_RECORD_CLASS", "()Ljava/util/Map;", "connect-client_release"}, m5729k = 2, m5730mv = {1, 8, 0}, m5732xi = 48)
/* loaded from: classes.dex */
public final class RecordMappingsKt {
    private static final Map<KClass<? extends Record>, Class<? extends android.health.connect.datatypes.Record>> SDK_TO_PLATFORM_RECORD_CLASS = MapsKt.mapOf(TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(ActiveCaloriesBurnedRecord.class), android.health.connect.datatypes.ActiveCaloriesBurnedRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(BasalBodyTemperatureRecord.class), android.health.connect.datatypes.BasalBodyTemperatureRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(BasalMetabolicRateRecord.class), android.health.connect.datatypes.BasalMetabolicRateRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(BloodGlucoseRecord.class), android.health.connect.datatypes.BloodGlucoseRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(BloodPressureRecord.class), android.health.connect.datatypes.BloodPressureRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(BodyFatRecord.class), android.health.connect.datatypes.BodyFatRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(BodyTemperatureRecord.class), android.health.connect.datatypes.BodyTemperatureRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(BodyWaterMassRecord.class), android.health.connect.datatypes.BodyWaterMassRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(BoneMassRecord.class), android.health.connect.datatypes.BoneMassRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(CervicalMucusRecord.class), android.health.connect.datatypes.CervicalMucusRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(CyclingPedalingCadenceRecord.class), android.health.connect.datatypes.CyclingPedalingCadenceRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(DistanceRecord.class), android.health.connect.datatypes.DistanceRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(ElevationGainedRecord.class), android.health.connect.datatypes.ElevationGainedRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(ExerciseSessionRecord.class), android.health.connect.datatypes.ExerciseSessionRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(FloorsClimbedRecord.class), android.health.connect.datatypes.FloorsClimbedRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(HeartRateRecord.class), android.health.connect.datatypes.HeartRateRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(HeartRateVariabilityRmssdRecord.class), android.health.connect.datatypes.HeartRateVariabilityRmssdRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(HeightRecord.class), android.health.connect.datatypes.HeightRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(HydrationRecord.class), android.health.connect.datatypes.HydrationRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(IntermenstrualBleedingRecord.class), android.health.connect.datatypes.IntermenstrualBleedingRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(LeanBodyMassRecord.class), android.health.connect.datatypes.LeanBodyMassRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(MenstruationFlowRecord.class), android.health.connect.datatypes.MenstruationFlowRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(MenstruationPeriodRecord.class), android.health.connect.datatypes.MenstruationPeriodRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(NutritionRecord.class), android.health.connect.datatypes.NutritionRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(OvulationTestRecord.class), android.health.connect.datatypes.OvulationTestRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(OxygenSaturationRecord.class), android.health.connect.datatypes.OxygenSaturationRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(PowerRecord.class), android.health.connect.datatypes.PowerRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(RespiratoryRateRecord.class), android.health.connect.datatypes.RespiratoryRateRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(RestingHeartRateRecord.class), android.health.connect.datatypes.RestingHeartRateRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(SexualActivityRecord.class), android.health.connect.datatypes.SexualActivityRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(SleepSessionRecord.class), android.health.connect.datatypes.SleepSessionRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(SpeedRecord.class), android.health.connect.datatypes.SpeedRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(StepsCadenceRecord.class), android.health.connect.datatypes.StepsCadenceRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(StepsRecord.class), android.health.connect.datatypes.StepsRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(TotalCaloriesBurnedRecord.class), android.health.connect.datatypes.TotalCaloriesBurnedRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(Vo2MaxRecord.class), android.health.connect.datatypes.Vo2MaxRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(WeightRecord.class), android.health.connect.datatypes.WeightRecord.class), TuplesKt.m5735to(Reflection.getOrCreateKotlinClass(WheelchairPushesRecord.class), android.health.connect.datatypes.WheelchairPushesRecord.class));

    public static final Map<KClass<? extends Record>, Class<? extends android.health.connect.datatypes.Record>> getSDK_TO_PLATFORM_RECORD_CLASS() {
        return SDK_TO_PLATFORM_RECORD_CLASS;
    }
}
