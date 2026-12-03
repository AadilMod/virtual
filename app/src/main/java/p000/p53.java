package p000;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p53 {

    /* JADX INFO: renamed from: a */
    public final Map f10162a;

    /* JADX INFO: renamed from: b */
    public final Map f10163b;

    public p53() {
        this.f10162a = Collections.synchronizedMap(new WeakHashMap());
        this.f10163b = Collections.synchronizedMap(new WeakHashMap());
    }

    /* JADX INFO: renamed from: a */
    public void m6419a(Status status, boolean z) {
        HashMap map;
        HashMap map2;
        Map map3 = this.f10162a;
        synchronized (map3) {
            map = new HashMap(map3);
        }
        Map map4 = this.f10163b;
        synchronized (map4) {
            map2 = new HashMap(map4);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).m1515c(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new C0826s6(status));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public Enum m6420b(Object obj) throws GeneralSecurityException {
        Enum r1 = (Enum) this.f10163b.get(obj);
        if (r1 != null) {
            return r1;
        }
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(obj)));
    }

    /* JADX INFO: renamed from: c */
    public Object m6421c(Enum r2) throws GeneralSecurityException {
        Object obj = this.f10162a.get(r2);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(r2.toString()));
    }

    public /* synthetic */ p53(Map map, Map map2) {
        this.f10162a = map;
        this.f10163b = map2;
    }
}
