package p000;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class ow2 {

    /* JADX INFO: renamed from: b */
    public static final Pattern f10010b = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: c */
    public static ow2 f10011c;

    /* JADX INFO: renamed from: a */
    public final eh1 f10012a;

    public ow2(eh1 eh1Var) {
        this.f10012a = eh1Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6363a(C0946ve c0946ve) {
        if (TextUtils.isEmpty(c0946ve.f13330c)) {
            return true;
        }
        long j = c0946ve.f13333f + c0946ve.f13332e;
        this.f10012a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
