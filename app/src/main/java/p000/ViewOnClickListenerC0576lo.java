package p000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aadil.virtual.R;
import com.aadil.virtual.data.model.PaymentPlan;
import com.aadil.virtual.data.model.Payments;
import com.aadil.virtual.data.model.UpdateInfo;
import com.aadil.virtual.helper.MaxHeightScrollView;
import com.aadil.virtual.ui.activities.imageview.ImageViewActivity;
import com.aadil.virtual.ui.fragments.mods.AppData;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: lo */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0576lo implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7366a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7367b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7368c;

    public /* synthetic */ ViewOnClickListenerC0576lo(int i, Object obj, Object obj2) {
        this.f7366a = i;
        this.f7367b = obj;
        this.f7368c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f7366a;
        int i2 = R.id.btnClose;
        int i3 = 2;
        int i4 = 1;
        int i5 = 0;
        Object obj = this.f7368c;
        Object obj2 = this.f7367b;
        switch (i) {
            case 0:
                ((C0650no) obj2).m5659Y((String) obj);
                break;
            case 1:
                s80 s80Var = (s80) obj2;
                C0782r c0782r = new C0782r((z42) obj, 5);
                Context contextM3841R = s80Var.m3841R();
                View viewInflate = s80Var.m3855p().inflate(R.layout.dialog_app_picker, (ViewGroup) null, false);
                TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.btnClose);
                if (textView != null) {
                    i2 = R.id.etSearch;
                    EditText editText = (EditText) zx0.m9291g(viewInflate, R.id.etSearch);
                    if (editText != null) {
                        i2 = R.id.list;
                        RecyclerView recyclerView = (RecyclerView) zx0.m9291g(viewInflate, R.id.list);
                        if (recyclerView != null) {
                            i2 = R.id.loading;
                            LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) zx0.m9291g(viewInflate, R.id.loading);
                            if (linearProgressIndicator != null) {
                                i2 = R.id.tvEmpty;
                                TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.tvEmpty);
                                if (textView2 != null) {
                                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                                    o51 o51Var = new o51(linearLayout, textView, editText, recyclerView, linearProgressIndicator, textView2);
                                    aj1 aj1Var = new aj1(contextM3841R);
                                    ((C0630n4) aj1Var.f12786c).f8197j = linearLayout;
                                    DialogInterfaceC0787r4 dialogInterfaceC0787r4Mo232d = aj1Var.mo232d();
                                    ks0 ks0VarM3840Q = s80Var.m3840Q();
                                    Window window = dialogInterfaceC0787r4Mo232d.getWindow();
                                    if (window != null) {
                                        window.setBackgroundDrawable(new InsetDrawable((Drawable) new ColorDrawable(0), do0.m2312o(ks0VarM3840Q, 16)));
                                    }
                                    int i6 = (int) (s80Var.m3841R().getResources().getDisplayMetrics().heightPixels * 0.4f);
                                    int iM2312o = do0.m2312o(contextM3841R, 320);
                                    if (i6 > iM2312o) {
                                        i6 = iM2312o;
                                    }
                                    recyclerView.getLayoutParams().height = i6;
                                    w52 w52Var = new w52();
                                    w52Var.f13714a = hf0.f4949a;
                                    o80 o80Var = new o80(new f11(6, dialogInterfaceC0787r4Mo232d, c0782r));
                                    recyclerView.setLayoutManager(new LinearLayoutManager(1));
                                    recyclerView.setAdapter(o80Var);
                                    textView.setOnClickListener(new ViewOnClickListenerC0755q9(dialogInterfaceC0787r4Mo232d, 1));
                                    editText.addTextChangedListener(new r80(o51Var, w52Var, o80Var));
                                    dialogInterfaceC0787r4Mo232d.show();
                                    by0.m1226A("dev-list-apps", new c80(contextM3841R.getApplicationContext(), s80Var, dialogInterfaceC0787r4Mo232d, w52Var, o51Var, o80Var, 1), 23);
                                }
                            }
                        }
                    }
                }
                C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
                break;
            case 2:
                s80 s80Var2 = (s80) obj2;
                d80 d80Var = (d80) obj;
                view.getClass();
                ay0.m747Q(view, AbstractC0654ns.m5682E(new wv1("Uninstall", new i80(s80Var2, d80Var, i5)), new wv1("Reinstall", new i80(s80Var2, d80Var, i4)), new wv1("Clear data", new i80(s80Var2, d80Var, i3))));
                break;
            case 3:
                ((f11) ((o80) obj2).f8888e).invoke((v70) obj);
                break;
            case 4:
                wv0 wv0Var = (wv0) obj2;
                AppData appData = (AppData) obj;
                Context contextM3841R2 = wv0Var.m3841R();
                View viewInflate2 = wv0Var.m3855p().inflate(R.layout.dialog_details, (ViewGroup) null, false);
                TextView textView3 = (TextView) zx0.m9291g(viewInflate2, R.id.btnClose);
                if (textView3 != null) {
                    i2 = R.id.ivIcon;
                    ImageView imageView = (ImageView) zx0.m9291g(viewInflate2, R.id.ivIcon);
                    if (imageView != null) {
                        i2 = R.id.scroll;
                        if (((MaxHeightScrollView) zx0.m9291g(viewInflate2, R.id.scroll)) != null) {
                            i2 = R.id.tvFull;
                            TextView textView4 = (TextView) zx0.m9291g(viewInflate2, R.id.tvFull);
                            if (textView4 != null) {
                                i2 = R.id.tvName;
                                TextView textView5 = (TextView) zx0.m9291g(viewInflate2, R.id.tvName);
                                if (textView5 != null) {
                                    LinearLayout linearLayout2 = (LinearLayout) viewInflate2;
                                    z72 z72VarM108c = ComponentCallbacks2C0115a.m1490b(wv0Var.m3854o()).m108c(wv0Var);
                                    String icon = appData.getIcon();
                                    ((t72) ((t72) ((t72) z72VarM108c.m9080l(Drawable.class).m7448E(al2.m260O(icon) ? null : icon).m9183u(new C1065ym(), new ua2(do0.m2312o(contextM3841R2, 12)))).m9172j(R.color.card_color2)).m9168e(R.color.card_color2)).m7446C(imageView);
                                    textView5.setText(appData.getName());
                                    String fullDetail = appData.getFullDetail();
                                    if (al2.m260O(fullDetail)) {
                                        fullDetail = appData.getShortDetail();
                                    }
                                    ho3.m3810n(textView4, fullDetail);
                                    aj1 aj1Var2 = new aj1(contextM3841R2);
                                    ((C0630n4) aj1Var2.f12786c).f8197j = linearLayout2;
                                    DialogInterfaceC0787r4 dialogInterfaceC0787r4Mo232d2 = aj1Var2.mo232d();
                                    ks0 ks0VarM3840Q2 = wv0Var.m3840Q();
                                    Window window2 = dialogInterfaceC0787r4Mo232d2.getWindow();
                                    if (window2 != null) {
                                        window2.setBackgroundDrawable(new InsetDrawable((Drawable) new ColorDrawable(0), do0.m2312o(ks0VarM3840Q2, 16)));
                                    }
                                    textView3.setOnClickListener(new ViewOnClickListenerC0755q9(dialogInterfaceC0787r4Mo232d2, 2));
                                    dialogInterfaceC0787r4Mo232d2.show();
                                }
                            }
                        }
                    }
                }
                C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i2)));
                break;
            case 5:
                int i7 = ImageViewActivity.f1816H;
                Context context = view.getContext();
                context.getClass();
                List list = ((vv0) obj2).f13558d;
                int iM6640b = ((tv0) obj).m6640b();
                list.getClass();
                context.startActivity(new Intent(context, (Class<?>) ImageViewActivity.class).putStringArrayListExtra("imageurls", new ArrayList<>(list)).putExtra("imageindex", iM6640b));
                break;
            case 6:
                ((PopupWindow) obj2).dismiss();
                ((tt0) obj).invoke();
                break;
            case 7:
                do0.m2317y((Activity) obj2, ((UpdateInfo) obj).getUrl());
                break;
            default:
                jv2 jv2Var = (jv2) obj2;
                jv2Var.f6424h0 = (PaymentPlan) obj;
                Payments payments = jv2Var.f6425i0;
                if (payments != null) {
                    jv2Var.m4594W(payments);
                }
                break;
        }
    }
}
