package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthRegistrar;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import p000.C0901u6;
import p000.C1072yt;
import p000.j62;
import p000.sl3;
import p000.uh3;
import p000.w33;
import p000.wf3;
import p000.yh3;

/* JADX INFO: loaded from: classes.dex */
public final class ry0 implements InterfaceC0813ru {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11741a;

    /* JADX INFO: renamed from: b */
    public Object f11742b;

    /* JADX INFO: renamed from: c */
    public Object f11743c;

    /* JADX INFO: renamed from: d */
    public Object f11744d;

    /* JADX INFO: renamed from: e */
    public Object f11745e;

    /* JADX INFO: renamed from: f */
    public Object f11746f;

    public ry0(Map map) {
        this.f11741a = 5;
        map.getClass();
        this.f11742b = new LinkedHashMap(map);
        this.f11743c = new LinkedHashMap();
        this.f11744d = new LinkedHashMap();
        this.f11745e = new LinkedHashMap();
        this.f11746f = new ts0(this, 1);
    }

    /* JADX INFO: renamed from: a */
    public static ry0 m7141a(View view) {
        int i = R.id.rowIcon;
        TextView textView = (TextView) zx0.m9291g(view, R.id.rowIcon);
        if (textView != null) {
            i = R.id.rowSubtitle;
            TextView textView2 = (TextView) zx0.m9291g(view, R.id.rowSubtitle);
            if (textView2 != null) {
                i = R.id.rowSwitch;
                SwitchMaterial switchMaterial = (SwitchMaterial) zx0.m9291g(view, R.id.rowSwitch);
                if (switchMaterial != null) {
                    i = R.id.rowTitle;
                    TextView textView3 = (TextView) zx0.m9291g(view, R.id.rowTitle);
                    if (textView3 != null) {
                        return new ry0((LinearLayout) view, textView, textView2, switchMaterial, textView3, 1);
                    }
                }
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static ry0 m7142b(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        ry0 ry0Var = new ry0(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) ry0Var.f11745e)) {
            try {
                ((ArrayDeque) ry0Var.f11745e).clear();
                String string = ((SharedPreferences) ry0Var.f11742b).getString((String) ry0Var.f11743c, "");
                if (!TextUtils.isEmpty(string) && string.contains((String) ry0Var.f11744d)) {
                    String[] strArrSplit = string.split((String) ry0Var.f11744d, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) ry0Var.f11745e).add(str);
                        }
                    }
                    return ry0Var;
                }
                return ry0Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static Exception m7143c(Task task) {
        return task.getException() != null ? task.getException() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    /* JADX INFO: renamed from: j */
    public static ry0 m7144j(String str, hd3 hd3Var, mg3 mg3Var, pg3 pg3Var, Integer num) throws GeneralSecurityException {
        pg3 pg3Var2 = pg3.f10319e;
        if (num != null && pg3Var.equals(pg3Var2)) {
            xv2.m8669l("Cannot set idRequirement for OutputPrefixType RAW");
            return null;
        }
        if (num == null && !pg3Var.equals(pg3Var2)) {
            xv2.m8669l("Cannot have null idRequirement unless OutputPrefixType is RAW");
            return null;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '!' || cCharAt > '~') {
                throw new GeneralSecurityException("typeURL " + str + " contains non-ascii character at position " + i);
            }
        }
        return new ry0(str, hd3Var, mg3Var, pg3Var, num, 10);
    }

    /* JADX INFO: renamed from: d */
    public boolean m7145d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        hm0 hm0Var = (hm0) this.f11743c;
        hm0Var.m3763b();
        Context context = hm0Var.f5066a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (bundle = (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)).metaData) == null || !bundle.containsKey("firebase_messaging_installation_id_enabled")) {
                return false;
            }
            return applicationInfo.metaData.getBoolean("firebase_messaging_installation_id_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public Task m7146e() {
        Task taskForException;
        int i;
        boolean zM7145d = m7145d();
        final int i2 = 1;
        if (zM7145d && ((C0291dx) this.f11746f).m2412f() >= 261200000) {
            final ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new aq1("Firebase-Messaging-Network-Io"));
            final int i3 = 0;
            return ((ln0) ((mn0) this.f11744d)).m5107d().continueWithTask(executorServiceNewSingleThreadExecutor, new Continuation(this) { // from class: qy0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ ry0 f11274b;

                {
                    this.f11274b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    int i4 = i2;
                    ExecutorService executorService = executorServiceNewSingleThreadExecutor;
                    ry0 ry0Var = this.f11274b;
                    switch (i4) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ry0.m7143c(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            hm0 hm0Var = (hm0) ry0Var.f11743c;
                            hm0Var.m3763b();
                            vn0 vn0Var = hm0Var.f5068c;
                            String str3 = vn0Var.f13458a;
                            hm0Var.m3763b();
                            final j62 j62Var = new j62(C0291dx.m2408b(hm0Var), vn0Var.f13459b, str3, str, str2);
                            final sl3 sl3Var = (sl3) ry0Var.f11742b;
                            sl3Var.getClass();
                            C0497jj c0497jjM6286a = op2.m6286a();
                            c0497jjM6286a.f6221e = new rj0[]{by0.f1487e};
                            c0497jjM6286a.f6220d = new w62() { // from class: com.google.android.gms.internal.cloudmessaging.a
                                @Override // p000.w62
                                public final void accept(Object obj, Object obj2) {
                                    int i5;
                                    uh3 uh3Var = (uh3) obj;
                                    sl3 sl3Var2 = sl3Var;
                                    zzi zziVar = new zzi(sl3Var2, (TaskCompletionSource) obj2);
                                    try {
                                        i5 = w33.m8130a(sl3Var2.f13044a).f8298b.getPackageManager().getPackageInfo(sl3Var2.f13044a.getPackageName(), 0).versionCode;
                                    } catch (PackageManager.NameNotFoundException unused) {
                                        i5 = 0;
                                    }
                                    j62 j62Var2 = j62Var;
                                    j62Var2.f6038f = i5;
                                    yh3 yh3Var = (yh3) uh3Var.m5869i();
                                    C0901u6 c0901u6 = new C0901u6(new C1072yt(-1, -1, 0, true), true);
                                    c0901u6.f12659c = false;
                                    Parcel parcelObtain = Parcel.obtain();
                                    parcelObtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                                    int i6 = wf3.f13867a;
                                    parcelObtain.writeStrongBinder(zziVar.asBinder());
                                    parcelObtain.writeInt(1);
                                    j62Var2.writeToParcel(parcelObtain, 0);
                                    parcelObtain.writeInt(1);
                                    c0901u6.writeToParcel(parcelObtain, 0);
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        yh3Var.f14982a.transact(1, parcelObtain, parcelObtain2, 0);
                                        parcelObtain2.readException();
                                    } finally {
                                        parcelObtain.recycle();
                                        parcelObtain2.recycle();
                                    }
                                }
                            };
                            c0497jjM6286a.f6218b = 39001;
                            return sl3Var.m7851b(0, c0497jjM6286a.m4487a()).continueWith(executorService, new sn0(str, 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ry0.m7143c(task));
                            }
                            return ((ln0) ((mn0) ry0Var.f11744d)).m5106c().continueWithTask(executorService, new sn0(ry0Var, ((C0566le) task.getResult()).f7200a));
                    }
                }
            }).continueWithTask(executorServiceNewSingleThreadExecutor, new Continuation(this) { // from class: qy0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ ry0 f11274b;

                {
                    this.f11274b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    int i4 = i3;
                    ExecutorService executorService = executorServiceNewSingleThreadExecutor;
                    ry0 ry0Var = this.f11274b;
                    switch (i4) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ry0.m7143c(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            hm0 hm0Var = (hm0) ry0Var.f11743c;
                            hm0Var.m3763b();
                            vn0 vn0Var = hm0Var.f5068c;
                            String str3 = vn0Var.f13458a;
                            hm0Var.m3763b();
                            final j62 j62Var = new j62(C0291dx.m2408b(hm0Var), vn0Var.f13459b, str3, str, str2);
                            final sl3 sl3Var = (sl3) ry0Var.f11742b;
                            sl3Var.getClass();
                            C0497jj c0497jjM6286a = op2.m6286a();
                            c0497jjM6286a.f6221e = new rj0[]{by0.f1487e};
                            c0497jjM6286a.f6220d = new w62() { // from class: com.google.android.gms.internal.cloudmessaging.a
                                @Override // p000.w62
                                public final void accept(Object obj, Object obj2) {
                                    int i5;
                                    uh3 uh3Var = (uh3) obj;
                                    sl3 sl3Var2 = sl3Var;
                                    zzi zziVar = new zzi(sl3Var2, (TaskCompletionSource) obj2);
                                    try {
                                        i5 = w33.m8130a(sl3Var2.f13044a).f8298b.getPackageManager().getPackageInfo(sl3Var2.f13044a.getPackageName(), 0).versionCode;
                                    } catch (PackageManager.NameNotFoundException unused) {
                                        i5 = 0;
                                    }
                                    j62 j62Var2 = j62Var;
                                    j62Var2.f6038f = i5;
                                    yh3 yh3Var = (yh3) uh3Var.m5869i();
                                    C0901u6 c0901u6 = new C0901u6(new C1072yt(-1, -1, 0, true), true);
                                    c0901u6.f12659c = false;
                                    Parcel parcelObtain = Parcel.obtain();
                                    parcelObtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                                    int i6 = wf3.f13867a;
                                    parcelObtain.writeStrongBinder(zziVar.asBinder());
                                    parcelObtain.writeInt(1);
                                    j62Var2.writeToParcel(parcelObtain, 0);
                                    parcelObtain.writeInt(1);
                                    c0901u6.writeToParcel(parcelObtain, 0);
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        yh3Var.f14982a.transact(1, parcelObtain, parcelObtain2, 0);
                                        parcelObtain2.readException();
                                    } finally {
                                        parcelObtain.recycle();
                                        parcelObtain2.recycle();
                                    }
                                }
                            };
                            c0497jjM6286a.f6218b = 39001;
                            return sl3Var.m7851b(0, c0497jjM6286a.m4487a()).continueWith(executorService, new sn0(str, 2));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(ry0.m7143c(task));
                            }
                            return ((ln0) ((mn0) ry0Var.f11744d)).m5106c().continueWithTask(executorService, new sn0(ry0Var, ((C0566le) task.getResult()).f7200a));
                    }
                }
            });
        }
        C0865t7 c0865t7 = (C0865t7) this.f11745e;
        String strM2408b = C0291dx.m2408b((hm0) c0865t7.f12272a);
        Bundle bundle = new Bundle();
        try {
            c0865t7.m7438t(strM2408b, bundle, zM7145d);
            va2 va2Var = (va2) c0865t7.f12274c;
            ExecutorC0413h7 executorC0413h7 = ExecutorC0413h7.f4856b;
            C0609mk c0609mk = va2Var.f13234c;
            if (c0609mk.m5379d() < 12000000) {
                taskForException = c0609mk.m5378c() != 0 ? va2Var.m7961b(bundle).continueWithTask(executorC0413h7, new bp3(va2Var, bundle)) : Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            } else {
                pp3 pp3VarM6556a = pp3.m6556a(va2Var.f13233b);
                synchronized (pp3VarM6556a) {
                    i = pp3VarM6556a.f10438b;
                    pp3VarM6556a.f10438b = i + 1;
                }
                taskForException = pp3VarM6556a.m6557b(new wn3(i, 1, bundle, 1)).continueWith(executorC0413h7, vh1.f13382b);
            }
        } catch (InterruptedException | ExecutionException e) {
            taskForException = Tasks.forException(e);
        }
        return taskForException.continueWith(new vz1(), new C1084z4(c0865t7, 20));
    }

    /* JADX INFO: renamed from: f */
    public void m7147f(C0982wd c0982wd) {
        pt1 pt1Var = new pt1(24);
        dt2 dt2Var = (dt2) this.f11746f;
        C0104cf c0104cf = (C0104cf) this.f11742b;
        String str = (String) this.f11743c;
        ks2 ks2Var = (ks2) this.f11745e;
        uf0 uf0Var = (uf0) this.f11744d;
        r50 r50Var = dt2Var.f3179c;
        o51 o51VarM1383a = C0104cf.m1383a();
        o51VarM1383a.m5782N(c0104cf.f1676a);
        o51VarM1383a.f8861d = nz1.f8776a;
        o51VarM1383a.f8860c = c0104cf.f1677b;
        C0104cf c0104cfM5793o = o51VarM1383a.m5793o();
        C1019xd c1019xd = new C1019xd();
        c1019xd.f14348a = new HashMap();
        c1019xd.f14355h = Long.valueOf(dt2Var.f3177a.m7995k());
        c1019xd.f14356i = Long.valueOf(dt2Var.f3178b.m7995k());
        c1019xd.f14349b = str;
        c1019xd.f14354g = new of0(uf0Var, (byte[]) ks2Var.apply(c0982wd.f13838a));
        c1019xd.f14352e = null;
        C0983we c0983we = c0982wd.f13839b;
        if (c0983we != null) {
            c1019xd.f14353f = c0983we.f13853a;
        }
        r50Var.f11369b.execute(new RunnableC0563lb(r50Var, c0104cfM5793o, pt1Var, c1019xd.m8533c()));
    }

    /* JADX INFO: renamed from: g */
    public void m7148g(Object obj, String str) {
        str.getClass();
        ((LinkedHashMap) this.f11742b).put(str, obj);
        rj2 rj2Var = (rj2) ((LinkedHashMap) this.f11744d).get(str);
        if (rj2Var != null) {
            rj2Var.m7038E(obj);
        }
        rj2 rj2Var2 = (rj2) ((LinkedHashMap) this.f11745e).get(str);
        if (rj2Var2 != null) {
            rj2Var2.m7038E(obj);
        }
    }

    /* JADX INFO: renamed from: h */
    public Task m7149h(String str) {
        Task task;
        synchronized (this.f11742b) {
            task = (Task) ((HashMap) this.f11744d).get(str);
        }
        return task;
    }

    /* JADX INFO: renamed from: i */
    public Task m7150i(String str, Boolean bool, RecaptchaAction recaptchaAction) {
        Task taskContinueWithTask;
        if (str == null || str.isEmpty()) {
            str = "*";
        }
        Task taskM7149h = m7149h(str);
        if (bool.booleanValue() || taskM7149h == null) {
            String str2 = str.isEmpty() ? "*" : str;
            if (bool.booleanValue() || (taskContinueWithTask = m7149h(str2)) == null) {
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.f11746f;
                sy2 sy2Var = firebaseAuth.f2396e;
                String str3 = firebaseAuth.f2400i;
                sy2Var.getClass();
                taskContinueWithTask = sy2Var.m7394v(new jb3(str3, 1)).continueWithTask(new sy2(this, str2));
            }
            taskM7149h = taskContinueWithTask;
        }
        return taskM7149h.continueWithTask(new wz1(this, recaptchaAction));
    }

    @Override // p000.InterfaceC0813ru
    /* JADX INFO: renamed from: q */
    public Object mo167q(C0865t7 c0865t7) {
        return FirebaseAuthRegistrar.lambda$getComponents$0((d22) this.f11742b, (d22) this.f11743c, (d22) this.f11744d, (d22) this.f11745e, (d22) this.f11746f, c0865t7);
    }

    public String toString() {
        switch (this.f11741a) {
            case 4:
                return "RemoteEvent{snapshotVersion=" + ((gi2) this.f11742b) + ", targetChanges=" + ((Map) this.f11743c) + ", targetMismatches=" + ((Map) this.f11744d) + ", documentUpdates=" + ((Map) this.f11745e) + ", resolvedLimboDocuments=" + ((Set) this.f11746f) + '}';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ry0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.f11741a = i;
        this.f11742b = obj;
        this.f11743c = obj2;
        this.f11744d = obj3;
        this.f11745e = obj4;
        this.f11746f = obj5;
    }

    public ry0(hm0 hm0Var, FirebaseAuth firebaseAuth) {
        this.f11741a = 9;
        this.f11742b = new Object();
        this.f11744d = new HashMap();
        this.f11743c = hm0Var;
        this.f11746f = firebaseAuth;
    }

    public ry0(Context context, hm0 hm0Var, mn0 mn0Var, C0865t7 c0865t7, C0291dx c0291dx) {
        this.f11741a = 0;
        this.f11742b = new sl3(context, sl3.f12051l, InterfaceC0521k6.f6602g, ty0.f12569c);
        this.f11743c = hm0Var;
        this.f11744d = mn0Var;
        this.f11745e = c0865t7;
        this.f11746f = c0291dx;
    }

    public /* synthetic */ ry0() {
        this.f11741a = 3;
    }

    public ry0(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f11741a = 6;
        this.f11745e = new ArrayDeque();
        this.f11742b = sharedPreferences;
        this.f11743c = "topic_operation_queue";
        this.f11744d = ",";
        this.f11746f = scheduledThreadPoolExecutor;
    }
}
