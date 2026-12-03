package p000;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class ex2 {

    /* JADX INFO: renamed from: a */
    public static final Pattern f3692a = Pattern.compile("[\\[\\]\\.#$]");

    /* JADX INFO: renamed from: b */
    public static final Pattern f3693b = Pattern.compile("[\\[\\]\\.#\\$\\/\\u0000-\\u001F\\u007F]");

    /* JADX INFO: renamed from: a */
    public static void m2854a(String str) {
        if (f3692a.matcher(str).find()) {
            throw new v30(hl0.m3742g("Invalid Firebase Database path: ", str, ". Firebase Database paths must not contain '.', '#', '$', '[', or ']'"));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m2855b(String str) {
        if (str.startsWith(".info")) {
            m2854a(str.substring(5));
        } else if (str.startsWith("/.info")) {
            m2854a(str.substring(6));
        } else {
            m2854a(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m2856c(Object obj) {
        if (!(obj instanceof Map)) {
            if (obj instanceof List) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    m2856c(it.next());
                }
                return;
            } else {
                if ((obj instanceof Double) || (obj instanceof Float)) {
                    double dDoubleValue = ((Double) obj).doubleValue();
                    if (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) {
                        throw new v30("Invalid value: Value cannot be NaN, Inf or -Inf.");
                    }
                    return;
                }
                return;
            }
        }
        Map map = (Map) obj;
        if (map.containsKey(".sv")) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null || str.length() <= 0 || !(str.equals(".value") || str.equals(".priority") || (!str.startsWith(".") && !f3693b.matcher(str).find()))) {
                throw new v30(hl0.m3742g("Invalid key: ", str, ". Keys must not contain '/', '.', '#', '$', '[', or ']'"));
            }
            m2856c(entry.getValue());
        }
    }
}
