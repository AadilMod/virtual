package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.google.android.material.button.MaterialButton;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i01 extends hs0 {

    /* JADX INFO: renamed from: e0 */
    public C0463il f5308e0;

    /* JADX INFO: renamed from: f0 */
    public Context f5309f0;

    /* JADX INFO: renamed from: g0 */
    public int f5310g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f5311h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f5312i0;

    @Override // p000.hs0
    /* JADX INFO: renamed from: B */
    public final void mo984B(Context context) {
        context.getClass();
        super.mo984B(context);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.f5309f0 = applicationContext;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: D */
    public final View mo2099D(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        final int i = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_google_services, viewGroup, false);
        int i2 = R.id.btnBack;
        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.btnBack);
        if (textView != null) {
            i2 = R.id.btnNewSlot;
            MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnNewSlot);
            if (materialButton != null) {
                i2 = R.id.btnRefresh;
                MaterialButton materialButton2 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnRefresh);
                if (materialButton2 != null) {
                    i2 = R.id.loadingOverlay;
                    FrameLayout frameLayout = (FrameLayout) zx0.m9291g(viewInflate, R.id.loadingOverlay);
                    if (frameLayout != null) {
                        i2 = R.id.slotsContainer;
                        LinearLayout linearLayout = (LinearLayout) zx0.m9291g(viewInflate, R.id.slotsContainer);
                        if (linearLayout != null) {
                            i2 = R.id.tvHint;
                            TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.tvHint);
                            if (textView2 != null) {
                                i2 = R.id.tvLoading;
                                TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.tvLoading);
                                if (textView3 != null) {
                                    FrameLayout frameLayout2 = (FrameLayout) viewInflate;
                                    C0463il c0463il = new C0463il();
                                    c0463il.f5643a = frameLayout2;
                                    c0463il.f5644b = textView;
                                    c0463il.f5645c = materialButton;
                                    c0463il.f5646d = materialButton2;
                                    c0463il.f5647e = frameLayout;
                                    c0463il.f5648f = linearLayout;
                                    c0463il.f5649g = textView2;
                                    c0463il.f5650h = textView3;
                                    this.f5308e0 = c0463il;
                                    frameLayout2.getClass();
                                    do0.m2299a(frameLayout2);
                                    C0463il c0463il2 = this.f5308e0;
                                    c0463il2.getClass();
                                    ((TextView) c0463il2.f5644b).setOnClickListener(new View.OnClickListener() { // from class: vz0
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            int i3 = i;
                                            int i4 = 1;
                                            i01 i01Var = this;
                                            switch (i3) {
                                                case 0:
                                                    i01Var.m3857r().m681N();
                                                    return;
                                                case 1:
                                                    i01Var.m3928g0(true);
                                                    return;
                                                default:
                                                    kz1 kz1Var = kz1.INSTANCE;
                                                    Context context = i01Var.f5309f0;
                                                    if (context == null) {
                                                        mb1.m5284A("appCtx");
                                                        throw null;
                                                    }
                                                    kz1Var.getClass();
                                                    if (kz1.m4907b(context)) {
                                                        ae0.m158j(i01Var.m3840Q(), "add", "New account slot", "Which kind of slot do you want to create?", null, null, null, "Cancel", AbstractC0654ns.m5682E(new C0829s9("Normal slot (for games)", new wz0(0, i01Var)), new C0829s9("Developer slot", new wz0(i4, i01Var))), null, null, 15728);
                                                        return;
                                                    } else {
                                                        i01Var.m3918W("Creating account slot...", new C0561l9(7, i01Var, bx2.f1480a));
                                                        return;
                                                    }
                                            }
                                        }
                                    });
                                    C0463il c0463il3 = this.f5308e0;
                                    c0463il3.getClass();
                                    final int i3 = 1;
                                    ((MaterialButton) c0463il3.f5646d).setOnClickListener(new View.OnClickListener() { // from class: vz0
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            int i4 = i3;
                                            int i5 = 1;
                                            i01 i01Var = this;
                                            switch (i4) {
                                                case 0:
                                                    i01Var.m3857r().m681N();
                                                    return;
                                                case 1:
                                                    i01Var.m3928g0(true);
                                                    return;
                                                default:
                                                    kz1 kz1Var = kz1.INSTANCE;
                                                    Context context = i01Var.f5309f0;
                                                    if (context == null) {
                                                        mb1.m5284A("appCtx");
                                                        throw null;
                                                    }
                                                    kz1Var.getClass();
                                                    if (kz1.m4907b(context)) {
                                                        ae0.m158j(i01Var.m3840Q(), "add", "New account slot", "Which kind of slot do you want to create?", null, null, null, "Cancel", AbstractC0654ns.m5682E(new C0829s9("Normal slot (for games)", new wz0(0, i01Var)), new C0829s9("Developer slot", new wz0(i5, i01Var))), null, null, 15728);
                                                        return;
                                                    } else {
                                                        i01Var.m3918W("Creating account slot...", new C0561l9(7, i01Var, bx2.f1480a));
                                                        return;
                                                    }
                                            }
                                        }
                                    });
                                    C0463il c0463il4 = this.f5308e0;
                                    c0463il4.getClass();
                                    final int i4 = 2;
                                    ((MaterialButton) c0463il4.f5645c).setOnClickListener(new View.OnClickListener() { // from class: vz0
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            int i5 = i4;
                                            int i6 = 1;
                                            i01 i01Var = this;
                                            switch (i5) {
                                                case 0:
                                                    i01Var.m3857r().m681N();
                                                    return;
                                                case 1:
                                                    i01Var.m3928g0(true);
                                                    return;
                                                default:
                                                    kz1 kz1Var = kz1.INSTANCE;
                                                    Context context = i01Var.f5309f0;
                                                    if (context == null) {
                                                        mb1.m5284A("appCtx");
                                                        throw null;
                                                    }
                                                    kz1Var.getClass();
                                                    if (kz1.m4907b(context)) {
                                                        ae0.m158j(i01Var.m3840Q(), "add", "New account slot", "Which kind of slot do you want to create?", null, null, null, "Cancel", AbstractC0654ns.m5682E(new C0829s9("Normal slot (for games)", new wz0(0, i01Var)), new C0829s9("Developer slot", new wz0(i6, i01Var))), null, null, 15728);
                                                        return;
                                                    } else {
                                                        i01Var.m3918W("Creating account slot...", new C0561l9(7, i01Var, bx2.f1480a));
                                                        return;
                                                    }
                                            }
                                        }
                                    });
                                    C0463il c0463il5 = this.f5308e0;
                                    c0463il5.getClass();
                                    FrameLayout frameLayout3 = (FrameLayout) c0463il5.f5643a;
                                    frameLayout3.getClass();
                                    return frameLayout3;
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
        this.f5310g0 = 0;
        this.f5311h0 = false;
        this.f5308e0 = null;
        this.f5166L = true;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: J */
    public final void mo2101J() {
        this.f5166L = true;
        m3928g0(true ^ this.f5311h0);
    }

    /* JADX INFO: renamed from: W */
    public final void m3918W(String str, tt0 tt0Var) {
        m3932k0(new uz0(this, str, 1));
        by0.m1226A("gms-bg", new C0561l9(tt0Var, this, str), 23);
    }

    /* JADX INFO: renamed from: X */
    public final void m3919X(String str, String str2, String str3, tt0 tt0Var) {
        ae0.m158j(m3840Q(), str, str2, str3, null, new C0829s9("Remove", tt0Var), null, "Cancel", null, null, null, 15952);
    }

    /* JADX INFO: renamed from: Y */
    public final MaterialButton m3920Y(String str, tt0 tt0Var) {
        MaterialButton materialButtonM3927f0 = m3927f0(str, tt0Var);
        materialButtonM3927f0.setTextColor(materialButtonM3927f0.getContext().getColor(R.color.red));
        materialButtonM3927f0.setStrokeColor(ColorStateList.valueOf(materialButtonM3927f0.getContext().getColor(R.color.red)));
        return materialButtonM3927f0;
    }

    /* JADX INFO: renamed from: Z */
    public final void m3921Z(String str, String str2) {
        ks0 ks0VarM3852m = m3852m();
        if (ks0VarM3852m == null) {
            return;
        }
        ks0VarM3852m.runOnUiThread(new f01(this, ks0VarM3852m, str2, str));
    }

    /* JADX INFO: renamed from: a0 */
    public final String m3922a0() {
        File file = C0661nz.f8742a;
        Context context = this.f5309f0;
        if (context != null) {
            return C0661nz.m5749z(context) ? "Something went wrong. Details were saved in Report App Bug / Crash Log." : "Something went wrong. Turn on logging in Report App Bug / Crash Log, try again, then send the log.";
        }
        mb1.m5284A("appCtx");
        throw null;
    }

    /* JADX INFO: renamed from: b0 */
    public final MaterialButton m3923b0(String str, tt0 tt0Var) {
        MaterialButton materialButton = new MaterialButton(m3841R());
        m3929h0(materialButton, str, tt0Var);
        materialButton.setTypeface(materialButton.getTypeface(), 1);
        materialButton.setBackgroundTintList(ColorStateList.valueOf(materialButton.getContext().getColor(R.color.accent_button)));
        materialButton.setTextColor(materialButton.getContext().getColor(R.color.on_accent));
        return materialButton;
    }

    /* JADX INFO: renamed from: c0 */
    public final LinearLayout.LayoutParams m3924c0(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, do0.m2312o(m3841R(), 48));
        layoutParams.topMargin = do0.m2312o(m3841R(), i);
        return layoutParams;
    }

    /* JADX INFO: renamed from: d0 */
    public final TextView m3925d0(String str) {
        TextView textView = new TextView(m3841R());
        textView.setText(str);
        textView.setTextSize(13.0f);
        textView.setTextColor(textView.getContext().getColor(R.color.text_color3));
        textView.setPadding(0, do0.m2312o(m3841R(), 2), 0, do0.m2312o(m3841R(), 6));
        return textView;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m3926e0(int i, String str) {
        int i2 = this.f5310g0 + i;
        if (i2 < 0) {
            i2 = 0;
        }
        this.f5310g0 = i2;
        C0463il c0463il = this.f5308e0;
        if (c0463il == null) {
            return;
        }
        if (str != null) {
            ((TextView) c0463il.f5650h).setText(str);
        }
        ((FrameLayout) c0463il.f5647e).setVisibility(this.f5310g0 <= 0 ? 8 : 0);
    }

    /* JADX INFO: renamed from: f0 */
    public final MaterialButton m3927f0(String str, tt0 tt0Var) {
        MaterialButton materialButton = new MaterialButton(m3841R(), null, R.attr.materialButtonOutlinedStyle);
        m3929h0(materialButton, str, tt0Var);
        materialButton.setTextColor(materialButton.getContext().getColor(R.color.text_color));
        materialButton.setStrokeColor(ColorStateList.valueOf(materialButton.getContext().getColor(R.color.card_color2)));
        materialButton.setStrokeWidth(do0.m2312o(m3841R(), 1));
        return materialButton;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m3928g0(final boolean z) {
        if (z) {
            m3932k0(new wz0(10, this));
        }
        by0.m1226A("gms-refresh", new tt0() { // from class: g01
            @Override // p000.tt0
            public final Object invoke() {
                wz0 wz0Var;
                i01 i01Var = this.f4313a;
                boolean z2 = z;
                int i = 2;
                try {
                    dx2 dx2Var = dx2.f3223a;
                    Context context = i01Var.f5309f0;
                    if (context == null) {
                        mb1.m5284A("appCtx");
                        throw null;
                    }
                    try {
                        dx2Var.m2441h(context);
                    } catch (Throwable th) {
                        File file = C0661nz.f8742a;
                        File file2 = C0661nz.f8742a;
                        if (file2 != null) {
                            C0661nz.m5721S(file2, "SLOT", "Could not create the default developer slot", th);
                        }
                    }
                    kz1 kz1Var = kz1.INSTANCE;
                    Context context2 = i01Var.f5309f0;
                    if (context2 == null) {
                        mb1.m5284A("appCtx");
                        throw null;
                    }
                    kz1Var.getClass();
                    boolean zM4907b = kz1.m4907b(context2);
                    dx2 dx2Var2 = dx2.f3223a;
                    Context context3 = i01Var.f5309f0;
                    if (context3 == null) {
                        mb1.m5284A("appCtx");
                        throw null;
                    }
                    i01Var.f5312i0 = dx2.m2426k(context3);
                    List<cx2> listM2432q = dx2.m2432q();
                    Context context4 = i01Var.f5309f0;
                    if (context4 == null) {
                        mb1.m5284A("appCtx");
                        throw null;
                    }
                    HashMap mapM2438w = dx2.m2438w(context4, listM2432q);
                    ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM2432q, 10));
                    for (cx2 cx2Var : listM2432q) {
                        dx2 dx2Var3 = dx2.f3223a;
                        Context context5 = i01Var.f5309f0;
                        if (context5 == null) {
                            mb1.m5284A("appCtx");
                            throw null;
                        }
                        arrayList.add(new wv1(cx2Var, dx2.m2437v(context5, cx2Var.f2749a)));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        bx2 bx2Var = (bx2) ((wv1) obj).f14112b;
                        if (zM4907b || bx2Var == bx2.f1480a) {
                            arrayList2.add(obj);
                        }
                    }
                    List<wv1> listM5437W = AbstractC0617ms.m5437W(arrayList2, new kj2(13));
                    ArrayList arrayList3 = new ArrayList(AbstractC0699os.m6302H(listM5437W, 10));
                    for (wv1 wv1Var : listM5437W) {
                        cx2 cx2Var2 = (cx2) wv1Var.f14111a;
                        bx2 bx2Var2 = (bx2) wv1Var.f14112b;
                        dx2 dx2Var4 = dx2.f3223a;
                        ArrayList arrayListM2433r = dx2.m2433r(cx2Var2.f2749a);
                        boolean z3 = arrayListM2433r.size() < dx2.f3229g.size();
                        List listM2424i = arrayListM2433r.isEmpty() ? dx2.m2424i(cx2Var2.f2749a) : hf0.f4949a;
                        String str = (String) mapM2438w.get(Integer.valueOf(cx2Var2.f2749a));
                        if (str == null) {
                            str = cx2Var2.f2750b;
                        }
                        arrayList3.add(new h01(cx2Var2, str, bx2Var2, arrayListM2433r, z3, listM2424i));
                    }
                    i01Var.m3932k0(new xz0(i01Var, zM4907b, arrayList3));
                    if (z2) {
                        wz0Var = new wz0(i, i01Var);
                    }
                    return fu2.f4218a;
                } catch (Throwable th2) {
                    try {
                        File file3 = C0661nz.f8742a;
                        Context context6 = i01Var.f5309f0;
                        if (context6 == null) {
                            mb1.m5284A("appCtx");
                            throw null;
                        }
                        C0661nz.m5742s(context6, "GOOGLE SERVICES", "Could not read the Google slots", th2);
                        if (z2) {
                            wz0Var = new wz0(i, i01Var);
                        }
                        return fu2.f4218a;
                    } catch (Throwable th3) {
                        if (z2) {
                            i01Var.m3932k0(new wz0(i, i01Var));
                        }
                        throw th3;
                    }
                }
                i01Var.m3932k0(wz0Var);
                return fu2.f4218a;
            }
        }, 23);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m3929h0(MaterialButton materialButton, String str, tt0 tt0Var) {
        materialButton.setText(str);
        materialButton.setAllCaps(false);
        materialButton.setMaxLines(1);
        materialButton.setGravity(17);
        materialButton.setInsetTop(0);
        materialButton.setInsetBottom(0);
        materialButton.setMinHeight(0);
        materialButton.setMinimumHeight(0);
        materialButton.setCornerRadius(do0.m2312o(m3841R(), 12));
        materialButton.setPadding(do0.m2312o(m3841R(), 8), 0, do0.m2312o(m3841R(), 8), 0);
        if (Build.VERSION.SDK_INT >= 27) {
            yx0.m8977r(materialButton);
        } else {
            materialButton.setAutoSizeTextTypeUniformWithConfiguration(11, 14, 1, 2);
        }
        materialButton.setOnClickListener(new c01(tt0Var, 0));
    }

    /* JADX INFO: renamed from: i0 */
    public final String m3930i0(String str, String str2) {
        Object next;
        String str3;
        Iterator it = al2.m263R(str).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            str3 = (String) next;
            if (al2.m253H(str3, "FAILED", false) || al2.m253H(str3, "failed", true) || al2.m253H(str3, "Exception", false)) {
                break;
            }
        } while (!al2.m253H(str3, "Error", false));
        if (((String) next) != null) {
            File file = C0661nz.f8742a;
            Context context = this.f5309f0;
            if (context != null) {
                C0661nz.m5742s(context, "GOOGLE SERVICES", "Action failed: ".concat(al2.m273b0(2000, str)), null);
                return m3922a0();
            }
            mb1.m5284A("appCtx");
            throw null;
        }
        File file2 = C0661nz.f8742a;
        Context context2 = this.f5309f0;
        if (context2 != null) {
            C0661nz.m5742s(context2, "GOOGLE SERVICES", "OK: ".concat(str2), null);
            return str2;
        }
        mb1.m5284A("appCtx");
        throw null;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m3931j0(String str) {
        ks0 ks0VarM3852m = m3852m();
        if (ks0VarM3852m != null) {
            ks0VarM3852m.runOnUiThread(new bo0(2, this, str));
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m3932k0(tt0 tt0Var) {
        ks0 ks0VarM3852m = m3852m();
        if (ks0VarM3852m != null) {
            ks0VarM3852m.runOnUiThread(new bo0(1, this, tt0Var));
        }
    }
}
