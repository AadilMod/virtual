package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ms1 implements Handler.Callback, ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final Context f8003a;

    /* JADX INFO: renamed from: b */
    public final Handler f8004b;

    /* JADX INFO: renamed from: c */
    public final HashMap f8005c = new HashMap();

    /* JADX INFO: renamed from: d */
    public HashSet f8006d = new HashSet();

    public ms1(Context context) {
        this.f8003a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f8004b = new Handler(handlerThread.getLooper(), this);
    }

    /* JADX INFO: renamed from: a */
    public final void m5448a(ls1 ls1Var) {
        boolean z;
        ArrayDeque arrayDeque = ls1Var.f7434d;
        ComponentName componentName = ls1Var.f7431a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
            arrayDeque.size();
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (ls1Var.f7432b) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f8003a;
            boolean zBindService = context.bindService(component, this, 33);
            ls1Var.f7432b = zBindService;
            if (zBindService) {
                ls1Var.f7435e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z = ls1Var.f7432b;
        }
        if (!z || ls1Var.f7433c == null) {
            m5449b(ls1Var);
            return;
        }
        while (true) {
            js1 js1Var = (js1) arrayDeque.peek();
            if (js1Var == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    js1Var.toString();
                }
                ls1Var.f7433c.notify(js1Var.f6394a, js1Var.f6395b, null, js1Var.f6396c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Objects.toString(componentName);
                }
            } catch (RemoteException e) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        m5449b(ls1Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m5449b(ls1 ls1Var) {
        ComponentName componentName = ls1Var.f7431a;
        ArrayDeque arrayDeque = ls1Var.f7434d;
        Handler handler = this.f8004b;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = ls1Var.f7435e;
        int i2 = i + 1;
        ls1Var.f7435e = i2;
        if (i2 <= 6) {
            Log.isLoggable("NotifManCompat", 3);
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (1 << i) * 1000);
            return;
        }
        Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + ls1Var.f7435e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i = message.what;
        if (i == 0) {
            js1 js1Var = (js1) message.obj;
            String string = Settings.Secure.getString(this.f8003a.getContentResolver(), "enabled_notification_listeners");
            synchronized (ns1.f8668b) {
                if (string != null) {
                    try {
                        if (!string.equals(ns1.f8669c)) {
                            String[] strArrSplit = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(strArrSplit.length);
                            for (String str : strArrSplit) {
                                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                if (componentNameUnflattenFromString != null) {
                                    hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                }
                            }
                            ns1.f8670d = hashSet2;
                            ns1.f8669c = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = ns1.f8670d;
            }
            if (!hashSet.equals(this.f8006d)) {
                this.f8006d = hashSet;
                List<ResolveInfo> listQueryIntentServices = this.f8003a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet3) {
                    if (!this.f8005c.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(componentName2);
                        }
                        this.f8005c.put(componentName2, new ls1(componentName2));
                    }
                }
                Iterator it = this.f8005c.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(entry.getKey());
                        }
                        ls1 ls1Var = (ls1) entry.getValue();
                        if (ls1Var.f7432b) {
                            this.f8003a.unbindService(this);
                            ls1Var.f7432b = false;
                        }
                        ls1Var.f7433c = null;
                        it.remove();
                    }
                }
            }
            for (ls1 ls1Var2 : this.f8005c.values()) {
                ls1Var2.f7434d.add(js1Var);
                m5448a(ls1Var2);
            }
        } else if (i == 1) {
            ks1 ks1Var = (ks1) message.obj;
            ComponentName componentName3 = ks1Var.f6920a;
            IBinder iBinder = ks1Var.f6921b;
            ls1 ls1Var3 = (ls1) this.f8005c.get(componentName3);
            if (ls1Var3 != null) {
                ls1Var3.f7433c = INotificationSideChannel.Stub.asInterface(iBinder);
                ls1Var3.f7435e = 0;
                m5448a(ls1Var3);
                return true;
            }
        } else if (i == 2) {
            ls1 ls1Var4 = (ls1) this.f8005c.get((ComponentName) message.obj);
            if (ls1Var4 != null) {
                if (ls1Var4.f7432b) {
                    this.f8003a.unbindService(this);
                    ls1Var4.f7432b = false;
                }
                ls1Var4.f7433c = null;
                return true;
            }
        } else {
            if (i != 3) {
                return false;
            }
            ls1 ls1Var5 = (ls1) this.f8005c.get((ComponentName) message.obj);
            if (ls1Var5 != null) {
                m5448a(ls1Var5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.f8004b.obtainMessage(1, new ks1(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.f8004b.obtainMessage(2, componentName).sendToTarget();
    }
}
