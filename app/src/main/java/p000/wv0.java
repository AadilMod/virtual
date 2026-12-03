package p000;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aadil.virtual.R;
import com.aadil.virtual.ui.activities.loginactivity.LoginActivity;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import com.aadil.virtual.ui.fragments.mods.AppData;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.firebase.auth.FirebaseAuth;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class wv0 extends hs0 {

    /* JADX INFO: renamed from: e0 */
    public ps0 f14105e0;

    /* JADX INFO: renamed from: f0 */
    public AppData f14106f0;

    /* JADX INFO: renamed from: g0 */
    public final nv0 f14107g0 = new nv0(this, 0);

    /* JADX INFO: renamed from: h0 */
    public final ov0 f14108h0 = new ov0(this, 1);

    /* JADX INFO: renamed from: i0 */
    public final ov0 f14109i0 = new ov0(this, 2);

    /* JADX INFO: renamed from: j0 */
    public final bs0 f14110j0 = m3839P(new qm0(12), new C0093c4(3));

    @Override // p000.hs0
    /* JADX INFO: renamed from: D */
    public final View mo2099D(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        final int i = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_game_detail, viewGroup, false);
        int i2 = R.id.btnBack;
        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.btnBack);
        if (textView != null) {
            i2 = R.id.btnClearData;
            MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnClearData);
            if (materialButton != null) {
                i2 = R.id.btnLaunch;
                MaterialButton materialButton2 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnLaunch);
                if (materialButton2 != null) {
                    i2 = R.id.btnMore;
                    TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.btnMore);
                    if (textView2 != null) {
                        i2 = R.id.btnMoreDetails;
                        TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.btnMoreDetails);
                        if (textView3 != null) {
                            i2 = R.id.btnReinstall;
                            MaterialButton materialButton3 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnReinstall);
                            if (materialButton3 != null) {
                                i2 = R.id.btnUninstall;
                                MaterialButton materialButton4 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnUninstall);
                                if (materialButton4 != null) {
                                    i2 = R.id.cardManage;
                                    LinearLayout linearLayout = (LinearLayout) zx0.m9291g(viewInflate, R.id.cardManage);
                                    if (linearLayout != null) {
                                        i2 = R.id.cardPartnerWarning;
                                        LinearLayout linearLayout2 = (LinearLayout) zx0.m9291g(viewInflate, R.id.cardPartnerWarning);
                                        if (linearLayout2 != null) {
                                            i2 = R.id.cardSignIn;
                                            LinearLayout linearLayout3 = (LinearLayout) zx0.m9291g(viewInflate, R.id.cardSignIn);
                                            if (linearLayout3 != null) {
                                                i2 = R.id.content;
                                                LinearLayout linearLayout4 = (LinearLayout) zx0.m9291g(viewInflate, R.id.content);
                                                if (linearLayout4 != null) {
                                                    i2 = R.id.divShots;
                                                    View viewM9291g = zx0.m9291g(viewInflate, R.id.divShots);
                                                    if (viewM9291g != null) {
                                                        i2 = R.id.ivIcon;
                                                        ImageView imageView = (ImageView) zx0.m9291g(viewInflate, R.id.ivIcon);
                                                        if (imageView != null) {
                                                            i2 = R.id.progress;
                                                            CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) zx0.m9291g(viewInflate, R.id.progress);
                                                            if (circularProgressIndicator != null) {
                                                                i2 = R.id.rvShots;
                                                                RecyclerView recyclerView = (RecyclerView) zx0.m9291g(viewInflate, R.id.rvShots);
                                                                if (recyclerView != null) {
                                                                    i2 = R.id.titleShots;
                                                                    TextView textView4 = (TextView) zx0.m9291g(viewInflate, R.id.titleShots);
                                                                    if (textView4 != null) {
                                                                        i2 = R.id.tvDate;
                                                                        TextView textView5 = (TextView) zx0.m9291g(viewInflate, R.id.tvDate);
                                                                        if (textView5 != null) {
                                                                            i2 = R.id.tvDetails;
                                                                            TextView textView6 = (TextView) zx0.m9291g(viewInflate, R.id.tvDetails);
                                                                            if (textView6 != null) {
                                                                                i2 = R.id.tvName;
                                                                                TextView textView7 = (TextView) zx0.m9291g(viewInflate, R.id.tvName);
                                                                                if (textView7 != null) {
                                                                                    i2 = R.id.tvPackage;
                                                                                    TextView textView8 = (TextView) zx0.m9291g(viewInflate, R.id.tvPackage);
                                                                                    if (textView8 != null) {
                                                                                        i2 = R.id.tvPartnerWarning;
                                                                                        TextView textView9 = (TextView) zx0.m9291g(viewInflate, R.id.tvPartnerWarning);
                                                                                        if (textView9 != null) {
                                                                                            i2 = R.id.tvPlan;
                                                                                            TextView textView10 = (TextView) zx0.m9291g(viewInflate, R.id.tvPlan);
                                                                                            if (textView10 != null) {
                                                                                                i2 = R.id.tvPublisher;
                                                                                                TextView textView11 = (TextView) zx0.m9291g(viewInflate, R.id.tvPublisher);
                                                                                                if (textView11 != null) {
                                                                                                    i2 = R.id.tvShotsNote;
                                                                                                    TextView textView12 = (TextView) zx0.m9291g(viewInflate, R.id.tvShotsNote);
                                                                                                    if (textView12 != null) {
                                                                                                        i2 = R.id.tvVersion;
                                                                                                        TextView textView13 = (TextView) zx0.m9291g(viewInflate, R.id.tvVersion);
                                                                                                        if (textView13 != null) {
                                                                                                            FrameLayout frameLayout = (FrameLayout) viewInflate;
                                                                                                            this.f14105e0 = new ps0(frameLayout, textView, materialButton, materialButton2, textView2, textView3, materialButton3, materialButton4, linearLayout, linearLayout2, linearLayout3, linearLayout4, viewM9291g, imageView, circularProgressIndicator, recyclerView, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13);
                                                                                                            frameLayout.getClass();
                                                                                                            do0.m2299a(frameLayout);
                                                                                                            ps0 ps0Var = this.f14105e0;
                                                                                                            ps0Var.getClass();
                                                                                                            ps0Var.f10463b.setOnClickListener(new View.OnClickListener(this) { // from class: sv0

                                                                                                                /* JADX INFO: renamed from: b */
                                                                                                                public final /* synthetic */ wv0 f12125b;

                                                                                                                {
                                                                                                                    this.f12125b = this;
                                                                                                                }

                                                                                                                @Override // android.view.View.OnClickListener
                                                                                                                public final void onClick(View view) {
                                                                                                                    int i3 = i;
                                                                                                                    final int i4 = 0;
                                                                                                                    wv0 wv0Var = this.f12125b;
                                                                                                                    final int i5 = 1;
                                                                                                                    switch (i3) {
                                                                                                                        case 0:
                                                                                                                            wv0Var.m3857r().m681N();
                                                                                                                            break;
                                                                                                                        case 1:
                                                                                                                            view.getClass();
                                                                                                                            final AppData appData = wv0Var.f14106f0;
                                                                                                                            ArrayList arrayList = new ArrayList(new C0305ea(new wv1[]{new wv1("Share", new ov0(wv0Var, 0))}, true));
                                                                                                                            if (FirebaseAuth.getInstance().m1721e() != null) {
                                                                                                                                ks0 ks0VarM3852m = wv0Var.m3852m();
                                                                                                                                final MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                                                                                                                                arrayList.add(new wv1("Request New Features", new tt0() { // from class: pv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i6 = i4;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        AppData appData2 = appData;
                                                                                                                                        MainActivity mainActivity2 = mainActivity;
                                                                                                                                        switch (i6) {
                                                                                                                                            case 0:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("feature", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("problem", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                }));
                                                                                                                                arrayList.add(new wv1("Report Problems", new tt0() { // from class: pv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i6 = i5;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        AppData appData2 = appData;
                                                                                                                                        MainActivity mainActivity2 = mainActivity;
                                                                                                                                        switch (i6) {
                                                                                                                                            case 0:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("feature", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("problem", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                }));
                                                                                                                            }
                                                                                                                            ay0.m747Q(view, arrayList);
                                                                                                                            break;
                                                                                                                        case 2:
                                                                                                                            final wv0 wv0Var2 = this.f12125b;
                                                                                                                            final AppData appData2 = wv0Var2.f14106f0;
                                                                                                                            if (appData2 != null) {
                                                                                                                                final int i6 = 2;
                                                                                                                                wv0Var2.m8358X("delete", hl0.m3742g("Uninstall ", appData2.getName(), "?"), "The game and its data will be removed from the virtual space.", "Uninstall", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i7 = i6;
                                                                                                                                        final int i8 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i9 = 1;
                                                                                                                                        final AppData appData3 = appData2;
                                                                                                                                        final wv0 wv0Var3 = wv0Var2;
                                                                                                                                        switch (i7) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var3.m3840Q(), appData3, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var3.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i10 = i8;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData4 = appData3;
                                                                                                                                                        wv0 wv0Var4 = wv0Var3;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i10) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var4.m8359Y("clear data", appData4.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var4.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var4.m8359Y("uninstall", appData4.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData4.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var4.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData3.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData3, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i10 = i9;
                                                                                                                                                        AppData appData4 = appData3;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i10) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData4.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData4.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData4.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData4.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var3.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i10 = i9;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData4 = appData3;
                                                                                                                                                        wv0 wv0Var4 = wv0Var3;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i10) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var4.m8359Y("clear data", appData4.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var4.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var4.m8359Y("uninstall", appData4.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData4.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var4.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData3.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData3, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i10 = i8;
                                                                                                                                                        AppData appData4 = appData3;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i10) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData4.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData4.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData4.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData4.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 3:
                                                                                                                            final wv0 wv0Var3 = this.f12125b;
                                                                                                                            final AppData appData3 = wv0Var3.f14106f0;
                                                                                                                            if (appData3 != null) {
                                                                                                                                wv0Var3.m8358X("refresh", hl0.m3742g("Reinstall ", appData3.getName(), "?"), "The game is cloned again from the copy on your device.", "Reinstall", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i7 = i4;
                                                                                                                                        final int i8 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i9 = 1;
                                                                                                                                        final AppData appData4 = appData3;
                                                                                                                                        final wv0 wv0Var4 = wv0Var3;
                                                                                                                                        switch (i7) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var4.m3840Q(), appData4, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var4.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i10 = i8;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData5 = appData4;
                                                                                                                                                        wv0 wv0Var5 = wv0Var4;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i10) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var5.m8359Y("clear data", appData5.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var5.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var5.m8359Y("uninstall", appData5.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData5.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var5.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData4.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData4, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i10 = i9;
                                                                                                                                                        AppData appData5 = appData4;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i10) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData5.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData5.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData5.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData5.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var4.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i10 = i9;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData5 = appData4;
                                                                                                                                                        wv0 wv0Var5 = wv0Var4;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i10) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var5.m8359Y("clear data", appData5.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var5.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var5.m8359Y("uninstall", appData5.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData5.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var5.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData4.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData4, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i10 = i8;
                                                                                                                                                        AppData appData5 = appData4;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i10) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData5.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData5.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData5.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData5.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 4:
                                                                                                                            final wv0 wv0Var4 = this.f12125b;
                                                                                                                            final AppData appData4 = wv0Var4.f14106f0;
                                                                                                                            if (appData4 != null) {
                                                                                                                                wv0Var4.m8358X("cleaning_services", hl0.m3742g("Clear data of ", appData4.getName(), "?"), "Progress and settings stored in the virtual space are deleted.", "Clear data", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i7 = i5;
                                                                                                                                        final int i8 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i9 = 1;
                                                                                                                                        final AppData appData5 = appData4;
                                                                                                                                        final wv0 wv0Var5 = wv0Var4;
                                                                                                                                        switch (i7) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i10 = i8;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i10) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i10 = i9;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i10) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i10 = i9;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i10) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i10 = i8;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i10) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            AppData appData5 = wv0Var.f14106f0;
                                                                                                                            if (appData5 != null) {
                                                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                                                    bs0 bs0Var = wv0Var.f14110j0;
                                                                                                                                    int i7 = LoginActivity.f1818K;
                                                                                                                                    Intent intentPutExtra = new Intent(wv0Var.m3841R(), (Class<?>) LoginActivity.class).putExtra("mode", 1);
                                                                                                                                    intentPutExtra.getClass();
                                                                                                                                    bs0Var.mo1190a(intentPutExtra);
                                                                                                                                } else {
                                                                                                                                    po2.f10421d.m6540J(wv0Var.m3840Q(), appData5);
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                    }
                                                                                                                }
                                                                                                            });
                                                                                                            ps0 ps0Var2 = this.f14105e0;
                                                                                                            ps0Var2.getClass();
                                                                                                            final int i3 = 1;
                                                                                                            ps0Var2.f10466e.setOnClickListener(new View.OnClickListener(this) { // from class: sv0

                                                                                                                /* JADX INFO: renamed from: b */
                                                                                                                public final /* synthetic */ wv0 f12125b;

                                                                                                                {
                                                                                                                    this.f12125b = this;
                                                                                                                }

                                                                                                                @Override // android.view.View.OnClickListener
                                                                                                                public final void onClick(View view) {
                                                                                                                    int i4 = i3;
                                                                                                                    final int i5 = 0;
                                                                                                                    wv0 wv0Var = this.f12125b;
                                                                                                                    final int i6 = 1;
                                                                                                                    switch (i4) {
                                                                                                                        case 0:
                                                                                                                            wv0Var.m3857r().m681N();
                                                                                                                            break;
                                                                                                                        case 1:
                                                                                                                            view.getClass();
                                                                                                                            final AppData appData = wv0Var.f14106f0;
                                                                                                                            ArrayList arrayList = new ArrayList(new C0305ea(new wv1[]{new wv1("Share", new ov0(wv0Var, 0))}, true));
                                                                                                                            if (FirebaseAuth.getInstance().m1721e() != null) {
                                                                                                                                ks0 ks0VarM3852m = wv0Var.m3852m();
                                                                                                                                final MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                                                                                                                                arrayList.add(new wv1("Request New Features", new tt0() { // from class: pv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i7 = i5;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        AppData appData2 = appData;
                                                                                                                                        MainActivity mainActivity2 = mainActivity;
                                                                                                                                        switch (i7) {
                                                                                                                                            case 0:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("feature", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("problem", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                }));
                                                                                                                                arrayList.add(new wv1("Report Problems", new tt0() { // from class: pv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i7 = i6;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        AppData appData2 = appData;
                                                                                                                                        MainActivity mainActivity2 = mainActivity;
                                                                                                                                        switch (i7) {
                                                                                                                                            case 0:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("feature", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("problem", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                }));
                                                                                                                            }
                                                                                                                            ay0.m747Q(view, arrayList);
                                                                                                                            break;
                                                                                                                        case 2:
                                                                                                                            final wv0 wv0Var2 = this.f12125b;
                                                                                                                            final AppData appData2 = wv0Var2.f14106f0;
                                                                                                                            if (appData2 != null) {
                                                                                                                                final int i7 = 2;
                                                                                                                                wv0Var2.m8358X("delete", hl0.m3742g("Uninstall ", appData2.getName(), "?"), "The game and its data will be removed from the virtual space.", "Uninstall", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i8 = i7;
                                                                                                                                        final int i9 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i10 = 1;
                                                                                                                                        final AppData appData5 = appData2;
                                                                                                                                        final wv0 wv0Var5 = wv0Var2;
                                                                                                                                        switch (i8) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i11 = i9;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i11) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i11 = i10;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i11) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i11 = i10;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i11) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i11 = i9;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i11) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 3:
                                                                                                                            final wv0 wv0Var3 = this.f12125b;
                                                                                                                            final AppData appData3 = wv0Var3.f14106f0;
                                                                                                                            if (appData3 != null) {
                                                                                                                                wv0Var3.m8358X("refresh", hl0.m3742g("Reinstall ", appData3.getName(), "?"), "The game is cloned again from the copy on your device.", "Reinstall", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i8 = i5;
                                                                                                                                        final int i9 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i10 = 1;
                                                                                                                                        final AppData appData5 = appData3;
                                                                                                                                        final wv0 wv0Var5 = wv0Var3;
                                                                                                                                        switch (i8) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i11 = i9;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i11) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i11 = i10;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i11) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i11 = i10;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i11) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i11 = i9;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i11) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 4:
                                                                                                                            final wv0 wv0Var4 = this.f12125b;
                                                                                                                            final AppData appData4 = wv0Var4.f14106f0;
                                                                                                                            if (appData4 != null) {
                                                                                                                                wv0Var4.m8358X("cleaning_services", hl0.m3742g("Clear data of ", appData4.getName(), "?"), "Progress and settings stored in the virtual space are deleted.", "Clear data", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i8 = i6;
                                                                                                                                        final int i9 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i10 = 1;
                                                                                                                                        final AppData appData5 = appData4;
                                                                                                                                        final wv0 wv0Var5 = wv0Var4;
                                                                                                                                        switch (i8) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i11 = i9;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i11) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i11 = i10;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i11) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i11 = i10;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i11) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i11 = i9;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i11) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            AppData appData5 = wv0Var.f14106f0;
                                                                                                                            if (appData5 != null) {
                                                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                                                    bs0 bs0Var = wv0Var.f14110j0;
                                                                                                                                    int i8 = LoginActivity.f1818K;
                                                                                                                                    Intent intentPutExtra = new Intent(wv0Var.m3841R(), (Class<?>) LoginActivity.class).putExtra("mode", 1);
                                                                                                                                    intentPutExtra.getClass();
                                                                                                                                    bs0Var.mo1190a(intentPutExtra);
                                                                                                                                } else {
                                                                                                                                    po2.f10421d.m6540J(wv0Var.m3840Q(), appData5);
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                    }
                                                                                                                }
                                                                                                            });
                                                                                                            ps0 ps0Var3 = this.f14105e0;
                                                                                                            ps0Var3.getClass();
                                                                                                            final int i4 = 2;
                                                                                                            ps0Var3.f10469h.setOnClickListener(new View.OnClickListener(this) { // from class: sv0

                                                                                                                /* JADX INFO: renamed from: b */
                                                                                                                public final /* synthetic */ wv0 f12125b;

                                                                                                                {
                                                                                                                    this.f12125b = this;
                                                                                                                }

                                                                                                                @Override // android.view.View.OnClickListener
                                                                                                                public final void onClick(View view) {
                                                                                                                    int i5 = i4;
                                                                                                                    final int i6 = 0;
                                                                                                                    wv0 wv0Var = this.f12125b;
                                                                                                                    final int i7 = 1;
                                                                                                                    switch (i5) {
                                                                                                                        case 0:
                                                                                                                            wv0Var.m3857r().m681N();
                                                                                                                            break;
                                                                                                                        case 1:
                                                                                                                            view.getClass();
                                                                                                                            final AppData appData = wv0Var.f14106f0;
                                                                                                                            ArrayList arrayList = new ArrayList(new C0305ea(new wv1[]{new wv1("Share", new ov0(wv0Var, 0))}, true));
                                                                                                                            if (FirebaseAuth.getInstance().m1721e() != null) {
                                                                                                                                ks0 ks0VarM3852m = wv0Var.m3852m();
                                                                                                                                final MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                                                                                                                                arrayList.add(new wv1("Request New Features", new tt0() { // from class: pv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i8 = i6;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        AppData appData2 = appData;
                                                                                                                                        MainActivity mainActivity2 = mainActivity;
                                                                                                                                        switch (i8) {
                                                                                                                                            case 0:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("feature", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("problem", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                }));
                                                                                                                                arrayList.add(new wv1("Report Problems", new tt0() { // from class: pv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i8 = i7;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        AppData appData2 = appData;
                                                                                                                                        MainActivity mainActivity2 = mainActivity;
                                                                                                                                        switch (i8) {
                                                                                                                                            case 0:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("feature", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("problem", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                }));
                                                                                                                            }
                                                                                                                            ay0.m747Q(view, arrayList);
                                                                                                                            break;
                                                                                                                        case 2:
                                                                                                                            final wv0 wv0Var2 = this.f12125b;
                                                                                                                            final AppData appData2 = wv0Var2.f14106f0;
                                                                                                                            if (appData2 != null) {
                                                                                                                                final int i8 = 2;
                                                                                                                                wv0Var2.m8358X("delete", hl0.m3742g("Uninstall ", appData2.getName(), "?"), "The game and its data will be removed from the virtual space.", "Uninstall", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i9 = i8;
                                                                                                                                        final int i10 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i11 = 1;
                                                                                                                                        final AppData appData5 = appData2;
                                                                                                                                        final wv0 wv0Var5 = wv0Var2;
                                                                                                                                        switch (i9) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i12 = i10;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i12) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i12 = i11;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i12) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i12 = i11;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i12) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i12 = i10;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i12) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 3:
                                                                                                                            final wv0 wv0Var3 = this.f12125b;
                                                                                                                            final AppData appData3 = wv0Var3.f14106f0;
                                                                                                                            if (appData3 != null) {
                                                                                                                                wv0Var3.m8358X("refresh", hl0.m3742g("Reinstall ", appData3.getName(), "?"), "The game is cloned again from the copy on your device.", "Reinstall", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i9 = i6;
                                                                                                                                        final int i10 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i11 = 1;
                                                                                                                                        final AppData appData5 = appData3;
                                                                                                                                        final wv0 wv0Var5 = wv0Var3;
                                                                                                                                        switch (i9) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i12 = i10;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i12) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i12 = i11;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i12) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i12 = i11;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i12) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i12 = i10;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i12) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 4:
                                                                                                                            final wv0 wv0Var4 = this.f12125b;
                                                                                                                            final AppData appData4 = wv0Var4.f14106f0;
                                                                                                                            if (appData4 != null) {
                                                                                                                                wv0Var4.m8358X("cleaning_services", hl0.m3742g("Clear data of ", appData4.getName(), "?"), "Progress and settings stored in the virtual space are deleted.", "Clear data", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i9 = i7;
                                                                                                                                        final int i10 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i11 = 1;
                                                                                                                                        final AppData appData5 = appData4;
                                                                                                                                        final wv0 wv0Var5 = wv0Var4;
                                                                                                                                        switch (i9) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i12 = i10;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i12) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i12 = i11;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i12) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i12 = i11;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i12) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i12 = i10;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i12) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            AppData appData5 = wv0Var.f14106f0;
                                                                                                                            if (appData5 != null) {
                                                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                                                    bs0 bs0Var = wv0Var.f14110j0;
                                                                                                                                    int i9 = LoginActivity.f1818K;
                                                                                                                                    Intent intentPutExtra = new Intent(wv0Var.m3841R(), (Class<?>) LoginActivity.class).putExtra("mode", 1);
                                                                                                                                    intentPutExtra.getClass();
                                                                                                                                    bs0Var.mo1190a(intentPutExtra);
                                                                                                                                } else {
                                                                                                                                    po2.f10421d.m6540J(wv0Var.m3840Q(), appData5);
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                    }
                                                                                                                }
                                                                                                            });
                                                                                                            ps0 ps0Var4 = this.f14105e0;
                                                                                                            ps0Var4.getClass();
                                                                                                            final int i5 = 3;
                                                                                                            ps0Var4.f10468g.setOnClickListener(new View.OnClickListener(this) { // from class: sv0

                                                                                                                /* JADX INFO: renamed from: b */
                                                                                                                public final /* synthetic */ wv0 f12125b;

                                                                                                                {
                                                                                                                    this.f12125b = this;
                                                                                                                }

                                                                                                                @Override // android.view.View.OnClickListener
                                                                                                                public final void onClick(View view) {
                                                                                                                    int i6 = i5;
                                                                                                                    final int i7 = 0;
                                                                                                                    wv0 wv0Var = this.f12125b;
                                                                                                                    final int i8 = 1;
                                                                                                                    switch (i6) {
                                                                                                                        case 0:
                                                                                                                            wv0Var.m3857r().m681N();
                                                                                                                            break;
                                                                                                                        case 1:
                                                                                                                            view.getClass();
                                                                                                                            final AppData appData = wv0Var.f14106f0;
                                                                                                                            ArrayList arrayList = new ArrayList(new C0305ea(new wv1[]{new wv1("Share", new ov0(wv0Var, 0))}, true));
                                                                                                                            if (FirebaseAuth.getInstance().m1721e() != null) {
                                                                                                                                ks0 ks0VarM3852m = wv0Var.m3852m();
                                                                                                                                final MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                                                                                                                                arrayList.add(new wv1("Request New Features", new tt0() { // from class: pv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i9 = i7;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        AppData appData2 = appData;
                                                                                                                                        MainActivity mainActivity2 = mainActivity;
                                                                                                                                        switch (i9) {
                                                                                                                                            case 0:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("feature", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("problem", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                }));
                                                                                                                                arrayList.add(new wv1("Report Problems", new tt0() { // from class: pv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i9 = i8;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        AppData appData2 = appData;
                                                                                                                                        MainActivity mainActivity2 = mainActivity;
                                                                                                                                        switch (i9) {
                                                                                                                                            case 0:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("feature", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("problem", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                }));
                                                                                                                            }
                                                                                                                            ay0.m747Q(view, arrayList);
                                                                                                                            break;
                                                                                                                        case 2:
                                                                                                                            final wv0 wv0Var2 = this.f12125b;
                                                                                                                            final AppData appData2 = wv0Var2.f14106f0;
                                                                                                                            if (appData2 != null) {
                                                                                                                                final int i9 = 2;
                                                                                                                                wv0Var2.m8358X("delete", hl0.m3742g("Uninstall ", appData2.getName(), "?"), "The game and its data will be removed from the virtual space.", "Uninstall", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i10 = i9;
                                                                                                                                        final int i11 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i12 = 1;
                                                                                                                                        final AppData appData5 = appData2;
                                                                                                                                        final wv0 wv0Var5 = wv0Var2;
                                                                                                                                        switch (i10) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i13 = i11;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i13) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i13 = i12;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i13) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i13 = i12;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i13) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i13 = i11;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i13) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 3:
                                                                                                                            final wv0 wv0Var3 = this.f12125b;
                                                                                                                            final AppData appData3 = wv0Var3.f14106f0;
                                                                                                                            if (appData3 != null) {
                                                                                                                                wv0Var3.m8358X("refresh", hl0.m3742g("Reinstall ", appData3.getName(), "?"), "The game is cloned again from the copy on your device.", "Reinstall", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i10 = i7;
                                                                                                                                        final int i11 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i12 = 1;
                                                                                                                                        final AppData appData5 = appData3;
                                                                                                                                        final wv0 wv0Var5 = wv0Var3;
                                                                                                                                        switch (i10) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i13 = i11;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i13) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i13 = i12;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i13) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i13 = i12;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i13) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i13 = i11;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i13) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 4:
                                                                                                                            final wv0 wv0Var4 = this.f12125b;
                                                                                                                            final AppData appData4 = wv0Var4.f14106f0;
                                                                                                                            if (appData4 != null) {
                                                                                                                                wv0Var4.m8358X("cleaning_services", hl0.m3742g("Clear data of ", appData4.getName(), "?"), "Progress and settings stored in the virtual space are deleted.", "Clear data", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i10 = i8;
                                                                                                                                        final int i11 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i12 = 1;
                                                                                                                                        final AppData appData5 = appData4;
                                                                                                                                        final wv0 wv0Var5 = wv0Var4;
                                                                                                                                        switch (i10) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i13 = i11;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i13) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i13 = i12;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i13) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i13 = i12;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i13) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i13 = i11;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i13) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            AppData appData5 = wv0Var.f14106f0;
                                                                                                                            if (appData5 != null) {
                                                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                                                    bs0 bs0Var = wv0Var.f14110j0;
                                                                                                                                    int i10 = LoginActivity.f1818K;
                                                                                                                                    Intent intentPutExtra = new Intent(wv0Var.m3841R(), (Class<?>) LoginActivity.class).putExtra("mode", 1);
                                                                                                                                    intentPutExtra.getClass();
                                                                                                                                    bs0Var.mo1190a(intentPutExtra);
                                                                                                                                } else {
                                                                                                                                    po2.f10421d.m6540J(wv0Var.m3840Q(), appData5);
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                    }
                                                                                                                }
                                                                                                            });
                                                                                                            ps0 ps0Var5 = this.f14105e0;
                                                                                                            ps0Var5.getClass();
                                                                                                            final int i6 = 4;
                                                                                                            ps0Var5.f10464c.setOnClickListener(new View.OnClickListener(this) { // from class: sv0

                                                                                                                /* JADX INFO: renamed from: b */
                                                                                                                public final /* synthetic */ wv0 f12125b;

                                                                                                                {
                                                                                                                    this.f12125b = this;
                                                                                                                }

                                                                                                                @Override // android.view.View.OnClickListener
                                                                                                                public final void onClick(View view) {
                                                                                                                    int i7 = i6;
                                                                                                                    final int i8 = 0;
                                                                                                                    wv0 wv0Var = this.f12125b;
                                                                                                                    final int i9 = 1;
                                                                                                                    switch (i7) {
                                                                                                                        case 0:
                                                                                                                            wv0Var.m3857r().m681N();
                                                                                                                            break;
                                                                                                                        case 1:
                                                                                                                            view.getClass();
                                                                                                                            final AppData appData = wv0Var.f14106f0;
                                                                                                                            ArrayList arrayList = new ArrayList(new C0305ea(new wv1[]{new wv1("Share", new ov0(wv0Var, 0))}, true));
                                                                                                                            if (FirebaseAuth.getInstance().m1721e() != null) {
                                                                                                                                ks0 ks0VarM3852m = wv0Var.m3852m();
                                                                                                                                final MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                                                                                                                                arrayList.add(new wv1("Request New Features", new tt0() { // from class: pv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i10 = i8;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        AppData appData2 = appData;
                                                                                                                                        MainActivity mainActivity2 = mainActivity;
                                                                                                                                        switch (i10) {
                                                                                                                                            case 0:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("feature", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("problem", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                }));
                                                                                                                                arrayList.add(new wv1("Report Problems", new tt0() { // from class: pv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i10 = i9;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        AppData appData2 = appData;
                                                                                                                                        MainActivity mainActivity2 = mainActivity;
                                                                                                                                        switch (i10) {
                                                                                                                                            case 0:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("feature", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("problem", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                }));
                                                                                                                            }
                                                                                                                            ay0.m747Q(view, arrayList);
                                                                                                                            break;
                                                                                                                        case 2:
                                                                                                                            final wv0 wv0Var2 = this.f12125b;
                                                                                                                            final AppData appData2 = wv0Var2.f14106f0;
                                                                                                                            if (appData2 != null) {
                                                                                                                                final int i10 = 2;
                                                                                                                                wv0Var2.m8358X("delete", hl0.m3742g("Uninstall ", appData2.getName(), "?"), "The game and its data will be removed from the virtual space.", "Uninstall", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i11 = i10;
                                                                                                                                        final int i12 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i13 = 1;
                                                                                                                                        final AppData appData5 = appData2;
                                                                                                                                        final wv0 wv0Var5 = wv0Var2;
                                                                                                                                        switch (i11) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i14 = i12;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i14) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i14 = i13;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i14) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i14 = i13;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i14) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i14 = i12;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i14) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 3:
                                                                                                                            final wv0 wv0Var3 = this.f12125b;
                                                                                                                            final AppData appData3 = wv0Var3.f14106f0;
                                                                                                                            if (appData3 != null) {
                                                                                                                                wv0Var3.m8358X("refresh", hl0.m3742g("Reinstall ", appData3.getName(), "?"), "The game is cloned again from the copy on your device.", "Reinstall", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i11 = i8;
                                                                                                                                        final int i12 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i13 = 1;
                                                                                                                                        final AppData appData5 = appData3;
                                                                                                                                        final wv0 wv0Var5 = wv0Var3;
                                                                                                                                        switch (i11) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i14 = i12;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i14) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i14 = i13;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i14) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i14 = i13;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i14) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i14 = i12;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i14) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 4:
                                                                                                                            final wv0 wv0Var4 = this.f12125b;
                                                                                                                            final AppData appData4 = wv0Var4.f14106f0;
                                                                                                                            if (appData4 != null) {
                                                                                                                                wv0Var4.m8358X("cleaning_services", hl0.m3742g("Clear data of ", appData4.getName(), "?"), "Progress and settings stored in the virtual space are deleted.", "Clear data", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i11 = i9;
                                                                                                                                        final int i12 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i13 = 1;
                                                                                                                                        final AppData appData5 = appData4;
                                                                                                                                        final wv0 wv0Var5 = wv0Var4;
                                                                                                                                        switch (i11) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i14 = i12;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i14) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i14 = i13;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i14) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i14 = i13;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i14) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i14 = i12;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i14) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            AppData appData5 = wv0Var.f14106f0;
                                                                                                                            if (appData5 != null) {
                                                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                                                    bs0 bs0Var = wv0Var.f14110j0;
                                                                                                                                    int i11 = LoginActivity.f1818K;
                                                                                                                                    Intent intentPutExtra = new Intent(wv0Var.m3841R(), (Class<?>) LoginActivity.class).putExtra("mode", 1);
                                                                                                                                    intentPutExtra.getClass();
                                                                                                                                    bs0Var.mo1190a(intentPutExtra);
                                                                                                                                } else {
                                                                                                                                    po2.f10421d.m6540J(wv0Var.m3840Q(), appData5);
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                    }
                                                                                                                }
                                                                                                            });
                                                                                                            ps0 ps0Var6 = this.f14105e0;
                                                                                                            ps0Var6.getClass();
                                                                                                            final int i7 = 5;
                                                                                                            ps0Var6.f10465d.setOnClickListener(new View.OnClickListener(this) { // from class: sv0

                                                                                                                /* JADX INFO: renamed from: b */
                                                                                                                public final /* synthetic */ wv0 f12125b;

                                                                                                                {
                                                                                                                    this.f12125b = this;
                                                                                                                }

                                                                                                                @Override // android.view.View.OnClickListener
                                                                                                                public final void onClick(View view) {
                                                                                                                    int i8 = i7;
                                                                                                                    final int i9 = 0;
                                                                                                                    wv0 wv0Var = this.f12125b;
                                                                                                                    final int i10 = 1;
                                                                                                                    switch (i8) {
                                                                                                                        case 0:
                                                                                                                            wv0Var.m3857r().m681N();
                                                                                                                            break;
                                                                                                                        case 1:
                                                                                                                            view.getClass();
                                                                                                                            final AppData appData = wv0Var.f14106f0;
                                                                                                                            ArrayList arrayList = new ArrayList(new C0305ea(new wv1[]{new wv1("Share", new ov0(wv0Var, 0))}, true));
                                                                                                                            if (FirebaseAuth.getInstance().m1721e() != null) {
                                                                                                                                ks0 ks0VarM3852m = wv0Var.m3852m();
                                                                                                                                final MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                                                                                                                                arrayList.add(new wv1("Request New Features", new tt0() { // from class: pv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i11 = i9;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        AppData appData2 = appData;
                                                                                                                                        MainActivity mainActivity2 = mainActivity;
                                                                                                                                        switch (i11) {
                                                                                                                                            case 0:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("feature", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("problem", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                }));
                                                                                                                                arrayList.add(new wv1("Report Problems", new tt0() { // from class: pv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i11 = i10;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        AppData appData2 = appData;
                                                                                                                                        MainActivity mainActivity2 = mainActivity;
                                                                                                                                        switch (i11) {
                                                                                                                                            case 0:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("feature", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                if (mainActivity2 != null) {
                                                                                                                                                    mainActivity2.m1485r("problem", appData2 != null ? appData2.getName() : null, appData2 != null ? appData2.getPackageName() : null);
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                }));
                                                                                                                            }
                                                                                                                            ay0.m747Q(view, arrayList);
                                                                                                                            break;
                                                                                                                        case 2:
                                                                                                                            final wv0 wv0Var2 = this.f12125b;
                                                                                                                            final AppData appData2 = wv0Var2.f14106f0;
                                                                                                                            if (appData2 != null) {
                                                                                                                                final int i11 = 2;
                                                                                                                                wv0Var2.m8358X("delete", hl0.m3742g("Uninstall ", appData2.getName(), "?"), "The game and its data will be removed from the virtual space.", "Uninstall", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i12 = i11;
                                                                                                                                        final int i13 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i14 = 1;
                                                                                                                                        final AppData appData5 = appData2;
                                                                                                                                        final wv0 wv0Var5 = wv0Var2;
                                                                                                                                        switch (i12) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i15 = i13;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i15) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i15 = i14;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i15) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i15 = i14;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i15) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i15 = i13;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i15) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 3:
                                                                                                                            final wv0 wv0Var3 = this.f12125b;
                                                                                                                            final AppData appData3 = wv0Var3.f14106f0;
                                                                                                                            if (appData3 != null) {
                                                                                                                                wv0Var3.m8358X("refresh", hl0.m3742g("Reinstall ", appData3.getName(), "?"), "The game is cloned again from the copy on your device.", "Reinstall", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i12 = i9;
                                                                                                                                        final int i13 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i14 = 1;
                                                                                                                                        final AppData appData5 = appData3;
                                                                                                                                        final wv0 wv0Var5 = wv0Var3;
                                                                                                                                        switch (i12) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i15 = i13;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i15) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i15 = i14;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i15) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i15 = i14;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i15) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i15 = i13;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i15) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 4:
                                                                                                                            final wv0 wv0Var4 = this.f12125b;
                                                                                                                            final AppData appData4 = wv0Var4.f14106f0;
                                                                                                                            if (appData4 != null) {
                                                                                                                                wv0Var4.m8358X("cleaning_services", hl0.m3742g("Clear data of ", appData4.getName(), "?"), "Progress and settings stored in the virtual space are deleted.", "Clear data", new tt0() { // from class: qv0
                                                                                                                                    @Override // p000.tt0
                                                                                                                                    public final Object invoke() {
                                                                                                                                        int i12 = i10;
                                                                                                                                        final int i13 = 0;
                                                                                                                                        fu2 fu2Var = fu2.f4218a;
                                                                                                                                        final int i14 = 1;
                                                                                                                                        final AppData appData5 = appData4;
                                                                                                                                        final wv0 wv0Var5 = wv0Var4;
                                                                                                                                        switch (i12) {
                                                                                                                                            case 0:
                                                                                                                                                po2.m6534F(po2.f10421d, wv0Var5.m3840Q(), appData5, true, 16);
                                                                                                                                                break;
                                                                                                                                            case 1:
                                                                                                                                                Handler handler = zv0.f15748a;
                                                                                                                                                Context contextM3841R = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i15 = i13;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i15) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R, appData5, vt0Var, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i15 = i14;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i15) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                Handler handler2 = zv0.f15748a;
                                                                                                                                                Context contextM3841R2 = wv0Var5.m3841R();
                                                                                                                                                vt0 vt0Var2 = new vt0() { // from class: rv0
                                                                                                                                                    @Override // p000.vt0
                                                                                                                                                    public final Object invoke(Object obj) {
                                                                                                                                                        int i15 = i14;
                                                                                                                                                        fu2 fu2Var2 = fu2.f4218a;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        wv0 wv0Var6 = wv0Var5;
                                                                                                                                                        String str = (String) obj;
                                                                                                                                                        switch (i15) {
                                                                                                                                                            case 0:
                                                                                                                                                                String strM8359Y = wv0Var6.m8359Y("clear data", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y == null) {
                                                                                                                                                                    strM8359Y = "Data cleared";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o, strM8359Y, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                String strM8359Y2 = wv0Var6.m8359Y("uninstall", appData6.getPackageName(), str);
                                                                                                                                                                if (strM8359Y2 == null) {
                                                                                                                                                                    strM8359Y2 = appData6.getName() + " uninstalled";
                                                                                                                                                                }
                                                                                                                                                                Context contextM3854o2 = wv0Var6.m3854o();
                                                                                                                                                                if (contextM3854o2 != null) {
                                                                                                                                                                    Toast.makeText(contextM3854o2, strM8359Y2, 1).show();
                                                                                                                                                                }
                                                                                                                                                                break;
                                                                                                                                                        }
                                                                                                                                                        return fu2Var2;
                                                                                                                                                    }
                                                                                                                                                };
                                                                                                                                                appData5.getClass();
                                                                                                                                                zv0.m9275a(contextM3841R2, appData5, vt0Var2, new ju0() { // from class: xv0
                                                                                                                                                    @Override // p000.ju0
                                                                                                                                                    public final Object invoke(Object obj, Object obj2) {
                                                                                                                                                        int i15 = i13;
                                                                                                                                                        AppData appData6 = appData5;
                                                                                                                                                        Context context = (Context) obj;
                                                                                                                                                        int iIntValue = ((Integer) obj2).intValue();
                                                                                                                                                        switch (i15) {
                                                                                                                                                            case 0:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var = dx2.f3223a;
                                                                                                                                                                if (!dx2.m2440y(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return li2.m5067h("Could not uninstall ", appData6.getName());
                                                                                                                                                                }
                                                                                                                                                                h61 h61Var = h61.INSTANCE;
                                                                                                                                                                String packageName = appData6.getPackageName();
                                                                                                                                                                h61Var.getClass();
                                                                                                                                                                h61.m3636j(packageName);
                                                                                                                                                                return null;
                                                                                                                                                            default:
                                                                                                                                                                context.getClass();
                                                                                                                                                                dx2 dx2Var2 = dx2.f3223a;
                                                                                                                                                                if (dx2.m2420d(iIntValue, appData6.getPackageName())) {
                                                                                                                                                                    return null;
                                                                                                                                                                }
                                                                                                                                                                return "Could not clear data";
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                });
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        return fu2Var;
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            AppData appData5 = wv0Var.f14106f0;
                                                                                                                            if (appData5 != null) {
                                                                                                                                if (FirebaseAuth.getInstance().m1721e() == null) {
                                                                                                                                    bs0 bs0Var = wv0Var.f14110j0;
                                                                                                                                    int i12 = LoginActivity.f1818K;
                                                                                                                                    Intent intentPutExtra = new Intent(wv0Var.m3841R(), (Class<?>) LoginActivity.class).putExtra("mode", 1);
                                                                                                                                    intentPutExtra.getClass();
                                                                                                                                    bs0Var.mo1190a(intentPutExtra);
                                                                                                                                } else {
                                                                                                                                    po2.f10421d.m6540J(wv0Var.m3840Q(), appData5);
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                    }
                                                                                                                }
                                                                                                            });
                                                                                                            ps0 ps0Var7 = this.f14105e0;
                                                                                                            ps0Var7.getClass();
                                                                                                            RecyclerView recyclerView2 = ps0Var7.f10477p;
                                                                                                            m3841R();
                                                                                                            recyclerView2.setLayoutManager(new LinearLayoutManager(0));
                                                                                                            Bundle bundle2 = this.f5190m;
                                                                                                            String string = bundle2 != null ? bundle2.getString("tag") : null;
                                                                                                            if (string == null) {
                                                                                                                string = "";
                                                                                                            }
                                                                                                            C1015x9.INSTANCE.getClass();
                                                                                                            AppData appDataM8494b = C1015x9.m8494b(string);
                                                                                                            if (appDataM8494b != null) {
                                                                                                                this.f14106f0 = appDataM8494b;
                                                                                                                m8357W(appDataM8494b);
                                                                                                            } else {
                                                                                                                ps0 ps0Var8 = this.f14105e0;
                                                                                                                ps0Var8.getClass();
                                                                                                                ps0Var8.f10476o.setVisibility(0);
                                                                                                                ps0 ps0Var9 = this.f14105e0;
                                                                                                                ps0Var9.getClass();
                                                                                                                ps0Var9.f10473l.setVisibility(8);
                                                                                                                C1015x9.m8498f(false, new f11(7, this, string));
                                                                                                            }
                                                                                                            ps0 ps0Var10 = this.f14105e0;
                                                                                                            ps0Var10.getClass();
                                                                                                            FrameLayout frameLayout2 = ps0Var10.f10462a;
                                                                                                            frameLayout2.getClass();
                                                                                                            return frameLayout2;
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
        this.f14105e0 = null;
        this.f5166L = true;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: L */
    public final void mo990L() {
        this.f5166L = true;
        FirebaseAuth.getInstance().m1720d(this.f14107g0);
        h61.INSTANCE.getClass();
        h61.m3628b(this.f14108h0);
        x03.INSTANCE.getClass();
        x03.m8435c(this.f14109i0);
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: M */
    public final void mo991M() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        firebaseAuth.f2394c.remove(this.f14107g0);
        h61.INSTANCE.getClass();
        h61.m3637k(this.f14108h0);
        x03.INSTANCE.getClass();
        x03.m8440h(this.f14109i0);
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: W */
    public final void m8357W(AppData appData) {
        ps0 ps0Var;
        if (m3861v() && (ps0Var = this.f14105e0) != null) {
            RecyclerView recyclerView = ps0Var.f10477p;
            TextView textView = ps0Var.f10467f;
            z72 z72VarM108c = ComponentCallbacks2C0115a.m1490b(m3854o()).m108c(this);
            String icon = appData.getIcon();
            if (al2.m260O(icon)) {
                icon = null;
            }
            t72 t72VarM7448E = z72VarM108c.m9080l(Drawable.class).m7448E(icon);
            C1065ym c1065ym = new C1065ym();
            Context context = ps0Var.f10462a.getContext();
            context.getClass();
            ((t72) ((t72) ((t72) t72VarM7448E.m9183u(c1065ym, new ua2(do0.m2312o(context, 18)))).m9172j(R.color.card_color)).m9168e(R.color.card_color2)).m7446C(ps0Var.f10475n);
            ps0Var.f10481t.setText(appData.getName());
            String strM3742g = appData.getArchitecture().isEmpty() ? "" : hl0.m3742g(" (", AbstractC0617ms.m5431Q(appData.getArchitecture(), ", ", null, null, null, 62), ")");
            ps0Var.f10482u.setText(appData.getPackageName() + strM3742g);
            ps0Var.f10484w.setText(appData.isFree() ? "Free" : "VIP");
            TextView textView2 = ps0Var.f10487z;
            String version = appData.getVersion();
            if (al2.m260O(version)) {
                version = "-";
            }
            textView2.setText(version);
            TextView textView3 = ps0Var.f10485x;
            String publisher = appData.getPublisher();
            if (al2.m260O(publisher)) {
                publisher = "-";
            }
            textView3.setText(publisher);
            TextView textView4 = ps0Var.f10479r;
            String strDateText = appData.dateText();
            textView4.setText(al2.m260O(strDateText) ? "-" : strDateText);
            ps0Var.f10471j.setVisibility(!appData.getPublishedByOwner() ? 0 : 8);
            if (!appData.getPublishedByOwner()) {
                String publisher2 = appData.getPublisher();
                String str = al2.m260O(publisher2) ? null : publisher2;
                String strConcat = str != null ? str.concat(", a partner modder") : "a partner modder";
                ps0Var.f10483v.setText("This mod is developed by " + strConcat + ", and is not managed by Aadil Mods. We cannot verify its internal code or guarantee its safety. It may contain malicious code that could compromise your data. Please proceed only if you trust the developer.");
            }
            TextView textView5 = ps0Var.f10480s;
            String shortDetail = appData.getShortDetail();
            if (al2.m260O(shortDetail)) {
                shortDetail = appData.getFullDetail();
            }
            if (al2.m260O(shortDetail)) {
                shortDetail = "No description available.";
            }
            ho3.m3810n(textView5, shortDetail);
            textView.setVisibility(!al2.m260O(appData.getFullDetail()) ? 0 : 8);
            textView.setOnClickListener(new ViewOnClickListenerC0576lo(4, this, appData));
            boolean zIsEmpty = appData.getScreenshots().isEmpty();
            ps0Var.f10478q.setVisibility(!zIsEmpty ? 0 : 8);
            ps0Var.f10486y.setVisibility(!zIsEmpty ? 0 : 8);
            ps0Var.f10474m.setVisibility(!zIsEmpty ? 0 : 8);
            recyclerView.setVisibility(zIsEmpty ? 8 : 0);
            if (!zIsEmpty) {
                recyclerView.setAdapter(new vv0(appData.getScreenshots()));
            }
            m8360Z();
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m8358X(String str, String str2, String str3, String str4, tt0 tt0Var) {
        ae0.m158j(m3840Q(), str, str2, str3, null, new C0829s9(str4, tt0Var), null, "Cancel", null, null, null, 16208);
    }

    /* JADX INFO: renamed from: Y */
    public final String m8359Y(String str, String str2, String str3) {
        if (str3 == null) {
            return null;
        }
        Context contextM3854o = m3854o();
        if (contextM3854o != null) {
            File file = C0661nz.f8742a;
            String strM273b0 = al2.m273b0(500, str3);
            StringBuilder sbM5074o = li2.m5074o("Game ", str, " failed (", str2, "): ");
            sbM5074o.append(strM273b0);
            C0661nz.m5742s(contextM3854o, "DOWNLOAD", sbM5074o.toString(), null);
        }
        File file2 = C0661nz.f8742a;
        return C0661nz.m5712J(str3);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX INFO: renamed from: Z */
    public final void m8360Z() {
        Context contextM3854o;
        boolean z;
        String str;
        ps0 ps0Var = this.f14105e0;
        if (ps0Var == null) {
            return;
        }
        MaterialButton materialButton = ps0Var.f10465d;
        AppData appData = this.f14106f0;
        if (appData == null || (contextM3854o = m3854o()) == null) {
            return;
        }
        boolean z2 = FirebaseAuth.getInstance().m1721e() != null;
        h61.INSTANCE.getClass();
        g61 g61VarM3639m = h61.m3639m(appData);
        int i = 8;
        ps0Var.f10472k.setVisibility(!z2 ? 0 : 8);
        if (!z2 || appData.isFree()) {
            z = false;
        } else {
            x03.INSTANCE.getClass();
            if (x03.m8442j(contextM3854o) != w03.ACTIVE) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z2) {
            g61 g61Var = g61.BUSY;
            if (g61VarM3639m != g61Var && z) {
                str = "UPGRADE";
            } else if (g61VarM3639m == g61Var) {
                str = "PLEASE WAIT...";
            } else if (g61VarM3639m == g61.INSTALLED) {
                str = "LAUNCH NOW";
            } else {
                str = g61VarM3639m == g61.UPDATE ? "UPDATE" : "INSTALL";
            }
        } else {
            str = "SIGN IN TO CONTINUE";
        }
        materialButton.setText(str);
        g61 g61Var2 = g61.BUSY;
        materialButton.setEnabled(g61VarM3639m != g61Var2 || z);
        LinearLayout linearLayout = ps0Var.f10470i;
        if (z2 && h61.m3631e(appData.getPackageName())) {
            i = 0;
        }
        linearLayout.setVisibility(i);
        ps0Var.f10469h.setEnabled(g61VarM3639m != g61Var2);
        ps0Var.f10468g.setEnabled(g61VarM3639m != g61Var2);
        ps0Var.f10464c.setEnabled(g61VarM3639m != g61Var2);
    }
}
