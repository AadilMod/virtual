package p000;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class b73 extends uy0 {

    /* JADX INFO: renamed from: l */
    public static final C0097c8 f1186l = new C0097c8("ClientNotification.API", new g71(4), new vg3(8));

    /* JADX INFO: renamed from: m */
    public static final C0097c8 f1187m = new C0097c8("ClientTelemetry.API", new g71(5), new vg3(8));

    /* JADX INFO: renamed from: n */
    public static int f1188n = 1;

    /* JADX INFO: renamed from: c */
    public synchronized int m982c() {
        int i;
        try {
            i = f1188n;
            if (i == 1) {
                Context context = this.f13044a;
                wy0 wy0Var = wy0.f14149e;
                int iM8698c = wy0Var.m8698c(context, 12451000);
                if (iM8698c == 0) {
                    i = 4;
                    f1188n = 4;
                } else if (wy0Var.m8697a(iM8698c, context, null) != null || od0.m5846a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                    i = 2;
                    f1188n = 2;
                } else {
                    i = 3;
                    f1188n = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }
}
