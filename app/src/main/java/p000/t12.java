package p000;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class t12 {

    /* JADX INFO: renamed from: a */
    public static final Handler f12197a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    public static WeakReference f12198b;

    /* JADX INFO: renamed from: a */
    public static void m7406a(Activity activity, u12 u12Var) {
        Activity activity2;
        String string = al2.m275d0(u12Var.f12607c).toString();
        C0829s9 c0829s9 = null;
        if (!il2.m4153G(string, "http://", false) && !il2.m4153G(string, "https://", false)) {
            string = null;
        }
        String str = u12Var.f12605a;
        if (al2.m260O(str)) {
            str = "Aadil Virtual";
        }
        String str2 = str;
        String str3 = u12Var.f12606b;
        if (string != null) {
            String str4 = u12Var.f12608d;
            if (al2.m260O(str4)) {
                str4 = "Open";
            }
            activity2 = activity;
            c0829s9 = new C0829s9(str4, new C0561l9(12, (Context) activity2, string));
        } else {
            activity2 = activity;
        }
        ae0.m158j(activity2, "notifications", str2, str3, null, c0829s9, null, "Close", null, null, null, 16208);
    }
}
