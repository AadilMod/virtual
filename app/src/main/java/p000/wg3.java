package p000;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class wg3 {

    /* JADX INFO: renamed from: b */
    public static final wg3 f13879b = new wg3();

    /* JADX INFO: renamed from: a */
    public final kf3 f13880a;

    public wg3() {
        kf3 kf3Var = kf3.f6772b;
        if (eh1.f3501d == null) {
            eh1.f3501d = new eh1(20);
        }
        this.f13880a = kf3Var;
    }

    /* JADX INFO: renamed from: a */
    public static void m8262a(Context context, Status status) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        editorEdit.putInt("statusCode", status.f1894a);
        editorEdit.putString("statusMessage", status.f1895b);
        editorEdit.putLong("timestamp", System.currentTimeMillis());
        editorEdit.commit();
    }
}
