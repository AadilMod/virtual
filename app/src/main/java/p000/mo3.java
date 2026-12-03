package p000;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class mo3 {

    /* JADX INFO: renamed from: b */
    public static final mo3 f7958b = new mo3();

    /* JADX INFO: renamed from: a */
    public final HashMap f7959a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final synchronized void m5393a(String str, hg3 hg3Var) {
        try {
            HashMap map = this.f7959a;
            if (!map.containsKey(str)) {
                map.put(str, hg3Var);
                return;
            }
            if (((hg3) map.get(str)).equals(hg3Var)) {
                return;
            }
            throw new GeneralSecurityException("Parameters object with name " + str + " already exists (" + String.valueOf(map.get(str)) + "), cannot insert " + String.valueOf(hg3Var));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m5394b(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            m5393a((String) entry.getKey(), (hg3) entry.getValue());
        }
    }
}
