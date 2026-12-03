package p000;

import com.aadil.virtual.helper.NativeBridge;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c40 {
    public static final int BASIC = 0;
    public static final int DIALOGFLOW = 3;
    public static final int DL_GOOGLE = 8;
    public static final int DL_VIRTUAL = 7;
    public static final int LOGINED = 6;
    public static final int MOD_LAUNCHES = 10;
    public static final int MOD_LIBS = 9;
    public static final int PAYMENTS = 1;
    public static final int UPDATE = 2;
    public static final int USERS_DATA = 4;
    public static final int USERS_EMAIL = 5;
    public static final c40 INSTANCE = new c40();
    private static final ConcurrentHashMap<Integer, String> cache = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public static String m1290a(int i) {
        String string;
        ConcurrentHashMap<Integer, String> concurrentHashMap = cache;
        String str = concurrentHashMap.get(Integer.valueOf(i));
        if (str != null) {
            return str;
        }
        String kotlinString = NativeBridge.INSTANCE.getKotlinString(i);
        String strM276e0 = (kotlinString == null || (string = al2.m275d0(kotlinString).toString()) == null) ? null : al2.m276e0(string, '/');
        if (strM276e0 != null && strM276e0.length() != 0) {
            concurrentHashMap.put(Integer.valueOf(i), strM276e0);
            return strM276e0;
        }
        File file = C0661nz.f8742a;
        String strM5066g = li2.m5066g("Server path #", i, " is not available (native library did not answer)");
        File file2 = C0661nz.f8742a;
        if (file2 == null) {
            return null;
        }
        C0661nz.m5721S(file2, "SERVER", strM5066g, null);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static y30 m1291b(int i, String... strArr) {
        String strM1290a = m1290a(i);
        if (strM1290a == null) {
            return null;
        }
        b40.INSTANCE.getClass();
        b40.m905m();
        y30 y30VarM7050b = b40.m900h().m7050b(strM1290a);
        for (String str : strArr) {
            if (al2.m260O(str)) {
                return null;
            }
            y30VarM7050b = y30VarM7050b.m8723b(str);
        }
        return y30VarM7050b;
    }
}
