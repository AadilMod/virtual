package p000;

import android.net.Uri;
import java.util.Set;

/* JADX INFO: renamed from: g3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0372g3 {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f4339c = 0;

    /* JADX INFO: renamed from: a */
    public final String f4340a;

    /* JADX INFO: renamed from: b */
    public final String f4341b;

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [short[], byte[]], vars: [r7v3 ??, r7v9 ??, r7v4 ??, r7v7 ??, r7v5 ??, r7v6 ??, r7v8 ??, r7v11 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:818)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        */
    static {
        /*
            Method dump skipped, instruction units count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0372g3.<clinit>():void");
    }

    public C0372g3(String str) {
        String strM3266a = m3266a(str, "apiKey");
        String strM3266a2 = m3266a(str, "oobCode");
        String strM3266a3 = m3266a(str, "mode");
        if (strM3266a == null || strM3266a2 == null || strM3266a3 == null) {
            pt1.m6581o("apiKey, oobCode and mode are required in a valid action code URL");
            throw null;
        }
        do0.m2304g(strM3266a);
        do0.m2304g(strM3266a2);
        this.f4340a = strM3266a2;
        do0.m2304g(strM3266a3);
        m3266a(str, "continueUrl");
        m3266a(str, "lang");
        this.f4341b = m3266a(str, "tenantId");
    }

    /* JADX INFO: renamed from: a */
    public static String m3266a(String str, String str2) {
        Uri uri = Uri.parse(str);
        try {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames.contains(str2)) {
                return uri.getQueryParameter(str2);
            }
            if (!queryParameterNames.contains("link")) {
                return null;
            }
            String queryParameter = uri.getQueryParameter("link");
            do0.m2304g(queryParameter);
            return Uri.parse(queryParameter).getQueryParameter(str2);
        } catch (NullPointerException | UnsupportedOperationException unused) {
            return null;
        }
    }
}
