package p000;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.aadil.virtual.R;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class o51 implements InterfaceC0542kr, w82, my1, t31 {

    /* JADX INFO: renamed from: e */
    public static volatile o51 f8854e;

    /* JADX INFO: renamed from: f */
    public static final Object f8855f = new Object();

    /* JADX INFO: renamed from: m */
    public static final eh1 f8856m = new eh1(17);

    /* JADX INFO: renamed from: n */
    public static final byte[] f8857n = new byte[0];

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8858a;

    /* JADX INFO: renamed from: b */
    public Object f8859b;

    /* JADX INFO: renamed from: c */
    public Object f8860c;

    /* JADX INFO: renamed from: d */
    public Object f8861d;

    public o51(if2 if2Var, vg3 vg3Var, u40 u40Var, Set set) {
        this.f8858a = 22;
        this.f8859b = vg3Var;
        this.f8860c = if2Var;
        this.f8861d = u40Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m5781M(str, 0, str.length(), 1, true, new mg3(5, str, false));
        }
    }

    /* JADX INFO: renamed from: B */
    public static o51 m5767B(Context context) {
        if (f8854e == null) {
            synchronized (f8855f) {
                try {
                    if (f8854e == null) {
                        f8854e = new o51(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f8854e;
    }

    /* JADX INFO: renamed from: J */
    public static C0363fv m5768J(ArrayList arrayList, wy1 wy1Var, iw1 iw1Var) {
        C0363fv c0363fvM3160a = C0363fv.f4219b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zv2 zv2Var = (zv2) obj;
            if (wy1Var.mo2725l(zv2Var)) {
                iw1 iw1Var2 = zv2Var.f15752b;
                if (zv2Var.m9278c()) {
                    if (iw1Var.m4224t(iw1Var2)) {
                        c0363fvM3160a = c0363fvM3160a.m3160a(iw1.m4219x(iw1Var, iw1Var2), zv2Var.m9277b());
                    } else if (iw1Var2.m4224t(iw1Var)) {
                        c0363fvM3160a = c0363fvM3160a.m3160a(iw1.f5843d, zv2Var.m9277b().mo1771h(iw1.m4219x(iw1Var2, iw1Var)));
                    }
                } else if (iw1Var.m4224t(iw1Var2)) {
                    c0363fvM3160a = c0363fvM3160a.m3161d(iw1.m4219x(iw1Var, iw1Var2), zv2Var.m9276a());
                } else if (iw1Var2.m4224t(iw1Var)) {
                    iw1 iw1VarM4219x = iw1.m4219x(iw1Var2, iw1Var);
                    if (iw1VarM4219x.isEmpty()) {
                        c0363fvM3160a = c0363fvM3160a.m3161d(iw1.f5843d, zv2Var.m9276a());
                    } else {
                        rr1 rr1VarM3164v = zv2Var.m9276a().m3164v(iw1VarM4219x);
                        if (rr1VarM3164v != null) {
                            c0363fvM3160a = c0363fvM3160a.m3160a(iw1.f5843d, rr1VarM3164v);
                        }
                    }
                }
            }
        }
        return c0363fvM3160a;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m5770t(Editable editable, KeyEvent keyEvent, boolean z) {
        ut2[] ut2VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (ut2VarArr = (ut2[]) editable.getSpans(selectionStart, selectionEnd, ut2.class)) != null && ut2VarArr.length > 0) {
                for (ut2 ut2Var : ut2VarArr) {
                    int spanStart = editable.getSpanStart(ut2Var);
                    int spanEnd = editable.getSpanEnd(ut2Var);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: A */
    public int m5771A() {
        return ((RecyclerView) ((w73) this.f8859b).f13766a).getChildCount() - ((ArrayList) this.f8861d).size();
    }

    /* JADX INFO: renamed from: C */
    public int m5772C(int i) {
        C0444i1 c0444i1 = (C0444i1) this.f8860c;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((w73) this.f8859b).f13766a).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int iM3935b = i - (i2 - c0444i1.m3935b(i2));
            if (iM3935b == 0) {
                while (c0444i1.m3937d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iM3935b;
        }
        return -1;
    }

    /* JADX INFO: renamed from: D */
    public View m5773D(int i) {
        return ((RecyclerView) ((w73) this.f8859b).f13766a).getChildAt(i);
    }

    /* JADX INFO: renamed from: E */
    public int m5774E() {
        return ((RecyclerView) ((w73) this.f8859b).f13766a).getChildCount();
    }

    /* JADX INFO: renamed from: F */
    public void m5775F(Throwable th) {
        String str;
        if (th instanceof OutOfMemoryError) {
            str = "Firebase Database encountered an OutOfMemoryError. You may need to reduce the amount of data you are syncing to the client (e.g. by using queries or syncing a deeper path). See https://firebase.google.com/docs/database/ios/structure-data#best_practices_for_data_structure and https://firebase.google.com/docs/database/android/retrieve-data#filtering_data";
        } else if (th instanceof NoClassDefFoundError) {
            str = "A symbol that the Firebase Database SDK depends on failed to load. This usually indicates that your project includes an incompatible version of another Firebase dependency. If updating your dependencies to the latest version does not resolve this issue, please file a report at https://github.com/firebase/firebase-android-sdk";
        } else {
            str = th instanceof v30 ? "" : "Uncaught exception in Firebase Database runloop (23.0.0). If you are not already on the latest version of the Firebase SDKs, try updating your dependencies. Should this problem persist, please file a report at https://github.com/firebase/firebase-android-sdk";
        }
        ((s31) this.f8860c).m7208s(str, th);
        new Handler(((Context) ((C0097c8) this.f8861d).f1599b).getMainLooper()).post(new RunnableC0592m3(6, str, th, false));
        ((C0831sb) this.f8859b).shutdownNow();
    }

    /* JADX WARN: Code duplicated, block: B:159:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:244:0x03b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x0204 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:50:0x012d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0134  */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0145  */
    /* JADX WARN: Code duplicated, block: B:59:0x0157  */
    /* JADX WARN: Code duplicated, block: B:60:0x015f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0223  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v105, types: [int] */
    /* JADX WARN: Type inference failed for: r0v177 */
    /* JADX WARN: Type inference failed for: r0v178 */
    /* JADX WARN: Type inference failed for: r0v179 */
    /* JADX WARN: Type inference failed for: r0v180 */
    /* JADX INFO: renamed from: G */
    public boolean m5776G() {
        o31 o31Var;
        Bundle bundle;
        int identifier;
        String string;
        int identifier2;
        Uri defaultUri;
        Intent launchIntentForPackage;
        PendingIntent activity;
        Integer numValueOf;
        IconCompat iconCompat;
        boolean z;
        int i;
        if (((my0) this.f8861d).m5503w("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.f8860c;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (runningAppProcessInfo.importance != 100) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        String strM5485E = ((my0) this.f8861d).m5485E("gcm.n.image");
        if (TextUtils.isEmpty(strM5485E)) {
            o31Var = null;
        } else {
            try {
                o31Var = new o31(new URL(strM5485E));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + strM5485E);
                o31Var = null;
            }
        }
        int i2 = 4;
        if (o31Var != null) {
            ExecutorService executorService = (ExecutorService) this.f8859b;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            o31Var.f8829b = executorService.submit(new bo0(i2, o31Var, taskCompletionSource));
            o31Var.f8830c = taskCompletionSource.getTask();
        }
        FirebaseMessagingService firebaseMessagingService2 = (FirebaseMessagingService) this.f8860c;
        my0 my0Var = (my0) this.f8861d;
        AtomicInteger atomicInteger = AbstractC1071ys.f15108a;
        try {
            ApplicationInfo applicationInfo = firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                bundle = Bundle.EMPTY;
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e);
        }
        Bundle bundle2 = bundle;
        String strM5485E2 = my0Var.m5485E("gcm.n.android_channel_id");
        if (Build.VERSION.SDK_INT < 26) {
            strM5485E2 = null;
        } else {
            try {
                if (firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 0).targetSdkVersion < 26) {
                    strM5485E2 = null;
                } else {
                    NotificationManager notificationManager = (NotificationManager) firebaseMessagingService2.getSystemService(NotificationManager.class);
                    if (TextUtils.isEmpty(strM5485E2)) {
                        strM5485E2 = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                        if (!TextUtils.isEmpty(strM5485E2)) {
                            Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                        } else if (notificationManager.getNotificationChannel(strM5485E2) == null) {
                            Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                        }
                        if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                            identifier = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                            if (identifier == 0) {
                                Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                                string = "Misc";
                            } else {
                                string = firebaseMessagingService2.getString(identifier);
                            }
                            notificationManager.createNotificationChannel(AbstractC1081z1.m8999d(string));
                        }
                        strM5485E2 = "fcm_fallback_notification_channel";
                    } else if (notificationManager.getNotificationChannel(strM5485E2) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel requested (" + strM5485E2 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                        strM5485E2 = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                        if (!TextUtils.isEmpty(strM5485E2)) {
                            Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                        } else if (notificationManager.getNotificationChannel(strM5485E2) == null) {
                            Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                        }
                        if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                            identifier = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                            if (identifier == 0) {
                                Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                                string = "Misc";
                            } else {
                                string = firebaseMessagingService2.getString(identifier);
                            }
                            notificationManager.createNotificationChannel(AbstractC1081z1.m8999d(string));
                        }
                        strM5485E2 = "fcm_fallback_notification_channel";
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        AtomicInteger atomicInteger2 = AbstractC1071ys.f15108a;
        String packageName = firebaseMessagingService2.getPackageName();
        Resources resources = firebaseMessagingService2.getResources();
        PackageManager packageManager = firebaseMessagingService2.getPackageManager();
        es1 es1Var = new es1(firebaseMessagingService2, strM5485E2);
        String strM5484D = my0Var.m5484D(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strM5484D)) {
            es1Var.f3648e = es1.m2799b(strM5484D);
        }
        String strM5484D2 = my0Var.m5484D(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strM5484D2)) {
            es1Var.f3649f = es1.m2799b(strM5484D2);
            ds1 ds1Var = new ds1();
            ds1Var.f3164b = es1.m2799b(strM5484D2);
            es1Var.m2803e(ds1Var);
        }
        String strM5485E3 = my0Var.m5485E("gcm.n.icon");
        if (TextUtils.isEmpty(strM5485E3)) {
            identifier2 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
            if (identifier2 != 0 || !AbstractC1071ys.m8940a(resources, identifier2)) {
                try {
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.w("FirebaseMessaging", "Couldn't get own application info: " + e2);
                }
            }
            if (identifier2 != 0 || !AbstractC1071ys.m8940a(resources, identifier2)) {
                identifier2 = 17301651;
            }
        } else {
            identifier2 = resources.getIdentifier(strM5485E3, "drawable", packageName);
            if ((identifier2 == 0 || !AbstractC1071ys.m8940a(resources, identifier2)) && ((identifier2 = resources.getIdentifier(strM5485E3, "mipmap", packageName)) == 0 || !AbstractC1071ys.m8940a(resources, identifier2))) {
                Log.w("FirebaseMessaging", "Icon resource " + strM5485E3 + " not found. Notification will use default icon.");
                identifier2 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                identifier2 = identifier2 != 0 ? packageManager.getApplicationInfo(packageName, 0).icon : packageManager.getApplicationInfo(packageName, 0).icon;
                if (identifier2 != 0) {
                    identifier2 = 17301651;
                } else {
                    identifier2 = 17301651;
                }
            }
        }
        es1Var.f3662s.icon = identifier2;
        String strM5485E4 = my0Var.m5485E("gcm.n.sound2");
        if (TextUtils.isEmpty(strM5485E4)) {
            strM5485E4 = my0Var.m5485E("gcm.n.sound");
        }
        if (TextUtils.isEmpty(strM5485E4)) {
            defaultUri = null;
        } else if ("default".equals(strM5485E4) || resources.getIdentifier(strM5485E4, "raw", packageName) == 0) {
            defaultUri = RingtoneManager.getDefaultUri(2);
        } else {
            defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + strM5485E4);
        }
        if (defaultUri != null) {
            Notification notification = es1Var.f3662s;
            notification.sound = defaultUri;
            notification.audioStreamType = -1;
            notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
        }
        String strM5485E5 = my0Var.m5485E("gcm.n.click_action");
        if (TextUtils.isEmpty(strM5485E5)) {
            String strM5485E6 = my0Var.m5485E("gcm.n.link_android");
            if (TextUtils.isEmpty(strM5485E6)) {
                strM5485E6 = my0Var.m5485E("gcm.n.link");
            }
            Uri uri = !TextUtils.isEmpty(strM5485E6) ? Uri.parse(strM5485E6) : null;
            if (uri != null) {
                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setData(uri);
            } else {
                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                if (launchIntentForPackage == null) {
                    Log.w("FirebaseMessaging", "No activity found to launch app");
                }
            }
        } else {
            launchIntentForPackage = new Intent(strM5485E5);
            launchIntentForPackage.setPackage(packageName);
            launchIntentForPackage.setFlags(268435456);
        }
        if (launchIntentForPackage == null) {
            activity = null;
        } else {
            launchIntentForPackage.addFlags(67108864);
            Bundle bundle3 = (Bundle) my0Var.f8105b;
            Bundle bundle4 = new Bundle(bundle3);
            for (String str : bundle3.keySet()) {
                if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                    bundle4.remove(str);
                }
            }
            launchIntentForPackage.putExtras(bundle4);
            if (my0Var.m5503w("google.c.a.e")) {
                launchIntentForPackage.putExtra("gcm.n.analytics_data", my0Var.m5488I());
            }
            activity = PendingIntent.getActivity(firebaseMessagingService2, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
        }
        es1Var.f3650g = activity;
        PendingIntent broadcast = !my0Var.m5503w("google.c.a.e") ? null : PendingIntent.getBroadcast(firebaseMessagingService2, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService2.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(my0Var.m5488I())), 1140850688);
        if (broadcast != null) {
            es1Var.f3662s.deleteIntent = broadcast;
        }
        String strM5485E7 = my0Var.m5485E("gcm.n.color");
        if (TextUtils.isEmpty(strM5485E7)) {
            i = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if (i != 0) {
                numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i));
            } else {
                numValueOf = null;
            }
        } else {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(strM5485E7));
            } catch (IllegalArgumentException unused3) {
                Log.w("FirebaseMessaging", "Color is invalid: " + strM5485E7 + ". Notification will use default color.");
                i = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i != 0) {
                    try {
                        numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i));
                    } catch (Resources.NotFoundException unused4) {
                        Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
            }
        }
        if (numValueOf != null) {
            es1Var.f3658o = numValueOf.intValue();
        }
        es1Var.m2801c(!my0Var.m5503w("gcm.n.sticky"));
        es1Var.f3656m = my0Var.m5503w("gcm.n.local_only");
        String strM5485E8 = my0Var.m5485E("gcm.n.ticker");
        if (strM5485E8 != null) {
            es1Var.f3662s.tickerText = es1.m2799b(strM5485E8);
        }
        Integer numM5504x = my0Var.m5504x("gcm.n.notification_priority");
        if (numM5504x == null) {
            numM5504x = null;
        } else if (numM5504x.intValue() < -2 || numM5504x.intValue() > 2) {
            Log.w("FirebaseMessaging", "notificationPriority is invalid " + numM5504x + ". Skipping setting notificationPriority.");
            numM5504x = null;
        }
        if (numM5504x != null) {
            es1Var.f3653j = numM5504x.intValue();
        }
        Integer numM5504x2 = my0Var.m5504x("gcm.n.visibility");
        if (numM5504x2 == null) {
            numM5504x2 = null;
        } else if (numM5504x2.intValue() < -1 || numM5504x2.intValue() > 1) {
            Log.w("NotificationParams", "visibility is invalid: " + numM5504x2 + ". Skipping setting visibility.");
            numM5504x2 = null;
        }
        if (numM5504x2 != null) {
            es1Var.f3659p = numM5504x2.intValue();
        }
        Integer numM5504x3 = my0Var.m5504x("gcm.n.notification_count");
        if (numM5504x3 == null) {
            numM5504x3 = null;
        } else if (numM5504x3.intValue() < 0) {
            Log.w("FirebaseMessaging", "notificationCount is invalid: " + numM5504x3 + ". Skipping setting notificationCount.");
            numM5504x3 = null;
        }
        if (numM5504x3 != null) {
            es1Var.f3652i = numM5504x3.intValue();
        }
        Long lM5483C = my0Var.m5483C();
        if (lM5483C != null) {
            es1Var.f3654k = true;
            es1Var.f3662s.when = lM5483C.longValue();
        }
        long[] jArrM5486F = my0Var.m5486F();
        if (jArrM5486F != null) {
            es1Var.f3662s.vibrate = jArrM5486F;
        }
        int[] iArrM5506z = my0Var.m5506z();
        if (iArrM5506z != null) {
            int i3 = iArrM5506z[0];
            int i4 = iArrM5506z[1];
            int i5 = iArrM5506z[2];
            Notification notification2 = es1Var.f3662s;
            notification2.ledARGB = i3;
            notification2.ledOnMS = i4;
            notification2.ledOffMS = i5;
            notification2.flags = ((i4 == 0 || i5 == 0) ? 0 : 1) | ((-2) & notification2.flags);
        }
        boolean zM5503w = my0Var.m5503w("gcm.n.default_sound");
        ?? r0 = zM5503w;
        if (my0Var.m5503w("gcm.n.default_vibrate_timings")) {
            r0 = (zM5503w ? 1 : 0) | 2;
        }
        ?? r1 = r0;
        if (my0Var.m5503w("gcm.n.default_light_settings")) {
            r1 = (r0 == true ? 1 : 0) | 4;
        }
        Notification notification3 = es1Var.f3662s;
        notification3.defaults = r1;
        if ((r1 & 4) != 0) {
            notification3.flags |= 1;
        }
        String strM5485E9 = my0Var.m5485E("gcm.n.tag");
        if (TextUtils.isEmpty(strM5485E9)) {
            strM5485E9 = "FCM-Notification:" + SystemClock.uptimeMillis();
        }
        String str2 = strM5485E9;
        if (o31Var != null) {
            try {
                Task task = o31Var.f8830c;
                do0.m2306i(task);
                Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                es1Var.m2802d(bitmap);
                cs1 cs1Var = new cs1();
                if (bitmap == null) {
                    iconCompat = null;
                    z = true;
                } else {
                    z = true;
                    iconCompat = new IconCompat(1);
                    iconCompat.f645b = bitmap;
                }
                cs1Var.f2554b = iconCompat;
                cs1Var.f2555c = null;
                cs1Var.f2556d = z;
                es1Var.m2803e(cs1Var);
            } catch (InterruptedException unused5) {
                Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                o31Var.close();
                Thread.currentThread().interrupt();
            } catch (ExecutionException e3) {
                Log.w("FirebaseMessaging", "Failed to download image: " + e3.getCause());
            } catch (TimeoutException unused6) {
                Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                o31Var.close();
            }
        }
        Log.isLoggable("FirebaseMessaging", 3);
        ((NotificationManager) ((FirebaseMessagingService) this.f8860c).getSystemService("notification")).notify(str2, 0, es1Var.m2800a());
        return true;
    }

    /* JADX INFO: renamed from: H */
    public boolean m5777H(CharSequence charSequence, int i, int i2, tt2 tt2Var) {
        if ((tt2Var.f12531c & 3) == 0) {
            u40 u40Var = (u40) this.f8861d;
            jn1 jn1VarM7594b = tt2Var.m7594b();
            int iM627b = jn1VarM7594b.m627b(8);
            if (iM627b != 0) {
                ((ByteBuffer) jn1VarM7594b.f949d).getShort(iM627b + jn1VarM7594b.f946a);
            }
            u40Var.getClass();
            ThreadLocal threadLocal = u40.f12643b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zHasGlyph = u40Var.f12644a.hasGlyph(sb.toString());
            int i3 = tt2Var.f12531c & 4;
            tt2Var.f12531c = zHasGlyph ? i3 | 2 : i3 | 1;
        }
        return (tt2Var.f12531c & 3) == 2;
    }

    /* JADX INFO: renamed from: I */
    public void m5778I(View view) {
        ((ArrayList) this.f8861d).add(view);
        w73 w73Var = (w73) this.f8859b;
        q52 q52VarM491G = RecyclerView.m491G(view);
        if (q52VarM491G != null) {
            View view2 = q52VarM491G.f10702a;
            RecyclerView recyclerView = (RecyclerView) w73Var.f13766a;
            int i = q52VarM491G.f10717p;
            if (i != -1) {
                q52VarM491G.f10716o = i;
            } else {
                WeakHashMap weakHashMap = fz2.f4305a;
                q52VarM491G.f10716o = view2.getImportantForAccessibility();
            }
            if (recyclerView.m504J()) {
                q52VarM491G.f10717p = 4;
                recyclerView.f800z0.add(q52VarM491G);
            } else {
                WeakHashMap weakHashMap2 = fz2.f4305a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public void m5779K() {
        iw2.m4271v(((ScheduledFuture) this.f8860c) != null, "Caller should have verified scheduledFuture is non-null.", new Object[0]);
        this.f8860c = null;
        iw2.m4271v(((C0980wb) this.f8861d).f13804b.remove(this), "Delayed task not found.", new Object[0]);
    }

    /* JADX INFO: renamed from: L */
    public boolean m5780L(int i, C0621mw c0621mw, C0964vw c0964vw) {
        C0643nh c0643nh = (C0643nh) this.f8860c;
        int[] iArr = c0964vw.f13617o0;
        int[] iArr2 = c0964vw.f13622t;
        c0643nh.f8467a = iArr[0];
        c0643nh.f8468b = iArr[1];
        c0643nh.f8469c = c0964vw.m8074o();
        c0643nh.f8470d = c0964vw.m8070i();
        c0643nh.f8475i = false;
        c0643nh.f8476j = i;
        boolean z = c0643nh.f8467a == 3;
        boolean z2 = c0643nh.f8468b == 3;
        boolean z3 = z && c0964vw.f13583V > 0.0f;
        boolean z4 = z2 && c0964vw.f13583V > 0.0f;
        if (z3 && iArr2[0] == 4) {
            c0643nh.f8467a = 1;
        }
        if (z4 && iArr2[1] == 4) {
            c0643nh.f8468b = 1;
        }
        c0621mw.m5474b(c0964vw, c0643nh);
        c0964vw.m8061K(c0643nh.f8471e);
        c0964vw.m8058H(c0643nh.f8472f);
        c0964vw.f13566E = c0643nh.f8474h;
        int i2 = c0643nh.f8473g;
        c0964vw.f13587Z = i2;
        c0964vw.f13566E = i2 > 0;
        c0643nh.f8476j = 0;
        return c0643nh.f8475i;
    }

    /* JADX INFO: renamed from: M */
    public Object m5781M(CharSequence charSequence, int i, int i2, int i3, boolean z, ue0 ue0Var) {
        int i4;
        char c;
        ve0 ve0Var = new ve0((ln1) ((if2) this.f8860c).f5508d);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zMo5340f = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (true) {
                if (iCharCount < i2 && i5 < i3 && zMo5340f) {
                    SparseArray sparseArray = ve0Var.f13337c.f7363a;
                    ln1 ln1Var = sparseArray == null ? null : (ln1) sparseArray.get(iCodePointAt);
                    if (ve0Var.f13335a == 2) {
                        if (ln1Var != null) {
                            ve0Var.f13337c = ln1Var;
                            ve0Var.f13340f++;
                        } else {
                            if (iCodePointAt == 65038) {
                                ve0Var.m7979a();
                            } else if (iCodePointAt != 65039) {
                                ln1 ln1Var2 = ve0Var.f13337c;
                                if (ln1Var2.f7364b != null) {
                                    if (ve0Var.f13340f != 1) {
                                        ve0Var.f13338d = ln1Var2;
                                        ve0Var.m7979a();
                                    } else if (ve0Var.m7980b()) {
                                        ve0Var.f13338d = ve0Var.f13337c;
                                        ve0Var.m7979a();
                                    } else {
                                        ve0Var.m7979a();
                                    }
                                    c = 3;
                                } else {
                                    ve0Var.m7979a();
                                }
                            }
                            c = 1;
                        }
                        c = 2;
                    } else if (ln1Var == null) {
                        ve0Var.m7979a();
                        c = 1;
                    } else {
                        ve0Var.f13335a = 2;
                        ve0Var.f13337c = ln1Var;
                        ve0Var.f13340f = 1;
                        c = 2;
                    }
                    ve0Var.f13339e = iCodePointAt;
                    if (c == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                        if (iCharCount >= i2) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i2) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c == 3) {
                        if (!z && m5777H(charSequence, i4, iCharCount, ve0Var.f13338d.f7364b)) {
                            break;
                        }
                        zMo5340f = ue0Var.mo5340f(charSequence, i4, iCharCount, ve0Var.f13338d.f7364b);
                        i5++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (ve0Var.f13335a == 2 && ve0Var.f13337c.f7364b != null && ((ve0Var.f13340f > 1 || ve0Var.m7980b()) && i5 < i3 && zMo5340f && (z || !m5777H(charSequence, i4, iCharCount, ve0Var.f13337c.f7364b)))) {
            ue0Var.mo5340f(charSequence, i4, iCharCount, ve0Var.f13337c.f7364b);
        }
        return ue0Var.mo5339c();
    }

    /* JADX INFO: renamed from: N */
    public void m5782N(String str) {
        if (str != null) {
            this.f8859b = str;
        } else {
            C0933v1.m7865l("Null backendName");
        }
    }

    /* JADX INFO: renamed from: O */
    public void m5783O(C1001ww c1001ww, int i, int i2, int i3) {
        c1001ww.getClass();
        int i4 = c1001ww.f13589a0;
        int i5 = c1001ww.f13591b0;
        c1001ww.f13589a0 = 0;
        c1001ww.f13591b0 = 0;
        c1001ww.m8061K(i2);
        c1001ww.m8058H(i3);
        if (i4 < 0) {
            c1001ww.f13589a0 = 0;
        } else {
            c1001ww.f13589a0 = i4;
        }
        if (i5 < 0) {
            c1001ww.f13591b0 = 0;
        } else {
            c1001ww.f13591b0 = i5;
        }
        C1001ww c1001ww2 = (C1001ww) this.f8861d;
        c1001ww2.f14127s0 = i;
        c1001ww2.m8365Q();
    }

    /* JADX INFO: renamed from: Q */
    public void m5784Q(View view) {
        if (((ArrayList) this.f8861d).remove(view)) {
            w73 w73Var = (w73) this.f8859b;
            q52 q52VarM491G = RecyclerView.m491G(view);
            if (q52VarM491G != null) {
                RecyclerView recyclerView = (RecyclerView) w73Var.f13766a;
                int i = q52VarM491G.f10716o;
                if (recyclerView.m504J()) {
                    q52VarM491G.f10717p = i;
                    recyclerView.f800z0.add(q52VarM491G);
                } else {
                    View view2 = q52VarM491G.f10702a;
                    WeakHashMap weakHashMap = fz2.f4305a;
                    view2.setImportantForAccessibility(i);
                }
                q52VarM491G.f10716o = 0;
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public void m5785R(C1001ww c1001ww) {
        ArrayList arrayList = (ArrayList) this.f8859b;
        arrayList.clear();
        int size = c1001ww.f14124p0.size();
        for (int i = 0; i < size; i++) {
            C0964vw c0964vw = (C0964vw) c1001ww.f14124p0.get(i);
            int[] iArr = c0964vw.f13617o0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(c0964vw);
            }
        }
        c1001ww.f14126r0.f6043b = true;
    }

    @Override // p000.t31
    /* JADX INFO: renamed from: a */
    public Bitmap mo5786a(BitmapFactory.Options options) {
        switch (this.f8858a) {
            case 28:
                return k61.m4671e(new C0572lk(AbstractC0646nk.m5638c((ByteBuffer) this.f8859b)), options, this);
            default:
                p42 p42Var = (p42) ((ja2) this.f8859b).f6097b;
                p42Var.reset();
                return k61.m4671e(p42Var, options, this);
        }
    }

    @Override // p000.t31
    /* JADX INFO: renamed from: b */
    public boolean mo5787b() {
        switch (this.f8858a) {
            case 28:
                List list = (List) this.f8860c;
                ByteBuffer byteBufferM5638c = AbstractC0646nk.m5638c((ByteBuffer) this.f8859b);
                cw1 cw1Var = (cw1) this.f8861d;
                if (byteBufferM5638c != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        try {
                            boolean zMo226d = ((q31) list.get(i)).mo226d(byteBufferM5638c, cw1Var);
                            if (zMo226d) {
                                return true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return false;
            default:
                List list2 = (List) this.f8861d;
                p42 p42Var = (p42) ((ja2) this.f8859b).f6097b;
                p42Var.reset();
                cw1 cw1Var2 = (cw1) this.f8860c;
                p42Var.mark(5242880);
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    try {
                        boolean zMo224b = ((q31) list2.get(i2)).mo224b(p42Var, cw1Var2);
                        p42Var.reset();
                        if (zMo224b) {
                            return true;
                        }
                    } catch (Throwable th2) {
                        p42Var.reset();
                        throw th2;
                    }
                }
                return false;
        }
    }

    @Override // p000.my1
    /* JADX INFO: renamed from: c */
    public boolean mo5507c(Object obj) {
        if (obj instanceof aj0) {
            ((aj0) obj).mo231d().f13947a = true;
        }
        ((bj0) this.f8860c).mo1066h(obj);
        return ((oy1) this.f8861d).mo5507c(obj);
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: d */
    public void mo2832d() {
        C0958vq c0958vq = (C0958vq) this.f8861d;
        on1 on1Var = (on1) c0958vq.f13501a.f10394c;
        on1Var.getClass();
        if (on1Var == on1.f9877a || on1Var == on1.f9878b) {
            return;
        }
        pw1.m6598c();
        try {
            pw1.m6596a();
            pw1.m6597b();
            c0958vq.f13502b.execute(new C0921uq(this));
            pw1.f10539a.getClass();
        } catch (Throwable th) {
            try {
                pw1.f10539a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: e */
    public void mo2833e(fn1 fn1Var) {
        C0958vq c0958vq = (C0958vq) this.f8861d;
        pw1.m6598c();
        try {
            pw1.m6596a();
            pw1.m6597b();
            c0958vq.f13502b.execute(new C0846sq(this, fn1Var));
            pw1.f10539a.getClass();
        } catch (Throwable th) {
            try {
                pw1.f10539a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.my1
    /* JADX INFO: renamed from: f */
    public Object mo5508f() {
        Object objMo5508f = ((oy1) this.f8861d).mo5508f();
        if (objMo5508f == null) {
            objMo5508f = ((zi0) this.f8859b).mo2722e();
            if (Log.isLoggable("FactoryPools", 2)) {
                objMo5508f.getClass().toString();
            }
        }
        if (objMo5508f instanceof aj0) {
            ((aj0) objMo5508f).mo231d().f13947a = false;
        }
        return objMo5508f;
    }

    @Override // p000.t31
    /* JADX INFO: renamed from: g */
    public void mo5788g() {
        switch (this.f8858a) {
            case 28:
                return;
            default:
                p42 p42Var = (p42) ((ja2) this.f8859b).f6097b;
                synchronized (p42Var) {
                    p42Var.f10141c = p42Var.f10139a.length;
                }
                return;
        }
    }

    @Override // p000.t31
    /* JADX INFO: renamed from: h */
    public int mo5789h() {
        switch (this.f8858a) {
            case 28:
                List list = (List) this.f8860c;
                ByteBuffer byteBufferM5638c = AbstractC0646nk.m5638c((ByteBuffer) this.f8859b);
                cw1 cw1Var = (cw1) this.f8861d;
                if (byteBufferM5638c == null) {
                    return -1;
                }
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    try {
                        int iMo228f = ((q31) list.get(i)).mo228f(byteBufferM5638c, cw1Var);
                        if (iMo228f != -1) {
                            return iMo228f;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return -1;
            default:
                List list2 = (List) this.f8861d;
                p42 p42Var = (p42) ((ja2) this.f8859b).f6097b;
                p42Var.reset();
                return e20.m2567w(list2, p42Var, (cw1) this.f8860c);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m5790i(View view, int i, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((w73) this.f8859b).f13766a;
        int childCount = i < 0 ? recyclerView.getChildCount() : m5772C(i);
        ((C0444i1) this.f8860c).m3938e(childCount, z);
        if (z) {
            m5778I(view);
        }
        recyclerView.addView(view, childCount);
        RecyclerView.m491G(view);
        ArrayList arrayList = recyclerView.f739H;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((xz2) recyclerView.f739H.get(size)).getClass();
                c52 c52Var = (c52) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) c52Var).width != -1 || ((ViewGroup.MarginLayoutParams) c52Var).height != -1) {
                    C0933v1.m7860g("Pages must fill the whole ViewPager2 (use match_parent)");
                    return;
                }
            }
        }
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: j */
    public void mo2837j(ak2 ak2Var, EnumC0505jr enumC0505jr, fn1 fn1Var) {
        pw1.m6598c();
        try {
            pw1.m6596a();
            m5797s(ak2Var, fn1Var);
            pw1.f10539a.getClass();
        } catch (Throwable th) {
            try {
                pw1.f10539a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.InterfaceC0542kr
    /* JADX INFO: renamed from: k */
    public void mo2838k(ja2 ja2Var) {
        C0958vq c0958vq = (C0958vq) this.f8861d;
        pw1.m6598c();
        try {
            pw1.m6596a();
            pw1.m6597b();
            c0958vq.f13502b.execute(new C0846sq(this, ja2Var));
            pw1.f10539a.getClass();
        } catch (Throwable th) {
            try {
                pw1.f10539a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m5791l(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((w73) this.f8859b).f13766a;
        int childCount = i < 0 ? recyclerView.getChildCount() : m5772C(i);
        ((C0444i1) this.f8860c).m3938e(childCount, z);
        if (z) {
            m5778I(view);
        }
        q52 q52VarM491G = RecyclerView.m491G(view);
        if (q52VarM491G != null) {
            if (!q52VarM491G.m6648j() && !q52VarM491G.m6653o()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + q52VarM491G + recyclerView.m542x());
            }
            q52VarM491G.f10710i &= -257;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    @Override // p000.w82
    /* JADX INFO: renamed from: m */
    public j82 mo3393m(j82 j82Var, xu1 xu1Var) {
        Drawable drawable = (Drawable) j82Var.get();
        if (drawable instanceof BitmapDrawable) {
            return ((ug1) this.f8860c).mo3393m(C0570li.m5055d((InterfaceC0533ki) this.f8859b, ((BitmapDrawable) drawable).getBitmap()), xu1Var);
        }
        if (drawable instanceof jx0) {
            return ((w11) this.f8861d).mo3393m(j82Var, xu1Var);
        }
        return null;
    }

    @Override // p000.t31
    /* JADX INFO: renamed from: n */
    public ImageHeaderParser$ImageType mo5792n() {
        switch (this.f8858a) {
            case 28:
                return e20.m2569y((List) this.f8860c, AbstractC0646nk.m5638c((ByteBuffer) this.f8859b));
            default:
                List list = (List) this.f8861d;
                p42 p42Var = (p42) ((ja2) this.f8859b).f6097b;
                p42Var.reset();
                return e20.m2568x(list, p42Var, (cw1) this.f8860c);
        }
    }

    /* JADX INFO: renamed from: o */
    public C0104cf m5793o() {
        String strConcat = ((String) this.f8859b) == null ? " backendName" : "";
        if (((nz1) this.f8861d) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new C0104cf((String) this.f8859b, (byte[]) this.f8860c, (nz1) this.f8861d);
        }
        C0933v1.m7860g("Missing required properties:".concat(strConcat));
        return null;
    }

    /* JADX INFO: renamed from: p */
    public rr1 m5794p(iw1 iw1Var, rr1 rr1Var, List list, boolean z) {
        if (!list.isEmpty() || z) {
            C0363fv c0363fvM3163t = ((C0363fv) this.f8859b).m3163t(iw1Var);
            if (z || !c0363fvM3163t.f4220a.isEmpty()) {
                if (!z && rr1Var == null && c0363fvM3163t.m3164v(iw1.f5843d) == null) {
                    return null;
                }
                C0363fv c0363fvM5768J = m5768J((ArrayList) this.f8860c, new sy2(z, list, iw1Var), iw1Var);
                if (rr1Var == null) {
                    rr1Var = jf0.f6169e;
                }
                return c0363fvM5768J.m3162q(rr1Var);
            }
        } else {
            rr1 rr1VarM3164v = ((C0363fv) this.f8859b).m3164v(iw1Var);
            if (rr1VarM3164v != null) {
                return rr1VarM3164v;
            }
            C0363fv c0363fvM3163t2 = ((C0363fv) this.f8859b).m3163t(iw1Var);
            if (!c0363fvM3163t2.f4220a.isEmpty()) {
                if (rr1Var == null && c0363fvM3163t2.m3164v(iw1.f5843d) == null) {
                    return null;
                }
                if (rr1Var == null) {
                    rr1Var = jf0.f6169e;
                }
                return c0363fvM3163t2.m3162q(rr1Var);
            }
        }
        return rr1Var;
    }

    /* JADX INFO: renamed from: q */
    public void m5795q() {
        ((C0980wb) this.f8861d).m8224e();
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f8860c;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            m5779K();
        }
    }

    /* JADX INFO: renamed from: r */
    public void m5796r() {
        Set hashSet;
        if (((bn0) this.f8859b) == null || TextUtils.isEmpty((String) this.f8860c)) {
            return;
        }
        synchronized (((dk0) this.f8861d).f3025b) {
            try {
                if (((dk0) this.f8861d).f3025b.containsKey((String) this.f8860c)) {
                    hashSet = (Set) ((dk0) this.f8861d).f3025b.get((String) this.f8860c);
                } else {
                    hashSet = new HashSet();
                    ((dk0) this.f8861d).f3025b.put((String) this.f8860c, hashSet);
                }
                if (!hashSet.contains((bn0) this.f8859b)) {
                    hashSet.add((bn0) this.f8859b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m5797s(ak2 ak2Var, fn1 fn1Var) {
        C0958vq c0958vq = (C0958vq) this.f8861d;
        d40 d40Var = c0958vq.f13508h.f6241a;
        c0958vq.f13505e.getClass();
        if (d40Var == null) {
            d40Var = null;
        }
        if (ak2Var.f312a == zj2.CANCELLED && d40Var != null) {
            if (d40Var.f2848c) {
                ak2Var = ((C0958vq) this.f8861d).f13506f.m7073a();
                fn1Var = new fn1();
            } else {
                long j = d40Var.f2847b;
                d40Var.f2846a.getClass();
                if (j - System.nanoTime() <= 0) {
                    d40Var.f2848c = true;
                    ak2Var = ((C0958vq) this.f8861d).f13506f.m7073a();
                    fn1Var = new fn1();
                }
            }
        }
        pw1.m6597b();
        ((C0958vq) this.f8861d).f13502b.execute(new C0884tq(this, ak2Var, fn1Var));
    }

    public String toString() {
        switch (this.f8858a) {
            case 11:
                return ((C0444i1) this.f8860c).toString() + ", hidden list:" + ((ArrayList) this.f8861d).size();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m5798u(int i) {
        q52 q52VarM491G;
        int iM5772C = m5772C(i);
        ((C0444i1) this.f8860c).m3939f(iM5772C);
        RecyclerView recyclerView = (RecyclerView) ((w73) this.f8859b).f13766a;
        View childAt = recyclerView.getChildAt(iM5772C);
        if (childAt != null && (q52VarM491G = RecyclerView.m491G(childAt)) != null) {
            if (q52VarM491G.m6648j() && !q52VarM491G.m6653o()) {
                throw new IllegalArgumentException("called detach on an already detached child " + q52VarM491G + recyclerView.m542x());
            }
            q52VarM491G.m6639a(256);
        }
        recyclerView.detachViewFromParent(iM5772C);
    }

    /* JADX INFO: renamed from: v */
    public void m5799v(Bundle bundle) {
        HashSet hashSet = (HashSet) this.f8860c;
        String string = ((Context) this.f8861d).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (s51.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    m5801x((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new C0961vt(8, e);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void m5800w() {
        ((ks0) this.f8859b).runOnUiThread(new RunnableC0590m1(this, 7));
    }

    /* JADX INFO: renamed from: x */
    public Object m5801x(Class cls, HashSet hashSet) {
        Object objMo412b;
        HashMap map = (HashMap) this.f8859b;
        if (v41.m7894p()) {
            try {
                v41.m7884c(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objMo412b = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                s51 s51Var = (s51) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listMo411a = s51Var.mo411a();
                if (!listMo411a.isEmpty()) {
                    for (Class cls2 : listMo411a) {
                        if (!map.containsKey(cls2)) {
                            m5801x(cls2, hashSet);
                        }
                    }
                }
                objMo412b = s51Var.mo412b((Context) this.f8861d);
                hashSet.remove(cls);
                map.put(cls, objMo412b);
            } catch (Throwable th2) {
                throw new C0961vt(8, th2);
            }
        }
        Trace.endSection();
        return objMo412b;
    }

    /* JADX INFO: renamed from: y */
    public synchronized void m5802y() {
        if (((C0463il) this.f8860c) == null) {
            this.f8860c = (C0463il) ((C1084z4) this.f8859b).apply((C0980wb) this.f8861d);
        }
    }

    /* JADX INFO: renamed from: z */
    public View m5803z(int i) {
        return ((RecyclerView) ((w73) this.f8859b).f13766a).getChildAt(m5772C(i));
    }

    /* JADX INFO: renamed from: P */
    private final void m5769P() {
    }

    public /* synthetic */ o51(Object obj, Object obj2, Object obj3, int i) {
        this.f8858a = i;
        this.f8859b = obj;
        this.f8860c = obj2;
        this.f8861d = obj3;
    }

    public /* synthetic */ o51(Object obj, Object obj2, Object obj3, int i, boolean z) {
        this.f8858a = i;
        this.f8861d = obj;
        this.f8859b = obj2;
        this.f8860c = obj3;
    }

    public o51(byte[] bArr, byte[] bArr2, BigInteger bigInteger, ym3 ym3Var) {
        this.f8858a = 3;
        this.f8861d = BigInteger.ZERO;
        this.f8860c = bigInteger;
        this.f8859b = ym3Var;
    }

    public o51(LinearLayout linearLayout, TextView textView, EditText editText, RecyclerView recyclerView, LinearProgressIndicator linearProgressIndicator, TextView textView2) {
        this.f8858a = 18;
        this.f8859b = editText;
        this.f8860c = linearProgressIndicator;
        this.f8861d = textView2;
    }

    public o51(w73 w73Var) {
        this.f8858a = 11;
        this.f8859b = w73Var;
        this.f8860c = new C0444i1();
        this.f8861d = new ArrayList();
    }

    public o51(FirebaseMessagingService firebaseMessagingService, my0 my0Var, ExecutorService executorService) {
        this.f8858a = 20;
        this.f8859b = executorService;
        this.f8860c = firebaseMessagingService;
        this.f8861d = my0Var;
    }

    public o51(C1084z4 c1084z4) {
        this.f8858a = 27;
        this.f8859b = c1084z4;
        this.f8861d = new C0980wb();
    }

    public o51(C0097c8 c0097c8, s31 s31Var) {
        this.f8858a = 4;
        this.f8861d = c0097c8;
        this.f8860c = s31Var;
        C0831sb c0831sb = new C0831sb(this, new p50(this), 1);
        this.f8859b = c0831sb;
        c0831sb.setKeepAliveTime(3L, TimeUnit.SECONDS);
    }

    public o51(Context context) {
        this.f8858a = 1;
        this.f8861d = context.getApplicationContext();
        this.f8860c = new HashSet();
        this.f8859b = new HashMap();
    }

    public o51(C1001ww c1001ww) {
        this.f8858a = 8;
        this.f8859b = new ArrayList();
        this.f8860c = new C0643nh();
        this.f8861d = c1001ww;
    }

    public o51(Context context, C0980wb c0980wb, x30 x30Var, vv2 vv2Var, mm0 mm0Var, im0 im0Var, pm0 pm0Var) {
        this.f8858a = 14;
        this.f8859b = context;
        this.f8860c = c0980wb;
        this.f8861d = x30Var;
    }

    public o51(dk0 dk0Var, t72 t72Var) {
        this.f8858a = 26;
        this.f8861d = dk0Var;
    }

    public o51(C0980wb c0980wb, Runnable runnable) {
        this.f8858a = 6;
        this.f8861d = c0980wb;
        this.f8859b = runnable;
    }

    public /* synthetic */ o51(int i) {
        this.f8858a = i;
    }

    public o51(vi1 vi1Var, ArrayList arrayList, cw1 cw1Var) {
        this.f8858a = 29;
        f40.m2929f(cw1Var, "Argument must not be null");
        this.f8860c = cw1Var;
        f40.m2929f(arrayList, "Argument must not be null");
        this.f8861d = arrayList;
        this.f8859b = new ja2(vi1Var, cw1Var);
    }

    public o51(bg0 bg0Var, lh2 lh2Var, fg0 fg0Var) {
        this.f8858a = 23;
        this.f8861d = bg0Var;
        this.f8860c = lh2Var;
        this.f8859b = fg0Var;
    }

    public o51(C0958vq c0958vq, ye3 ye3Var) {
        this.f8858a = 12;
        this.f8861d = c0958vq;
        wx0.m8388l(ye3Var, "observer");
        this.f8859b = ye3Var;
    }
}
