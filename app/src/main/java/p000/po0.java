package p000;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.util.Log;
import android.widget.Toast;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class po0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10414a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f10415b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f10416c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f10417d;

    public /* synthetic */ po0(qo0 qo0Var, Activity activity, boolean z) {
        this.f10416c = qo0Var;
        this.f10417d = activity;
        this.f10415b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10414a;
        Object obj = this.f10417d;
        boolean z = this.f10415b;
        Object obj2 = this.f10416c;
        switch (i) {
            case 0:
                qo0 qo0Var = (qo0) obj2;
                Activity activity = (Activity) obj;
                qo0Var.f11085w = false;
                qo0Var.invalidate();
                Toast.makeText(activity, z ? "Log cleared" : "Failed to clear the log", 0).show();
                return;
            default:
                Context context = (Context) obj2;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
                        SharedPreferences.Editor editorEdit = mb1.m5309p(context).edit();
                        editorEdit.putBoolean("proxy_notification_initialized", true);
                        editorEdit.apply();
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                        if (z) {
                            notificationManager.setNotificationDelegate("com.google.android.gms");
                        } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                            notificationManager.setNotificationDelegate(null);
                        }
                    } else {
                        Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context.getPackageName());
                    }
                    return;
                } finally {
                    taskCompletionSource.trySetResult(null);
                }
        }
    }

    public /* synthetic */ po0(Context context, boolean z, TaskCompletionSource taskCompletionSource) {
        this.f10416c = context;
        this.f10415b = z;
        this.f10417d = taskCompletionSource;
    }
}
