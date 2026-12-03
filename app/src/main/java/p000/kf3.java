package p000;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class kf3 {

    /* JADX INFO: renamed from: a */
    public static final ad3 f6771a;

    /* JADX INFO: renamed from: b */
    public static final kf3 f6772b;

    static {
        Object[] objArr = {"firebaseAppName", "firebaseUserUid", "operation", "tenantId", "verifyAssertionRequest", "statusCode", "statusMessage", "timestamp"};
        for (int i = 0; i < 8; i++) {
            int i2 = pb3.f10263b;
            if (objArr[i] == null) {
                C0933v1.m7865l(hl0.m3740e(i, "at index "));
                return;
            }
        }
        f6771a = pb3.m6441u(8, objArr);
        f6772b = new kf3();
    }

    /* JADX INFO: renamed from: a */
    public static final void m4778a(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        ad3 ad3Var = f6771a;
        int i = ad3Var.f198d;
        for (int i2 = 0; i2 < i; i2++) {
            editorEdit.remove((String) ad3Var.get(i2));
        }
        editorEdit.commit();
    }
}
