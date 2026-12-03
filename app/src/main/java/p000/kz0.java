package p000;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import com.aadil.virtual.R;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class kz0 {

    /* JADX INFO: renamed from: a */
    public static final Set f7004a;

    static {
        Set setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        setSynchronizedSet.getClass();
        f7004a = setSynchronizedSet;
    }

    /* JADX INFO: renamed from: a */
    public static void m4904a(final ks0 ks0Var, final int i, final s31 s31Var, final tt0 tt0Var, final tt0 tt0Var2) {
        final Context applicationContext = ks0Var.getApplicationContext();
        s31Var.m7193U("Checking Google", "Looking for Google services...", "cloud");
        new Thread(new Runnable() { // from class: fz0
            /* JADX WARN: Code duplicated, block: B:38:0x00ce  */
            /* JADX WARN: Code duplicated, block: B:40:0x00d2 A[Catch: all -> 0x00c5, TryCatch #0 {all -> 0x00c5, blocks: (B:30:0x008b, B:33:0x00af, B:44:0x00f6, B:48:0x0101, B:40:0x00d2, B:42:0x00da), top: B:58:0x0053 }] */
            /* JADX WARN: Code duplicated, block: B:42:0x00da A[Catch: all -> 0x00c5, TryCatch #0 {all -> 0x00c5, blocks: (B:30:0x008b, B:33:0x00af, B:44:0x00f6, B:48:0x0101, B:40:0x00d2, B:42:0x00da), top: B:58:0x0053 }] */
            /* JADX WARN: Code duplicated, block: B:47:0x0100  */
            /* JADX WARN: Instruction removed from duplicated block: B:42:0x00da, please report this as an issue */
            @Override // java.lang.Runnable
            public final void run() {
                nz0 nz0Var;
                nz0 nz0VarM201a;
                ks0 ks0Var2;
                boolean z;
                int i2 = i;
                final Context context = applicationContext;
                ks0 ks0Var3 = ks0Var;
                final s31 s31Var2 = s31Var;
                final tt0 tt0Var3 = tt0Var;
                final tt0 tt0Var4 = tt0Var2;
                final t52 t52Var = new t52();
                final w52 w52Var = new w52();
                try {
                    dx2 dx2Var = dx2.f3223a;
                    boolean zIsEmpty = dx2.m2433r(i2).isEmpty();
                    final boolean z2 = !zIsEmpty;
                    final boolean z3 = !zIsEmpty || dx2.m2424i(i2).isEmpty();
                    if (z3) {
                        nz0VarM201a = null;
                    } else {
                        try {
                            b62 b62Var = ag1.f268a;
                            context.getClass();
                            nz0VarM201a = ag1.m201a(context, i2);
                        } catch (Throwable unused) {
                            nz0Var = null;
                        }
                    }
                    nz0Var = nz0VarM201a;
                    w52Var.f13714a = nz0Var;
                    try {
                        if (zIsEmpty != 0) {
                            try {
                                dx2 dx2Var2 = dx2.f3223a;
                                if (dx2.m2429n(i2) || !kz0.f7004a.add(Integer.valueOf(i2))) {
                                    ks0Var2 = ks0Var3;
                                    if (zIsEmpty) {
                                        dx2 dx2Var3 = dx2.f3223a;
                                        if (!dx2.m2429n(i2)) {
                                            File file = C0661nz.f8742a;
                                            context.getClass();
                                            C0661nz.m5742s(context, "LAUNCH", "Slot " + i2 + " still has no device check-in (already retried this session): in-game Google login will fail", null);
                                        }
                                    }
                                } else {
                                    ks0Var3.runOnUiThread(new ez0(s31Var2, 0));
                                    String strM2423g = dx2.m2423g(i2);
                                    boolean zM2429n = dx2.m2429n(i2);
                                    File file2 = C0661nz.f8742a;
                                    context.getClass();
                                    ks0Var2 = ks0Var3;
                                    C0661nz.m5742s(context, "LAUNCH", "Check-in before launch in slot " + i2 + ": " + (zM2429n ? "DONE" : "FAILED (in-game Google login will fail with BadAuthentication)") + " - " + strM2423g, null);
                                    if (zM2429n && !z3) {
                                        C0661nz.m5742s(context, "LAUNCH", "Slot " + i2 + " was checked in only now; if Google login still fails, the account was added before check-in: remove and re-add it", null);
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                File file3 = C0661nz.f8742a;
                                context.getClass();
                                C0661nz.m5742s(context, "LAUNCH", "Google check failed in slot " + i2, th);
                                ks0Var3.runOnUiThread(new RunnableC0590m1(tt0Var3, 21));
                                return;
                            }
                        } else {
                            ks0Var2 = ks0Var3;
                            if (zIsEmpty) {
                                dx2 dx2Var4 = dx2.f3223a;
                                if (!dx2.m2429n(i2)) {
                                    File file4 = C0661nz.f8742a;
                                    context.getClass();
                                    C0661nz.m5742s(context, "LAUNCH", "Slot " + i2 + " still has no device check-in (already retried this session): in-game Google login will fail", null);
                                }
                            }
                        }
                        if (z3) {
                            z = false;
                        } else {
                            dx2 dx2Var5 = dx2.f3223a;
                            if (dx2.m2429n(i2)) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        t52Var.f12256a = z;
                        if (z3) {
                            File file5 = C0661nz.f8742a;
                            context.getClass();
                            C0661nz.m5742s(context, "LAUNCH", "Launching slot " + i2 + " " + (zIsEmpty == 0 ? "without Google services" : "without a Google account"), null);
                        }
                        final ks0 ks0Var4 = ks0Var2;
                        ks0Var4.runOnUiThread(new Runnable() { // from class: gz0
                            @Override // java.lang.Runnable
                            public final void run() {
                                final ks0 ks0Var5 = ks0Var4;
                                boolean zIsFinishing = ks0Var5.isFinishing();
                                s31 s31Var3 = s31Var2;
                                final tt0 tt0Var5 = tt0Var4;
                                if (zIsFinishing || ks0Var5.isDestroyed()) {
                                    s31Var3.m7180G();
                                    tt0Var5.invoke();
                                    return;
                                }
                                boolean z4 = z3;
                                tt0 tt0Var6 = tt0Var3;
                                final int i3 = 0;
                                if (z4) {
                                    kz1 kz1Var = kz1.INSTANCE;
                                    Context context2 = context;
                                    context2.getClass();
                                    kz1Var.getClass();
                                    if (!context2.getApplicationContext().getSharedPreferences("app_prefs", 0).getBoolean("hide_gms_warning", false)) {
                                        s31Var3.m7180G();
                                        View viewInflate = ks0Var5.getLayoutInflater().inflate(R.layout.dialog_gms_warning, (ViewGroup) null, false);
                                        CheckBox checkBox = (CheckBox) zx0.m9291g(viewInflate, R.id.cbDontShow);
                                        if (checkBox == null) {
                                            C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.cbDontShow)));
                                            return;
                                        }
                                        LinearLayout linearLayout = (LinearLayout) viewInflate;
                                        C0777qv c0777qv = new C0777qv(linearLayout, checkBox);
                                        if (ae0.m158j(ks0Var5, "warning", "Google login won't work", z2 ? "Google services are not added yet. Google sign-in inside the game won't work without adding Google services and an account. You can set it up now or launch anyway." : "No Google account is added. Google sign-in inside the game won't work without adding an account. You can add one now or launch anyway.", null, new C0829s9("Manage Google services", new hz0(tt0Var5, ks0Var5, c0777qv)), new C0829s9("Launch anyway", new hz0(tt0Var6, c0777qv, ks0Var5)), "Close", null, linearLayout, tt0Var5, 6928) == null) {
                                            tt0Var5.invoke();
                                            return;
                                        }
                                        return;
                                    }
                                }
                                if (t52Var.f12256a) {
                                    s31Var3.m7180G();
                                    if (ae0.m158j(ks0Var5, "warning", "Google login won't work", "Google services could not register this slot with your Google account. Google is no longer accepting the account's saved sign-in, so Google login in the game will fail.\n\nFix: open Manage Google services, remove the Google account, then add it again.", null, new C0829s9("Manage Google services", new tt0() { // from class: iz0
                                        @Override // p000.tt0
                                        public final Object invoke() {
                                            MainActivity mainActivity;
                                            int i4 = i3;
                                            fu2 fu2Var = fu2.f4218a;
                                            ks0 ks0Var6 = ks0Var5;
                                            tt0 tt0Var7 = tt0Var5;
                                            switch (i4) {
                                                case 0:
                                                    tt0Var7.invoke();
                                                    mainActivity = ks0Var6 instanceof MainActivity ? (MainActivity) ks0Var6 : null;
                                                    if (mainActivity != null) {
                                                        mainActivity.m1486s(new i01(), "gms");
                                                    }
                                                    break;
                                                default:
                                                    tt0Var7.invoke();
                                                    mainActivity = ks0Var6 instanceof MainActivity ? (MainActivity) ks0Var6 : null;
                                                    if (mainActivity != null) {
                                                        mainActivity.m1486s(new i01(), "gms");
                                                    }
                                                    break;
                                            }
                                            return fu2Var;
                                        }
                                    }), new C0829s9("Launch anyway", new jz0(tt0Var6, 0)), "Close", null, null, tt0Var5, 7952) == null) {
                                        tt0Var5.invoke();
                                        return;
                                    }
                                    return;
                                }
                                w52 w52Var2 = w52Var;
                                if (w52Var2.f13714a == null) {
                                    tt0Var6.invoke();
                                    return;
                                }
                                s31Var3.m7180G();
                                Object obj = w52Var2.f13714a;
                                obj.getClass();
                                nz0 nz0Var2 = (nz0) obj;
                                String str = nz0Var2.f8773a;
                                String str2 = nz0Var2.f8774b;
                                boolean z5 = nz0Var2.f8775c;
                                final int i4 = 1;
                                if (ae0.m158j(ks0Var5, "warning", str, str2, null, z5 ? new C0829s9("Manage Google services", new tt0() { // from class: iz0
                                    @Override // p000.tt0
                                    public final Object invoke() {
                                        MainActivity mainActivity;
                                        int i5 = i4;
                                        fu2 fu2Var = fu2.f4218a;
                                        ks0 ks0Var6 = ks0Var5;
                                        tt0 tt0Var7 = tt0Var5;
                                        switch (i5) {
                                            case 0:
                                                tt0Var7.invoke();
                                                mainActivity = ks0Var6 instanceof MainActivity ? (MainActivity) ks0Var6 : null;
                                                if (mainActivity != null) {
                                                    mainActivity.m1486s(new i01(), "gms");
                                                }
                                                break;
                                            default:
                                                tt0Var7.invoke();
                                                mainActivity = ks0Var6 instanceof MainActivity ? (MainActivity) ks0Var6 : null;
                                                if (mainActivity != null) {
                                                    mainActivity.m1486s(new i01(), "gms");
                                                }
                                                break;
                                        }
                                        return fu2Var;
                                    }
                                }) : new C0829s9("Launch", new jz0(tt0Var6, 1)), z5 ? new C0829s9("Launch anyway", new jz0(tt0Var6, 2)) : null, "Close", null, null, tt0Var5, 7952) == null) {
                                    tt0Var5.invoke();
                                }
                            }
                        });
                    } catch (Throwable th2) {
                        th = th2;
                        ks0Var3 = ks0Var2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }).start();
    }

    /* JADX INFO: renamed from: b */
    public static final void m4905b(C0777qv c0777qv, ks0 ks0Var) {
        if (((CheckBox) c0777qv.f11180b).isChecked()) {
            kz1.INSTANCE.getClass();
            ks0Var.getApplicationContext().getSharedPreferences("app_prefs", 0).edit().putBoolean("hide_gms_warning", true).apply();
        }
    }
}
