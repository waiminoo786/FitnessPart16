package androidx.health.connect.client.impl.converters.records;

import androidx.health.connect.client.records.metadata.DeviceTypes;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;

/* compiled from: DeviceTypeConverters.kt */
@Metadata(m5727d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0005\"\u001d\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, m5728d2 = {"DEVICE_TYPE_INT_TO_STRING_MAP", "", "", "", "getDEVICE_TYPE_INT_TO_STRING_MAP", "()Ljava/util/Map;", "DEVICE_TYPE_STRING_TO_INT_MAP", "getDEVICE_TYPE_STRING_TO_INT_MAP", "connect-client_release"}, m5729k = 2, m5730mv = {1, 8, 0}, m5732xi = 48)
/* loaded from: classes.dex */
public final class DeviceTypeConvertersKt {
    private static final Map<Integer, String> DEVICE_TYPE_INT_TO_STRING_MAP;
    private static final Map<String, Integer> DEVICE_TYPE_STRING_TO_INT_MAP;

    public static final Map<String, Integer> getDEVICE_TYPE_STRING_TO_INT_MAP() {
        return DEVICE_TYPE_STRING_TO_INT_MAP;
    }

    static {
        Map<String, Integer> mapMapOf = MapsKt.mapOf(TuplesKt.m5735to("UNKNOWN", 0), TuplesKt.m5735to(DeviceTypes.CHEST_STRAP, 7), TuplesKt.m5735to(DeviceTypes.FITNESS_BAND, 6), TuplesKt.m5735to(DeviceTypes.HEAD_MOUNTED, 5), TuplesKt.m5735to(DeviceTypes.PHONE, 2), TuplesKt.m5735to(DeviceTypes.RING, 4), TuplesKt.m5735to(DeviceTypes.SCALE, 3), TuplesKt.m5735to(DeviceTypes.SMART_DISPLAY, 8), TuplesKt.m5735to(DeviceTypes.WATCH, 1));
        DEVICE_TYPE_STRING_TO_INT_MAP = mapMapOf;
        Set<Map.Entry<String, Integer>> setEntrySet = mapMapOf.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pairM5735to = TuplesKt.m5735to(entry.getValue(), entry.getKey());
            linkedHashMap.put(pairM5735to.getFirst(), pairM5735to.getSecond());
        }
        DEVICE_TYPE_INT_TO_STRING_MAP = linkedHashMap;
    }

    public static final Map<Integer, String> getDEVICE_TYPE_INT_TO_STRING_MAP() {
        return DEVICE_TYPE_INT_TO_STRING_MAP;
    }
}
