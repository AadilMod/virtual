package p000;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.aadil.virtual.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: cz */
/* JADX INFO: loaded from: classes.dex */
public final class C0257cz extends hs0 {

    /* JADX INFO: renamed from: e0 */
    public ns0 f2784e0;

    /* JADX INFO: renamed from: f0 */
    public boolean f2785f0;

    /* JADX INFO: renamed from: g0 */
    public C0097c8 f2786g0;

    /* JADX INFO: renamed from: j0 */
    public long f2789j0;

    /* JADX INFO: renamed from: l0 */
    public boolean f2791l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f2792m0;

    /* JADX INFO: renamed from: h0 */
    public final Handler f2787h0 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i0 */
    public final RunnableC0479j1 f2788i0 = new RunnableC0479j1(this, 5);

    /* JADX INFO: renamed from: k0 */
    public long f2790k0 = -1;

    /* JADX INFO: renamed from: b0 */
    public static void m2098b0(ns0 ns0Var, Boolean bool) {
        String strConcat;
        LinearLayout linearLayout = ns0Var.f8653a;
        ry0 ry0Var = ns0Var.f8662j;
        ry0 ry0Var2 = ns0Var.f8663k;
        Context applicationContext = linearLayout.getContext().getApplicationContext();
        ry0 ry0Var3 = ns0Var.f8660h;
        boolean zIsChecked = ((SwitchMaterial) ry0Var3.f11745e).isChecked();
        boolean zBooleanValue = bool != null ? bool.booleanValue() : ((SwitchMaterial) ry0Var2.f11745e).isChecked();
        ((TextView) ry0Var3.f11744d).setText(zIsChecked ? "On: crashes are recorded and sent to Aadil automatically." : "Off: crashes are not recorded or sent automatically. You can still use Report to Aadil.");
        ((TextView) ry0Var2.f11744d).setText(zBooleanValue ? "On: the log below is being recorded on this phone." : "Off: nothing new is recorded in the log.");
        File file = C0661nz.f8742a;
        applicationContext.getClass();
        File filesDir = applicationContext.getFilesDir();
        filesDir.getClass();
        String strM5741r = C0661nz.m5741r(C0661nz.m5744u(filesDir));
        TextView textView = (TextView) ry0Var.f11744d;
        if (!zBooleanValue) {
            strM5741r = strM5741r.concat(" (used when logging is turned on)");
        }
        textView.setText(strM5741r);
        ((LinearLayout) ry0Var.f11742b).setAlpha(1.0f);
        TextView textView2 = (TextView) ns0Var.f8664l.f11744d;
        File filesDir2 = applicationContext.getFilesDir();
        filesDir2.getClass();
        String strM5719Q = C0661nz.m5719Q(filesDir2);
        if (strM5719Q.length() == 0) {
            strConcat = "All tags";
        } else {
            File filesDir3 = applicationContext.getFilesDir();
            filesDir3.getClass();
            strConcat = (C0661nz.m5716N(filesDir3).optBoolean("tagExclude", false) ? "All tags except: " : "Only: ").concat(strM5719Q);
        }
        textView2.setText(strConcat);
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: D */
    public final View mo2099D(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.fragment_crash_log, viewGroup, false);
        int i = R.id.btnBack;
        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.btnBack);
        if (textView != null) {
            i = R.id.btnClear;
            MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnClear);
            if (materialButton != null) {
                i = R.id.btnExport;
                MaterialButton materialButton2 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnExport);
                if (materialButton2 != null) {
                    i = R.id.btnGuide;
                    TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.btnGuide);
                    if (textView2 != null) {
                        i = R.id.btnReport;
                        MaterialButton materialButton3 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnReport);
                        if (materialButton3 != null) {
                            i = R.id.btnShare;
                            MaterialButton materialButton4 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnShare);
                            if (materialButton4 != null) {
                                i = R.id.etNote;
                                TextInputEditText textInputEditText = (TextInputEditText) zx0.m9291g(viewInflate, R.id.etNote);
                                if (textInputEditText != null) {
                                    i = R.id.progress;
                                    ProgressBar progressBar = (ProgressBar) zx0.m9291g(viewInflate, R.id.progress);
                                    if (progressBar != null) {
                                        i = R.id.rowAutoUpload;
                                        View viewM9291g = zx0.m9291g(viewInflate, R.id.rowAutoUpload);
                                        if (viewM9291g != null) {
                                            ry0 ry0VarM7141a = ry0.m7141a(viewM9291g);
                                            SwitchMaterial switchMaterial = (SwitchMaterial) ry0VarM7141a.f11745e;
                                            View viewM9291g2 = zx0.m9291g(viewInflate, R.id.rowFloating);
                                            if (viewM9291g2 != null) {
                                                ry0 ry0VarM7141a2 = ry0.m7141a(viewM9291g2);
                                                SwitchMaterial switchMaterial2 = (SwitchMaterial) ry0VarM7141a2.f11745e;
                                                int i2 = R.id.rowLevel;
                                                View viewM9291g3 = zx0.m9291g(viewInflate, R.id.rowLevel);
                                                if (viewM9291g3 != null) {
                                                    ry0 ry0VarM7141a3 = ry0.m7141a(viewM9291g3);
                                                    i2 = R.id.rowLogging;
                                                    View viewM9291g4 = zx0.m9291g(viewInflate, R.id.rowLogging);
                                                    if (viewM9291g4 != null) {
                                                        ry0 ry0VarM7141a4 = ry0.m7141a(viewM9291g4);
                                                        SwitchMaterial switchMaterial3 = (SwitchMaterial) ry0VarM7141a4.f11745e;
                                                        i2 = R.id.rowTagFilter;
                                                        View viewM9291g5 = zx0.m9291g(viewInflate, R.id.rowTagFilter);
                                                        if (viewM9291g5 != null) {
                                                            ry0 ry0VarM7141a5 = ry0.m7141a(viewM9291g5);
                                                            i2 = R.id.rowVivoLogs;
                                                            View viewM9291g6 = zx0.m9291g(viewInflate, R.id.rowVivoLogs);
                                                            if (viewM9291g6 != null) {
                                                                ry0 ry0VarM7141a6 = ry0.m7141a(viewM9291g6);
                                                                TextView textView3 = (TextView) ry0VarM7141a6.f11743c;
                                                                LinearLayout linearLayout = (LinearLayout) ry0VarM7141a6.f11742b;
                                                                i2 = R.id.tilNote;
                                                                if (((TextInputLayout) zx0.m9291g(viewInflate, R.id.tilNote)) != null) {
                                                                    i2 = R.id.tvLocation;
                                                                    TextView textView4 = (TextView) zx0.m9291g(viewInflate, R.id.tvLocation);
                                                                    if (textView4 != null) {
                                                                        i2 = R.id.tvPreview;
                                                                        TextView textView5 = (TextView) zx0.m9291g(viewInflate, R.id.tvPreview);
                                                                        if (textView5 != null) {
                                                                            i2 = R.id.tvStats;
                                                                            TextView textView6 = (TextView) zx0.m9291g(viewInflate, R.id.tvStats);
                                                                            if (textView6 != null) {
                                                                                LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                                                                                final ns0 ns0Var = new ns0(linearLayout2, textView, materialButton, materialButton2, textView2, materialButton3, materialButton4, textInputEditText, progressBar, ry0VarM7141a, ry0VarM7141a2, ry0VarM7141a3, ry0VarM7141a4, ry0VarM7141a5, ry0VarM7141a6, textView4, textView5, textView6);
                                                                                this.f2784e0 = ns0Var;
                                                                                linearLayout2.getClass();
                                                                                do0.m2299a(linearLayout2);
                                                                                final int i3 = 0;
                                                                                textView.setOnClickListener(new View.OnClickListener(this) { // from class: ny

                                                                                    /* JADX INFO: renamed from: b */
                                                                                    public final /* synthetic */ C0257cz f8731b;

                                                                                    {
                                                                                        this.f8731b = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        Object objM7292a;
                                                                                        String strM5740q;
                                                                                        ns0 ns0Var2;
                                                                                        String string;
                                                                                        ks0 ks0VarM3852m;
                                                                                        int i4 = i3;
                                                                                        int i5 = 2;
                                                                                        int i6 = 1;
                                                                                        C0257cz c0257cz = this.f8731b;
                                                                                        switch (i4) {
                                                                                            case 0:
                                                                                                c0257cz.m3857r().m681N();
                                                                                                return;
                                                                                            case 1:
                                                                                                ks0 ks0VarM3852m2 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m2 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext = ks0VarM3852m2.getApplicationContext();
                                                                                                File file = C0661nz.f8742a;
                                                                                                applicationContext.getClass();
                                                                                                File filesDir = applicationContext.getFilesDir();
                                                                                                filesDir.getClass();
                                                                                                Set setM5744u = C0661nz.m5744u(filesDir);
                                                                                                Map mapM7722S = ui1.m7722S(new wv1("errors", new C0087bz("error", -1754827, "Crashes and failures. Smallest log.")), new wv1("warnings", new C0087bz("warning", -24576, "Things that went wrong but did not stop the app.")), new wv1("info", new C0087bz("info", -14776091, "Normal progress messages.")), new wv1("debug", new C0087bz("bug_report", -12345273, "Detailed messages for developers.")), new wv1("verbose", new C0087bz("notes", -7434605, "Everything else. Very large log.")), new wv1("google", new C0087bz("account_circle", -12417548, "Sign-in, add account and launch errors, plus lines that mention Google.")));
                                                                                                LinearLayout linearLayout3 = new LinearLayout(ks0VarM3852m2);
                                                                                                linearLayout3.setOrientation(1);
                                                                                                HashMap map = new HashMap();
                                                                                                Iterator it = C0661nz.f8751j.iterator();
                                                                                                while (it.hasNext()) {
                                                                                                    String str = (String) it.next();
                                                                                                    ry0 ry0VarM7141a7 = ry0.m7141a(ks0VarM3852m2.getLayoutInflater().inflate(R.layout.item_setting_row, (ViewGroup) linearLayout3, false));
                                                                                                    LinearLayout linearLayout4 = (LinearLayout) ry0VarM7141a7.f11742b;
                                                                                                    TextView textView7 = (TextView) ry0VarM7141a7.f11743c;
                                                                                                    SwitchMaterial switchMaterial4 = (SwitchMaterial) ry0VarM7141a7.f11745e;
                                                                                                    Iterator it2 = it;
                                                                                                    if (mapM7722S instanceof si1) {
                                                                                                        objM7292a = ((si1) mapM7722S).m7292a();
                                                                                                    } else {
                                                                                                        objM7292a = mapM7722S.get(str);
                                                                                                        if (objM7292a == null && !mapM7722S.containsKey(str)) {
                                                                                                            throw new NoSuchElementException("Key " + ((Object) str) + " is missing in the map.");
                                                                                                        }
                                                                                                    }
                                                                                                    C0087bz c0087bz = (C0087bz) objM7292a;
                                                                                                    Map map2 = mapM7722S;
                                                                                                    textView7.setText(c0087bz.f1500a);
                                                                                                    textView7.setTextColor(c0087bz.f1501b);
                                                                                                    TextView textView8 = (TextView) ry0VarM7141a7.f11746f;
                                                                                                    if (mb1.m5298b(str, "google")) {
                                                                                                        strM5740q = "Google related";
                                                                                                    } else if (mb1.m5298b(str, "verbose")) {
                                                                                                        strM5740q = "Verbose";
                                                                                                    } else {
                                                                                                        File file2 = C0661nz.f8742a;
                                                                                                        strM5740q = C0661nz.m5740q(str);
                                                                                                    }
                                                                                                    textView8.setText(strM5740q);
                                                                                                    ((TextView) ry0VarM7141a7.f11744d).setText(c0087bz.f1502c);
                                                                                                    switchMaterial4.setVisibility(0);
                                                                                                    switchMaterial4.setChecked(setM5744u.contains(str));
                                                                                                    linearLayout4.setOnClickListener(new ViewOnClickListenerC1003wy(ry0VarM7141a7, 0));
                                                                                                    map.put(str, switchMaterial4);
                                                                                                    linearLayout3.addView(linearLayout4);
                                                                                                    it = it2;
                                                                                                    mapM7722S = map2;
                                                                                                }
                                                                                                ScrollView scrollView = new ScrollView(ks0VarM3852m2);
                                                                                                scrollView.addView(linearLayout3);
                                                                                                ae0.m158j(ks0VarM3852m2, "tune", "Log levels", "Turn on everything you want recorded. More levels fill the log faster.", null, new C0829s9("Save", new C0430ho(map, applicationContext, c0257cz, 2)), null, "Cancel", null, scrollView, null, 15184);
                                                                                                return;
                                                                                            case 2:
                                                                                                ks0 ks0VarM3852m3 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m3 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext2 = ks0VarM3852m3.getApplicationContext();
                                                                                                int i7 = (int) (16.0f * c0257cz.m3841R().getResources().getDisplayMetrics().density);
                                                                                                LinearLayout linearLayout5 = new LinearLayout(ks0VarM3852m3);
                                                                                                linearLayout5.setOrientation(1);
                                                                                                linearLayout5.setPadding(i7, 0, i7, 0);
                                                                                                TextInputEditText textInputEditText2 = new TextInputEditText(ks0VarM3852m3);
                                                                                                textInputEditText2.setHint("e.g. Unity, AndroidRuntime, GameSpace");
                                                                                                File file3 = C0661nz.f8742a;
                                                                                                applicationContext2.getClass();
                                                                                                File filesDir2 = applicationContext2.getFilesDir();
                                                                                                filesDir2.getClass();
                                                                                                textInputEditText2.setText(C0661nz.m5719Q(filesDir2));
                                                                                                textInputEditText2.setSingleLine(true);
                                                                                                oj1 oj1Var = new oj1(ks0VarM3852m3, null);
                                                                                                oj1Var.setText("Exclude these tags (record everything except them)");
                                                                                                File filesDir3 = applicationContext2.getFilesDir();
                                                                                                filesDir3.getClass();
                                                                                                oj1Var.setChecked(C0661nz.m5716N(filesDir3).optBoolean("tagExclude", false));
                                                                                                linearLayout5.addView(textInputEditText2);
                                                                                                linearLayout5.addView(oj1Var);
                                                                                                ae0.m158j(ks0VarM3852m3, "filter_alt", "Filter by tag", "Type tags separated by commas. Leave empty to record all tags.", null, new C0829s9("Save", new C0966vy(textInputEditText2, oj1Var, applicationContext2, c0257cz, 0)), null, "Cancel", null, linearLayout5, null, 15184);
                                                                                                return;
                                                                                            case 3:
                                                                                                ks0 ks0VarM3852m4 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m4 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m4, "build", "Turn on logs on vivo", "vivo and iQOO phones block the system log for apps. Without it the log only shows the app's own events, so Google sign-in and game errors can't be seen.\n\n1. Open the Phone (dialer) app.\n2. Type  *#*#112#*#*  (no need to press call).\n3. In the menu that opens, turn ON the log switch (it may be called \"Log\" or \"Logging\").\n4. Close Aadil Virtual completely and open it again.\n5. Turn Logging on here, repeat the problem, then send the log.\n\nIf no menu opens, your model uses another code: open Settings > System > Developer options and set \"Logger buffer size\" to any size (not Off).\n\nWhen you are done, you can turn the vivo log switch off again the same way.", null, new C0829s9("Open Phone app", new C0817ry(c0257cz, ks0VarM3852m4)), null, "Close", null, null, null, 16208);
                                                                                                return;
                                                                                            case 4:
                                                                                                c0257cz.m2102W(false);
                                                                                                return;
                                                                                            case 5:
                                                                                                c0257cz.m2102W(true);
                                                                                                return;
                                                                                            case 6:
                                                                                                if (c0257cz.f2785f0 || (ns0Var2 = c0257cz.f2784e0) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                    Toast.makeText(c0257cz.m3841R(), "Sign in required", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                Editable text = ns0Var2.f8658f.getText();
                                                                                                String string2 = (text == null || (string = text.toString()) == null) ? null : al2.m275d0(string).toString();
                                                                                                if (string2 == null) {
                                                                                                    string2 = "";
                                                                                                }
                                                                                                Context applicationContext3 = c0257cz.m3841R().getApplicationContext();
                                                                                                Object systemService = applicationContext3.getSystemService("input_method");
                                                                                                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                                                                                                if (inputMethodManager != null) {
                                                                                                    inputMethodManager.hideSoftInputFromWindow(ns0Var2.f8653a.getWindowToken(), 0);
                                                                                                }
                                                                                                c0257cz.m2104Y(true);
                                                                                                new Thread(new RunnableC0563lb(applicationContext3, string2, c0257cz, i5)).start();
                                                                                                return;
                                                                                            case 7:
                                                                                                if (c0257cz.f2785f0 || (ks0VarM3852m = c0257cz.m3852m()) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m, "delete_sweep", "Clear log?", "This removes all saved errors from this phone. Then repeat the problem and send a fresh, clean log.", null, new C0829s9("Clear", new C0817ry(ks0VarM3852m, c0257cz)), null, "Cancel", null, null, null, 15952);
                                                                                                return;
                                                                                            default:
                                                                                                Context contextM3854o = c0257cz.m3854o();
                                                                                                if (contextM3854o == null) {
                                                                                                    return;
                                                                                                }
                                                                                                C0598m9.INSTANCE.getClass();
                                                                                                String strResolve = C0598m9.m5277i().resolve("bugreport");
                                                                                                if (!al2.m260O(strResolve)) {
                                                                                                    do0.m2317y(contextM3854o, strResolve);
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext4 = contextM3854o.getApplicationContext();
                                                                                                applicationContext4.getClass();
                                                                                                C0598m9.m5279k(applicationContext4, new C0782r(applicationContext4, i6));
                                                                                                return;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                final int i4 = 4;
                                                                                materialButton2.setOnClickListener(new View.OnClickListener(this) { // from class: ny

                                                                                    /* JADX INFO: renamed from: b */
                                                                                    public final /* synthetic */ C0257cz f8731b;

                                                                                    {
                                                                                        this.f8731b = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        Object objM7292a;
                                                                                        String strM5740q;
                                                                                        ns0 ns0Var2;
                                                                                        String string;
                                                                                        ks0 ks0VarM3852m;
                                                                                        int i5 = i4;
                                                                                        int i6 = 2;
                                                                                        int i7 = 1;
                                                                                        C0257cz c0257cz = this.f8731b;
                                                                                        switch (i5) {
                                                                                            case 0:
                                                                                                c0257cz.m3857r().m681N();
                                                                                                return;
                                                                                            case 1:
                                                                                                ks0 ks0VarM3852m2 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m2 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext = ks0VarM3852m2.getApplicationContext();
                                                                                                File file = C0661nz.f8742a;
                                                                                                applicationContext.getClass();
                                                                                                File filesDir = applicationContext.getFilesDir();
                                                                                                filesDir.getClass();
                                                                                                Set setM5744u = C0661nz.m5744u(filesDir);
                                                                                                Map mapM7722S = ui1.m7722S(new wv1("errors", new C0087bz("error", -1754827, "Crashes and failures. Smallest log.")), new wv1("warnings", new C0087bz("warning", -24576, "Things that went wrong but did not stop the app.")), new wv1("info", new C0087bz("info", -14776091, "Normal progress messages.")), new wv1("debug", new C0087bz("bug_report", -12345273, "Detailed messages for developers.")), new wv1("verbose", new C0087bz("notes", -7434605, "Everything else. Very large log.")), new wv1("google", new C0087bz("account_circle", -12417548, "Sign-in, add account and launch errors, plus lines that mention Google.")));
                                                                                                LinearLayout linearLayout3 = new LinearLayout(ks0VarM3852m2);
                                                                                                linearLayout3.setOrientation(1);
                                                                                                HashMap map = new HashMap();
                                                                                                Iterator it = C0661nz.f8751j.iterator();
                                                                                                while (it.hasNext()) {
                                                                                                    String str = (String) it.next();
                                                                                                    ry0 ry0VarM7141a7 = ry0.m7141a(ks0VarM3852m2.getLayoutInflater().inflate(R.layout.item_setting_row, (ViewGroup) linearLayout3, false));
                                                                                                    LinearLayout linearLayout4 = (LinearLayout) ry0VarM7141a7.f11742b;
                                                                                                    TextView textView7 = (TextView) ry0VarM7141a7.f11743c;
                                                                                                    SwitchMaterial switchMaterial4 = (SwitchMaterial) ry0VarM7141a7.f11745e;
                                                                                                    Iterator it2 = it;
                                                                                                    if (mapM7722S instanceof si1) {
                                                                                                        objM7292a = ((si1) mapM7722S).m7292a();
                                                                                                    } else {
                                                                                                        objM7292a = mapM7722S.get(str);
                                                                                                        if (objM7292a == null && !mapM7722S.containsKey(str)) {
                                                                                                            throw new NoSuchElementException("Key " + ((Object) str) + " is missing in the map.");
                                                                                                        }
                                                                                                    }
                                                                                                    C0087bz c0087bz = (C0087bz) objM7292a;
                                                                                                    Map map2 = mapM7722S;
                                                                                                    textView7.setText(c0087bz.f1500a);
                                                                                                    textView7.setTextColor(c0087bz.f1501b);
                                                                                                    TextView textView8 = (TextView) ry0VarM7141a7.f11746f;
                                                                                                    if (mb1.m5298b(str, "google")) {
                                                                                                        strM5740q = "Google related";
                                                                                                    } else if (mb1.m5298b(str, "verbose")) {
                                                                                                        strM5740q = "Verbose";
                                                                                                    } else {
                                                                                                        File file2 = C0661nz.f8742a;
                                                                                                        strM5740q = C0661nz.m5740q(str);
                                                                                                    }
                                                                                                    textView8.setText(strM5740q);
                                                                                                    ((TextView) ry0VarM7141a7.f11744d).setText(c0087bz.f1502c);
                                                                                                    switchMaterial4.setVisibility(0);
                                                                                                    switchMaterial4.setChecked(setM5744u.contains(str));
                                                                                                    linearLayout4.setOnClickListener(new ViewOnClickListenerC1003wy(ry0VarM7141a7, 0));
                                                                                                    map.put(str, switchMaterial4);
                                                                                                    linearLayout3.addView(linearLayout4);
                                                                                                    it = it2;
                                                                                                    mapM7722S = map2;
                                                                                                }
                                                                                                ScrollView scrollView = new ScrollView(ks0VarM3852m2);
                                                                                                scrollView.addView(linearLayout3);
                                                                                                ae0.m158j(ks0VarM3852m2, "tune", "Log levels", "Turn on everything you want recorded. More levels fill the log faster.", null, new C0829s9("Save", new C0430ho(map, applicationContext, c0257cz, 2)), null, "Cancel", null, scrollView, null, 15184);
                                                                                                return;
                                                                                            case 2:
                                                                                                ks0 ks0VarM3852m3 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m3 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext2 = ks0VarM3852m3.getApplicationContext();
                                                                                                int i8 = (int) (16.0f * c0257cz.m3841R().getResources().getDisplayMetrics().density);
                                                                                                LinearLayout linearLayout5 = new LinearLayout(ks0VarM3852m3);
                                                                                                linearLayout5.setOrientation(1);
                                                                                                linearLayout5.setPadding(i8, 0, i8, 0);
                                                                                                TextInputEditText textInputEditText2 = new TextInputEditText(ks0VarM3852m3);
                                                                                                textInputEditText2.setHint("e.g. Unity, AndroidRuntime, GameSpace");
                                                                                                File file3 = C0661nz.f8742a;
                                                                                                applicationContext2.getClass();
                                                                                                File filesDir2 = applicationContext2.getFilesDir();
                                                                                                filesDir2.getClass();
                                                                                                textInputEditText2.setText(C0661nz.m5719Q(filesDir2));
                                                                                                textInputEditText2.setSingleLine(true);
                                                                                                oj1 oj1Var = new oj1(ks0VarM3852m3, null);
                                                                                                oj1Var.setText("Exclude these tags (record everything except them)");
                                                                                                File filesDir3 = applicationContext2.getFilesDir();
                                                                                                filesDir3.getClass();
                                                                                                oj1Var.setChecked(C0661nz.m5716N(filesDir3).optBoolean("tagExclude", false));
                                                                                                linearLayout5.addView(textInputEditText2);
                                                                                                linearLayout5.addView(oj1Var);
                                                                                                ae0.m158j(ks0VarM3852m3, "filter_alt", "Filter by tag", "Type tags separated by commas. Leave empty to record all tags.", null, new C0829s9("Save", new C0966vy(textInputEditText2, oj1Var, applicationContext2, c0257cz, 0)), null, "Cancel", null, linearLayout5, null, 15184);
                                                                                                return;
                                                                                            case 3:
                                                                                                ks0 ks0VarM3852m4 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m4 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m4, "build", "Turn on logs on vivo", "vivo and iQOO phones block the system log for apps. Without it the log only shows the app's own events, so Google sign-in and game errors can't be seen.\n\n1. Open the Phone (dialer) app.\n2. Type  *#*#112#*#*  (no need to press call).\n3. In the menu that opens, turn ON the log switch (it may be called \"Log\" or \"Logging\").\n4. Close Aadil Virtual completely and open it again.\n5. Turn Logging on here, repeat the problem, then send the log.\n\nIf no menu opens, your model uses another code: open Settings > System > Developer options and set \"Logger buffer size\" to any size (not Off).\n\nWhen you are done, you can turn the vivo log switch off again the same way.", null, new C0829s9("Open Phone app", new C0817ry(c0257cz, ks0VarM3852m4)), null, "Close", null, null, null, 16208);
                                                                                                return;
                                                                                            case 4:
                                                                                                c0257cz.m2102W(false);
                                                                                                return;
                                                                                            case 5:
                                                                                                c0257cz.m2102W(true);
                                                                                                return;
                                                                                            case 6:
                                                                                                if (c0257cz.f2785f0 || (ns0Var2 = c0257cz.f2784e0) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                    Toast.makeText(c0257cz.m3841R(), "Sign in required", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                Editable text = ns0Var2.f8658f.getText();
                                                                                                String string2 = (text == null || (string = text.toString()) == null) ? null : al2.m275d0(string).toString();
                                                                                                if (string2 == null) {
                                                                                                    string2 = "";
                                                                                                }
                                                                                                Context applicationContext3 = c0257cz.m3841R().getApplicationContext();
                                                                                                Object systemService = applicationContext3.getSystemService("input_method");
                                                                                                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                                                                                                if (inputMethodManager != null) {
                                                                                                    inputMethodManager.hideSoftInputFromWindow(ns0Var2.f8653a.getWindowToken(), 0);
                                                                                                }
                                                                                                c0257cz.m2104Y(true);
                                                                                                new Thread(new RunnableC0563lb(applicationContext3, string2, c0257cz, i6)).start();
                                                                                                return;
                                                                                            case 7:
                                                                                                if (c0257cz.f2785f0 || (ks0VarM3852m = c0257cz.m3852m()) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m, "delete_sweep", "Clear log?", "This removes all saved errors from this phone. Then repeat the problem and send a fresh, clean log.", null, new C0829s9("Clear", new C0817ry(ks0VarM3852m, c0257cz)), null, "Cancel", null, null, null, 15952);
                                                                                                return;
                                                                                            default:
                                                                                                Context contextM3854o = c0257cz.m3854o();
                                                                                                if (contextM3854o == null) {
                                                                                                    return;
                                                                                                }
                                                                                                C0598m9.INSTANCE.getClass();
                                                                                                String strResolve = C0598m9.m5277i().resolve("bugreport");
                                                                                                if (!al2.m260O(strResolve)) {
                                                                                                    do0.m2317y(contextM3854o, strResolve);
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext4 = contextM3854o.getApplicationContext();
                                                                                                applicationContext4.getClass();
                                                                                                C0598m9.m5279k(applicationContext4, new C0782r(applicationContext4, i7));
                                                                                                return;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                final int i5 = 5;
                                                                                materialButton4.setOnClickListener(new View.OnClickListener(this) { // from class: ny

                                                                                    /* JADX INFO: renamed from: b */
                                                                                    public final /* synthetic */ C0257cz f8731b;

                                                                                    {
                                                                                        this.f8731b = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        Object objM7292a;
                                                                                        String strM5740q;
                                                                                        ns0 ns0Var2;
                                                                                        String string;
                                                                                        ks0 ks0VarM3852m;
                                                                                        int i6 = i5;
                                                                                        int i7 = 2;
                                                                                        int i8 = 1;
                                                                                        C0257cz c0257cz = this.f8731b;
                                                                                        switch (i6) {
                                                                                            case 0:
                                                                                                c0257cz.m3857r().m681N();
                                                                                                return;
                                                                                            case 1:
                                                                                                ks0 ks0VarM3852m2 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m2 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext = ks0VarM3852m2.getApplicationContext();
                                                                                                File file = C0661nz.f8742a;
                                                                                                applicationContext.getClass();
                                                                                                File filesDir = applicationContext.getFilesDir();
                                                                                                filesDir.getClass();
                                                                                                Set setM5744u = C0661nz.m5744u(filesDir);
                                                                                                Map mapM7722S = ui1.m7722S(new wv1("errors", new C0087bz("error", -1754827, "Crashes and failures. Smallest log.")), new wv1("warnings", new C0087bz("warning", -24576, "Things that went wrong but did not stop the app.")), new wv1("info", new C0087bz("info", -14776091, "Normal progress messages.")), new wv1("debug", new C0087bz("bug_report", -12345273, "Detailed messages for developers.")), new wv1("verbose", new C0087bz("notes", -7434605, "Everything else. Very large log.")), new wv1("google", new C0087bz("account_circle", -12417548, "Sign-in, add account and launch errors, plus lines that mention Google.")));
                                                                                                LinearLayout linearLayout3 = new LinearLayout(ks0VarM3852m2);
                                                                                                linearLayout3.setOrientation(1);
                                                                                                HashMap map = new HashMap();
                                                                                                Iterator it = C0661nz.f8751j.iterator();
                                                                                                while (it.hasNext()) {
                                                                                                    String str = (String) it.next();
                                                                                                    ry0 ry0VarM7141a7 = ry0.m7141a(ks0VarM3852m2.getLayoutInflater().inflate(R.layout.item_setting_row, (ViewGroup) linearLayout3, false));
                                                                                                    LinearLayout linearLayout4 = (LinearLayout) ry0VarM7141a7.f11742b;
                                                                                                    TextView textView7 = (TextView) ry0VarM7141a7.f11743c;
                                                                                                    SwitchMaterial switchMaterial4 = (SwitchMaterial) ry0VarM7141a7.f11745e;
                                                                                                    Iterator it2 = it;
                                                                                                    if (mapM7722S instanceof si1) {
                                                                                                        objM7292a = ((si1) mapM7722S).m7292a();
                                                                                                    } else {
                                                                                                        objM7292a = mapM7722S.get(str);
                                                                                                        if (objM7292a == null && !mapM7722S.containsKey(str)) {
                                                                                                            throw new NoSuchElementException("Key " + ((Object) str) + " is missing in the map.");
                                                                                                        }
                                                                                                    }
                                                                                                    C0087bz c0087bz = (C0087bz) objM7292a;
                                                                                                    Map map2 = mapM7722S;
                                                                                                    textView7.setText(c0087bz.f1500a);
                                                                                                    textView7.setTextColor(c0087bz.f1501b);
                                                                                                    TextView textView8 = (TextView) ry0VarM7141a7.f11746f;
                                                                                                    if (mb1.m5298b(str, "google")) {
                                                                                                        strM5740q = "Google related";
                                                                                                    } else if (mb1.m5298b(str, "verbose")) {
                                                                                                        strM5740q = "Verbose";
                                                                                                    } else {
                                                                                                        File file2 = C0661nz.f8742a;
                                                                                                        strM5740q = C0661nz.m5740q(str);
                                                                                                    }
                                                                                                    textView8.setText(strM5740q);
                                                                                                    ((TextView) ry0VarM7141a7.f11744d).setText(c0087bz.f1502c);
                                                                                                    switchMaterial4.setVisibility(0);
                                                                                                    switchMaterial4.setChecked(setM5744u.contains(str));
                                                                                                    linearLayout4.setOnClickListener(new ViewOnClickListenerC1003wy(ry0VarM7141a7, 0));
                                                                                                    map.put(str, switchMaterial4);
                                                                                                    linearLayout3.addView(linearLayout4);
                                                                                                    it = it2;
                                                                                                    mapM7722S = map2;
                                                                                                }
                                                                                                ScrollView scrollView = new ScrollView(ks0VarM3852m2);
                                                                                                scrollView.addView(linearLayout3);
                                                                                                ae0.m158j(ks0VarM3852m2, "tune", "Log levels", "Turn on everything you want recorded. More levels fill the log faster.", null, new C0829s9("Save", new C0430ho(map, applicationContext, c0257cz, 2)), null, "Cancel", null, scrollView, null, 15184);
                                                                                                return;
                                                                                            case 2:
                                                                                                ks0 ks0VarM3852m3 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m3 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext2 = ks0VarM3852m3.getApplicationContext();
                                                                                                int i9 = (int) (16.0f * c0257cz.m3841R().getResources().getDisplayMetrics().density);
                                                                                                LinearLayout linearLayout5 = new LinearLayout(ks0VarM3852m3);
                                                                                                linearLayout5.setOrientation(1);
                                                                                                linearLayout5.setPadding(i9, 0, i9, 0);
                                                                                                TextInputEditText textInputEditText2 = new TextInputEditText(ks0VarM3852m3);
                                                                                                textInputEditText2.setHint("e.g. Unity, AndroidRuntime, GameSpace");
                                                                                                File file3 = C0661nz.f8742a;
                                                                                                applicationContext2.getClass();
                                                                                                File filesDir2 = applicationContext2.getFilesDir();
                                                                                                filesDir2.getClass();
                                                                                                textInputEditText2.setText(C0661nz.m5719Q(filesDir2));
                                                                                                textInputEditText2.setSingleLine(true);
                                                                                                oj1 oj1Var = new oj1(ks0VarM3852m3, null);
                                                                                                oj1Var.setText("Exclude these tags (record everything except them)");
                                                                                                File filesDir3 = applicationContext2.getFilesDir();
                                                                                                filesDir3.getClass();
                                                                                                oj1Var.setChecked(C0661nz.m5716N(filesDir3).optBoolean("tagExclude", false));
                                                                                                linearLayout5.addView(textInputEditText2);
                                                                                                linearLayout5.addView(oj1Var);
                                                                                                ae0.m158j(ks0VarM3852m3, "filter_alt", "Filter by tag", "Type tags separated by commas. Leave empty to record all tags.", null, new C0829s9("Save", new C0966vy(textInputEditText2, oj1Var, applicationContext2, c0257cz, 0)), null, "Cancel", null, linearLayout5, null, 15184);
                                                                                                return;
                                                                                            case 3:
                                                                                                ks0 ks0VarM3852m4 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m4 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m4, "build", "Turn on logs on vivo", "vivo and iQOO phones block the system log for apps. Without it the log only shows the app's own events, so Google sign-in and game errors can't be seen.\n\n1. Open the Phone (dialer) app.\n2. Type  *#*#112#*#*  (no need to press call).\n3. In the menu that opens, turn ON the log switch (it may be called \"Log\" or \"Logging\").\n4. Close Aadil Virtual completely and open it again.\n5. Turn Logging on here, repeat the problem, then send the log.\n\nIf no menu opens, your model uses another code: open Settings > System > Developer options and set \"Logger buffer size\" to any size (not Off).\n\nWhen you are done, you can turn the vivo log switch off again the same way.", null, new C0829s9("Open Phone app", new C0817ry(c0257cz, ks0VarM3852m4)), null, "Close", null, null, null, 16208);
                                                                                                return;
                                                                                            case 4:
                                                                                                c0257cz.m2102W(false);
                                                                                                return;
                                                                                            case 5:
                                                                                                c0257cz.m2102W(true);
                                                                                                return;
                                                                                            case 6:
                                                                                                if (c0257cz.f2785f0 || (ns0Var2 = c0257cz.f2784e0) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                    Toast.makeText(c0257cz.m3841R(), "Sign in required", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                Editable text = ns0Var2.f8658f.getText();
                                                                                                String string2 = (text == null || (string = text.toString()) == null) ? null : al2.m275d0(string).toString();
                                                                                                if (string2 == null) {
                                                                                                    string2 = "";
                                                                                                }
                                                                                                Context applicationContext3 = c0257cz.m3841R().getApplicationContext();
                                                                                                Object systemService = applicationContext3.getSystemService("input_method");
                                                                                                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                                                                                                if (inputMethodManager != null) {
                                                                                                    inputMethodManager.hideSoftInputFromWindow(ns0Var2.f8653a.getWindowToken(), 0);
                                                                                                }
                                                                                                c0257cz.m2104Y(true);
                                                                                                new Thread(new RunnableC0563lb(applicationContext3, string2, c0257cz, i7)).start();
                                                                                                return;
                                                                                            case 7:
                                                                                                if (c0257cz.f2785f0 || (ks0VarM3852m = c0257cz.m3852m()) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m, "delete_sweep", "Clear log?", "This removes all saved errors from this phone. Then repeat the problem and send a fresh, clean log.", null, new C0829s9("Clear", new C0817ry(ks0VarM3852m, c0257cz)), null, "Cancel", null, null, null, 15952);
                                                                                                return;
                                                                                            default:
                                                                                                Context contextM3854o = c0257cz.m3854o();
                                                                                                if (contextM3854o == null) {
                                                                                                    return;
                                                                                                }
                                                                                                C0598m9.INSTANCE.getClass();
                                                                                                String strResolve = C0598m9.m5277i().resolve("bugreport");
                                                                                                if (!al2.m260O(strResolve)) {
                                                                                                    do0.m2317y(contextM3854o, strResolve);
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext4 = contextM3854o.getApplicationContext();
                                                                                                applicationContext4.getClass();
                                                                                                C0598m9.m5279k(applicationContext4, new C0782r(applicationContext4, i8));
                                                                                                return;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                final int i6 = 6;
                                                                                materialButton3.setOnClickListener(new View.OnClickListener(this) { // from class: ny

                                                                                    /* JADX INFO: renamed from: b */
                                                                                    public final /* synthetic */ C0257cz f8731b;

                                                                                    {
                                                                                        this.f8731b = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        Object objM7292a;
                                                                                        String strM5740q;
                                                                                        ns0 ns0Var2;
                                                                                        String string;
                                                                                        ks0 ks0VarM3852m;
                                                                                        int i7 = i6;
                                                                                        int i8 = 2;
                                                                                        int i9 = 1;
                                                                                        C0257cz c0257cz = this.f8731b;
                                                                                        switch (i7) {
                                                                                            case 0:
                                                                                                c0257cz.m3857r().m681N();
                                                                                                return;
                                                                                            case 1:
                                                                                                ks0 ks0VarM3852m2 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m2 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext = ks0VarM3852m2.getApplicationContext();
                                                                                                File file = C0661nz.f8742a;
                                                                                                applicationContext.getClass();
                                                                                                File filesDir = applicationContext.getFilesDir();
                                                                                                filesDir.getClass();
                                                                                                Set setM5744u = C0661nz.m5744u(filesDir);
                                                                                                Map mapM7722S = ui1.m7722S(new wv1("errors", new C0087bz("error", -1754827, "Crashes and failures. Smallest log.")), new wv1("warnings", new C0087bz("warning", -24576, "Things that went wrong but did not stop the app.")), new wv1("info", new C0087bz("info", -14776091, "Normal progress messages.")), new wv1("debug", new C0087bz("bug_report", -12345273, "Detailed messages for developers.")), new wv1("verbose", new C0087bz("notes", -7434605, "Everything else. Very large log.")), new wv1("google", new C0087bz("account_circle", -12417548, "Sign-in, add account and launch errors, plus lines that mention Google.")));
                                                                                                LinearLayout linearLayout3 = new LinearLayout(ks0VarM3852m2);
                                                                                                linearLayout3.setOrientation(1);
                                                                                                HashMap map = new HashMap();
                                                                                                Iterator it = C0661nz.f8751j.iterator();
                                                                                                while (it.hasNext()) {
                                                                                                    String str = (String) it.next();
                                                                                                    ry0 ry0VarM7141a7 = ry0.m7141a(ks0VarM3852m2.getLayoutInflater().inflate(R.layout.item_setting_row, (ViewGroup) linearLayout3, false));
                                                                                                    LinearLayout linearLayout4 = (LinearLayout) ry0VarM7141a7.f11742b;
                                                                                                    TextView textView7 = (TextView) ry0VarM7141a7.f11743c;
                                                                                                    SwitchMaterial switchMaterial4 = (SwitchMaterial) ry0VarM7141a7.f11745e;
                                                                                                    Iterator it2 = it;
                                                                                                    if (mapM7722S instanceof si1) {
                                                                                                        objM7292a = ((si1) mapM7722S).m7292a();
                                                                                                    } else {
                                                                                                        objM7292a = mapM7722S.get(str);
                                                                                                        if (objM7292a == null && !mapM7722S.containsKey(str)) {
                                                                                                            throw new NoSuchElementException("Key " + ((Object) str) + " is missing in the map.");
                                                                                                        }
                                                                                                    }
                                                                                                    C0087bz c0087bz = (C0087bz) objM7292a;
                                                                                                    Map map2 = mapM7722S;
                                                                                                    textView7.setText(c0087bz.f1500a);
                                                                                                    textView7.setTextColor(c0087bz.f1501b);
                                                                                                    TextView textView8 = (TextView) ry0VarM7141a7.f11746f;
                                                                                                    if (mb1.m5298b(str, "google")) {
                                                                                                        strM5740q = "Google related";
                                                                                                    } else if (mb1.m5298b(str, "verbose")) {
                                                                                                        strM5740q = "Verbose";
                                                                                                    } else {
                                                                                                        File file2 = C0661nz.f8742a;
                                                                                                        strM5740q = C0661nz.m5740q(str);
                                                                                                    }
                                                                                                    textView8.setText(strM5740q);
                                                                                                    ((TextView) ry0VarM7141a7.f11744d).setText(c0087bz.f1502c);
                                                                                                    switchMaterial4.setVisibility(0);
                                                                                                    switchMaterial4.setChecked(setM5744u.contains(str));
                                                                                                    linearLayout4.setOnClickListener(new ViewOnClickListenerC1003wy(ry0VarM7141a7, 0));
                                                                                                    map.put(str, switchMaterial4);
                                                                                                    linearLayout3.addView(linearLayout4);
                                                                                                    it = it2;
                                                                                                    mapM7722S = map2;
                                                                                                }
                                                                                                ScrollView scrollView = new ScrollView(ks0VarM3852m2);
                                                                                                scrollView.addView(linearLayout3);
                                                                                                ae0.m158j(ks0VarM3852m2, "tune", "Log levels", "Turn on everything you want recorded. More levels fill the log faster.", null, new C0829s9("Save", new C0430ho(map, applicationContext, c0257cz, 2)), null, "Cancel", null, scrollView, null, 15184);
                                                                                                return;
                                                                                            case 2:
                                                                                                ks0 ks0VarM3852m3 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m3 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext2 = ks0VarM3852m3.getApplicationContext();
                                                                                                int i10 = (int) (16.0f * c0257cz.m3841R().getResources().getDisplayMetrics().density);
                                                                                                LinearLayout linearLayout5 = new LinearLayout(ks0VarM3852m3);
                                                                                                linearLayout5.setOrientation(1);
                                                                                                linearLayout5.setPadding(i10, 0, i10, 0);
                                                                                                TextInputEditText textInputEditText2 = new TextInputEditText(ks0VarM3852m3);
                                                                                                textInputEditText2.setHint("e.g. Unity, AndroidRuntime, GameSpace");
                                                                                                File file3 = C0661nz.f8742a;
                                                                                                applicationContext2.getClass();
                                                                                                File filesDir2 = applicationContext2.getFilesDir();
                                                                                                filesDir2.getClass();
                                                                                                textInputEditText2.setText(C0661nz.m5719Q(filesDir2));
                                                                                                textInputEditText2.setSingleLine(true);
                                                                                                oj1 oj1Var = new oj1(ks0VarM3852m3, null);
                                                                                                oj1Var.setText("Exclude these tags (record everything except them)");
                                                                                                File filesDir3 = applicationContext2.getFilesDir();
                                                                                                filesDir3.getClass();
                                                                                                oj1Var.setChecked(C0661nz.m5716N(filesDir3).optBoolean("tagExclude", false));
                                                                                                linearLayout5.addView(textInputEditText2);
                                                                                                linearLayout5.addView(oj1Var);
                                                                                                ae0.m158j(ks0VarM3852m3, "filter_alt", "Filter by tag", "Type tags separated by commas. Leave empty to record all tags.", null, new C0829s9("Save", new C0966vy(textInputEditText2, oj1Var, applicationContext2, c0257cz, 0)), null, "Cancel", null, linearLayout5, null, 15184);
                                                                                                return;
                                                                                            case 3:
                                                                                                ks0 ks0VarM3852m4 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m4 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m4, "build", "Turn on logs on vivo", "vivo and iQOO phones block the system log for apps. Without it the log only shows the app's own events, so Google sign-in and game errors can't be seen.\n\n1. Open the Phone (dialer) app.\n2. Type  *#*#112#*#*  (no need to press call).\n3. In the menu that opens, turn ON the log switch (it may be called \"Log\" or \"Logging\").\n4. Close Aadil Virtual completely and open it again.\n5. Turn Logging on here, repeat the problem, then send the log.\n\nIf no menu opens, your model uses another code: open Settings > System > Developer options and set \"Logger buffer size\" to any size (not Off).\n\nWhen you are done, you can turn the vivo log switch off again the same way.", null, new C0829s9("Open Phone app", new C0817ry(c0257cz, ks0VarM3852m4)), null, "Close", null, null, null, 16208);
                                                                                                return;
                                                                                            case 4:
                                                                                                c0257cz.m2102W(false);
                                                                                                return;
                                                                                            case 5:
                                                                                                c0257cz.m2102W(true);
                                                                                                return;
                                                                                            case 6:
                                                                                                if (c0257cz.f2785f0 || (ns0Var2 = c0257cz.f2784e0) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                    Toast.makeText(c0257cz.m3841R(), "Sign in required", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                Editable text = ns0Var2.f8658f.getText();
                                                                                                String string2 = (text == null || (string = text.toString()) == null) ? null : al2.m275d0(string).toString();
                                                                                                if (string2 == null) {
                                                                                                    string2 = "";
                                                                                                }
                                                                                                Context applicationContext3 = c0257cz.m3841R().getApplicationContext();
                                                                                                Object systemService = applicationContext3.getSystemService("input_method");
                                                                                                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                                                                                                if (inputMethodManager != null) {
                                                                                                    inputMethodManager.hideSoftInputFromWindow(ns0Var2.f8653a.getWindowToken(), 0);
                                                                                                }
                                                                                                c0257cz.m2104Y(true);
                                                                                                new Thread(new RunnableC0563lb(applicationContext3, string2, c0257cz, i8)).start();
                                                                                                return;
                                                                                            case 7:
                                                                                                if (c0257cz.f2785f0 || (ks0VarM3852m = c0257cz.m3852m()) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m, "delete_sweep", "Clear log?", "This removes all saved errors from this phone. Then repeat the problem and send a fresh, clean log.", null, new C0829s9("Clear", new C0817ry(ks0VarM3852m, c0257cz)), null, "Cancel", null, null, null, 15952);
                                                                                                return;
                                                                                            default:
                                                                                                Context contextM3854o = c0257cz.m3854o();
                                                                                                if (contextM3854o == null) {
                                                                                                    return;
                                                                                                }
                                                                                                C0598m9.INSTANCE.getClass();
                                                                                                String strResolve = C0598m9.m5277i().resolve("bugreport");
                                                                                                if (!al2.m260O(strResolve)) {
                                                                                                    do0.m2317y(contextM3854o, strResolve);
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext4 = contextM3854o.getApplicationContext();
                                                                                                applicationContext4.getClass();
                                                                                                C0598m9.m5279k(applicationContext4, new C0782r(applicationContext4, i9));
                                                                                                return;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                final int i7 = 7;
                                                                                materialButton.setOnClickListener(new View.OnClickListener(this) { // from class: ny

                                                                                    /* JADX INFO: renamed from: b */
                                                                                    public final /* synthetic */ C0257cz f8731b;

                                                                                    {
                                                                                        this.f8731b = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        Object objM7292a;
                                                                                        String strM5740q;
                                                                                        ns0 ns0Var2;
                                                                                        String string;
                                                                                        ks0 ks0VarM3852m;
                                                                                        int i8 = i7;
                                                                                        int i9 = 2;
                                                                                        int i10 = 1;
                                                                                        C0257cz c0257cz = this.f8731b;
                                                                                        switch (i8) {
                                                                                            case 0:
                                                                                                c0257cz.m3857r().m681N();
                                                                                                return;
                                                                                            case 1:
                                                                                                ks0 ks0VarM3852m2 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m2 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext = ks0VarM3852m2.getApplicationContext();
                                                                                                File file = C0661nz.f8742a;
                                                                                                applicationContext.getClass();
                                                                                                File filesDir = applicationContext.getFilesDir();
                                                                                                filesDir.getClass();
                                                                                                Set setM5744u = C0661nz.m5744u(filesDir);
                                                                                                Map mapM7722S = ui1.m7722S(new wv1("errors", new C0087bz("error", -1754827, "Crashes and failures. Smallest log.")), new wv1("warnings", new C0087bz("warning", -24576, "Things that went wrong but did not stop the app.")), new wv1("info", new C0087bz("info", -14776091, "Normal progress messages.")), new wv1("debug", new C0087bz("bug_report", -12345273, "Detailed messages for developers.")), new wv1("verbose", new C0087bz("notes", -7434605, "Everything else. Very large log.")), new wv1("google", new C0087bz("account_circle", -12417548, "Sign-in, add account and launch errors, plus lines that mention Google.")));
                                                                                                LinearLayout linearLayout3 = new LinearLayout(ks0VarM3852m2);
                                                                                                linearLayout3.setOrientation(1);
                                                                                                HashMap map = new HashMap();
                                                                                                Iterator it = C0661nz.f8751j.iterator();
                                                                                                while (it.hasNext()) {
                                                                                                    String str = (String) it.next();
                                                                                                    ry0 ry0VarM7141a7 = ry0.m7141a(ks0VarM3852m2.getLayoutInflater().inflate(R.layout.item_setting_row, (ViewGroup) linearLayout3, false));
                                                                                                    LinearLayout linearLayout4 = (LinearLayout) ry0VarM7141a7.f11742b;
                                                                                                    TextView textView7 = (TextView) ry0VarM7141a7.f11743c;
                                                                                                    SwitchMaterial switchMaterial4 = (SwitchMaterial) ry0VarM7141a7.f11745e;
                                                                                                    Iterator it2 = it;
                                                                                                    if (mapM7722S instanceof si1) {
                                                                                                        objM7292a = ((si1) mapM7722S).m7292a();
                                                                                                    } else {
                                                                                                        objM7292a = mapM7722S.get(str);
                                                                                                        if (objM7292a == null && !mapM7722S.containsKey(str)) {
                                                                                                            throw new NoSuchElementException("Key " + ((Object) str) + " is missing in the map.");
                                                                                                        }
                                                                                                    }
                                                                                                    C0087bz c0087bz = (C0087bz) objM7292a;
                                                                                                    Map map2 = mapM7722S;
                                                                                                    textView7.setText(c0087bz.f1500a);
                                                                                                    textView7.setTextColor(c0087bz.f1501b);
                                                                                                    TextView textView8 = (TextView) ry0VarM7141a7.f11746f;
                                                                                                    if (mb1.m5298b(str, "google")) {
                                                                                                        strM5740q = "Google related";
                                                                                                    } else if (mb1.m5298b(str, "verbose")) {
                                                                                                        strM5740q = "Verbose";
                                                                                                    } else {
                                                                                                        File file2 = C0661nz.f8742a;
                                                                                                        strM5740q = C0661nz.m5740q(str);
                                                                                                    }
                                                                                                    textView8.setText(strM5740q);
                                                                                                    ((TextView) ry0VarM7141a7.f11744d).setText(c0087bz.f1502c);
                                                                                                    switchMaterial4.setVisibility(0);
                                                                                                    switchMaterial4.setChecked(setM5744u.contains(str));
                                                                                                    linearLayout4.setOnClickListener(new ViewOnClickListenerC1003wy(ry0VarM7141a7, 0));
                                                                                                    map.put(str, switchMaterial4);
                                                                                                    linearLayout3.addView(linearLayout4);
                                                                                                    it = it2;
                                                                                                    mapM7722S = map2;
                                                                                                }
                                                                                                ScrollView scrollView = new ScrollView(ks0VarM3852m2);
                                                                                                scrollView.addView(linearLayout3);
                                                                                                ae0.m158j(ks0VarM3852m2, "tune", "Log levels", "Turn on everything you want recorded. More levels fill the log faster.", null, new C0829s9("Save", new C0430ho(map, applicationContext, c0257cz, 2)), null, "Cancel", null, scrollView, null, 15184);
                                                                                                return;
                                                                                            case 2:
                                                                                                ks0 ks0VarM3852m3 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m3 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext2 = ks0VarM3852m3.getApplicationContext();
                                                                                                int i11 = (int) (16.0f * c0257cz.m3841R().getResources().getDisplayMetrics().density);
                                                                                                LinearLayout linearLayout5 = new LinearLayout(ks0VarM3852m3);
                                                                                                linearLayout5.setOrientation(1);
                                                                                                linearLayout5.setPadding(i11, 0, i11, 0);
                                                                                                TextInputEditText textInputEditText2 = new TextInputEditText(ks0VarM3852m3);
                                                                                                textInputEditText2.setHint("e.g. Unity, AndroidRuntime, GameSpace");
                                                                                                File file3 = C0661nz.f8742a;
                                                                                                applicationContext2.getClass();
                                                                                                File filesDir2 = applicationContext2.getFilesDir();
                                                                                                filesDir2.getClass();
                                                                                                textInputEditText2.setText(C0661nz.m5719Q(filesDir2));
                                                                                                textInputEditText2.setSingleLine(true);
                                                                                                oj1 oj1Var = new oj1(ks0VarM3852m3, null);
                                                                                                oj1Var.setText("Exclude these tags (record everything except them)");
                                                                                                File filesDir3 = applicationContext2.getFilesDir();
                                                                                                filesDir3.getClass();
                                                                                                oj1Var.setChecked(C0661nz.m5716N(filesDir3).optBoolean("tagExclude", false));
                                                                                                linearLayout5.addView(textInputEditText2);
                                                                                                linearLayout5.addView(oj1Var);
                                                                                                ae0.m158j(ks0VarM3852m3, "filter_alt", "Filter by tag", "Type tags separated by commas. Leave empty to record all tags.", null, new C0829s9("Save", new C0966vy(textInputEditText2, oj1Var, applicationContext2, c0257cz, 0)), null, "Cancel", null, linearLayout5, null, 15184);
                                                                                                return;
                                                                                            case 3:
                                                                                                ks0 ks0VarM3852m4 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m4 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m4, "build", "Turn on logs on vivo", "vivo and iQOO phones block the system log for apps. Without it the log only shows the app's own events, so Google sign-in and game errors can't be seen.\n\n1. Open the Phone (dialer) app.\n2. Type  *#*#112#*#*  (no need to press call).\n3. In the menu that opens, turn ON the log switch (it may be called \"Log\" or \"Logging\").\n4. Close Aadil Virtual completely and open it again.\n5. Turn Logging on here, repeat the problem, then send the log.\n\nIf no menu opens, your model uses another code: open Settings > System > Developer options and set \"Logger buffer size\" to any size (not Off).\n\nWhen you are done, you can turn the vivo log switch off again the same way.", null, new C0829s9("Open Phone app", new C0817ry(c0257cz, ks0VarM3852m4)), null, "Close", null, null, null, 16208);
                                                                                                return;
                                                                                            case 4:
                                                                                                c0257cz.m2102W(false);
                                                                                                return;
                                                                                            case 5:
                                                                                                c0257cz.m2102W(true);
                                                                                                return;
                                                                                            case 6:
                                                                                                if (c0257cz.f2785f0 || (ns0Var2 = c0257cz.f2784e0) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                    Toast.makeText(c0257cz.m3841R(), "Sign in required", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                Editable text = ns0Var2.f8658f.getText();
                                                                                                String string2 = (text == null || (string = text.toString()) == null) ? null : al2.m275d0(string).toString();
                                                                                                if (string2 == null) {
                                                                                                    string2 = "";
                                                                                                }
                                                                                                Context applicationContext3 = c0257cz.m3841R().getApplicationContext();
                                                                                                Object systemService = applicationContext3.getSystemService("input_method");
                                                                                                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                                                                                                if (inputMethodManager != null) {
                                                                                                    inputMethodManager.hideSoftInputFromWindow(ns0Var2.f8653a.getWindowToken(), 0);
                                                                                                }
                                                                                                c0257cz.m2104Y(true);
                                                                                                new Thread(new RunnableC0563lb(applicationContext3, string2, c0257cz, i9)).start();
                                                                                                return;
                                                                                            case 7:
                                                                                                if (c0257cz.f2785f0 || (ks0VarM3852m = c0257cz.m3852m()) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m, "delete_sweep", "Clear log?", "This removes all saved errors from this phone. Then repeat the problem and send a fresh, clean log.", null, new C0829s9("Clear", new C0817ry(ks0VarM3852m, c0257cz)), null, "Cancel", null, null, null, 15952);
                                                                                                return;
                                                                                            default:
                                                                                                Context contextM3854o = c0257cz.m3854o();
                                                                                                if (contextM3854o == null) {
                                                                                                    return;
                                                                                                }
                                                                                                C0598m9.INSTANCE.getClass();
                                                                                                String strResolve = C0598m9.m5277i().resolve("bugreport");
                                                                                                if (!al2.m260O(strResolve)) {
                                                                                                    do0.m2317y(contextM3854o, strResolve);
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext4 = contextM3854o.getApplicationContext();
                                                                                                applicationContext4.getClass();
                                                                                                C0598m9.m5279k(applicationContext4, new C0782r(applicationContext4, i10));
                                                                                                return;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                final int i8 = 8;
                                                                                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: ny

                                                                                    /* JADX INFO: renamed from: b */
                                                                                    public final /* synthetic */ C0257cz f8731b;

                                                                                    {
                                                                                        this.f8731b = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        Object objM7292a;
                                                                                        String strM5740q;
                                                                                        ns0 ns0Var2;
                                                                                        String string;
                                                                                        ks0 ks0VarM3852m;
                                                                                        int i9 = i8;
                                                                                        int i10 = 2;
                                                                                        int i11 = 1;
                                                                                        C0257cz c0257cz = this.f8731b;
                                                                                        switch (i9) {
                                                                                            case 0:
                                                                                                c0257cz.m3857r().m681N();
                                                                                                return;
                                                                                            case 1:
                                                                                                ks0 ks0VarM3852m2 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m2 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext = ks0VarM3852m2.getApplicationContext();
                                                                                                File file = C0661nz.f8742a;
                                                                                                applicationContext.getClass();
                                                                                                File filesDir = applicationContext.getFilesDir();
                                                                                                filesDir.getClass();
                                                                                                Set setM5744u = C0661nz.m5744u(filesDir);
                                                                                                Map mapM7722S = ui1.m7722S(new wv1("errors", new C0087bz("error", -1754827, "Crashes and failures. Smallest log.")), new wv1("warnings", new C0087bz("warning", -24576, "Things that went wrong but did not stop the app.")), new wv1("info", new C0087bz("info", -14776091, "Normal progress messages.")), new wv1("debug", new C0087bz("bug_report", -12345273, "Detailed messages for developers.")), new wv1("verbose", new C0087bz("notes", -7434605, "Everything else. Very large log.")), new wv1("google", new C0087bz("account_circle", -12417548, "Sign-in, add account and launch errors, plus lines that mention Google.")));
                                                                                                LinearLayout linearLayout3 = new LinearLayout(ks0VarM3852m2);
                                                                                                linearLayout3.setOrientation(1);
                                                                                                HashMap map = new HashMap();
                                                                                                Iterator it = C0661nz.f8751j.iterator();
                                                                                                while (it.hasNext()) {
                                                                                                    String str = (String) it.next();
                                                                                                    ry0 ry0VarM7141a7 = ry0.m7141a(ks0VarM3852m2.getLayoutInflater().inflate(R.layout.item_setting_row, (ViewGroup) linearLayout3, false));
                                                                                                    LinearLayout linearLayout4 = (LinearLayout) ry0VarM7141a7.f11742b;
                                                                                                    TextView textView7 = (TextView) ry0VarM7141a7.f11743c;
                                                                                                    SwitchMaterial switchMaterial4 = (SwitchMaterial) ry0VarM7141a7.f11745e;
                                                                                                    Iterator it2 = it;
                                                                                                    if (mapM7722S instanceof si1) {
                                                                                                        objM7292a = ((si1) mapM7722S).m7292a();
                                                                                                    } else {
                                                                                                        objM7292a = mapM7722S.get(str);
                                                                                                        if (objM7292a == null && !mapM7722S.containsKey(str)) {
                                                                                                            throw new NoSuchElementException("Key " + ((Object) str) + " is missing in the map.");
                                                                                                        }
                                                                                                    }
                                                                                                    C0087bz c0087bz = (C0087bz) objM7292a;
                                                                                                    Map map2 = mapM7722S;
                                                                                                    textView7.setText(c0087bz.f1500a);
                                                                                                    textView7.setTextColor(c0087bz.f1501b);
                                                                                                    TextView textView8 = (TextView) ry0VarM7141a7.f11746f;
                                                                                                    if (mb1.m5298b(str, "google")) {
                                                                                                        strM5740q = "Google related";
                                                                                                    } else if (mb1.m5298b(str, "verbose")) {
                                                                                                        strM5740q = "Verbose";
                                                                                                    } else {
                                                                                                        File file2 = C0661nz.f8742a;
                                                                                                        strM5740q = C0661nz.m5740q(str);
                                                                                                    }
                                                                                                    textView8.setText(strM5740q);
                                                                                                    ((TextView) ry0VarM7141a7.f11744d).setText(c0087bz.f1502c);
                                                                                                    switchMaterial4.setVisibility(0);
                                                                                                    switchMaterial4.setChecked(setM5744u.contains(str));
                                                                                                    linearLayout4.setOnClickListener(new ViewOnClickListenerC1003wy(ry0VarM7141a7, 0));
                                                                                                    map.put(str, switchMaterial4);
                                                                                                    linearLayout3.addView(linearLayout4);
                                                                                                    it = it2;
                                                                                                    mapM7722S = map2;
                                                                                                }
                                                                                                ScrollView scrollView = new ScrollView(ks0VarM3852m2);
                                                                                                scrollView.addView(linearLayout3);
                                                                                                ae0.m158j(ks0VarM3852m2, "tune", "Log levels", "Turn on everything you want recorded. More levels fill the log faster.", null, new C0829s9("Save", new C0430ho(map, applicationContext, c0257cz, 2)), null, "Cancel", null, scrollView, null, 15184);
                                                                                                return;
                                                                                            case 2:
                                                                                                ks0 ks0VarM3852m3 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m3 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext2 = ks0VarM3852m3.getApplicationContext();
                                                                                                int i12 = (int) (16.0f * c0257cz.m3841R().getResources().getDisplayMetrics().density);
                                                                                                LinearLayout linearLayout5 = new LinearLayout(ks0VarM3852m3);
                                                                                                linearLayout5.setOrientation(1);
                                                                                                linearLayout5.setPadding(i12, 0, i12, 0);
                                                                                                TextInputEditText textInputEditText2 = new TextInputEditText(ks0VarM3852m3);
                                                                                                textInputEditText2.setHint("e.g. Unity, AndroidRuntime, GameSpace");
                                                                                                File file3 = C0661nz.f8742a;
                                                                                                applicationContext2.getClass();
                                                                                                File filesDir2 = applicationContext2.getFilesDir();
                                                                                                filesDir2.getClass();
                                                                                                textInputEditText2.setText(C0661nz.m5719Q(filesDir2));
                                                                                                textInputEditText2.setSingleLine(true);
                                                                                                oj1 oj1Var = new oj1(ks0VarM3852m3, null);
                                                                                                oj1Var.setText("Exclude these tags (record everything except them)");
                                                                                                File filesDir3 = applicationContext2.getFilesDir();
                                                                                                filesDir3.getClass();
                                                                                                oj1Var.setChecked(C0661nz.m5716N(filesDir3).optBoolean("tagExclude", false));
                                                                                                linearLayout5.addView(textInputEditText2);
                                                                                                linearLayout5.addView(oj1Var);
                                                                                                ae0.m158j(ks0VarM3852m3, "filter_alt", "Filter by tag", "Type tags separated by commas. Leave empty to record all tags.", null, new C0829s9("Save", new C0966vy(textInputEditText2, oj1Var, applicationContext2, c0257cz, 0)), null, "Cancel", null, linearLayout5, null, 15184);
                                                                                                return;
                                                                                            case 3:
                                                                                                ks0 ks0VarM3852m4 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m4 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m4, "build", "Turn on logs on vivo", "vivo and iQOO phones block the system log for apps. Without it the log only shows the app's own events, so Google sign-in and game errors can't be seen.\n\n1. Open the Phone (dialer) app.\n2. Type  *#*#112#*#*  (no need to press call).\n3. In the menu that opens, turn ON the log switch (it may be called \"Log\" or \"Logging\").\n4. Close Aadil Virtual completely and open it again.\n5. Turn Logging on here, repeat the problem, then send the log.\n\nIf no menu opens, your model uses another code: open Settings > System > Developer options and set \"Logger buffer size\" to any size (not Off).\n\nWhen you are done, you can turn the vivo log switch off again the same way.", null, new C0829s9("Open Phone app", new C0817ry(c0257cz, ks0VarM3852m4)), null, "Close", null, null, null, 16208);
                                                                                                return;
                                                                                            case 4:
                                                                                                c0257cz.m2102W(false);
                                                                                                return;
                                                                                            case 5:
                                                                                                c0257cz.m2102W(true);
                                                                                                return;
                                                                                            case 6:
                                                                                                if (c0257cz.f2785f0 || (ns0Var2 = c0257cz.f2784e0) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                    Toast.makeText(c0257cz.m3841R(), "Sign in required", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                Editable text = ns0Var2.f8658f.getText();
                                                                                                String string2 = (text == null || (string = text.toString()) == null) ? null : al2.m275d0(string).toString();
                                                                                                if (string2 == null) {
                                                                                                    string2 = "";
                                                                                                }
                                                                                                Context applicationContext3 = c0257cz.m3841R().getApplicationContext();
                                                                                                Object systemService = applicationContext3.getSystemService("input_method");
                                                                                                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                                                                                                if (inputMethodManager != null) {
                                                                                                    inputMethodManager.hideSoftInputFromWindow(ns0Var2.f8653a.getWindowToken(), 0);
                                                                                                }
                                                                                                c0257cz.m2104Y(true);
                                                                                                new Thread(new RunnableC0563lb(applicationContext3, string2, c0257cz, i10)).start();
                                                                                                return;
                                                                                            case 7:
                                                                                                if (c0257cz.f2785f0 || (ks0VarM3852m = c0257cz.m3852m()) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m, "delete_sweep", "Clear log?", "This removes all saved errors from this phone. Then repeat the problem and send a fresh, clean log.", null, new C0829s9("Clear", new C0817ry(ks0VarM3852m, c0257cz)), null, "Cancel", null, null, null, 15952);
                                                                                                return;
                                                                                            default:
                                                                                                Context contextM3854o = c0257cz.m3854o();
                                                                                                if (contextM3854o == null) {
                                                                                                    return;
                                                                                                }
                                                                                                C0598m9.INSTANCE.getClass();
                                                                                                String strResolve = C0598m9.m5277i().resolve("bugreport");
                                                                                                if (!al2.m260O(strResolve)) {
                                                                                                    do0.m2317y(contextM3854o, strResolve);
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext4 = contextM3854o.getApplicationContext();
                                                                                                applicationContext4.getClass();
                                                                                                C0598m9.m5279k(applicationContext4, new C0782r(applicationContext4, i11));
                                                                                                return;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                final Context applicationContext = linearLayout2.getContext().getApplicationContext();
                                                                                ((TextView) ry0VarM7141a.f11743c).setText("cloud_upload");
                                                                                ((TextView) ry0VarM7141a.f11746f).setText("Auto-upload crash reports");
                                                                                final int i9 = 0;
                                                                                switchMaterial.setVisibility(0);
                                                                                final int i10 = 2;
                                                                                ((LinearLayout) ry0VarM7141a.f11742b).setOnClickListener(new View.OnClickListener() { // from class: py
                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        int i11 = i10;
                                                                                        ns0 ns0Var2 = ns0Var;
                                                                                        switch (i11) {
                                                                                            case 0:
                                                                                                ((SwitchMaterial) ns0Var2.f8663k.f11745e).toggle();
                                                                                                break;
                                                                                            case 1:
                                                                                                ((SwitchMaterial) ns0Var2.f8661i.f11745e).toggle();
                                                                                                break;
                                                                                            default:
                                                                                                ((SwitchMaterial) ns0Var2.f8660h.f11745e).toggle();
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                switchMaterial.setOnCheckedChangeListener(new C0705oy(this, ns0Var, applicationContext, i9));
                                                                                ((TextView) ry0VarM7141a4.f11743c).setText("receipt_long");
                                                                                ((TextView) ry0VarM7141a4.f11746f).setText("Logging");
                                                                                switchMaterial3.setVisibility(0);
                                                                                ((LinearLayout) ry0VarM7141a4.f11742b).setOnClickListener(new View.OnClickListener() { // from class: py
                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        int i11 = i9;
                                                                                        ns0 ns0Var2 = ns0Var;
                                                                                        switch (i11) {
                                                                                            case 0:
                                                                                                ((SwitchMaterial) ns0Var2.f8663k.f11745e).toggle();
                                                                                                break;
                                                                                            case 1:
                                                                                                ((SwitchMaterial) ns0Var2.f8661i.f11745e).toggle();
                                                                                                break;
                                                                                            default:
                                                                                                ((SwitchMaterial) ns0Var2.f8660h.f11745e).toggle();
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                final int i11 = 1;
                                                                                switchMaterial3.setOnCheckedChangeListener(new C0705oy(this, ns0Var, applicationContext, i11));
                                                                                ((TextView) ry0VarM7141a3.f11743c).setText("tune");
                                                                                ((TextView) ry0VarM7141a3.f11746f).setText("Log levels");
                                                                                ((LinearLayout) ry0VarM7141a3.f11742b).setOnClickListener(new View.OnClickListener(this) { // from class: ny

                                                                                    /* JADX INFO: renamed from: b */
                                                                                    public final /* synthetic */ C0257cz f8731b;

                                                                                    {
                                                                                        this.f8731b = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        Object objM7292a;
                                                                                        String strM5740q;
                                                                                        ns0 ns0Var2;
                                                                                        String string;
                                                                                        ks0 ks0VarM3852m;
                                                                                        int i12 = i11;
                                                                                        int i13 = 2;
                                                                                        int i14 = 1;
                                                                                        C0257cz c0257cz = this.f8731b;
                                                                                        switch (i12) {
                                                                                            case 0:
                                                                                                c0257cz.m3857r().m681N();
                                                                                                return;
                                                                                            case 1:
                                                                                                ks0 ks0VarM3852m2 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m2 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext2 = ks0VarM3852m2.getApplicationContext();
                                                                                                File file = C0661nz.f8742a;
                                                                                                applicationContext2.getClass();
                                                                                                File filesDir = applicationContext2.getFilesDir();
                                                                                                filesDir.getClass();
                                                                                                Set setM5744u = C0661nz.m5744u(filesDir);
                                                                                                Map mapM7722S = ui1.m7722S(new wv1("errors", new C0087bz("error", -1754827, "Crashes and failures. Smallest log.")), new wv1("warnings", new C0087bz("warning", -24576, "Things that went wrong but did not stop the app.")), new wv1("info", new C0087bz("info", -14776091, "Normal progress messages.")), new wv1("debug", new C0087bz("bug_report", -12345273, "Detailed messages for developers.")), new wv1("verbose", new C0087bz("notes", -7434605, "Everything else. Very large log.")), new wv1("google", new C0087bz("account_circle", -12417548, "Sign-in, add account and launch errors, plus lines that mention Google.")));
                                                                                                LinearLayout linearLayout3 = new LinearLayout(ks0VarM3852m2);
                                                                                                linearLayout3.setOrientation(1);
                                                                                                HashMap map = new HashMap();
                                                                                                Iterator it = C0661nz.f8751j.iterator();
                                                                                                while (it.hasNext()) {
                                                                                                    String str = (String) it.next();
                                                                                                    ry0 ry0VarM7141a7 = ry0.m7141a(ks0VarM3852m2.getLayoutInflater().inflate(R.layout.item_setting_row, (ViewGroup) linearLayout3, false));
                                                                                                    LinearLayout linearLayout4 = (LinearLayout) ry0VarM7141a7.f11742b;
                                                                                                    TextView textView7 = (TextView) ry0VarM7141a7.f11743c;
                                                                                                    SwitchMaterial switchMaterial4 = (SwitchMaterial) ry0VarM7141a7.f11745e;
                                                                                                    Iterator it2 = it;
                                                                                                    if (mapM7722S instanceof si1) {
                                                                                                        objM7292a = ((si1) mapM7722S).m7292a();
                                                                                                    } else {
                                                                                                        objM7292a = mapM7722S.get(str);
                                                                                                        if (objM7292a == null && !mapM7722S.containsKey(str)) {
                                                                                                            throw new NoSuchElementException("Key " + ((Object) str) + " is missing in the map.");
                                                                                                        }
                                                                                                    }
                                                                                                    C0087bz c0087bz = (C0087bz) objM7292a;
                                                                                                    Map map2 = mapM7722S;
                                                                                                    textView7.setText(c0087bz.f1500a);
                                                                                                    textView7.setTextColor(c0087bz.f1501b);
                                                                                                    TextView textView8 = (TextView) ry0VarM7141a7.f11746f;
                                                                                                    if (mb1.m5298b(str, "google")) {
                                                                                                        strM5740q = "Google related";
                                                                                                    } else if (mb1.m5298b(str, "verbose")) {
                                                                                                        strM5740q = "Verbose";
                                                                                                    } else {
                                                                                                        File file2 = C0661nz.f8742a;
                                                                                                        strM5740q = C0661nz.m5740q(str);
                                                                                                    }
                                                                                                    textView8.setText(strM5740q);
                                                                                                    ((TextView) ry0VarM7141a7.f11744d).setText(c0087bz.f1502c);
                                                                                                    switchMaterial4.setVisibility(0);
                                                                                                    switchMaterial4.setChecked(setM5744u.contains(str));
                                                                                                    linearLayout4.setOnClickListener(new ViewOnClickListenerC1003wy(ry0VarM7141a7, 0));
                                                                                                    map.put(str, switchMaterial4);
                                                                                                    linearLayout3.addView(linearLayout4);
                                                                                                    it = it2;
                                                                                                    mapM7722S = map2;
                                                                                                }
                                                                                                ScrollView scrollView = new ScrollView(ks0VarM3852m2);
                                                                                                scrollView.addView(linearLayout3);
                                                                                                ae0.m158j(ks0VarM3852m2, "tune", "Log levels", "Turn on everything you want recorded. More levels fill the log faster.", null, new C0829s9("Save", new C0430ho(map, applicationContext2, c0257cz, 2)), null, "Cancel", null, scrollView, null, 15184);
                                                                                                return;
                                                                                            case 2:
                                                                                                ks0 ks0VarM3852m3 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m3 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext3 = ks0VarM3852m3.getApplicationContext();
                                                                                                int i15 = (int) (16.0f * c0257cz.m3841R().getResources().getDisplayMetrics().density);
                                                                                                LinearLayout linearLayout5 = new LinearLayout(ks0VarM3852m3);
                                                                                                linearLayout5.setOrientation(1);
                                                                                                linearLayout5.setPadding(i15, 0, i15, 0);
                                                                                                TextInputEditText textInputEditText2 = new TextInputEditText(ks0VarM3852m3);
                                                                                                textInputEditText2.setHint("e.g. Unity, AndroidRuntime, GameSpace");
                                                                                                File file3 = C0661nz.f8742a;
                                                                                                applicationContext3.getClass();
                                                                                                File filesDir2 = applicationContext3.getFilesDir();
                                                                                                filesDir2.getClass();
                                                                                                textInputEditText2.setText(C0661nz.m5719Q(filesDir2));
                                                                                                textInputEditText2.setSingleLine(true);
                                                                                                oj1 oj1Var = new oj1(ks0VarM3852m3, null);
                                                                                                oj1Var.setText("Exclude these tags (record everything except them)");
                                                                                                File filesDir3 = applicationContext3.getFilesDir();
                                                                                                filesDir3.getClass();
                                                                                                oj1Var.setChecked(C0661nz.m5716N(filesDir3).optBoolean("tagExclude", false));
                                                                                                linearLayout5.addView(textInputEditText2);
                                                                                                linearLayout5.addView(oj1Var);
                                                                                                ae0.m158j(ks0VarM3852m3, "filter_alt", "Filter by tag", "Type tags separated by commas. Leave empty to record all tags.", null, new C0829s9("Save", new C0966vy(textInputEditText2, oj1Var, applicationContext3, c0257cz, 0)), null, "Cancel", null, linearLayout5, null, 15184);
                                                                                                return;
                                                                                            case 3:
                                                                                                ks0 ks0VarM3852m4 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m4 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m4, "build", "Turn on logs on vivo", "vivo and iQOO phones block the system log for apps. Without it the log only shows the app's own events, so Google sign-in and game errors can't be seen.\n\n1. Open the Phone (dialer) app.\n2. Type  *#*#112#*#*  (no need to press call).\n3. In the menu that opens, turn ON the log switch (it may be called \"Log\" or \"Logging\").\n4. Close Aadil Virtual completely and open it again.\n5. Turn Logging on here, repeat the problem, then send the log.\n\nIf no menu opens, your model uses another code: open Settings > System > Developer options and set \"Logger buffer size\" to any size (not Off).\n\nWhen you are done, you can turn the vivo log switch off again the same way.", null, new C0829s9("Open Phone app", new C0817ry(c0257cz, ks0VarM3852m4)), null, "Close", null, null, null, 16208);
                                                                                                return;
                                                                                            case 4:
                                                                                                c0257cz.m2102W(false);
                                                                                                return;
                                                                                            case 5:
                                                                                                c0257cz.m2102W(true);
                                                                                                return;
                                                                                            case 6:
                                                                                                if (c0257cz.f2785f0 || (ns0Var2 = c0257cz.f2784e0) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                    Toast.makeText(c0257cz.m3841R(), "Sign in required", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                Editable text = ns0Var2.f8658f.getText();
                                                                                                String string2 = (text == null || (string = text.toString()) == null) ? null : al2.m275d0(string).toString();
                                                                                                if (string2 == null) {
                                                                                                    string2 = "";
                                                                                                }
                                                                                                Context applicationContext4 = c0257cz.m3841R().getApplicationContext();
                                                                                                Object systemService = applicationContext4.getSystemService("input_method");
                                                                                                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                                                                                                if (inputMethodManager != null) {
                                                                                                    inputMethodManager.hideSoftInputFromWindow(ns0Var2.f8653a.getWindowToken(), 0);
                                                                                                }
                                                                                                c0257cz.m2104Y(true);
                                                                                                new Thread(new RunnableC0563lb(applicationContext4, string2, c0257cz, i13)).start();
                                                                                                return;
                                                                                            case 7:
                                                                                                if (c0257cz.f2785f0 || (ks0VarM3852m = c0257cz.m3852m()) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m, "delete_sweep", "Clear log?", "This removes all saved errors from this phone. Then repeat the problem and send a fresh, clean log.", null, new C0829s9("Clear", new C0817ry(ks0VarM3852m, c0257cz)), null, "Cancel", null, null, null, 15952);
                                                                                                return;
                                                                                            default:
                                                                                                Context contextM3854o = c0257cz.m3854o();
                                                                                                if (contextM3854o == null) {
                                                                                                    return;
                                                                                                }
                                                                                                C0598m9.INSTANCE.getClass();
                                                                                                String strResolve = C0598m9.m5277i().resolve("bugreport");
                                                                                                if (!al2.m260O(strResolve)) {
                                                                                                    do0.m2317y(contextM3854o, strResolve);
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext5 = contextM3854o.getApplicationContext();
                                                                                                applicationContext5.getClass();
                                                                                                C0598m9.m5279k(applicationContext5, new C0782r(applicationContext5, i14));
                                                                                                return;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                ((TextView) ry0VarM7141a5.f11743c).setText("filter_alt");
                                                                                ((TextView) ry0VarM7141a5.f11746f).setText("Filter by tag");
                                                                                ((LinearLayout) ry0VarM7141a5.f11742b).setOnClickListener(new View.OnClickListener(this) { // from class: ny

                                                                                    /* JADX INFO: renamed from: b */
                                                                                    public final /* synthetic */ C0257cz f8731b;

                                                                                    {
                                                                                        this.f8731b = this;
                                                                                    }

                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        Object objM7292a;
                                                                                        String strM5740q;
                                                                                        ns0 ns0Var2;
                                                                                        String string;
                                                                                        ks0 ks0VarM3852m;
                                                                                        int i12 = i10;
                                                                                        int i13 = 2;
                                                                                        int i14 = 1;
                                                                                        C0257cz c0257cz = this.f8731b;
                                                                                        switch (i12) {
                                                                                            case 0:
                                                                                                c0257cz.m3857r().m681N();
                                                                                                return;
                                                                                            case 1:
                                                                                                ks0 ks0VarM3852m2 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m2 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext2 = ks0VarM3852m2.getApplicationContext();
                                                                                                File file = C0661nz.f8742a;
                                                                                                applicationContext2.getClass();
                                                                                                File filesDir = applicationContext2.getFilesDir();
                                                                                                filesDir.getClass();
                                                                                                Set setM5744u = C0661nz.m5744u(filesDir);
                                                                                                Map mapM7722S = ui1.m7722S(new wv1("errors", new C0087bz("error", -1754827, "Crashes and failures. Smallest log.")), new wv1("warnings", new C0087bz("warning", -24576, "Things that went wrong but did not stop the app.")), new wv1("info", new C0087bz("info", -14776091, "Normal progress messages.")), new wv1("debug", new C0087bz("bug_report", -12345273, "Detailed messages for developers.")), new wv1("verbose", new C0087bz("notes", -7434605, "Everything else. Very large log.")), new wv1("google", new C0087bz("account_circle", -12417548, "Sign-in, add account and launch errors, plus lines that mention Google.")));
                                                                                                LinearLayout linearLayout3 = new LinearLayout(ks0VarM3852m2);
                                                                                                linearLayout3.setOrientation(1);
                                                                                                HashMap map = new HashMap();
                                                                                                Iterator it = C0661nz.f8751j.iterator();
                                                                                                while (it.hasNext()) {
                                                                                                    String str = (String) it.next();
                                                                                                    ry0 ry0VarM7141a7 = ry0.m7141a(ks0VarM3852m2.getLayoutInflater().inflate(R.layout.item_setting_row, (ViewGroup) linearLayout3, false));
                                                                                                    LinearLayout linearLayout4 = (LinearLayout) ry0VarM7141a7.f11742b;
                                                                                                    TextView textView7 = (TextView) ry0VarM7141a7.f11743c;
                                                                                                    SwitchMaterial switchMaterial4 = (SwitchMaterial) ry0VarM7141a7.f11745e;
                                                                                                    Iterator it2 = it;
                                                                                                    if (mapM7722S instanceof si1) {
                                                                                                        objM7292a = ((si1) mapM7722S).m7292a();
                                                                                                    } else {
                                                                                                        objM7292a = mapM7722S.get(str);
                                                                                                        if (objM7292a == null && !mapM7722S.containsKey(str)) {
                                                                                                            throw new NoSuchElementException("Key " + ((Object) str) + " is missing in the map.");
                                                                                                        }
                                                                                                    }
                                                                                                    C0087bz c0087bz = (C0087bz) objM7292a;
                                                                                                    Map map2 = mapM7722S;
                                                                                                    textView7.setText(c0087bz.f1500a);
                                                                                                    textView7.setTextColor(c0087bz.f1501b);
                                                                                                    TextView textView8 = (TextView) ry0VarM7141a7.f11746f;
                                                                                                    if (mb1.m5298b(str, "google")) {
                                                                                                        strM5740q = "Google related";
                                                                                                    } else if (mb1.m5298b(str, "verbose")) {
                                                                                                        strM5740q = "Verbose";
                                                                                                    } else {
                                                                                                        File file2 = C0661nz.f8742a;
                                                                                                        strM5740q = C0661nz.m5740q(str);
                                                                                                    }
                                                                                                    textView8.setText(strM5740q);
                                                                                                    ((TextView) ry0VarM7141a7.f11744d).setText(c0087bz.f1502c);
                                                                                                    switchMaterial4.setVisibility(0);
                                                                                                    switchMaterial4.setChecked(setM5744u.contains(str));
                                                                                                    linearLayout4.setOnClickListener(new ViewOnClickListenerC1003wy(ry0VarM7141a7, 0));
                                                                                                    map.put(str, switchMaterial4);
                                                                                                    linearLayout3.addView(linearLayout4);
                                                                                                    it = it2;
                                                                                                    mapM7722S = map2;
                                                                                                }
                                                                                                ScrollView scrollView = new ScrollView(ks0VarM3852m2);
                                                                                                scrollView.addView(linearLayout3);
                                                                                                ae0.m158j(ks0VarM3852m2, "tune", "Log levels", "Turn on everything you want recorded. More levels fill the log faster.", null, new C0829s9("Save", new C0430ho(map, applicationContext2, c0257cz, 2)), null, "Cancel", null, scrollView, null, 15184);
                                                                                                return;
                                                                                            case 2:
                                                                                                ks0 ks0VarM3852m3 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m3 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext3 = ks0VarM3852m3.getApplicationContext();
                                                                                                int i15 = (int) (16.0f * c0257cz.m3841R().getResources().getDisplayMetrics().density);
                                                                                                LinearLayout linearLayout5 = new LinearLayout(ks0VarM3852m3);
                                                                                                linearLayout5.setOrientation(1);
                                                                                                linearLayout5.setPadding(i15, 0, i15, 0);
                                                                                                TextInputEditText textInputEditText2 = new TextInputEditText(ks0VarM3852m3);
                                                                                                textInputEditText2.setHint("e.g. Unity, AndroidRuntime, GameSpace");
                                                                                                File file3 = C0661nz.f8742a;
                                                                                                applicationContext3.getClass();
                                                                                                File filesDir2 = applicationContext3.getFilesDir();
                                                                                                filesDir2.getClass();
                                                                                                textInputEditText2.setText(C0661nz.m5719Q(filesDir2));
                                                                                                textInputEditText2.setSingleLine(true);
                                                                                                oj1 oj1Var = new oj1(ks0VarM3852m3, null);
                                                                                                oj1Var.setText("Exclude these tags (record everything except them)");
                                                                                                File filesDir3 = applicationContext3.getFilesDir();
                                                                                                filesDir3.getClass();
                                                                                                oj1Var.setChecked(C0661nz.m5716N(filesDir3).optBoolean("tagExclude", false));
                                                                                                linearLayout5.addView(textInputEditText2);
                                                                                                linearLayout5.addView(oj1Var);
                                                                                                ae0.m158j(ks0VarM3852m3, "filter_alt", "Filter by tag", "Type tags separated by commas. Leave empty to record all tags.", null, new C0829s9("Save", new C0966vy(textInputEditText2, oj1Var, applicationContext3, c0257cz, 0)), null, "Cancel", null, linearLayout5, null, 15184);
                                                                                                return;
                                                                                            case 3:
                                                                                                ks0 ks0VarM3852m4 = c0257cz.m3852m();
                                                                                                if (ks0VarM3852m4 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m4, "build", "Turn on logs on vivo", "vivo and iQOO phones block the system log for apps. Without it the log only shows the app's own events, so Google sign-in and game errors can't be seen.\n\n1. Open the Phone (dialer) app.\n2. Type  *#*#112#*#*  (no need to press call).\n3. In the menu that opens, turn ON the log switch (it may be called \"Log\" or \"Logging\").\n4. Close Aadil Virtual completely and open it again.\n5. Turn Logging on here, repeat the problem, then send the log.\n\nIf no menu opens, your model uses another code: open Settings > System > Developer options and set \"Logger buffer size\" to any size (not Off).\n\nWhen you are done, you can turn the vivo log switch off again the same way.", null, new C0829s9("Open Phone app", new C0817ry(c0257cz, ks0VarM3852m4)), null, "Close", null, null, null, 16208);
                                                                                                return;
                                                                                            case 4:
                                                                                                c0257cz.m2102W(false);
                                                                                                return;
                                                                                            case 5:
                                                                                                c0257cz.m2102W(true);
                                                                                                return;
                                                                                            case 6:
                                                                                                if (c0257cz.f2785f0 || (ns0Var2 = c0257cz.f2784e0) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                    Toast.makeText(c0257cz.m3841R(), "Sign in required", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                Editable text = ns0Var2.f8658f.getText();
                                                                                                String string2 = (text == null || (string = text.toString()) == null) ? null : al2.m275d0(string).toString();
                                                                                                if (string2 == null) {
                                                                                                    string2 = "";
                                                                                                }
                                                                                                Context applicationContext4 = c0257cz.m3841R().getApplicationContext();
                                                                                                Object systemService = applicationContext4.getSystemService("input_method");
                                                                                                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                                                                                                if (inputMethodManager != null) {
                                                                                                    inputMethodManager.hideSoftInputFromWindow(ns0Var2.f8653a.getWindowToken(), 0);
                                                                                                }
                                                                                                c0257cz.m2104Y(true);
                                                                                                new Thread(new RunnableC0563lb(applicationContext4, string2, c0257cz, i13)).start();
                                                                                                return;
                                                                                            case 7:
                                                                                                if (c0257cz.f2785f0 || (ks0VarM3852m = c0257cz.m3852m()) == null) {
                                                                                                    return;
                                                                                                }
                                                                                                ae0.m158j(ks0VarM3852m, "delete_sweep", "Clear log?", "This removes all saved errors from this phone. Then repeat the problem and send a fresh, clean log.", null, new C0829s9("Clear", new C0817ry(ks0VarM3852m, c0257cz)), null, "Cancel", null, null, null, 15952);
                                                                                                return;
                                                                                            default:
                                                                                                Context contextM3854o = c0257cz.m3854o();
                                                                                                if (contextM3854o == null) {
                                                                                                    return;
                                                                                                }
                                                                                                C0598m9.INSTANCE.getClass();
                                                                                                String strResolve = C0598m9.m5277i().resolve("bugreport");
                                                                                                if (!al2.m260O(strResolve)) {
                                                                                                    do0.m2317y(contextM3854o, strResolve);
                                                                                                    return;
                                                                                                }
                                                                                                Context applicationContext5 = contextM3854o.getApplicationContext();
                                                                                                applicationContext5.getClass();
                                                                                                C0598m9.m5279k(applicationContext5, new C0782r(applicationContext5, i14));
                                                                                                return;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                ((TextView) ry0VarM7141a2.f11743c).setText("bug_report");
                                                                                ((TextView) ry0VarM7141a2.f11746f).setText("Floating log button");
                                                                                ((TextView) ry0VarM7141a2.f11744d).setText("Two small buttons on top of the app and the games. Tap the bug to turn logging on or off, tap the bin to clear the log, drag them to move them.");
                                                                                switchMaterial2.setVisibility(0);
                                                                                ((LinearLayout) ry0VarM7141a2.f11742b).setOnClickListener(new View.OnClickListener() { // from class: py
                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        int i12 = i11;
                                                                                        ns0 ns0Var2 = ns0Var;
                                                                                        switch (i12) {
                                                                                            case 0:
                                                                                                ((SwitchMaterial) ns0Var2.f8663k.f11745e).toggle();
                                                                                                break;
                                                                                            case 1:
                                                                                                ((SwitchMaterial) ns0Var2.f8661i.f11745e).toggle();
                                                                                                break;
                                                                                            default:
                                                                                                ((SwitchMaterial) ns0Var2.f8660h.f11745e).toggle();
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                switchMaterial2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: qy
                                                                                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                                                                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                                                                                        compoundButton.getClass();
                                                                                        C0257cz c0257cz = this.f11271a;
                                                                                        if (c0257cz.f2791l0) {
                                                                                            return;
                                                                                        }
                                                                                        new Thread(new RunnableC0854sy(applicationContext, z, c0257cz, 1)).start();
                                                                                    }
                                                                                });
                                                                                String str = Build.MANUFACTURER;
                                                                                if (str == null) {
                                                                                    str = "";
                                                                                }
                                                                                String str2 = Build.BRAND;
                                                                                String str3 = str2 != null ? str2 : "";
                                                                                if (str.equalsIgnoreCase("vivo") || str3.equalsIgnoreCase("vivo") || str3.equalsIgnoreCase("iqoo")) {
                                                                                    linearLayout.getClass();
                                                                                    linearLayout.setVisibility(0);
                                                                                    textView3.setText("warning");
                                                                                    textView3.setTextColor(-24576);
                                                                                    ((TextView) ry0VarM7141a6.f11746f).setText("vivo phone: turn on system logs");
                                                                                    ((TextView) ry0VarM7141a6.f11744d).setText("vivo / iQOO switch Android's log off for apps, so only the app's own events and device info are recorded. Tap for the steps.");
                                                                                    final int i12 = 3;
                                                                                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ny

                                                                                        /* JADX INFO: renamed from: b */
                                                                                        public final /* synthetic */ C0257cz f8731b;

                                                                                        {
                                                                                            this.f8731b = this;
                                                                                        }

                                                                                        @Override // android.view.View.OnClickListener
                                                                                        public final void onClick(View view) {
                                                                                            Object objM7292a;
                                                                                            String strM5740q;
                                                                                            ns0 ns0Var2;
                                                                                            String string;
                                                                                            ks0 ks0VarM3852m;
                                                                                            int i13 = i12;
                                                                                            int i14 = 2;
                                                                                            int i15 = 1;
                                                                                            C0257cz c0257cz = this.f8731b;
                                                                                            switch (i13) {
                                                                                                case 0:
                                                                                                    c0257cz.m3857r().m681N();
                                                                                                    return;
                                                                                                case 1:
                                                                                                    ks0 ks0VarM3852m2 = c0257cz.m3852m();
                                                                                                    if (ks0VarM3852m2 == null) {
                                                                                                        return;
                                                                                                    }
                                                                                                    Context applicationContext2 = ks0VarM3852m2.getApplicationContext();
                                                                                                    File file = C0661nz.f8742a;
                                                                                                    applicationContext2.getClass();
                                                                                                    File filesDir = applicationContext2.getFilesDir();
                                                                                                    filesDir.getClass();
                                                                                                    Set setM5744u = C0661nz.m5744u(filesDir);
                                                                                                    Map mapM7722S = ui1.m7722S(new wv1("errors", new C0087bz("error", -1754827, "Crashes and failures. Smallest log.")), new wv1("warnings", new C0087bz("warning", -24576, "Things that went wrong but did not stop the app.")), new wv1("info", new C0087bz("info", -14776091, "Normal progress messages.")), new wv1("debug", new C0087bz("bug_report", -12345273, "Detailed messages for developers.")), new wv1("verbose", new C0087bz("notes", -7434605, "Everything else. Very large log.")), new wv1("google", new C0087bz("account_circle", -12417548, "Sign-in, add account and launch errors, plus lines that mention Google.")));
                                                                                                    LinearLayout linearLayout3 = new LinearLayout(ks0VarM3852m2);
                                                                                                    linearLayout3.setOrientation(1);
                                                                                                    HashMap map = new HashMap();
                                                                                                    Iterator it = C0661nz.f8751j.iterator();
                                                                                                    while (it.hasNext()) {
                                                                                                        String str4 = (String) it.next();
                                                                                                        ry0 ry0VarM7141a7 = ry0.m7141a(ks0VarM3852m2.getLayoutInflater().inflate(R.layout.item_setting_row, (ViewGroup) linearLayout3, false));
                                                                                                        LinearLayout linearLayout4 = (LinearLayout) ry0VarM7141a7.f11742b;
                                                                                                        TextView textView7 = (TextView) ry0VarM7141a7.f11743c;
                                                                                                        SwitchMaterial switchMaterial4 = (SwitchMaterial) ry0VarM7141a7.f11745e;
                                                                                                        Iterator it2 = it;
                                                                                                        if (mapM7722S instanceof si1) {
                                                                                                            objM7292a = ((si1) mapM7722S).m7292a();
                                                                                                        } else {
                                                                                                            objM7292a = mapM7722S.get(str4);
                                                                                                            if (objM7292a == null && !mapM7722S.containsKey(str4)) {
                                                                                                                throw new NoSuchElementException("Key " + ((Object) str4) + " is missing in the map.");
                                                                                                            }
                                                                                                        }
                                                                                                        C0087bz c0087bz = (C0087bz) objM7292a;
                                                                                                        Map map2 = mapM7722S;
                                                                                                        textView7.setText(c0087bz.f1500a);
                                                                                                        textView7.setTextColor(c0087bz.f1501b);
                                                                                                        TextView textView8 = (TextView) ry0VarM7141a7.f11746f;
                                                                                                        if (mb1.m5298b(str4, "google")) {
                                                                                                            strM5740q = "Google related";
                                                                                                        } else if (mb1.m5298b(str4, "verbose")) {
                                                                                                            strM5740q = "Verbose";
                                                                                                        } else {
                                                                                                            File file2 = C0661nz.f8742a;
                                                                                                            strM5740q = C0661nz.m5740q(str4);
                                                                                                        }
                                                                                                        textView8.setText(strM5740q);
                                                                                                        ((TextView) ry0VarM7141a7.f11744d).setText(c0087bz.f1502c);
                                                                                                        switchMaterial4.setVisibility(0);
                                                                                                        switchMaterial4.setChecked(setM5744u.contains(str4));
                                                                                                        linearLayout4.setOnClickListener(new ViewOnClickListenerC1003wy(ry0VarM7141a7, 0));
                                                                                                        map.put(str4, switchMaterial4);
                                                                                                        linearLayout3.addView(linearLayout4);
                                                                                                        it = it2;
                                                                                                        mapM7722S = map2;
                                                                                                    }
                                                                                                    ScrollView scrollView = new ScrollView(ks0VarM3852m2);
                                                                                                    scrollView.addView(linearLayout3);
                                                                                                    ae0.m158j(ks0VarM3852m2, "tune", "Log levels", "Turn on everything you want recorded. More levels fill the log faster.", null, new C0829s9("Save", new C0430ho(map, applicationContext2, c0257cz, 2)), null, "Cancel", null, scrollView, null, 15184);
                                                                                                    return;
                                                                                                case 2:
                                                                                                    ks0 ks0VarM3852m3 = c0257cz.m3852m();
                                                                                                    if (ks0VarM3852m3 == null) {
                                                                                                        return;
                                                                                                    }
                                                                                                    Context applicationContext3 = ks0VarM3852m3.getApplicationContext();
                                                                                                    int i16 = (int) (16.0f * c0257cz.m3841R().getResources().getDisplayMetrics().density);
                                                                                                    LinearLayout linearLayout5 = new LinearLayout(ks0VarM3852m3);
                                                                                                    linearLayout5.setOrientation(1);
                                                                                                    linearLayout5.setPadding(i16, 0, i16, 0);
                                                                                                    TextInputEditText textInputEditText2 = new TextInputEditText(ks0VarM3852m3);
                                                                                                    textInputEditText2.setHint("e.g. Unity, AndroidRuntime, GameSpace");
                                                                                                    File file3 = C0661nz.f8742a;
                                                                                                    applicationContext3.getClass();
                                                                                                    File filesDir2 = applicationContext3.getFilesDir();
                                                                                                    filesDir2.getClass();
                                                                                                    textInputEditText2.setText(C0661nz.m5719Q(filesDir2));
                                                                                                    textInputEditText2.setSingleLine(true);
                                                                                                    oj1 oj1Var = new oj1(ks0VarM3852m3, null);
                                                                                                    oj1Var.setText("Exclude these tags (record everything except them)");
                                                                                                    File filesDir3 = applicationContext3.getFilesDir();
                                                                                                    filesDir3.getClass();
                                                                                                    oj1Var.setChecked(C0661nz.m5716N(filesDir3).optBoolean("tagExclude", false));
                                                                                                    linearLayout5.addView(textInputEditText2);
                                                                                                    linearLayout5.addView(oj1Var);
                                                                                                    ae0.m158j(ks0VarM3852m3, "filter_alt", "Filter by tag", "Type tags separated by commas. Leave empty to record all tags.", null, new C0829s9("Save", new C0966vy(textInputEditText2, oj1Var, applicationContext3, c0257cz, 0)), null, "Cancel", null, linearLayout5, null, 15184);
                                                                                                    return;
                                                                                                case 3:
                                                                                                    ks0 ks0VarM3852m4 = c0257cz.m3852m();
                                                                                                    if (ks0VarM3852m4 == null) {
                                                                                                        return;
                                                                                                    }
                                                                                                    ae0.m158j(ks0VarM3852m4, "build", "Turn on logs on vivo", "vivo and iQOO phones block the system log for apps. Without it the log only shows the app's own events, so Google sign-in and game errors can't be seen.\n\n1. Open the Phone (dialer) app.\n2. Type  *#*#112#*#*  (no need to press call).\n3. In the menu that opens, turn ON the log switch (it may be called \"Log\" or \"Logging\").\n4. Close Aadil Virtual completely and open it again.\n5. Turn Logging on here, repeat the problem, then send the log.\n\nIf no menu opens, your model uses another code: open Settings > System > Developer options and set \"Logger buffer size\" to any size (not Off).\n\nWhen you are done, you can turn the vivo log switch off again the same way.", null, new C0829s9("Open Phone app", new C0817ry(c0257cz, ks0VarM3852m4)), null, "Close", null, null, null, 16208);
                                                                                                    return;
                                                                                                case 4:
                                                                                                    c0257cz.m2102W(false);
                                                                                                    return;
                                                                                                case 5:
                                                                                                    c0257cz.m2102W(true);
                                                                                                    return;
                                                                                                case 6:
                                                                                                    if (c0257cz.f2785f0 || (ns0Var2 = c0257cz.f2784e0) == null) {
                                                                                                        return;
                                                                                                    }
                                                                                                    if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                        Toast.makeText(c0257cz.m3841R(), "Sign in required", 0).show();
                                                                                                        return;
                                                                                                    }
                                                                                                    Editable text = ns0Var2.f8658f.getText();
                                                                                                    String string2 = (text == null || (string = text.toString()) == null) ? null : al2.m275d0(string).toString();
                                                                                                    if (string2 == null) {
                                                                                                        string2 = "";
                                                                                                    }
                                                                                                    Context applicationContext4 = c0257cz.m3841R().getApplicationContext();
                                                                                                    Object systemService = applicationContext4.getSystemService("input_method");
                                                                                                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                                                                                                    if (inputMethodManager != null) {
                                                                                                        inputMethodManager.hideSoftInputFromWindow(ns0Var2.f8653a.getWindowToken(), 0);
                                                                                                    }
                                                                                                    c0257cz.m2104Y(true);
                                                                                                    new Thread(new RunnableC0563lb(applicationContext4, string2, c0257cz, i14)).start();
                                                                                                    return;
                                                                                                case 7:
                                                                                                    if (c0257cz.f2785f0 || (ks0VarM3852m = c0257cz.m3852m()) == null) {
                                                                                                        return;
                                                                                                    }
                                                                                                    ae0.m158j(ks0VarM3852m, "delete_sweep", "Clear log?", "This removes all saved errors from this phone. Then repeat the problem and send a fresh, clean log.", null, new C0829s9("Clear", new C0817ry(ks0VarM3852m, c0257cz)), null, "Cancel", null, null, null, 15952);
                                                                                                    return;
                                                                                                default:
                                                                                                    Context contextM3854o = c0257cz.m3854o();
                                                                                                    if (contextM3854o == null) {
                                                                                                        return;
                                                                                                    }
                                                                                                    C0598m9.INSTANCE.getClass();
                                                                                                    String strResolve = C0598m9.m5277i().resolve("bugreport");
                                                                                                    if (!al2.m260O(strResolve)) {
                                                                                                        do0.m2317y(contextM3854o, strResolve);
                                                                                                        return;
                                                                                                    }
                                                                                                    Context applicationContext5 = contextM3854o.getApplicationContext();
                                                                                                    applicationContext5.getClass();
                                                                                                    C0598m9.m5279k(applicationContext5, new C0782r(applicationContext5, i15));
                                                                                                    return;
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                }
                                                                                this.f2791l0 = true;
                                                                                File file = C0661nz.f8742a;
                                                                                File filesDir = applicationContext.getFilesDir();
                                                                                filesDir.getClass();
                                                                                switchMaterial2.setChecked(C0661nz.m5735l(filesDir));
                                                                                switchMaterial.setChecked(C0661nz.m5729f(applicationContext));
                                                                                switchMaterial3.setChecked(C0661nz.m5749z(applicationContext));
                                                                                this.f2791l0 = false;
                                                                                m2098b0(ns0Var, null);
                                                                                textView5.setOnTouchListener(new ViewOnTouchListenerC0051az());
                                                                                return linearLayout2;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                i = i2;
                                            } else {
                                                i = R.id.rowFloating;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: F */
    public final void mo986F() {
        this.f2784e0 = null;
        this.f5166L = true;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: I */
    public final void mo2100I() {
        this.f2787h0.removeCallbacks(this.f2788i0);
        this.f5166L = true;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: J */
    public final void mo2101J() {
        this.f5166L = true;
        m2106a0();
        Handler handler = this.f2787h0;
        RunnableC0479j1 runnableC0479j1 = this.f2788i0;
        handler.removeCallbacks(runnableC0479j1);
        handler.postDelayed(runnableC0479j1, 1000L);
        m2103X();
    }

    /* JADX INFO: renamed from: W */
    public final void m2102W(boolean z) {
        Context contextM3854o;
        Context applicationContext;
        if (this.f2785f0 || (contextM3854o = m3854o()) == null || (applicationContext = contextM3854o.getApplicationContext()) == null) {
            return;
        }
        C0097c8 c0097c8 = this.f2786g0;
        if (z) {
            if ((c0097c8 != null ? (Uri) c0097c8.f1600c : null) != null) {
                m2105Z(c0097c8);
                return;
            }
        }
        m2104Y(true);
        new Thread(new RunnableC0854sy(applicationContext, this, z)).start();
    }

    /* JADX INFO: renamed from: X */
    public final void m2103X() {
        Context applicationContext;
        Context contextM3854o = m3854o();
        if (contextM3854o == null || (applicationContext = contextM3854o.getApplicationContext()) == null) {
            return;
        }
        this.f2792m0 = true;
        m2107c0();
        new Thread(new RunnableC0929uy(applicationContext, this, 3)).start();
    }

    /* JADX INFO: renamed from: Y */
    public final void m2104Y(boolean z) {
        this.f2785f0 = z;
        m2107c0();
        ns0 ns0Var = this.f2784e0;
        if (ns0Var != null) {
            MaterialButton materialButton = ns0Var.f8656d;
            boolean z2 = !z;
            materialButton.setEnabled(z2);
            ns0Var.f8655c.setEnabled(z2);
            ns0Var.f8657e.setEnabled(z2);
            ns0Var.f8654b.setEnabled(z2);
            materialButton.setText(z ? "Please wait..." : "Report to Aadil");
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m2105Z(C0097c8 c0097c8) {
        Context contextM3854o = m3854o();
        if (contextM3854o == null) {
            return;
        }
        Intent intentPutExtra = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.SUBJECT", "Aadil Virtual error log");
        intentPutExtra.getClass();
        Uri uri = (Uri) c0097c8.f1600c;
        if (uri != null) {
            intentPutExtra.putExtra("android.intent.extra.STREAM", uri).addFlags(1);
            intentPutExtra.setClipData(ClipData.newRawUri("log", uri));
        } else {
            File file = C0661nz.f8742a;
            intentPutExtra.putExtra("android.intent.extra.TEXT", al2.m274c0(60000, C0661nz.m5747x(contextM3854o))).getClass();
        }
        try {
            m3845V(Intent.createChooser(intentPutExtra, "Share log"));
        } catch (Throwable th) {
            File file2 = C0661nz.f8742a;
            C0661nz.m5742s(contextM3854o, "SERVER", "Could not open the share sheet", th);
            Toast.makeText(contextM3854o, "No app to share with", 0).show();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m2106a0() {
        ns0 ns0Var = this.f2784e0;
        if (ns0Var == null) {
            return;
        }
        SwitchMaterial switchMaterial = (SwitchMaterial) ns0Var.f8661i.f11745e;
        SwitchMaterial switchMaterial2 = (SwitchMaterial) ns0Var.f8660h.f11745e;
        SwitchMaterial switchMaterial3 = (SwitchMaterial) ns0Var.f8663k.f11745e;
        Context applicationContext = ns0Var.f8653a.getContext().getApplicationContext();
        File file = C0661nz.f8742a;
        applicationContext.getClass();
        boolean zM5729f = C0661nz.m5729f(applicationContext);
        boolean zM5749z = C0661nz.m5749z(applicationContext);
        File filesDir = applicationContext.getFilesDir();
        filesDir.getClass();
        boolean zM5735l = C0661nz.m5735l(filesDir);
        boolean z = switchMaterial3.isChecked() != zM5749z;
        File filesDir2 = applicationContext.getFilesDir();
        filesDir2.getClass();
        long length = 0;
        for (File file2 : C0661nz.m5743t(filesDir2)) {
            length += file2.isFile() ? file2.length() : 0L;
        }
        long j = this.f2790k0;
        if (j >= 0 && length < j && !this.f2792m0) {
            this.f2786g0 = null;
            ns0Var.f8665m.setVisibility(8);
            m2103X();
        }
        if (switchMaterial2.isChecked() == zM5729f && !z && switchMaterial.isChecked() == zM5735l) {
            return;
        }
        this.f2791l0 = true;
        switchMaterial2.setChecked(zM5729f);
        switchMaterial3.setChecked(zM5749z);
        switchMaterial.setChecked(zM5735l);
        this.f2791l0 = false;
        m2098b0(ns0Var, null);
        if (z) {
            m2103X();
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m2107c0() {
        ns0 ns0Var = this.f2784e0;
        if (ns0Var != null) {
            ns0Var.f8659g.setVisibility((this.f2792m0 || this.f2785f0) ? 0 : 8);
        }
    }
}
