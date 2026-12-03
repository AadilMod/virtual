package p000;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ib1 implements r11 {

    /* JADX INFO: renamed from: b */
    public final Map f5455b;

    /* JADX INFO: renamed from: c */
    public volatile Map f5456c;

    public ib1(Map map) {
        this.f5455b = Collections.unmodifiableMap(map);
    }

    @Override // p000.r11
    /* JADX INFO: renamed from: a */
    public final Map mo3998a() {
        if (this.f5456c == null) {
            synchronized (this) {
                try {
                    if (this.f5456c == null) {
                        this.f5456c = Collections.unmodifiableMap(m3999b());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f5456c;
    }

    /* JADX INFO: renamed from: b */
    public final HashMap m3999b() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f5455b.entrySet()) {
            List list = (List) entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                String str = ((hb1) list.get(i)).f4899a;
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    if (i != list.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String string = sb.toString();
            if (!TextUtils.isEmpty(string)) {
                map.put((String) entry.getKey(), string);
            }
        }
        return map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ib1) {
            return this.f5455b.equals(((ib1) obj).f5455b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5455b.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f5455b + '}';
    }
}
