package p000;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: t1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0859t1 {

    /* JADX INFO: renamed from: g */
    public static final String[] f12184g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};

    /* JADX INFO: renamed from: h */
    public static final SimpleDateFormat f12185h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: a */
    public final String f12186a;

    /* JADX INFO: renamed from: b */
    public final String f12187b;

    /* JADX INFO: renamed from: c */
    public final String f12188c;

    /* JADX INFO: renamed from: d */
    public final Date f12189d;

    /* JADX INFO: renamed from: e */
    public final long f12190e;

    /* JADX INFO: renamed from: f */
    public final long f12191f;

    public C0859t1(String str, String str2, String str3, Date date, long j, long j2) {
        this.f12186a = str;
        this.f12187b = str2;
        this.f12188c = str3;
        this.f12189d = date;
        this.f12190e = j;
        this.f12191f = j2;
    }

    /* JADX INFO: renamed from: b */
    public static void m7404b(HashMap map) throws C0821s1 {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 5; i++) {
            String str = f12184g[i];
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new C0821s1(String.format("The following keys are missing from the experiment info map: %s", arrayList));
        }
    }

    /* JADX INFO: renamed from: a */
    public final HashMap m7405a() {
        HashMap map = new HashMap();
        map.put("experimentId", this.f12186a);
        map.put("variantId", this.f12187b);
        map.put("triggerEvent", this.f12188c);
        map.put("experimentStartTime", f12185h.format(this.f12189d));
        map.put("triggerTimeoutMillis", Long.toString(this.f12190e));
        map.put("timeToLiveMillis", Long.toString(this.f12191f));
        return map;
    }
}
