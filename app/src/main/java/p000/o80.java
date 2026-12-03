package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.aadil.gamespace.fake.frameworks.BPackageManager;
import com.aadil.virtual.R;
import com.google.android.material.button.MaterialButton;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o80 extends s42 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f8886c;

    /* JADX INFO: renamed from: d */
    public List f8887d;

    /* JADX INFO: renamed from: e */
    public final Object f8888e;

    /* JADX INFO: renamed from: f */
    public final Object f8889f;

    public o80(f11 f11Var) {
        this.f8886c = 1;
        this.f8888e = f11Var;
        this.f8887d = hf0.f4949a;
        this.f8889f = new q80(150);
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: a */
    public final int mo3434a() {
        switch (this.f8886c) {
            case 0:
                break;
        }
        return this.f8887d.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v23, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r6v16 */
    @Override // p000.s42
    /* JADX INFO: renamed from: c */
    public final void mo3436c(q52 q52Var, int i) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        PackageInfo packageInfo2;
        int i2 = this.f8886c;
        Object objValueOf = null;
        Object obj = this.f8889f;
        switch (i2) {
            case 0:
                final s80 s80Var = (s80) obj;
                final d80 d80Var = (d80) this.f8887d.get(i);
                C0865t7 c0865t7 = ((n80) q52Var).f8283t;
                LinearLayout linearLayout = (LinearLayout) c0865t7.f12272a;
                TextView textView = (TextView) c0865t7.f12274c;
                MaterialButton materialButton = (MaterialButton) c0865t7.f12273b;
                PackageManager packageManager = linearLayout.getContext().getPackageManager();
                TextView textView2 = (TextView) c0865t7.f12276e;
                String strM2195a = d80Var.m2195a();
                if (al2.m260O(strM2195a)) {
                    strM2195a = d80Var.m2196b();
                }
                textView2.setText(strM2195a);
                ((TextView) c0865t7.f12277f).setText(d80Var.m2196b());
                HashMap map = (HashMap) this.f8888e;
                String strM2196b = d80Var.m2196b();
                Object applicationIcon = map.get(strM2196b);
                if (applicationIcon == null) {
                    try {
                        applicationIcon = packageManager.getApplicationIcon(d80Var.m2196b());
                    } catch (Throwable unused) {
                        applicationIcon = null;
                    }
                    map.put(strM2196b, applicationIcon);
                }
                Drawable drawable = (Drawable) applicationIcon;
                ImageView imageView = (ImageView) c0865t7.f12275d;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                } else {
                    imageView.setImageResource(R.mipmap.ic_launcher_round);
                }
                e80 e80Var = e80.INSTANCE;
                String strM2196b2 = d80Var.m2196b();
                e80Var.getClass();
                boolean zM2608c = e80.m2608c(strM2196b2);
                final boolean z = false;
                if (!zM2608c) {
                    Context context = ((LinearLayout) c0865t7.f12272a).getContext();
                    context.getClass();
                    String strM2196b3 = d80Var.m2196b();
                    try {
                        strM2196b3.getClass();
                        try {
                            packageInfo = context.getPackageManager().getPackageInfo(strM2196b3, Build.VERSION.SDK_INT >= 28 ? 134217728 : 64);
                        } catch (Throwable unused2) {
                            packageInfo = null;
                        }
                        Long lValueOf = packageInfo == null ? null : Build.VERSION.SDK_INT >= 28 ? Long.valueOf(packageInfo.getLongVersionCode()) : Long.valueOf(packageInfo.versionCode);
                        try {
                            packageInfo2 = BPackageManager.get().getPackageInfo(strM2196b3, 0, 0);
                        } catch (Throwable unused3) {
                            packageInfo2 = null;
                        }
                        objValueOf = packageInfo2 != null ? Long.valueOf(Build.VERSION.SDK_INT >= 28 ? packageInfo2.getLongVersionCode() : packageInfo2.versionCode) : null;
                        if (lValueOf != null && objValueOf != null && !lValueOf.equals(objValueOf)) {
                            z = true;
                        }
                        break;
                    } catch (Throwable unused4) {
                    }
                }
                materialButton.setText(zM2608c ? "Working..." : z ? "Update" : "Launch");
                boolean z2 = !zM2608c;
                materialButton.setEnabled(z2);
                textView.setEnabled(z2);
                materialButton.setOnClickListener(new View.OnClickListener() { // from class: m80
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        r70 r70VarValueOf;
                        boolean z3 = z;
                        s80 s80Var2 = s80Var;
                        d80 d80Var2 = d80Var;
                        if (z3) {
                            Context contextM3841R = s80Var2.m3841R();
                            o51 o51VarM746P = ay0.m746P(s80Var2.m3840Q(), "system_update", "Updating", d80Var2.m2195a(), "Please wait, your data is kept");
                            Handler handler = w70.f13731a;
                            String strM2196b4 = d80Var2.m2196b();
                            w70.m8148c(contextM3841R, strM2196b4, new C0613mo(o51VarM746P, s80Var2, d80Var2, 1), new C0782r(new v70(strM2196b4, d80Var2.m2195a()), 4));
                            return;
                        }
                        Context contextM3841R2 = s80Var2.m3841R();
                        View viewInflate = s80Var2.m3855p().inflate(R.layout.view_dev_launch, (ViewGroup) null, false);
                        int i3 = R.id.activityBox;
                        LinearLayout linearLayout2 = (LinearLayout) zx0.m9291g(viewInflate, R.id.activityBox);
                        if (linearLayout2 != null) {
                            i3 = R.id.btnChoose;
                            TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.btnChoose);
                            if (textView3 != null) {
                                i3 = R.id.etActivity;
                                EditText editText = (EditText) zx0.m9291g(viewInflate, R.id.etActivity);
                                if (editText != null) {
                                    i3 = R.id.etPath;
                                    EditText editText2 = (EditText) zx0.m9291g(viewInflate, R.id.etPath);
                                    if (editText2 != null) {
                                        i3 = R.id.pathRow;
                                        LinearLayout linearLayout3 = (LinearLayout) zx0.m9291g(viewInflate, R.id.pathRow);
                                        if (linearLayout3 != null) {
                                            i3 = R.id.rbCustom;
                                            RadioButton radioButton = (RadioButton) zx0.m9291g(viewInflate, R.id.rbCustom);
                                            if (radioButton != null) {
                                                i3 = R.id.rbNone;
                                                RadioButton radioButton2 = (RadioButton) zx0.m9291g(viewInflate, R.id.rbNone);
                                                if (radioButton2 != null) {
                                                    RadioButton radioButton3 = (RadioButton) zx0.m9291g(viewInflate, R.id.rbOffset);
                                                    if (radioButton3 != null) {
                                                        RadioGroup radioGroup = (RadioGroup) zx0.m9291g(viewInflate, R.id.rg);
                                                        if (radioGroup != null) {
                                                            final C0640ne c0640ne = new C0640ne();
                                                            c0640ne.f8397b = (LinearLayout) viewInflate;
                                                            c0640ne.f8398c = linearLayout2;
                                                            c0640ne.f8399d = textView3;
                                                            c0640ne.f8396a = editText;
                                                            c0640ne.f8400e = linearLayout3;
                                                            c0640ne.f8401f = radioButton;
                                                            c0640ne.f8402g = radioButton2;
                                                            c0640ne.f8403h = radioButton3;
                                                            c0640ne.f8404i = radioGroup;
                                                            s80Var2.f11866h0 = editText2;
                                                            s80Var2.f11868j0 = d80Var2.m2196b();
                                                            e80 e80Var2 = e80.INSTANCE;
                                                            String strM2196b5 = d80Var2.m2196b();
                                                            e80Var2.getClass();
                                                            strM2196b5.getClass();
                                                            try {
                                                                String string = contextM3841R2.getApplicationContext().getSharedPreferences("dev_apps", 0).getString("mode_".concat(strM2196b5), "NONE");
                                                                string.getClass();
                                                                r70VarValueOf = r70.valueOf(string);
                                                            } catch (Throwable unused5) {
                                                                r70VarValueOf = r70.f11387a;
                                                            }
                                                            int iOrdinal = r70VarValueOf.ordinal();
                                                            int i4 = 2;
                                                            if (iOrdinal == 0) {
                                                                ((RadioButton) c0640ne.f8402g).setChecked(true);
                                                            } else if (iOrdinal == 1) {
                                                                ((RadioButton) c0640ne.f8403h).setChecked(true);
                                                            } else {
                                                                if (iOrdinal != 2) {
                                                                    p41.m6402a();
                                                                    return;
                                                                }
                                                                ((RadioButton) c0640ne.f8401f).setChecked(true);
                                                            }
                                                            editText2.setFocusable(false);
                                                            editText2.setCursorVisible(false);
                                                            editText2.setHint("No library chosen");
                                                            e80 e80Var3 = e80.INSTANCE;
                                                            String strM2196b6 = d80Var2.m2196b();
                                                            e80Var3.getClass();
                                                            strM2196b6.getClass();
                                                            String string2 = contextM3841R2.getApplicationContext().getSharedPreferences("dev_apps", 0).getString("path_".concat(strM2196b6), "");
                                                            if (string2 == null) {
                                                                string2 = "";
                                                            }
                                                            String str = (al2.m260O(string2) || il2.m4153G(string2, "/", false) || il2.m4153G(string2, "content://", false)) ? null : string2;
                                                            if (str == null) {
                                                                str = "";
                                                            }
                                                            s80Var2.f11867i0 = str;
                                                            editText2.setText(str);
                                                            editText2.setOnClickListener(new f80(s80Var2, 1));
                                                            EditText editText3 = (EditText) c0640ne.f8396a;
                                                            String strM2196b7 = d80Var2.m2196b();
                                                            strM2196b7.getClass();
                                                            String string3 = contextM3841R2.getApplicationContext().getSharedPreferences("dev_apps", 0).getString("act_".concat(strM2196b7), "");
                                                            editText3.setText(string3 != null ? string3 : "");
                                                            s80.m7221b0(c0640ne);
                                                            ((RadioGroup) c0640ne.f8404i).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: g80
                                                                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                                                                public final void onCheckedChanged(RadioGroup radioGroup2, int i5) {
                                                                    radioGroup2.getClass();
                                                                    s80.m7221b0(c0640ne);
                                                                }
                                                            });
                                                            ((TextView) c0640ne.f8399d).setOnClickListener(new f80(s80Var2, i4));
                                                            w52 w52Var = new w52();
                                                            DialogInterfaceC0787r4 dialogInterfaceC0787r4M158j = ae0.m158j(s80Var2.m3840Q(), "tune", d80Var2.m2195a(), "What do you want to add to the game process?", null, new C0829s9("Launch", new C0966vy(c0640ne, s80Var2, d80Var2, w52Var, 2)), null, "Close", null, (LinearLayout) c0640ne.f8397b, null, 13136);
                                                            w52Var.f13714a = dialogInterfaceC0787r4M158j;
                                                            if (dialogInterfaceC0787r4M158j != null) {
                                                                dialogInterfaceC0787r4M158j.setOnDismissListener(new h80(s80Var2, 0));
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        i3 = R.id.rg;
                                                    } else {
                                                        i3 = R.id.rbOffset;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
                    }
                });
                textView.setOnClickListener(new ViewOnClickListenerC0576lo(2, s80Var, d80Var));
                break;
            default:
                v70 v70Var = (v70) this.f8887d.get(i);
                o81 o81Var = ((p80) q52Var).f10212t;
                o81Var.f8892c.setText(v70Var.f13192b);
                TextView textView3 = o81Var.f8893d;
                String str = v70Var.f13191a;
                textView3.setText(str);
                LinearLayout linearLayout2 = o81Var.f8890a;
                PackageManager packageManager2 = linearLayout2.getContext().getPackageManager();
                q80 q80Var = (q80) obj;
                Drawable drawable2 = (Drawable) q80Var.get(str);
                ?? r6 = drawable2;
                if (drawable2 == null) {
                    try {
                        objValueOf = packageManager2.getApplicationIcon(str);
                        break;
                    } catch (Throwable unused5) {
                    }
                    if (objValueOf != null) {
                        q80Var.put(str, objValueOf);
                    }
                    r6 = objValueOf;
                }
                ?? r11 = o81Var.f8891b;
                if (r6 != 0) {
                    r11.setImageDrawable(r6);
                } else {
                    r11.setImageResource(R.mipmap.ic_launcher_round);
                }
                linearLayout2.setOnClickListener(new ViewOnClickListenerC0576lo(3, this, v70Var));
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00af A[PHI: r4
      0x00af: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:16:0x0075, B:18:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.s42
    /* JADX INFO: renamed from: e */
    public final q52 mo3437e(ViewGroup viewGroup, int i) {
        int i2 = this.f8886c;
        int i3 = R.id.tvPackage;
        switch (i2) {
            case 0:
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_dev_app, viewGroup, false);
                int i4 = R.id.btnLaunch;
                MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnLaunch);
                if (materialButton != null) {
                    i4 = R.id.btnMore;
                    TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.btnMore);
                    if (textView != null) {
                        ImageView imageView = (ImageView) zx0.m9291g(viewInflate, R.id.ivIcon);
                        if (imageView != null) {
                            TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.tvName);
                            if (textView2 != null) {
                                TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.tvPackage);
                                if (textView3 != null) {
                                    return new n80(new C0865t7((LinearLayout) viewInflate, materialButton, textView, imageView, textView2, textView3));
                                }
                            } else {
                                i3 = R.id.tvName;
                            }
                        } else {
                            i3 = R.id.ivIcon;
                        }
                    } else {
                        i3 = i4;
                    }
                } else {
                    i3 = i4;
                }
                C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
                return null;
            default:
                View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_picker_app, viewGroup, false);
                ImageView imageView2 = (ImageView) zx0.m9291g(viewInflate2, R.id.ivIcon);
                if (imageView2 != null) {
                    TextView textView4 = (TextView) zx0.m9291g(viewInflate2, R.id.tvName);
                    if (textView4 != null) {
                        TextView textView5 = (TextView) zx0.m9291g(viewInflate2, R.id.tvPackage);
                        if (textView5 != null) {
                            return new p80(new o81((LinearLayout) viewInflate2, imageView2, textView4, textView5));
                        }
                    } else {
                        i3 = R.id.tvName;
                    }
                } else {
                    i3 = R.id.ivIcon;
                }
                C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i3)));
                return null;
        }
    }

    public o80(s80 s80Var) {
        this.f8886c = 0;
        this.f8889f = s80Var;
        this.f8887d = hf0.f4949a;
        this.f8888e = new HashMap();
    }
}
