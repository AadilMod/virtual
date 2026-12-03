package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.aadil.virtual.data.model.AppLinks;
import com.aadil.virtual.data.model.VipInfo;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.firebase.auth.FirebaseAuth;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class pf2 extends hs0 {

    /* JADX INFO: renamed from: e0 */
    public z10 f10304e0;

    /* JADX INFO: renamed from: f0 */
    public final nv0 f10305f0 = new nv0(this, 4);

    /* JADX INFO: renamed from: g0 */
    public final nf2 f10306g0 = new nf2(this, 12);

    /* JADX INFO: renamed from: h0 */
    public final bs0 f10307h0 = m3839P(new pt1(15), new C0093c4(3));

    /* JADX INFO: renamed from: i0 */
    public final List f10308i0 = AbstractC0654ns.m5682E("system", "light", "dark");

    /* JADX INFO: renamed from: j0 */
    public final List f10309j0 = AbstractC0654ns.m5682E("System default", "Light", "Dark");

    /* JADX INFO: renamed from: W */
    public static ry0 m6472W(pf2 pf2Var, String str, String str2, String str3, tt0 tt0Var, int i) {
        boolean z = (i & 8) == 0;
        boolean z2 = (i & 16) == 0;
        LayoutInflater layoutInflaterM3855p = pf2Var.m3855p();
        z10 z10Var = pf2Var.f10304e0;
        z10Var.getClass();
        ry0 ry0VarM7141a = ry0.m7141a(layoutInflaterM3855p.inflate(R.layout.item_setting_row, (ViewGroup) z10Var.f15206e, false));
        LinearLayout linearLayout = (LinearLayout) ry0VarM7141a.f11742b;
        TextView textView = (TextView) ry0VarM7141a.f11743c;
        textView.setText(str);
        TextView textView2 = (TextView) ry0VarM7141a.f11746f;
        textView2.setText(str2);
        TextView textView3 = (TextView) ry0VarM7141a.f11744d;
        textView3.setVisibility((str3 == null || al2.m260O(str3)) ? 8 : 0);
        textView3.setText(str3);
        ((SwitchMaterial) ry0VarM7141a.f11745e).setVisibility(z2 ? 0 : 8);
        linearLayout.setOnClickListener(new c01(tt0Var, 1));
        if (z) {
            Context contextM3841R = pf2Var.m3841R();
            linearLayout.setBackgroundResource(R.drawable.bg_highlight);
            textView.setTextColor(contextM3841R.getColor(R.color.white));
            textView2.setTextColor(contextM3841R.getColor(R.color.white));
            textView3.setTextColor(contextM3841R.getColor(R.color.light_blue));
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(do0.m2312o(pf2Var.m3841R(), 12));
            marginLayoutParams.setMarginEnd(do0.m2312o(pf2Var.m3841R(), 12));
            marginLayoutParams.topMargin = do0.m2312o(pf2Var.m3841R(), 6);
            marginLayoutParams.bottomMargin = do0.m2312o(pf2Var.m3841R(), 6);
        }
        z10 z10Var2 = pf2Var.f10304e0;
        z10Var2.getClass();
        ((LinearLayout) z10Var2.f15206e).addView(linearLayout);
        return ry0VarM7141a;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: D */
    public final View mo2099D(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_settings, viewGroup, false);
        int i2 = R.id.btnSignIn;
        MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnSignIn);
        if (materialButton != null) {
            i2 = R.id.btnVip;
            MaterialButton materialButton2 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnVip);
            if (materialButton2 != null) {
                i2 = R.id.ivAvatar;
                ImageView imageView = (ImageView) zx0.m9291g(viewInflate, R.id.ivAvatar);
                if (imageView != null) {
                    i2 = R.id.rows;
                    LinearLayout linearLayout = (LinearLayout) zx0.m9291g(viewInflate, R.id.rows);
                    if (linearLayout != null) {
                        ScrollView scrollView = (ScrollView) viewInflate;
                        i2 = R.id.starBadge;
                        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.starBadge);
                        if (textView != null) {
                            i2 = R.id.tvEmail;
                            TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.tvEmail);
                            if (textView2 != null) {
                                i2 = R.id.tvName;
                                TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.tvName);
                                if (textView3 != null) {
                                    i2 = R.id.tvVipExpiry;
                                    TextView textView4 = (TextView) zx0.m9291g(viewInflate, R.id.tvVipExpiry);
                                    if (textView4 != null) {
                                        i2 = R.id.tvVipLabel;
                                        TextView textView5 = (TextView) zx0.m9291g(viewInflate, R.id.tvVipLabel);
                                        if (textView5 != null) {
                                            this.f10304e0 = new z10(scrollView, materialButton, materialButton2, imageView, linearLayout, scrollView, textView, textView2, textView3, textView4, textView5);
                                            materialButton.setOnClickListener(new lf2(this, i));
                                            z10 z10Var = this.f10304e0;
                                            z10Var.getClass();
                                            ScrollView scrollView2 = (ScrollView) z10Var.f15202a;
                                            scrollView2.getClass();
                                            return scrollView2;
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
        this.f10304e0 = null;
        this.f5166L = true;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: L */
    public final void mo990L() {
        this.f5166L = true;
        FirebaseAuth.getInstance().m1720d(this.f10305f0);
        x03.INSTANCE.getClass();
        x03.m8435c(this.f10306g0);
        C0598m9.INSTANCE.getClass();
        if (C0598m9.m5276h()) {
            return;
        }
        C0598m9.m5279k(m3841R(), new C0782r(this, 15));
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: M */
    public final void mo991M() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        firebaseAuth.f2394c.remove(this.f10305f0);
        x03.INSTANCE.getClass();
        x03.m8440h(this.f10306g0);
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: X */
    public final void m6473X(String str) {
        TextView textView = new TextView(m3841R());
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        textView.setText(upperCase);
        textView.setTextSize(12.0f);
        textView.setTextColor(textView.getContext().getColor(R.color.text_color4));
        textView.setPadding(do0.m2312o(m3841R(), 16), do0.m2312o(m3841R(), 20), do0.m2312o(m3841R(), 16), do0.m2312o(m3841R(), 6));
        z10 z10Var = this.f10304e0;
        z10Var.getClass();
        ((LinearLayout) z10Var.f15206e).addView(textView);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    /* JADX INFO: renamed from: Y */
    public final void m6474Y() {
        String str;
        String str2;
        pf2 pf2Var;
        z10 z10Var = this.f10304e0;
        if (z10Var == null) {
            return;
        }
        ImageView imageView = (ImageView) z10Var.f15205d;
        TextView textView = (TextView) z10Var.f15211j;
        TextView textView2 = (TextView) z10Var.f15212k;
        MaterialButton materialButton = (MaterialButton) z10Var.f15204c;
        final Context contextM3841R = m3841R();
        va3 va3VarM1721e = FirebaseAuth.getInstance().m1721e();
        C0598m9.INSTANCE.getClass();
        final AppLinks appLinksM5277i = C0598m9.m5277i();
        x03.INSTANCE.getClass();
        w03 w03VarM8442j = x03.m8442j(contextM3841R);
        TextView textView3 = (TextView) z10Var.f15210i;
        if (va3VarM1721e != null && (str = va3VarM1721e.f13240b.f4865c) != null) {
            if (al2.m260O(str)) {
                str = null;
            }
            if (str == null) {
                if (va3VarM1721e != null) {
                    str = "Signed in";
                } else {
                    str = "Not signed in";
                }
            }
        } else if (va3VarM1721e != null) {
            str = "Signed in";
        } else {
            str = "Not signed in";
        }
        textView3.setText(str);
        TextView textView4 = (TextView) z10Var.f15209h;
        if (va3VarM1721e == null || (str2 = va3VarM1721e.f13240b.f4868f) == null) {
            str2 = "Sign in to install and launch games";
        }
        textView4.setText(str2);
        final int i = 0;
        ((MaterialButton) z10Var.f15203b).setVisibility(va3VarM1721e == null ? 0 : 8);
        final int i2 = 1;
        boolean z = w03VarM8442j == w03.ACTIVE;
        ((TextView) z10Var.f15208g).setVisibility((va3VarM1721e == null || !z) ? 8 : 0);
        textView2.setVisibility(va3VarM1721e != null ? 0 : 8);
        textView2.setText(z ? "VIP" : "FREE");
        textView2.setBackgroundResource(z ? R.drawable.bg_chip_active : R.drawable.bg_chip_glass);
        VipInfo vipInfoM8438f = x03.m8438f();
        boolean z2 = vipInfoM8438f != null && vipInfoM8438f.getEnd() > System.currentTimeMillis();
        textView.setVisibility((va3VarM1721e == null || !z2) ? 8 : 0);
        if (z2) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
            vipInfoM8438f.getClass();
            textView.setText("Expires " + simpleDateFormat.format(new Date(vipInfoM8438f.getEnd())));
        }
        materialButton.setVisibility(va3VarM1721e != null ? 0 : 8);
        final int i3 = 2;
        if (vipInfoM8438f != null) {
            materialButton.setText("Manage subscription");
            materialButton.setOnClickListener(new lf2(this, i3));
        } else {
            materialButton.setText("Upgrade to VIP");
            materialButton.setOnClickListener(new lf2(this, i2));
        }
        if ((va3VarM1721e != null ? va3VarM1721e.m7962c() : null) != null) {
            z72 z72VarM108c = ComponentCallbacks2C0115a.m1490b(m3854o()).m108c(this);
            Uri uriM7962c = va3VarM1721e.m7962c();
            t72 t72VarM9080l = z72VarM108c.m9080l(Drawable.class);
            t72 t72VarM7448E = t72VarM9080l.m7448E(uriM7962c);
            if (uriM7962c != null && "android.resource".equals(uriM7962c.getScheme())) {
                t72VarM7448E = t72VarM9080l.m7453y(t72VarM7448E);
            }
            t72VarM7448E.getClass();
            gc0 gc0Var = gc0.f4434b;
            ((t72) ((t72) t72VarM7448E.m9180r(new C0320ep())).m9172j(R.color.card_color2)).m7446C(imageView);
        } else {
            z72 z72VarM108c2 = ComponentCallbacks2C0115a.m1490b(m3854o()).m108c(this);
            Integer numValueOf = Integer.valueOf(R.mipmap.ic_launcher_round);
            t72 t72VarM9080l2 = z72VarM108c2.m9080l(Drawable.class);
            t72 t72VarM7453y = t72VarM9080l2.m7453y(t72VarM9080l2.m7448E(numValueOf));
            t72VarM7453y.getClass();
            gc0 gc0Var2 = gc0.f4434b;
            ((t72) t72VarM7453y.m9180r(new C0320ep())).m7446C(imageView);
        }
        ((LinearLayout) z10Var.f15206e).removeAllViews();
        final int i4 = 5;
        if (va3VarM1721e != null) {
            m6472W(this, "manage_accounts", "Manage Google Services", "Sign in with your Google account here too. Games need it to log in.", new nf2(this, i4), 16);
        }
        m6473X("Appearance");
        kz1.INSTANCE.getClass();
        int iIndexOf = this.f10308i0.indexOf(kz1.m4908c(contextM3841R));
        if (iIndexOf < 0) {
            iIndexOf = 0;
        }
        m6472W(this, "brightness_6", "Theme", (String) this.f10309j0.get(iIndexOf), new nf2(this, 6), 24);
        if (va3VarM1721e != null) {
            pf2Var = this;
            ry0 ry0VarM6472W = m6472W(pf2Var, "code", "Developer mode", "Show the Developer tab", new C0294e(16), 8);
            SwitchMaterial switchMaterial = (SwitchMaterial) ry0VarM6472W.f11745e;
            switchMaterial.setChecked(kz1.m4907b(contextM3841R));
            switchMaterial.setOnCheckedChangeListener(new C0705oy(new t52(), pf2Var, contextM3841R, i3));
            ((LinearLayout) ry0VarM6472W.f11742b).setOnClickListener(new ViewOnClickListenerC1003wy(ry0VarM6472W, i2));
        } else {
            pf2Var = this;
        }
        if (va3VarM1721e != null) {
            pf2Var.m6473X("Feedback");
            m6472W(pf2Var, "add_circle_outline", "Request New Mod or Feature", "Tell us what you want to see next", new nf2(pf2Var, 7), 24);
            m6472W(pf2Var, "bug_report", "Report Mods Issue", "Something isn't working? Let us know", new nf2(pf2Var, 8), 24);
            m6472W(pf2Var, "report_problem", "Report App Bug / Crash Log", "Export, share or send the app's error log", new nf2(pf2Var, 9), 24);
        }
        pf2Var.m6473X("Support");
        final int i5 = 4;
        if (va3VarM1721e != null) {
            m6472W(pf2Var, "smart_toy", "Chatbot", "Ask our assistant about VIP, payments and more", new nf2(pf2Var, 13), 24);
            m6472W(pf2Var, "help", "Help", "Get help from our assistant", new nf2(pf2Var, 14), 24);
        } else {
            m6472W(this, "help", "Help", "FAQs and guides", new tt0() { // from class: mf2
                @Override // p000.tt0
                public final Object invoke() {
                    int i6 = i5;
                    fu2 fu2Var = fu2.f4218a;
                    AppLinks appLinks = appLinksM5277i;
                    Context context = contextM3841R;
                    switch (i6) {
                        case 0:
                            do0.m2317y(context, appLinks.resolve(appLinks.getDonate()));
                            break;
                        case 1:
                            do0.m2317y(context, appLinks.resolve(appLinks.getAbout()));
                            break;
                        case 2:
                            do0.m2317y(context, appLinks.resolve(appLinks.getPrivacy()));
                            break;
                        case 3:
                            do0.m2317y(context, appLinks.resolve(appLinks.getTerms()));
                            break;
                        case 4:
                            do0.m2317y(context, appLinks.resolve(appLinks.getHelp()));
                            break;
                        default:
                            do0.m2317y(context, appLinks.resolve(appLinks.getContact()));
                            break;
                    }
                    return fu2Var;
                }
            }, 24);
        }
        m6472W(this, "mail", "Contact Us", "Reach out for queries or feedback", new tt0() { // from class: mf2
            @Override // p000.tt0
            public final Object invoke() {
                int i6 = i4;
                fu2 fu2Var = fu2.f4218a;
                AppLinks appLinks = appLinksM5277i;
                Context context = contextM3841R;
                switch (i6) {
                    case 0:
                        do0.m2317y(context, appLinks.resolve(appLinks.getDonate()));
                        break;
                    case 1:
                        do0.m2317y(context, appLinks.resolve(appLinks.getAbout()));
                        break;
                    case 2:
                        do0.m2317y(context, appLinks.resolve(appLinks.getPrivacy()));
                        break;
                    case 3:
                        do0.m2317y(context, appLinks.resolve(appLinks.getTerms()));
                        break;
                    case 4:
                        do0.m2317y(context, appLinks.resolve(appLinks.getHelp()));
                        break;
                    default:
                        do0.m2317y(context, appLinks.resolve(appLinks.getContact()));
                        break;
                }
                return fu2Var;
            }
        }, 24);
        m6472W(this, "volunteer_activism", "Donate", "Support our work and help us grow", new tt0() { // from class: mf2
            @Override // p000.tt0
            public final Object invoke() {
                int i6 = i;
                fu2 fu2Var = fu2.f4218a;
                AppLinks appLinks = appLinksM5277i;
                Context context = contextM3841R;
                switch (i6) {
                    case 0:
                        do0.m2317y(context, appLinks.resolve(appLinks.getDonate()));
                        break;
                    case 1:
                        do0.m2317y(context, appLinks.resolve(appLinks.getAbout()));
                        break;
                    case 2:
                        do0.m2317y(context, appLinks.resolve(appLinks.getPrivacy()));
                        break;
                    case 3:
                        do0.m2317y(context, appLinks.resolve(appLinks.getTerms()));
                        break;
                    case 4:
                        do0.m2317y(context, appLinks.resolve(appLinks.getHelp()));
                        break;
                    default:
                        do0.m2317y(context, appLinks.resolve(appLinks.getContact()));
                        break;
                }
                return fu2Var;
            }
        }, 24);
        m6472W(this, "share", "Share", "Share this app with your friends", new nf2(this, i), 24);
        m6472W(this, "gavel", "Developer Request", "Game developer? Ask us to remove your game", new nf2(this, i2), 24);
        m6473X("Connect with me");
        m6472W(this, "forum", "Discord", "Join the community", new C0987wi(contextM3841R, i3), 24);
        final int i6 = 3;
        m6472W(this, "photo_camera", "Instagram", "@aadilmods", new C0987wi(contextM3841R, i6), 24);
        m6472W(this, "account_tree", "GitHub", "aadilmodsofficial", new C0987wi(contextM3841R, i5), 24);
        m6472W(this, "send", "Telegram", "@aadilmodsofficial", new C0987wi(contextM3841R, i4), 24);
        m6473X("About");
        m6472W(this, "smartphone", "App information", "Version, version code and developer", new nf2(this, i3), 24);
        m6472W(this, "info", "About", null, new tt0() { // from class: mf2
            @Override // p000.tt0
            public final Object invoke() {
                int i7 = i2;
                fu2 fu2Var = fu2.f4218a;
                AppLinks appLinks = appLinksM5277i;
                Context context = contextM3841R;
                switch (i7) {
                    case 0:
                        do0.m2317y(context, appLinks.resolve(appLinks.getDonate()));
                        break;
                    case 1:
                        do0.m2317y(context, appLinks.resolve(appLinks.getAbout()));
                        break;
                    case 2:
                        do0.m2317y(context, appLinks.resolve(appLinks.getPrivacy()));
                        break;
                    case 3:
                        do0.m2317y(context, appLinks.resolve(appLinks.getTerms()));
                        break;
                    case 4:
                        do0.m2317y(context, appLinks.resolve(appLinks.getHelp()));
                        break;
                    default:
                        do0.m2317y(context, appLinks.resolve(appLinks.getContact()));
                        break;
                }
                return fu2Var;
            }
        }, 24);
        m6472W(this, "privacy_tip", "Privacy Policy", null, new tt0() { // from class: mf2
            @Override // p000.tt0
            public final Object invoke() {
                int i7 = i3;
                fu2 fu2Var = fu2.f4218a;
                AppLinks appLinks = appLinksM5277i;
                Context context = contextM3841R;
                switch (i7) {
                    case 0:
                        do0.m2317y(context, appLinks.resolve(appLinks.getDonate()));
                        break;
                    case 1:
                        do0.m2317y(context, appLinks.resolve(appLinks.getAbout()));
                        break;
                    case 2:
                        do0.m2317y(context, appLinks.resolve(appLinks.getPrivacy()));
                        break;
                    case 3:
                        do0.m2317y(context, appLinks.resolve(appLinks.getTerms()));
                        break;
                    case 4:
                        do0.m2317y(context, appLinks.resolve(appLinks.getHelp()));
                        break;
                    default:
                        do0.m2317y(context, appLinks.resolve(appLinks.getContact()));
                        break;
                }
                return fu2Var;
            }
        }, 24);
        m6472W(this, "description", "Terms of Service", null, new tt0() { // from class: mf2
            @Override // p000.tt0
            public final Object invoke() {
                int i7 = i6;
                fu2 fu2Var = fu2.f4218a;
                AppLinks appLinks = appLinksM5277i;
                Context context = contextM3841R;
                switch (i7) {
                    case 0:
                        do0.m2317y(context, appLinks.resolve(appLinks.getDonate()));
                        break;
                    case 1:
                        do0.m2317y(context, appLinks.resolve(appLinks.getAbout()));
                        break;
                    case 2:
                        do0.m2317y(context, appLinks.resolve(appLinks.getPrivacy()));
                        break;
                    case 3:
                        do0.m2317y(context, appLinks.resolve(appLinks.getTerms()));
                        break;
                    case 4:
                        do0.m2317y(context, appLinks.resolve(appLinks.getHelp()));
                        break;
                    default:
                        do0.m2317y(context, appLinks.resolve(appLinks.getContact()));
                        break;
                }
                return fu2Var;
            }
        }, 24);
        m6473X("Account");
        if (va3VarM1721e != null) {
            m6472W(this, "logout", "Sign out", va3VarM1721e.f13240b.f4868f, new nf2(this, i6), 24);
        }
        m6472W(this, "exit_to_app", "Exit", "Close the app", new nf2(this, i5), 24);
    }
}
