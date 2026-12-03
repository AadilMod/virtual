package p000;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Environment;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.aadil.virtual.R;
import com.aadil.virtual.helper.BootActivity;
import com.aadil.virtual.helper.NativeBridge;
import com.aadil.virtual.helper.PhoenixActivity;
import com.aadil.virtual.helper.RemoteLib;
import com.aadil.virtual.ui.activities.loginactivity.LoginActivity;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import org.json.JSONObject;

/* JADX INFO: renamed from: lb */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0563lb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7163a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7164b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7165c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f7166d;

    public /* synthetic */ RunnableC0563lb(r50 r50Var, C0104cf c0104cf, pt1 pt1Var, C1056yd c1056yd) {
        this.f7163a = 6;
        this.f7164b = r50Var;
        this.f7165c = c0104cf;
        this.f7166d = c1056yd;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        final long j;
        LinearLayout linearLayout;
        String strM4263m;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        TextView textView;
        Typeface typefaceM9085a;
        int i = 4;
        int i2 = 2;
        final int i3 = 1;
        final int i4 = 0;
        switch (this.f7163a) {
            case 0:
                C0600mb c0600mb = (C0600mb) this.f7164b;
                Object obj = this.f7165c;
                vm0 vm0Var = (vm0) this.f7166d;
                if (c0600mb.f7693c) {
                    return;
                }
                c0600mb.f7692b.mo2572a(obj, vm0Var);
                return;
            case 1:
                BootActivity bootActivity = (BootActivity) this.f7164b;
                String str6 = (String) this.f7165c;
                Context context = (Context) this.f7166d;
                int i5 = BootActivity.f1811d;
                if (bootActivity.isFinishing() || bootActivity.isDestroyed()) {
                    return;
                }
                TextView textView2 = bootActivity.f1812a;
                if (str6 == null) {
                    if (textView2 == null) {
                        mb1.m5284A("status");
                        throw null;
                    }
                    textView2.setText("Starting...");
                    RemoteLib.INSTANCE.markRebirth(context);
                    bootActivity.startActivity(new Intent(bootActivity, (Class<?>) PhoenixActivity.class).addFlags(268468224).putExtra("target", new Intent(bootActivity, (Class<?>) MainActivity.class)));
                    Runtime.getRuntime().exit(0);
                    return;
                }
                if (textView2 == null) {
                    mb1.m5284A("status");
                    throw null;
                }
                textView2.setText(str6);
                ProgressBar progressBar = bootActivity.f1813b;
                if (progressBar == null) {
                    mb1.m5284A("bar");
                    throw null;
                }
                progressBar.setVisibility(8);
                Button button = bootActivity.f1814c;
                if (button != null) {
                    button.setVisibility(0);
                    return;
                } else {
                    mb1.m5284A("retry");
                    throw null;
                }
            case 2:
                Context context2 = (Context) this.f7164b;
                String str7 = (String) this.f7165c;
                C0257cz c0257cz = (C0257cz) this.f7166d;
                File file = C0661nz.f8742a;
                final f11 f11Var = new f11(i2, c0257cz, context2);
                try {
                    j = C0661nz.m5746w(context2).f5291a;
                    break;
                } catch (Throwable unused) {
                    j = 0;
                }
                vt0 vt0Var = new vt0() { // from class: fz
                    @Override // p000.vt0
                    public final Object invoke(Object obj2) {
                        String message;
                        String message2;
                        String message3;
                        f11 f11Var2 = f11Var;
                        long j2 = j;
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        fu2 fu2Var = fu2.f4218a;
                        if (zBooleanValue) {
                            f11Var2.invoke(EnumC0513jz.f6454a);
                            return fu2Var;
                        }
                        Exception exc = C0661nz.f8748g;
                        vm0 vm0Var2 = exc instanceof vm0 ? (vm0) exc : null;
                        um0 um0Var = vm0Var2 != null ? vm0Var2.f13444a : null;
                        f11Var2.invoke((((um0Var == um0.INVALID_ARGUMENT || um0Var == um0.PERMISSION_DENIED || um0Var == um0.RESOURCE_EXHAUSTED || um0Var == um0.OUT_OF_RANGE || !((exc == null || (message3 = exc.getMessage()) == null || !al2.m253H(message3, "too large", true)) && (exc == null || (message2 = exc.getMessage()) == null || !al2.m253H(message2, "exceeds", true)))) && j2 > 50000) || !(exc == null || (message = exc.getMessage()) == null || !al2.m253H(message, "too large", true))) ? EnumC0513jz.f6455b : EnumC0513jz.f6456c);
                        return fu2Var;
                    }
                };
                va3 va3VarM1721e = FirebaseAuth.getInstance().m1721e();
                if (va3VarM1721e == null) {
                    vt0Var.invoke(Boolean.FALSE);
                    return;
                }
                JSONObject jSONObjectPut = new JSONObject().put("uid", va3VarM1721e.f13240b.f4863a);
                String str8 = va3VarM1721e.f13240b.f4865c;
                if (str8 == null) {
                    str8 = "";
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("name", str8);
                String str9 = va3VarM1721e.f13240b.f4868f;
                if (str9 == null) {
                    str9 = "";
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("email", str9).put("gameName", "Aadil Virtual (user report)").put("packageName", context2.getPackageName()).put("launchMode", "app").put("crashType", "manual").put("crashLog", al2.m274c0(400000, (al2.m260O(str7) ? "" : hl0.m3742g("User note: ", str7, "\n\n")).concat(C0661nz.m5747x(context2)))).put("crashTimeMillis", System.currentTimeMillis());
                Context applicationContext = context2.getApplicationContext();
                Context context3 = applicationContext == null ? context2 : applicationContext;
                jSONObjectPut3.getClass();
                C0661nz.m5713K(context3, va3VarM1721e, jSONObjectPut3, 1, "manualReports", true, vt0Var);
                return;
            case 3:
                C0257cz c0257cz2 = (C0257cz) this.f7164b;
                EnumC0513jz enumC0513jz = (EnumC0513jz) this.f7165c;
                Context context4 = (Context) this.f7166d;
                c0257cz2.m2104Y(false);
                ks0 ks0VarM3852m = c0257cz2.m3852m();
                if (ks0VarM3852m == null) {
                    return;
                }
                if (enumC0513jz == EnumC0513jz.f6454a) {
                    ns0 ns0Var = c0257cz2.f2784e0;
                    if (ns0Var != null) {
                        ns0Var.f8658f.setText("");
                    }
                    ae0.m158j(ks0VarM3852m, "check_circle", "Report sent", "Thanks! Your error log was sent to Aadil.", null, null, null, "Close", null, null, null, 16240);
                    return;
                }
                if (enumC0513jz == EnumC0513jz.f6455b) {
                    File file2 = C0661nz.f8742a;
                    C0661nz.m5742s(context4, "SERVER", "Log too long for the server", null);
                    ae0.m158j(ks0VarM3852m, "description", "Log file is too long", "This log is too big to send from the app. Tap Export file (or Share), then send the file to Aadil manually.", null, new C0829s9("Share file", new C0331f(c0257cz2, i2)), null, "Close", null, null, null, 16208);
                    return;
                } else {
                    File file3 = C0661nz.f8742a;
                    C0661nz.m5742s(context4, "SERVER", "Sending the log to the server failed (offline, or the server refused it)", null);
                    ae0.m158j(ks0VarM3852m, "error_outline", "Couldn't send", "Check your internet connection and try again, or export the file and send it to Aadil.", null, null, null, "Close", null, null, null, 16240);
                    return;
                }
            case 4:
                Context context5 = (Context) this.f7164b;
                Set set = (Set) this.f7165c;
                C0257cz c0257cz3 = (C0257cz) this.f7166d;
                File file4 = C0661nz.f8742a;
                File filesDir = context5.getFilesDir();
                List list = C0661nz.f8751j;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (set.contains((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                Iterable iterable = arrayList.isEmpty() ? list : arrayList;
                filesDir.getClass();
                C0661nz.m5711I(filesDir, "logLevels", AbstractC0617ms.m5431Q(iterable, ",", null, null, null, 62));
                C0661nz.m5725b(filesDir, "\n===== Log levels: " + C0661nz.m5741r(AbstractC0617ms.m5445e0(iterable)) + " " + new Date() + " =====\n");
                C0661nz.m5726c(context5);
                ns0 ns0Var2 = c0257cz3.f2784e0;
                if (ns0Var2 == null || (linearLayout = ns0Var2.f8653a) == null) {
                    return;
                }
                linearLayout.post(new RunnableC1114zy(c0257cz3, 2));
                return;
            case 5:
                b40.m894b((AtomicBoolean) this.f7164b, (C0430ho) this.f7165c, (vt0) this.f7166d);
                return;
            case 6:
                r50 r50Var = (r50) this.f7164b;
                C0104cf c0104cf = (C0104cf) this.f7165c;
                String str10 = c0104cf.f1676a;
                C1056yd c1056yd = (C1056yd) this.f7166d;
                r50Var.getClass();
                Logger logger = r50.f11367f;
                try {
                    ys2 ys2VarM3791a = r50Var.f11370c.m3791a(str10);
                    if (ys2VarM3791a == null) {
                        String str11 = "Transport backend '" + str10 + "' is not registered";
                        logger.warning(str11);
                        new IllegalArgumentException(str11);
                    } else {
                        r50Var.f11372e.m3030z(new v00(r50Var, c0104cf, ((C1028xm) ys2VarM3791a).m8616a(c1056yd), i3));
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    return;
                }
            case 7:
                z50 z50Var = (z50) this.f7164b;
                View view = (View) this.f7165c;
                v50 v50Var = (v50) this.f7166d;
                z50Var.f15252a.endViewTransition(view);
                v50Var.m6621e();
                return;
            case 8:
                s80 s80Var = (s80) this.f7164b;
                List list2 = (List) this.f7165c;
                Context context6 = (Context) this.f7166d;
                if (s80Var.f11863e0 == null) {
                    return;
                }
                List<s70> listM5438X = AbstractC0617ms.m5438X(list2, 12);
                ArrayList arrayList2 = new ArrayList(AbstractC0699os.m6302H(listM5438X, 10));
                for (s70 s70Var : listM5438X) {
                    boolean zEquals = s70Var.f11852a.equals(s80Var.f11867i0);
                    String strConcat = s70Var.f11852a;
                    if (zEquals) {
                        strConcat = "✓  ".concat(strConcat);
                    }
                    arrayList2.add(new C0829s9(strConcat, new C0561l9(i, s80Var, s70Var)));
                }
                ArrayList arrayListM5434T = AbstractC0617ms.m5434T(arrayList2, new C0829s9("Change folder", new k80(s80Var, i4)));
                ks0 ks0VarM3840Q = s80Var.m3840Q();
                if (list2.isEmpty()) {
                    context6.getClass();
                    strM4263m = iw2.m4263m(context6);
                    str = "No .so file in ";
                    str2 = " yet. Put your library there, or change the folder.";
                } else {
                    context6.getClass();
                    strM4263m = iw2.m4263m(context6);
                    str = "Folder: ";
                    str2 = "  (newest first)";
                }
                ae0.m158j(ks0VarM3840Q, "folder_open", "Choose your library", hl0.m3742g(str, strM4263m, str2), null, null, null, "Cancel", arrayListM5434T, null, null, 15728);
                return;
            case 9:
                s80 s80Var2 = (s80) this.f7164b;
                List list3 = (List) this.f7165c;
                String str12 = (String) this.f7166d;
                if (s80Var2.f11863e0 == null) {
                    return;
                }
                List<File> listM5438X2 = AbstractC0617ms.m5438X(list3, 12);
                ArrayList arrayList3 = new ArrayList(AbstractC0699os.m6302H(listM5438X2, 10));
                for (File file5 : listM5438X2) {
                    String strM5067h = mb1.m5298b(file5.getName(), s80Var2.f11867i0) ? li2.m5067h("✓  ", file5.getName()) : file5.getName();
                    strM5067h.getClass();
                    arrayList3.add(new C0829s9(strM5067h, new C0561l9(5, s80Var2, file5)));
                }
                ArrayList arrayListM5434T2 = AbstractC0617ms.m5434T(arrayList3, new C0829s9("Change folder", new k80(s80Var2, i3)));
                ks0 ks0VarM3840Q2 = s80Var2.m3840Q();
                if (list3.isEmpty()) {
                    String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
                    absolutePath.getClass();
                    String strM276e0 = al2.m276e0(al2.m267V(str12, absolutePath), '/');
                    str3 = al2.m260O(strM276e0) ? "Internal storage" : strM276e0;
                    str4 = "No .so file in ";
                    str5 = " yet. Put your library there, or change the folder.";
                } else {
                    String absolutePath2 = Environment.getExternalStorageDirectory().getAbsolutePath();
                    absolutePath2.getClass();
                    String strM276e1 = al2.m276e0(al2.m267V(str12, absolutePath2), '/');
                    str3 = al2.m260O(strM276e1) ? "Internal storage" : strM276e1;
                    str4 = "Folder for this game: ";
                    str5 = "  (newest first)";
                }
                ae0.m158j(ks0VarM3840Q2, "folder_open", "Choose your library", hl0.m3742g(str4, str3, str5), null, null, null, "Cancel", arrayListM5434T2, null, null, 15728);
                return;
            case 10:
                w10 w10Var = (w10) this.f7164b;
                dy0 dy0Var = (dy0) this.f7165c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f7166d;
                try {
                    gr0 gr0VarM6899g = r43.m6899g(w10Var.f13677b);
                    if (gr0VarM6899g == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    fr0 fr0Var = (fr0) ((ie0) gr0VarM6899g.f4455b);
                    synchronized (fr0Var.f4177d) {
                        fr0Var.f4179f = threadPoolExecutor;
                        break;
                    }
                    ((ie0) gr0VarM6899g.f4455b).mo3136d(new le0(dy0Var, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    dy0Var.mo2474q(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 11:
                FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.f7164b;
                Intent intent = (Intent) this.f7165c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f7166d;
                try {
                    firebaseMessagingService.m1755b(intent);
                    return;
                } finally {
                    taskCompletionSource.setResult(false);
                }
            case 12:
                C0463il c0463il = (C0463il) this.f7164b;
                List list4 = (List) this.f7165c;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.f7166d;
                pn2 pn2Var = (pn2) c0463il.f5648f;
                pn2Var.m6516a("writeMutations");
                C1019xd c1019xd = pn2Var.f10399a;
                fr2 fr2Var = new fr2(new Date());
                HashSet hashSet = new HashSet();
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    hashSet.add(((np1) it.next()).f8636a);
                }
                af1 af1Var = (af1) ((ob2) c1019xd.f14349b).m5841h("Locally write mutations", new t00(c1019xd, hashSet, list4, fr2Var));
                int i6 = af1Var.f231a;
                HashMap map = pn2Var.f10407i;
                Map map2 = (Map) map.get(pn2Var.f10410l);
                if (map2 == null) {
                    map2 = new HashMap();
                    map.put(pn2Var.f10410l, map2);
                }
                map2.put(Integer.valueOf(i6), taskCompletionSource2);
                pn2Var.m6517b(af1Var.f232b, null);
                pn2Var.f10400b.m5587c();
                return;
            case 13:
                Activity activity = (Activity) this.f7164b;
                View view2 = (View) this.f7165c;
                File file6 = (File) this.f7166d;
                if (activity.isFinishing() || activity.isDestroyed() || view2.getWindowToken() == null) {
                    return;
                }
                WeakHashMap weakHashMap = ro0.f11617a;
                ro0.m7070a(activity, file6);
                return;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                gv0 gv0Var = (gv0) this.f7164b;
                final String str13 = (String) this.f7165c;
                String str14 = (String) this.f7166d;
                hv0 hv0Var = hv0.f5238a;
                gv0Var.f4700b.m7180G();
                final ks0 ks0Var = gv0Var.f4699a;
                if (ks0Var.isFinishing() || ks0Var.isDestroyed()) {
                    gv0Var.m3520a();
                    return;
                }
                if (str13 == null) {
                    DialogInterfaceC0787r4 dialogInterfaceC0787r4M158j = ae0.m158j(ks0Var, "error_outline", "Couldn't create the link", "The activation link could not be created. Check your internet connection and try again.", null, new C0829s9("Try again", new bv0(gv0Var, str14, i3)), new C0829s9("Back", new bv0(gv0Var, str14, i2)), "Close", null, null, null, 16144);
                    if (dialogInterfaceC0787r4M158j == null) {
                        gv0Var.m3520a();
                        return;
                    } else {
                        hv0.m3890g(gv0Var, dialogInterfaceC0787r4M158j);
                        return;
                    }
                }
                try {
                    Object systemService = ks0Var.getSystemService("clipboard");
                    systemService.getClass();
                    ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Activation link", str13));
                    break;
                } catch (Throwable unused2) {
                }
                TextView textView3 = new TextView(ks0Var);
                textView3.setText(str13);
                textView3.setTextSize(13.0f);
                textView3.setTextColor(ks0Var.getColor(R.color.text_color2));
                textView3.setLineSpacing(do0.m2312o(ks0Var, 3), 1.0f);
                textView3.setMaxLines(3);
                textView3.setOnClickListener(new View.OnClickListener() { // from class: hd1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        int i7 = i4;
                        String str15 = str13;
                        ks0 ks0Var2 = ks0Var;
                        switch (i7) {
                            case 0:
                                try {
                                    Object systemService2 = ks0Var2.getSystemService("clipboard");
                                    systemService2.getClass();
                                    ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText("Activation link", str15));
                                    if (Build.VERSION.SDK_INT < 33) {
                                        Toast.makeText(ks0Var2, "Link copied", 0).show();
                                    }
                                } catch (Throwable unused3) {
                                    Toast.makeText(ks0Var2, "Couldn't copy the link", 0).show();
                                    return;
                                }
                                break;
                            default:
                                try {
                                    Object systemService3 = ks0Var2.getSystemService("clipboard");
                                    systemService3.getClass();
                                    ((ClipboardManager) systemService3).setPrimaryClip(ClipData.newPlainText("Activation link", str15));
                                    if (Build.VERSION.SDK_INT < 33) {
                                        Toast.makeText(ks0Var2, "Link copied", 0).show();
                                    }
                                } catch (Throwable unused4) {
                                    Toast.makeText(ks0Var2, "Couldn't copy the link", 0).show();
                                }
                                break;
                        }
                    }
                });
                TextView textView4 = new TextView(ks0Var);
                textView4.setText("content_copy");
                ThreadLocal threadLocal = z82.f15309a;
                if (ks0Var.isRestricted()) {
                    textView = textView4;
                    typefaceM9085a = null;
                } else {
                    textView = textView4;
                    typefaceM9085a = z82.m9085a(ks0Var, R.font.material_icons, new TypedValue(), 0, null, false, false);
                }
                textView.setTypeface(typefaceM9085a);
                textView.setTextSize(22.0f);
                textView.setTextColor(ks0Var.getColor(R.color.text_color));
                textView.setGravity(17);
                textView.setPadding(do0.m2312o(ks0Var, 10), do0.m2312o(ks0Var, 6), do0.m2312o(ks0Var, 4), do0.m2312o(ks0Var, 6));
                textView.setContentDescription("Copy link");
                textView.setOnClickListener(new View.OnClickListener() { // from class: hd1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        int i7 = i3;
                        String str15 = str13;
                        ks0 ks0Var2 = ks0Var;
                        switch (i7) {
                            case 0:
                                try {
                                    Object systemService2 = ks0Var2.getSystemService("clipboard");
                                    systemService2.getClass();
                                    ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText("Activation link", str15));
                                    if (Build.VERSION.SDK_INT < 33) {
                                        Toast.makeText(ks0Var2, "Link copied", 0).show();
                                    }
                                } catch (Throwable unused3) {
                                    Toast.makeText(ks0Var2, "Couldn't copy the link", 0).show();
                                    return;
                                }
                                break;
                            default:
                                try {
                                    Object systemService3 = ks0Var2.getSystemService("clipboard");
                                    systemService3.getClass();
                                    ((ClipboardManager) systemService3).setPrimaryClip(ClipData.newPlainText("Activation link", str15));
                                    if (Build.VERSION.SDK_INT < 33) {
                                        Toast.makeText(ks0Var2, "Link copied", 0).show();
                                    }
                                } catch (Throwable unused4) {
                                    Toast.makeText(ks0Var2, "Couldn't copy the link", 0).show();
                                }
                                break;
                        }
                    }
                });
                LinearLayout linearLayout2 = new LinearLayout(ks0Var);
                linearLayout2.setOrientation(0);
                linearLayout2.setGravity(16);
                linearLayout2.setBackgroundResource(R.drawable.bg_dialog_detail);
                linearLayout2.setPadding(do0.m2312o(ks0Var, 12), do0.m2312o(ks0Var, 8), do0.m2312o(ks0Var, 8), do0.m2312o(ks0Var, 8));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = do0.m2312o(ks0Var, 14);
                linearLayout2.setLayoutParams(layoutParams);
                linearLayout2.addView(textView3, new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout2.addView(textView, new LinearLayout.LayoutParams(-2, -2));
                textView3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0730pm(str13, i2));
                DialogInterfaceC0787r4 dialogInterfaceC0787r4M158j2 = ae0.m158j(ks0Var, "link", "Activate for free", "Open the link in Chrome and complete the steps. Turn off your ad blocker first, or the activation will not finish. Then come back and tap \"I've completed it\".\n\nWe have already copied the link to your clipboard. If you need to visit it again later, just paste it into your browser.", null, new C0829s9("Open in browser", new bv0(gv0Var, str13, 5)), new C0829s9("I've completed it", new bv0(gv0Var, str14, i4)), "Close", null, linearLayout2, null, 13072);
                if (dialogInterfaceC0787r4M158j2 == null) {
                    gv0Var.m3520a();
                    return;
                } else {
                    hv0.m3890g(gv0Var, dialogInterfaceC0787r4M158j2);
                    return;
                }
            case 15:
                C1019xd c1019xd2 = (C1019xd) this.f7164b;
                ug1 ug1Var = (ug1) this.f7165c;
                iw2 iw2Var = (iw2) this.f7166d;
                dv1 dv1Var = (dv1) c1019xd2.f14359l;
                int i7 = dv1Var.f3199b;
                dv1Var.f3199b = i7 + 2;
                ug1Var.f12785b = i7;
                ip2 ip2Var = new ip2(iw2Var, i7, ((ob2) c1019xd2.f14349b).m5839f().m4442a(), q22.f10639a);
                ug1Var.f12786c = ip2Var;
                ub2 ub2Var = (ub2) c1019xd2.f14357j;
                ub2Var.m7679d(ip2Var);
                int i8 = ip2Var.f5714b;
                if (i8 > ub2Var.f12728c) {
                    ub2Var.f12728c = i8;
                }
                long j2 = ip2Var.f5715c;
                if (j2 > ub2Var.f12729d) {
                    ub2Var.f12729d = j2;
                }
                ub2Var.f12731f++;
                ub2Var.m7681f();
                return;
            case 16:
                Context context7 = (Context) this.f7164b;
                LoginActivity loginActivity = (LoginActivity) this.f7165c;
                Class cls = (Class) this.f7166d;
                int i9 = LoginActivity.f1818K;
                loginActivity.runOnUiThread(new f01(loginActivity, RemoteLib.INSTANCE.sync(context7, new xf1(loginActivity, i4)), context7, cls));
                return;
            default:
                LoginActivity loginActivity2 = (LoginActivity) this.f7164b;
                String str15 = (String) this.f7165c;
                Context context8 = (Context) this.f7166d;
                int i10 = LoginActivity.f1818K;
                if (loginActivity2.isFinishing() || loginActivity2.isDestroyed()) {
                    return;
                }
                if (str15 != null) {
                    File file7 = C0661nz.f8742a;
                    context8.getClass();
                    C0661nz.m5742s(context8, "ENGINE", hl0.m3743h("Engine check failed: ", C0661nz.m5712J(str15), " | ", RemoteLib.INSTANCE.getLastDetail()), null);
                    loginActivity2.m1479s(C0661nz.m5712J(str15));
                    return;
                }
                RemoteLib remoteLib = RemoteLib.INSTANCE;
                if (remoteLib.getJustUpdated()) {
                    loginActivity2.m1480t("Starting...");
                    context8.getClass();
                    remoteLib.markRebirth(context8);
                    loginActivity2.startActivity(new Intent(loginActivity2, (Class<?>) PhoenixActivity.class).addFlags(268468224).putExtra("target", new Intent(loginActivity2, (Class<?>) LoginActivity.class)));
                    Runtime.getRuntime().exit(0);
                    return;
                }
                boolean z = loginActivity2.f1822J;
                loginActivity2.f1822J = false;
                b40 b40Var = b40.INSTANCE;
                xf1 xf1Var = new xf1(loginActivity2, i3);
                b40Var.getClass();
                b40.m906n(15000L, z, xf1Var);
                return;
        }
    }

    public /* synthetic */ RunnableC0563lb(Object obj, Object obj2, Object obj3, int i) {
        this.f7163a = i;
        this.f7164b = obj;
        this.f7165c = obj2;
        this.f7166d = obj3;
    }
}
