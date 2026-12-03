package p000;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.aadil.virtual.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class uj0 extends hs0 {

    /* JADX INFO: renamed from: e0 */
    public os0 f12836e0;

    /* JADX INFO: renamed from: f0 */
    public final Handler f12837f0 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: g0 */
    public RunnableC0590m1 f12838g0;

    /* JADX INFO: renamed from: h0 */
    public nb0 f12839h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f12840i0;

    /* JADX INFO: renamed from: j0 */
    public boolean f12841j0;

    @Override // p000.hs0
    /* JADX INFO: renamed from: D */
    public final View mo2099D(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        layoutInflater.getClass();
        final int i = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_feedback, viewGroup, false);
        int i2 = R.id.btnBack;
        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.btnBack);
        if (textView != null) {
            i2 = R.id.btnSubmit;
            MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnSubmit);
            if (materialButton != null) {
                i2 = R.id.etDetails;
                TextInputEditText textInputEditText = (TextInputEditText) zx0.m9291g(viewInflate, R.id.etDetails);
                if (textInputEditText != null) {
                    i2 = R.id.etMain;
                    TextInputEditText textInputEditText2 = (TextInputEditText) zx0.m9291g(viewInflate, R.id.etMain);
                    if (textInputEditText2 != null) {
                        i2 = R.id.etName;
                        TextInputEditText textInputEditText3 = (TextInputEditText) zx0.m9291g(viewInflate, R.id.etName);
                        if (textInputEditText3 != null) {
                            i2 = R.id.etPackage;
                            TextInputEditText textInputEditText4 = (TextInputEditText) zx0.m9291g(viewInflate, R.id.etPackage);
                            if (textInputEditText4 != null) {
                                i2 = R.id.etType;
                                MaterialAutoCompleteTextView materialAutoCompleteTextView = (MaterialAutoCompleteTextView) zx0.m9291g(viewInflate, R.id.etType);
                                if (materialAutoCompleteTextView != null) {
                                    i2 = R.id.tilDetails;
                                    TextInputLayout textInputLayout = (TextInputLayout) zx0.m9291g(viewInflate, R.id.tilDetails);
                                    if (textInputLayout != null) {
                                        i2 = R.id.tilMain;
                                        TextInputLayout textInputLayout2 = (TextInputLayout) zx0.m9291g(viewInflate, R.id.tilMain);
                                        if (textInputLayout2 != null) {
                                            i2 = R.id.tilName;
                                            TextInputLayout textInputLayout3 = (TextInputLayout) zx0.m9291g(viewInflate, R.id.tilName);
                                            if (textInputLayout3 != null) {
                                                i2 = R.id.tilPackage;
                                                if (((TextInputLayout) zx0.m9291g(viewInflate, R.id.tilPackage)) != null) {
                                                    i2 = R.id.tilType;
                                                    TextInputLayout textInputLayout4 = (TextInputLayout) zx0.m9291g(viewInflate, R.id.tilType);
                                                    if (textInputLayout4 != null) {
                                                        i2 = R.id.tvIcon;
                                                        TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.tvIcon);
                                                        if (textView2 != null) {
                                                            i2 = R.id.tvSender;
                                                            TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.tvSender);
                                                            if (textView3 != null) {
                                                                i2 = R.id.tvSubtitle;
                                                                TextView textView4 = (TextView) zx0.m9291g(viewInflate, R.id.tvSubtitle);
                                                                if (textView4 != null) {
                                                                    i2 = R.id.tvTitle;
                                                                    TextView textView5 = (TextView) zx0.m9291g(viewInflate, R.id.tvTitle);
                                                                    if (textView5 != null) {
                                                                        LinearLayout linearLayout = (LinearLayout) viewInflate;
                                                                        os0 os0Var = new os0(linearLayout, textView, materialButton, textInputEditText, textInputEditText2, textInputEditText3, textInputEditText4, materialAutoCompleteTextView, textInputLayout, textInputLayout2, textInputLayout3, textInputLayout4, textView2, textView3, textView4, textView5);
                                                                        this.f12836e0 = os0Var;
                                                                        linearLayout.getClass();
                                                                        do0.m2299a(linearLayout);
                                                                        textView.setOnClickListener(new View.OnClickListener(this) { // from class: tj0

                                                                            /* JADX INFO: renamed from: b */
                                                                            public final /* synthetic */ uj0 f12412b;

                                                                            {
                                                                                this.f12412b = this;
                                                                            }

                                                                            /* JADX WARN: Code duplicated, block: B:101:0x01a7  */
                                                                            /* JADX WARN: Code duplicated, block: B:110:0x0207  */
                                                                            /* JADX WARN: Code duplicated, block: B:111:0x0212  */
                                                                            /* JADX WARN: Code duplicated, block: B:114:0x021b  */
                                                                            /* JADX WARN: Code duplicated, block: B:116:0x0225  */
                                                                            /* JADX WARN: Code duplicated, block: B:117:0x0228  */
                                                                            /* JADX WARN: Code duplicated, block: B:121:0x023a A[LOOP:0: B:119:0x0236->B:121:0x023a, LOOP_END] */
                                                                            /* JADX WARN: Code duplicated, block: B:130:0x0272  */
                                                                            /* JADX WARN: Code duplicated, block: B:131:0x0276  */
                                                                            /* JADX WARN: Code duplicated, block: B:133:0x0279  */
                                                                            /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
                                                                            /* JADX WARN: Code duplicated, block: B:96:0x018c  */
                                                                            /* JADX WARN: Code duplicated, block: B:98:0x019b  */
                                                                            @Override // android.view.View.OnClickListener
                                                                            public final void onClick(View view) {
                                                                                boolean z;
                                                                                List listM6243i;
                                                                                int i3;
                                                                                String str2;
                                                                                String str3;
                                                                                Uri uriM7962c;
                                                                                HashMap mapM7720Q;
                                                                                nb0 nb0VarM4862c;
                                                                                os0 os0Var2;
                                                                                LinearLayout linearLayout2;
                                                                                Object systemService;
                                                                                InputMethodManager inputMethodManager;
                                                                                String str4;
                                                                                StringBuilder sb;
                                                                                int i4;
                                                                                String string;
                                                                                String string2;
                                                                                String string3;
                                                                                String string4;
                                                                                String string5;
                                                                                String string6;
                                                                                int i5 = i;
                                                                                uj0 uj0Var = this.f12412b;
                                                                                switch (i5) {
                                                                                    case 0:
                                                                                        uj0Var.m3857r().m681N();
                                                                                        return;
                                                                                    default:
                                                                                        os0 os0Var3 = uj0Var.f12836e0;
                                                                                        if (os0Var3 == null) {
                                                                                            return;
                                                                                        }
                                                                                        TextInputLayout textInputLayout5 = os0Var3.f9928h;
                                                                                        if (uj0Var.f12840i0) {
                                                                                            return;
                                                                                        }
                                                                                        va3 va3VarM1721e = FirebaseAuth.getInstance().m1721e();
                                                                                        if (va3VarM1721e == null) {
                                                                                            Toast.makeText(uj0Var.m3841R(), "Sign in required", 0).show();
                                                                                            return;
                                                                                        }
                                                                                        Editable text = os0Var3.f9925e.getText();
                                                                                        String string7 = (text == null || (string6 = text.toString()) == null) ? null : al2.m275d0(string6).toString();
                                                                                        String str5 = "";
                                                                                        if (string7 == null) {
                                                                                            string7 = "";
                                                                                        }
                                                                                        Editable text2 = os0Var3.f9926f.getText();
                                                                                        String string8 = (text2 == null || (string5 = text2.toString()) == null) ? null : al2.m275d0(string5).toString();
                                                                                        if (string8 == null) {
                                                                                            string8 = "";
                                                                                        }
                                                                                        Editable text3 = os0Var3.f9927g.getText();
                                                                                        String string9 = (text3 == null || (string4 = text3.toString()) == null) ? null : al2.m275d0(string4).toString();
                                                                                        if (string9 == null) {
                                                                                            string9 = "";
                                                                                        }
                                                                                        Editable text4 = os0Var3.f9924d.getText();
                                                                                        String string10 = (text4 == null || (string3 = text4.toString()) == null) ? null : al2.m275d0(string3).toString();
                                                                                        if (string10 == null) {
                                                                                            string10 = "";
                                                                                        }
                                                                                        Editable text5 = os0Var3.f9923c.getText();
                                                                                        String string11 = (text5 == null || (string2 = text5.toString()) == null) ? null : al2.m275d0(string2).toString();
                                                                                        if (string11 == null) {
                                                                                            string11 = "";
                                                                                        }
                                                                                        if (string7.length() == 0) {
                                                                                            os0Var3.f9929i.setError("Enter the app or game name");
                                                                                            z = false;
                                                                                        } else {
                                                                                            z = true;
                                                                                        }
                                                                                        if (uj0Var.m7763W() && string9.length() == 0) {
                                                                                            os0Var3.f9930j.setError("Choose new or existing");
                                                                                            z = false;
                                                                                        }
                                                                                        Pattern patternCompile = Pattern.compile("\\s+");
                                                                                        patternCompile.getClass();
                                                                                        Matcher matcher = patternCompile.matcher(string10);
                                                                                        if (matcher.find()) {
                                                                                            ArrayList arrayList = new ArrayList(10);
                                                                                            int iEnd = 0;
                                                                                            do {
                                                                                                arrayList.add(string10.subSequence(iEnd, matcher.start()).toString());
                                                                                                iEnd = matcher.end();
                                                                                            } while (matcher.find());
                                                                                            arrayList.add(string10.subSequence(iEnd, string10.length()).toString());
                                                                                            listM6243i = arrayList;
                                                                                        } else {
                                                                                            listM6243i = AbstractC0694on.m6243i(string10.toString());
                                                                                        }
                                                                                        if (listM6243i.isEmpty()) {
                                                                                            i3 = 0;
                                                                                        } else {
                                                                                            Iterator it = listM6243i.iterator();
                                                                                            i3 = 0;
                                                                                            while (it.hasNext()) {
                                                                                                if (((String) it.next()).length() > 0 && (i3 = i3 + 1) < 0) {
                                                                                                    throw new ArithmeticException("Count overflow has happened.");
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (string10.length() != 0) {
                                                                                            if (i3 <= 6) {
                                                                                                textInputLayout5.setError("Please write more than 6 words (" + i3 + " so far)");
                                                                                            }
                                                                                            if (z) {
                                                                                                h83 h83Var = va3VarM1721e.f13240b;
                                                                                                wv1 wv1Var = new wv1("uid", h83Var.f4863a);
                                                                                                str2 = h83Var.f4868f;
                                                                                                if (str2 == null) {
                                                                                                    str2 = "";
                                                                                                }
                                                                                                wv1 wv1Var2 = new wv1("email", str2);
                                                                                                str3 = h83Var.f4865c;
                                                                                                if (str3 == null) {
                                                                                                    str3 = "";
                                                                                                }
                                                                                                wv1 wv1Var3 = new wv1("name", str3);
                                                                                                uriM7962c = va3VarM1721e.m7962c();
                                                                                                if (uriM7962c != null && (string = uriM7962c.toString()) != null) {
                                                                                                    str5 = string;
                                                                                                }
                                                                                                mapM7720Q = ui1.m7720Q(wv1Var, wv1Var2, wv1Var3, new wv1("pp", str5), new wv1("appName", string7), new wv1("packageName", string8), new wv1("details", string11), new wv1("status", "Pending"), new wv1("submittedAt", xk0.f14464a));
                                                                                                if (uj0Var.m7763W()) {
                                                                                                    mapM7720Q.put("appType", string9);
                                                                                                    mapM7720Q.put("features", string10);
                                                                                                } else {
                                                                                                    mapM7720Q.put("problem", string10);
                                                                                                }
                                                                                                nb0VarM4862c = uj0Var.f12839h0;
                                                                                                if (nb0VarM4862c == null) {
                                                                                                    FirebaseFirestore firebaseFirestoreM1736b = FirebaseFirestore.m1736b();
                                                                                                    if (uj0Var.m7763W()) {
                                                                                                        str4 = "requestedModFeatures";
                                                                                                    } else {
                                                                                                        str4 = "reportedIssues";
                                                                                                    }
                                                                                                    C0543ks c0543ksM1738a = firebaseFirestoreM1736b.m1738a(str4);
                                                                                                    SecureRandom secureRandom = jw2.f6436a;
                                                                                                    sb = new StringBuilder();
                                                                                                    for (i4 = 0; i4 < 20; i4++) {
                                                                                                        sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(jw2.f6436a.nextInt(62)));
                                                                                                    }
                                                                                                    nb0VarM4862c = c0543ksM1738a.m4862c(sb.toString());
                                                                                                    uj0Var.f12839h0 = nb0VarM4862c;
                                                                                                }
                                                                                                uj0Var.m7764X(true);
                                                                                                os0Var2 = uj0Var.f12836e0;
                                                                                                if (os0Var2 != null && (linearLayout2 = os0Var2.f9921a) != null) {
                                                                                                    systemService = linearLayout2.getContext().getSystemService("input_method");
                                                                                                    if (systemService instanceof InputMethodManager) {
                                                                                                        inputMethodManager = (InputMethodManager) systemService;
                                                                                                    } else {
                                                                                                        inputMethodManager = null;
                                                                                                    }
                                                                                                    if (inputMethodManager != null) {
                                                                                                        inputMethodManager.hideSoftInputFromWindow(linearLayout2.getWindowToken(), 0);
                                                                                                    }
                                                                                                }
                                                                                                RunnableC0590m1 runnableC0590m1 = new RunnableC0590m1(uj0Var, 16);
                                                                                                uj0Var.f12838g0 = runnableC0590m1;
                                                                                                uj0Var.f12837f0.postDelayed(runnableC0590m1, 20000L);
                                                                                                nb0VarM4862c.m5602a(mapM7720Q, kf2.f6768b).addOnCompleteListener(new C0058b5(10, uj0Var, runnableC0590m1));
                                                                                                return;
                                                                                            }
                                                                                            return;
                                                                                        }
                                                                                        textInputLayout5.setError(uj0Var.m7763W() ? "List the features you want" : "Describe the problem");
                                                                                        z = false;
                                                                                        if (z) {
                                                                                            return;
                                                                                        }
                                                                                        h83 h83Var2 = va3VarM1721e.f13240b;
                                                                                        wv1 wv1Var4 = new wv1("uid", h83Var2.f4863a);
                                                                                        str2 = h83Var2.f4868f;
                                                                                        if (str2 == null) {
                                                                                            str2 = "";
                                                                                        }
                                                                                        wv1 wv1Var5 = new wv1("email", str2);
                                                                                        str3 = h83Var2.f4865c;
                                                                                        if (str3 == null) {
                                                                                            str3 = "";
                                                                                        }
                                                                                        wv1 wv1Var6 = new wv1("name", str3);
                                                                                        uriM7962c = va3VarM1721e.m7962c();
                                                                                        if (uriM7962c != null) {
                                                                                            str5 = string;
                                                                                        }
                                                                                        mapM7720Q = ui1.m7720Q(wv1Var4, wv1Var5, wv1Var6, new wv1("pp", str5), new wv1("appName", string7), new wv1("packageName", string8), new wv1("details", string11), new wv1("status", "Pending"), new wv1("submittedAt", xk0.f14464a));
                                                                                        if (uj0Var.m7763W()) {
                                                                                            mapM7720Q.put("appType", string9);
                                                                                            mapM7720Q.put("features", string10);
                                                                                        } else {
                                                                                            mapM7720Q.put("problem", string10);
                                                                                        }
                                                                                        nb0VarM4862c = uj0Var.f12839h0;
                                                                                        if (nb0VarM4862c == null) {
                                                                                            FirebaseFirestore firebaseFirestoreM1736b2 = FirebaseFirestore.m1736b();
                                                                                            if (uj0Var.m7763W()) {
                                                                                                str4 = "requestedModFeatures";
                                                                                            } else {
                                                                                                str4 = "reportedIssues";
                                                                                            }
                                                                                            C0543ks c0543ksM1738a2 = firebaseFirestoreM1736b2.m1738a(str4);
                                                                                            SecureRandom secureRandom2 = jw2.f6436a;
                                                                                            sb = new StringBuilder();
                                                                                            while (i4 < 20) {
                                                                                                sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(jw2.f6436a.nextInt(62)));
                                                                                            }
                                                                                            nb0VarM4862c = c0543ksM1738a2.m4862c(sb.toString());
                                                                                            uj0Var.f12839h0 = nb0VarM4862c;
                                                                                        }
                                                                                        uj0Var.m7764X(true);
                                                                                        os0Var2 = uj0Var.f12836e0;
                                                                                        if (os0Var2 != null) {
                                                                                            systemService = linearLayout2.getContext().getSystemService("input_method");
                                                                                            if (systemService instanceof InputMethodManager) {
                                                                                                inputMethodManager = (InputMethodManager) systemService;
                                                                                            } else {
                                                                                                inputMethodManager = null;
                                                                                            }
                                                                                            if (inputMethodManager != null) {
                                                                                                inputMethodManager.hideSoftInputFromWindow(linearLayout2.getWindowToken(), 0);
                                                                                            }
                                                                                        }
                                                                                        RunnableC0590m1 runnableC0590m2 = new RunnableC0590m1(uj0Var, 16);
                                                                                        uj0Var.f12838g0 = runnableC0590m2;
                                                                                        uj0Var.f12837f0.postDelayed(runnableC0590m2, 20000L);
                                                                                        nb0VarM4862c.m5602a(mapM7720Q, kf2.f6768b).addOnCompleteListener(new C0058b5(10, uj0Var, runnableC0590m2));
                                                                                        return;
                                                                                }
                                                                            }
                                                                        });
                                                                        textView5.setText(m7763W() ? "Request New Mod or Feature" : "Report Mods Issue");
                                                                        textView2.setText(m7763W() ? "add_circle_outline" : "bug_report");
                                                                        textView4.setText(m7763W() ? "Request to add new mods or enhance existing ones with additional features" : "Notify us about problems or bugs with specific mods.");
                                                                        textInputLayout2.setHint(m7763W() ? "Features / Mods *" : "Describe problem *");
                                                                        textInputLayout.setHint("Additional details (optional)");
                                                                        textInputLayout4.setVisibility(m7763W() ? 0 : 8);
                                                                        if (m7763W()) {
                                                                            materialAutoCompleteTextView.setAdapter(new ArrayAdapter(m3841R(), android.R.layout.simple_dropdown_item_1line, AbstractC0654ns.m5682E("Existing App", "New App")));
                                                                        }
                                                                        Bundle bundle2 = this.f5190m;
                                                                        String string = bundle2 != null ? bundle2.getString("game") : null;
                                                                        Bundle bundle3 = this.f5190m;
                                                                        String string2 = bundle3 != null ? bundle3.getString("package") : null;
                                                                        if (string != null && !al2.m260O(string)) {
                                                                            textInputEditText3.setText(string);
                                                                            if (string2 != null && !al2.m260O(string2)) {
                                                                                textInputEditText4.setText(string2);
                                                                            }
                                                                            if (m7763W()) {
                                                                                materialAutoCompleteTextView.setText((CharSequence) "Existing App", false);
                                                                            }
                                                                        }
                                                                        va3 va3VarM1721e = FirebaseAuth.getInstance().m1721e();
                                                                        if (va3VarM1721e == null || (str = va3VarM1721e.f13240b.f4865c) == null || al2.m260O(str)) {
                                                                            str = null;
                                                                        }
                                                                        String strM5431Q = AbstractC0617ms.m5431Q(AbstractC0380gb.m3315Y(new String[]{str, va3VarM1721e != null ? va3VarM1721e.f13240b.f4868f : null}), " • ", null, null, null, 62);
                                                                        textView3.setText(al2.m260O(strM5431Q) ? "" : "Submitting as ".concat(strM5431Q));
                                                                        Iterator it = AbstractC0654ns.m5682E(textInputLayout3, textInputLayout4, textInputLayout2).iterator();
                                                                        while (true) {
                                                                            final int i3 = 1;
                                                                            if (!it.hasNext()) {
                                                                                os0Var.f9922b.setOnClickListener(new View.OnClickListener(this) { // from class: tj0

                                                                                    /* JADX INFO: renamed from: b */
                                                                                    public final /* synthetic */ uj0 f12412b;

                                                                                    {
                                                                                        this.f12412b = this;
                                                                                    }

                                                                                    /* JADX WARN: Code duplicated, block: B:101:0x01a7  */
                                                                                    /* JADX WARN: Code duplicated, block: B:110:0x0207  */
                                                                                    /* JADX WARN: Code duplicated, block: B:111:0x0212  */
                                                                                    /* JADX WARN: Code duplicated, block: B:114:0x021b  */
                                                                                    /* JADX WARN: Code duplicated, block: B:116:0x0225  */
                                                                                    /* JADX WARN: Code duplicated, block: B:117:0x0228  */
                                                                                    /* JADX WARN: Code duplicated, block: B:121:0x023a A[LOOP:0: B:119:0x0236->B:121:0x023a, LOOP_END] */
                                                                                    /* JADX WARN: Code duplicated, block: B:130:0x0272  */
                                                                                    /* JADX WARN: Code duplicated, block: B:131:0x0276  */
                                                                                    /* JADX WARN: Code duplicated, block: B:133:0x0279  */
                                                                                    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
                                                                                    /* JADX WARN: Code duplicated, block: B:96:0x018c  */
                                                                                    /* JADX WARN: Code duplicated, block: B:98:0x019b  */
                                                                                    @Override // android.view.View.OnClickListener
                                                                                    public final void onClick(View view) {
                                                                                        boolean z;
                                                                                        List listM6243i;
                                                                                        int i4;
                                                                                        String str2;
                                                                                        String str3;
                                                                                        Uri uriM7962c;
                                                                                        HashMap mapM7720Q;
                                                                                        nb0 nb0VarM4862c;
                                                                                        os0 os0Var2;
                                                                                        LinearLayout linearLayout2;
                                                                                        Object systemService;
                                                                                        InputMethodManager inputMethodManager;
                                                                                        String str4;
                                                                                        StringBuilder sb;
                                                                                        int i5;
                                                                                        String string3;
                                                                                        String string4;
                                                                                        String string5;
                                                                                        String string6;
                                                                                        String string7;
                                                                                        String string8;
                                                                                        int i6 = i3;
                                                                                        uj0 uj0Var = this.f12412b;
                                                                                        switch (i6) {
                                                                                            case 0:
                                                                                                uj0Var.m3857r().m681N();
                                                                                                return;
                                                                                            default:
                                                                                                os0 os0Var3 = uj0Var.f12836e0;
                                                                                                if (os0Var3 == null) {
                                                                                                    return;
                                                                                                }
                                                                                                TextInputLayout textInputLayout5 = os0Var3.f9928h;
                                                                                                if (uj0Var.f12840i0) {
                                                                                                    return;
                                                                                                }
                                                                                                va3 va3VarM1721e2 = FirebaseAuth.getInstance().m1721e();
                                                                                                if (va3VarM1721e2 == null) {
                                                                                                    Toast.makeText(uj0Var.m3841R(), "Sign in required", 0).show();
                                                                                                    return;
                                                                                                }
                                                                                                Editable text = os0Var3.f9925e.getText();
                                                                                                String string9 = (text == null || (string8 = text.toString()) == null) ? null : al2.m275d0(string8).toString();
                                                                                                String str5 = "";
                                                                                                if (string9 == null) {
                                                                                                    string9 = "";
                                                                                                }
                                                                                                Editable text2 = os0Var3.f9926f.getText();
                                                                                                String string10 = (text2 == null || (string7 = text2.toString()) == null) ? null : al2.m275d0(string7).toString();
                                                                                                if (string10 == null) {
                                                                                                    string10 = "";
                                                                                                }
                                                                                                Editable text3 = os0Var3.f9927g.getText();
                                                                                                String string11 = (text3 == null || (string6 = text3.toString()) == null) ? null : al2.m275d0(string6).toString();
                                                                                                if (string11 == null) {
                                                                                                    string11 = "";
                                                                                                }
                                                                                                Editable text4 = os0Var3.f9924d.getText();
                                                                                                String string12 = (text4 == null || (string5 = text4.toString()) == null) ? null : al2.m275d0(string5).toString();
                                                                                                if (string12 == null) {
                                                                                                    string12 = "";
                                                                                                }
                                                                                                Editable text5 = os0Var3.f9923c.getText();
                                                                                                String string13 = (text5 == null || (string4 = text5.toString()) == null) ? null : al2.m275d0(string4).toString();
                                                                                                if (string13 == null) {
                                                                                                    string13 = "";
                                                                                                }
                                                                                                if (string9.length() == 0) {
                                                                                                    os0Var3.f9929i.setError("Enter the app or game name");
                                                                                                    z = false;
                                                                                                } else {
                                                                                                    z = true;
                                                                                                }
                                                                                                if (uj0Var.m7763W() && string11.length() == 0) {
                                                                                                    os0Var3.f9930j.setError("Choose new or existing");
                                                                                                    z = false;
                                                                                                }
                                                                                                Pattern patternCompile = Pattern.compile("\\s+");
                                                                                                patternCompile.getClass();
                                                                                                Matcher matcher = patternCompile.matcher(string12);
                                                                                                if (matcher.find()) {
                                                                                                    ArrayList arrayList = new ArrayList(10);
                                                                                                    int iEnd = 0;
                                                                                                    do {
                                                                                                        arrayList.add(string12.subSequence(iEnd, matcher.start()).toString());
                                                                                                        iEnd = matcher.end();
                                                                                                    } while (matcher.find());
                                                                                                    arrayList.add(string12.subSequence(iEnd, string12.length()).toString());
                                                                                                    listM6243i = arrayList;
                                                                                                } else {
                                                                                                    listM6243i = AbstractC0694on.m6243i(string12.toString());
                                                                                                }
                                                                                                if (listM6243i.isEmpty()) {
                                                                                                    i4 = 0;
                                                                                                } else {
                                                                                                    Iterator it2 = listM6243i.iterator();
                                                                                                    i4 = 0;
                                                                                                    while (it2.hasNext()) {
                                                                                                        if (((String) it2.next()).length() > 0 && (i4 = i4 + 1) < 0) {
                                                                                                            throw new ArithmeticException("Count overflow has happened.");
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                if (string12.length() != 0) {
                                                                                                    if (i4 <= 6) {
                                                                                                        textInputLayout5.setError("Please write more than 6 words (" + i4 + " so far)");
                                                                                                    }
                                                                                                    if (z) {
                                                                                                        h83 h83Var2 = va3VarM1721e2.f13240b;
                                                                                                        wv1 wv1Var4 = new wv1("uid", h83Var2.f4863a);
                                                                                                        str2 = h83Var2.f4868f;
                                                                                                        if (str2 == null) {
                                                                                                            str2 = "";
                                                                                                        }
                                                                                                        wv1 wv1Var5 = new wv1("email", str2);
                                                                                                        str3 = h83Var2.f4865c;
                                                                                                        if (str3 == null) {
                                                                                                            str3 = "";
                                                                                                        }
                                                                                                        wv1 wv1Var6 = new wv1("name", str3);
                                                                                                        uriM7962c = va3VarM1721e2.m7962c();
                                                                                                        if (uriM7962c != null && (string3 = uriM7962c.toString()) != null) {
                                                                                                            str5 = string3;
                                                                                                        }
                                                                                                        mapM7720Q = ui1.m7720Q(wv1Var4, wv1Var5, wv1Var6, new wv1("pp", str5), new wv1("appName", string9), new wv1("packageName", string10), new wv1("details", string13), new wv1("status", "Pending"), new wv1("submittedAt", xk0.f14464a));
                                                                                                        if (uj0Var.m7763W()) {
                                                                                                            mapM7720Q.put("appType", string11);
                                                                                                            mapM7720Q.put("features", string12);
                                                                                                        } else {
                                                                                                            mapM7720Q.put("problem", string12);
                                                                                                        }
                                                                                                        nb0VarM4862c = uj0Var.f12839h0;
                                                                                                        if (nb0VarM4862c == null) {
                                                                                                            FirebaseFirestore firebaseFirestoreM1736b2 = FirebaseFirestore.m1736b();
                                                                                                            if (uj0Var.m7763W()) {
                                                                                                                str4 = "requestedModFeatures";
                                                                                                            } else {
                                                                                                                str4 = "reportedIssues";
                                                                                                            }
                                                                                                            C0543ks c0543ksM1738a2 = firebaseFirestoreM1736b2.m1738a(str4);
                                                                                                            SecureRandom secureRandom2 = jw2.f6436a;
                                                                                                            sb = new StringBuilder();
                                                                                                            for (i5 = 0; i5 < 20; i5++) {
                                                                                                                sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(jw2.f6436a.nextInt(62)));
                                                                                                            }
                                                                                                            nb0VarM4862c = c0543ksM1738a2.m4862c(sb.toString());
                                                                                                            uj0Var.f12839h0 = nb0VarM4862c;
                                                                                                        }
                                                                                                        uj0Var.m7764X(true);
                                                                                                        os0Var2 = uj0Var.f12836e0;
                                                                                                        if (os0Var2 != null && (linearLayout2 = os0Var2.f9921a) != null) {
                                                                                                            systemService = linearLayout2.getContext().getSystemService("input_method");
                                                                                                            if (systemService instanceof InputMethodManager) {
                                                                                                                inputMethodManager = (InputMethodManager) systemService;
                                                                                                            } else {
                                                                                                                inputMethodManager = null;
                                                                                                            }
                                                                                                            if (inputMethodManager != null) {
                                                                                                                inputMethodManager.hideSoftInputFromWindow(linearLayout2.getWindowToken(), 0);
                                                                                                            }
                                                                                                        }
                                                                                                        RunnableC0590m1 runnableC0590m2 = new RunnableC0590m1(uj0Var, 16);
                                                                                                        uj0Var.f12838g0 = runnableC0590m2;
                                                                                                        uj0Var.f12837f0.postDelayed(runnableC0590m2, 20000L);
                                                                                                        nb0VarM4862c.m5602a(mapM7720Q, kf2.f6768b).addOnCompleteListener(new C0058b5(10, uj0Var, runnableC0590m2));
                                                                                                        return;
                                                                                                    }
                                                                                                    return;
                                                                                                }
                                                                                                textInputLayout5.setError(uj0Var.m7763W() ? "List the features you want" : "Describe the problem");
                                                                                                z = false;
                                                                                                if (z) {
                                                                                                    return;
                                                                                                }
                                                                                                h83 h83Var3 = va3VarM1721e2.f13240b;
                                                                                                wv1 wv1Var7 = new wv1("uid", h83Var3.f4863a);
                                                                                                str2 = h83Var3.f4868f;
                                                                                                if (str2 == null) {
                                                                                                    str2 = "";
                                                                                                }
                                                                                                wv1 wv1Var8 = new wv1("email", str2);
                                                                                                str3 = h83Var3.f4865c;
                                                                                                if (str3 == null) {
                                                                                                    str3 = "";
                                                                                                }
                                                                                                wv1 wv1Var9 = new wv1("name", str3);
                                                                                                uriM7962c = va3VarM1721e2.m7962c();
                                                                                                if (uriM7962c != null) {
                                                                                                    str5 = string3;
                                                                                                }
                                                                                                mapM7720Q = ui1.m7720Q(wv1Var7, wv1Var8, wv1Var9, new wv1("pp", str5), new wv1("appName", string9), new wv1("packageName", string10), new wv1("details", string13), new wv1("status", "Pending"), new wv1("submittedAt", xk0.f14464a));
                                                                                                if (uj0Var.m7763W()) {
                                                                                                    mapM7720Q.put("appType", string11);
                                                                                                    mapM7720Q.put("features", string12);
                                                                                                } else {
                                                                                                    mapM7720Q.put("problem", string12);
                                                                                                }
                                                                                                nb0VarM4862c = uj0Var.f12839h0;
                                                                                                if (nb0VarM4862c == null) {
                                                                                                    FirebaseFirestore firebaseFirestoreM1736b3 = FirebaseFirestore.m1736b();
                                                                                                    if (uj0Var.m7763W()) {
                                                                                                        str4 = "requestedModFeatures";
                                                                                                    } else {
                                                                                                        str4 = "reportedIssues";
                                                                                                    }
                                                                                                    C0543ks c0543ksM1738a3 = firebaseFirestoreM1736b3.m1738a(str4);
                                                                                                    SecureRandom secureRandom3 = jw2.f6436a;
                                                                                                    sb = new StringBuilder();
                                                                                                    while (i5 < 20) {
                                                                                                        sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(jw2.f6436a.nextInt(62)));
                                                                                                    }
                                                                                                    nb0VarM4862c = c0543ksM1738a3.m4862c(sb.toString());
                                                                                                    uj0Var.f12839h0 = nb0VarM4862c;
                                                                                                }
                                                                                                uj0Var.m7764X(true);
                                                                                                os0Var2 = uj0Var.f12836e0;
                                                                                                if (os0Var2 != null) {
                                                                                                    systemService = linearLayout2.getContext().getSystemService("input_method");
                                                                                                    if (systemService instanceof InputMethodManager) {
                                                                                                        inputMethodManager = (InputMethodManager) systemService;
                                                                                                    } else {
                                                                                                        inputMethodManager = null;
                                                                                                    }
                                                                                                    if (inputMethodManager != null) {
                                                                                                        inputMethodManager.hideSoftInputFromWindow(linearLayout2.getWindowToken(), 0);
                                                                                                    }
                                                                                                }
                                                                                                RunnableC0590m1 runnableC0590m3 = new RunnableC0590m1(uj0Var, 16);
                                                                                                uj0Var.f12838g0 = runnableC0590m3;
                                                                                                uj0Var.f12837f0.postDelayed(runnableC0590m3, 20000L);
                                                                                                nb0VarM4862c.m5602a(mapM7720Q, kf2.f6768b).addOnCompleteListener(new C0058b5(10, uj0Var, runnableC0590m3));
                                                                                                return;
                                                                                        }
                                                                                    }
                                                                                });
                                                                                LinearLayout linearLayout2 = os0Var.f9921a;
                                                                                linearLayout2.getClass();
                                                                                return linearLayout2;
                                                                            }
                                                                            Object next = it.next();
                                                                            next.getClass();
                                                                            TextInputLayout textInputLayout5 = (TextInputLayout) next;
                                                                            EditText editText = textInputLayout5.getEditText();
                                                                            if (editText != null) {
                                                                                editText.addTextChangedListener(new xf0(textInputLayout5, i3));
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
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: F */
    public final void mo986F() {
        RunnableC0590m1 runnableC0590m1 = this.f12838g0;
        if (runnableC0590m1 != null) {
            this.f12837f0.removeCallbacks(runnableC0590m1);
        }
        this.f12836e0 = null;
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m7763W() {
        Bundle bundle = this.f5190m;
        return mb1.m5298b(bundle != null ? bundle.getString("type") : null, "feature");
    }

    /* JADX INFO: renamed from: X */
    public final void m7764X(boolean z) {
        this.f12840i0 = z;
        os0 os0Var = this.f12836e0;
        if (os0Var != null) {
            MaterialButton materialButton = os0Var.f9922b;
            materialButton.setEnabled(!z);
            materialButton.setText(z ? "Submitting..." : "Submit");
        }
    }
}
