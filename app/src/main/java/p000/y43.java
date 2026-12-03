package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class y43 {

    /* JADX INFO: renamed from: o */
    public static final HashMap f14715o = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Context f14716a;

    /* JADX INFO: renamed from: b */
    public final i53 f14717b;

    /* JADX INFO: renamed from: c */
    public final String f14718c;

    /* JADX INFO: renamed from: g */
    public boolean f14722g;

    /* JADX INFO: renamed from: h */
    public final Intent f14723h;

    /* JADX INFO: renamed from: i */
    public final m53 f14724i;

    /* JADX INFO: renamed from: m */
    public x43 f14728m;

    /* JADX INFO: renamed from: n */
    public IInterface f14729n;

    /* JADX INFO: renamed from: d */
    public final ArrayList f14719d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final HashSet f14720e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final Object f14721f = new Object();

    /* JADX INFO: renamed from: k */
    public final k53 f14726k = new IBinder.DeathRecipient() { // from class: k53
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            y43 y43Var = this.f6601a;
            int i = 0;
            y43Var.f14717b.m3976b("reportBinderDeath", new Object[0]);
            if (y43Var.f14725j.get() != null) {
                qm0.m6792b();
                return;
            }
            y43Var.f14717b.m3976b("%s : Binder has died.", y43Var.f14718c);
            ArrayList arrayList = y43Var.f14719d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((j53) obj).mo1655a(new RemoteException(String.valueOf(y43Var.f14718c).concat(" : Binder has died.")));
            }
            y43Var.f14719d.clear();
            synchronized (y43Var.f14721f) {
                y43Var.m8738e();
            }
        }
    };

    /* JADX INFO: renamed from: l */
    public final AtomicInteger f14727l = new AtomicInteger(0);

    /* JADX INFO: renamed from: j */
    public final WeakReference f14725j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [k53] */
    public y43(Context context, i53 i53Var, String str, Intent intent, m53 m53Var) {
        this.f14716a = context;
        this.f14717b = i53Var;
        this.f14718c = str;
        this.f14723h = intent;
        this.f14724i = m53Var;
    }

    /* JADX INFO: renamed from: b */
    public static void m8734b(y43 y43Var, j53 j53Var) {
        IInterface iInterface = y43Var.f14729n;
        i53 i53Var = y43Var.f14717b;
        ArrayList arrayList = y43Var.f14719d;
        int i = 0;
        if (iInterface != null || y43Var.f14722g) {
            if (!y43Var.f14722g) {
                j53Var.run();
                return;
            } else {
                i53Var.m3976b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(j53Var);
                return;
            }
        }
        i53Var.m3976b("Initiate binding to the service.", new Object[0]);
        arrayList.add(j53Var);
        x43 x43Var = new x43(y43Var);
        y43Var.f14728m = x43Var;
        y43Var.f14722g = true;
        if (y43Var.f14716a.bindService(y43Var.f14723h, x43Var, 1)) {
            return;
        }
        i53Var.m3976b("Failed to bind to the service.", new Object[0]);
        y43Var.f14722g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((j53) obj).mo1655a(new z43("Failed to bind to the service."));
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: a */
    public final Handler m8735a() {
        Handler handler;
        HashMap map = f14715o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f14718c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f14718c, 10);
                    handlerThread.start();
                    map.put(this.f14718c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f14718c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: c */
    public final void m8736c(j53 j53Var, TaskCompletionSource taskCompletionSource) {
        m8735a().post(new l53(this, j53Var.m4386c(), taskCompletionSource, j53Var));
    }

    /* JADX INFO: renamed from: d */
    public final void m8737d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f14721f) {
            this.f14720e.remove(taskCompletionSource);
        }
        m8735a().post(new w43(this, 1));
    }

    /* JADX INFO: renamed from: e */
    public final void m8738e() {
        HashSet hashSet = this.f14720e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f14718c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
