package p000;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class va2 {

    /* JADX INFO: renamed from: h */
    public static int f13229h;

    /* JADX INFO: renamed from: i */
    public static PendingIntent f13230i;

    /* JADX INFO: renamed from: j */
    public static final Pattern f13231j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: a */
    public final ah2 f13232a = new ah2(0);

    /* JADX INFO: renamed from: b */
    public final Context f13233b;

    /* JADX INFO: renamed from: c */
    public final C0609mk f13234c;

    /* JADX INFO: renamed from: d */
    public final ScheduledThreadPoolExecutor f13235d;

    /* JADX INFO: renamed from: e */
    public final Messenger f13236e;

    /* JADX INFO: renamed from: f */
    public Messenger f13237f;

    /* JADX INFO: renamed from: g */
    public ph3 f13238g;

    public va2(Context context) {
        this.f13233b = context;
        C0609mk c0609mk = new C0609mk();
        c0609mk.f7886b = 0;
        c0609mk.f7887c = context;
        this.f13234c = c0609mk;
        this.f13236e = new Messenger(new er3(this, Looper.getMainLooper()));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new aq1("fcm-rpc-timeout-executor"));
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f13235d = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final void m7960a(String str, Bundle bundle) {
        ah2 ah2Var = this.f13232a;
        synchronized (ah2Var) {
            try {
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) ah2Var.remove(str);
                if (taskCompletionSource != null) {
                    taskCompletionSource.setResult(bundle);
                    return;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21);
                sb.append("Missing callback for ");
                sb.append(str);
                Log.w("Rpc", sb.toString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec  */
    /* JADX INFO: renamed from: b */
    public final Task m7961b(Bundle bundle) {
        String string;
        int iM5378c;
        Context context;
        synchronized (va2.class) {
            int i = f13229h;
            f13229h = i + 1;
            string = Integer.toString(i);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ah2 ah2Var = this.f13232a;
        synchronized (ah2Var) {
            ah2Var.put(string, taskCompletionSource);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f13234c.m5378c() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context2 = this.f13233b;
        synchronized (va2.class) {
            try {
                if (f13230i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f13230i = PendingIntent.getBroadcast(context2, 0, intent2, vn3.f13478a);
                }
                intent.putExtra("app", f13230i);
            } catch (Throwable th) {
                throw th;
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 5);
        sb.append("|ID|");
        sb.append(string);
        sb.append("|");
        intent.putExtra("kid", sb.toString());
        if (Log.isLoggable("Rpc", 3)) {
            "Sending ".concat(String.valueOf(intent.getExtras()));
        }
        intent.putExtra("google.messenger", this.f13236e);
        if (this.f13237f == null && this.f13238g == null) {
            iM5378c = this.f13234c.m5378c();
            context = this.f13233b;
            if (iM5378c == 2) {
                context.startService(intent);
            } else if (Build.VERSION.SDK_INT < 34) {
                context.sendBroadcast(intent);
            } else {
                context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
            }
        } else {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f13237f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.f13238g.f10338a.send(messageObtain);
                }
            } catch (RemoteException unused) {
                Log.isLoggable("Rpc", 3);
                iM5378c = this.f13234c.m5378c();
                context = this.f13233b;
                if (iM5378c == 2) {
                    context.startService(intent);
                } else if (Build.VERSION.SDK_INT < 34) {
                    context.sendBroadcast(intent);
                } else {
                    context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                }
            }
        }
        taskCompletionSource.getTask().addOnCompleteListener(ExecutorC0413h7.f4856b, new s31(this, string, this.f13235d.schedule(new pm2(taskCompletionSource, 11), 30L, TimeUnit.SECONDS), 28));
        return taskCompletionSource.getTask();
    }
}
