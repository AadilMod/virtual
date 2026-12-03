package p000;

import android.content.Context;
import com.aadil.virtual.data.model.DeviceInfo;
import com.google.firebase.auth.FirebaseAuth;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class cb1 {
    /* JADX INFO: renamed from: a */
    public static void m1372a(Context context, String str) {
        String str2;
        context.getClass();
        str.getClass();
        try {
            va3 va3VarM1721e = FirebaseAuth.getInstance().m1721e();
            if (va3VarM1721e != null && (str2 = va3VarM1721e.f13240b.f4863a) != null && !al2.m260O(str)) {
                c40 c40Var = c40.INSTANCE;
                String str3 = DeviceInfo.Companion.uniqueId(context) + str2;
                c40Var.getClass();
                Pattern patternCompile = Pattern.compile("[.#$\\[\\]/]");
                patternCompile.getClass();
                String strReplaceAll = patternCompile.matcher(str3).replaceAll("_");
                strReplaceAll.getClass();
                Pattern patternCompile2 = Pattern.compile("[.#$\\[\\]/]");
                patternCompile2.getClass();
                String strReplaceAll2 = patternCompile2.matcher(str).replaceAll("_");
                strReplaceAll2.getClass();
                y30 y30VarM1291b = c40.m1291b(10, strReplaceAll2, "devices", strReplaceAll);
                if (y30VarM1291b == null) {
                    return;
                }
                y30VarM1291b.m8723b("timestamp").m8726e(cf2.f1683a).getClass();
            }
        } catch (Throwable unused) {
        }
    }
}
