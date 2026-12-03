package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.widget.NestedScrollView;
import com.aadil.virtual.R;
import com.aadil.virtual.data.model.PaymentMethod;
import com.aadil.virtual.data.model.PaymentPlan;
import com.aadil.virtual.data.model.Payments;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class jv2 extends hs0 {

    /* JADX INFO: renamed from: e0 */
    public z10 f6421e0;

    /* JADX INFO: renamed from: f0 */
    public DialogC0608mj f6422f0;

    /* JADX INFO: renamed from: h0 */
    public PaymentPlan f6424h0;

    /* JADX INFO: renamed from: i0 */
    public Payments f6425i0;

    /* JADX INFO: renamed from: g0 */
    public final ArrayList f6423g0 = new ArrayList();

    /* JADX INFO: renamed from: j0 */
    public final List f6426j0 = AbstractC0654ns.m5682E(new wv1("lock_open", "All VIP mods"), new wv1("download_for_offline", "One-tap install"), new wv1("bolt", "Instant access"), new wv1("speed", "Fast downloads"), new wv1("schedule", "Early updates"), new wv1("support_agent", "Priority support"));

    /* JADX INFO: renamed from: Z */
    public static int m4593Z(Payments payments, PaymentPlan paymentPlan) {
        Object obj;
        List<PaymentPlan> listSortedPlans = payments.sortedPlans();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listSortedPlans) {
            PaymentPlan paymentPlan2 = (PaymentPlan) obj2;
            if (paymentPlan2.getMonths() > 0 && paymentPlan2.getPrice() > 0.0d) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int months = ((PaymentPlan) next).getMonths();
                do {
                    Object next2 = it.next();
                    int months2 = ((PaymentPlan) next2).getMonths();
                    if (months > months2) {
                        next = next2;
                        months = months2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        PaymentPlan paymentPlan3 = (PaymentPlan) obj;
        if (paymentPlan3 == null || paymentPlan.getMonths() <= paymentPlan3.getMonths() || paymentPlan.getMonths() <= 0) {
            return 0;
        }
        int iRound = (int) Math.round((1.0d - (paymentPlan.getPrice() / ((paymentPlan3.getPrice() / ((double) paymentPlan3.getMonths())) * ((double) paymentPlan.getMonths())))) * 100.0d);
        if (iRound < 0) {
            return 0;
        }
        return iRound;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0256 A[PHI: r3
      0x0256: PHI (r3v2 int) = 
      (r3v1 int)
      (r3v4 int)
      (r3v5 int)
      (r3v6 int)
      (r3v7 int)
      (r3v8 int)
      (r3v9 int)
      (r3v10 int)
      (r3v11 int)
      (r3v12 int)
      (r3v13 int)
     binds: [B:3:0x001a, B:5:0x0025, B:7:0x0030, B:9:0x003b, B:11:0x0046, B:13:0x0051, B:15:0x005c, B:17:0x0067, B:19:0x0072, B:21:0x007d, B:23:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000.hs0
    /* JADX INFO: renamed from: D */
    public final View mo2099D(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.fragment_upgrade_vip, viewGroup, false);
        int i = R.id.bottomBar;
        LinearLayout linearLayout = (LinearLayout) zx0.m9291g(viewInflate, R.id.bottomBar);
        if (linearLayout != null) {
            i = R.id.btnAskChat;
            TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.btnAskChat);
            if (textView != null) {
                i = R.id.btnBack;
                TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.btnBack);
                if (textView2 != null) {
                    i = R.id.btnContinue;
                    MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnContinue);
                    if (materialButton != null) {
                        i = R.id.btnRetry;
                        MaterialButton materialButton2 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnRetry);
                        if (materialButton2 != null) {
                            i = R.id.content;
                            ScrollView scrollView = (ScrollView) zx0.m9291g(viewInflate, R.id.content);
                            if (scrollView != null) {
                                i = R.id.errorBox;
                                LinearLayout linearLayout2 = (LinearLayout) zx0.m9291g(viewInflate, R.id.errorBox);
                                if (linearLayout2 != null) {
                                    i = R.id.features;
                                    GridLayout gridLayout = (GridLayout) zx0.m9291g(viewInflate, R.id.features);
                                    if (gridLayout != null) {
                                        i = R.id.plansContainer;
                                        LinearLayout linearLayout3 = (LinearLayout) zx0.m9291g(viewInflate, R.id.plansContainer);
                                        if (linearLayout3 != null) {
                                            i = R.id.progress;
                                            ProgressBar progressBar = (ProgressBar) zx0.m9291g(viewInflate, R.id.progress);
                                            if (progressBar != null) {
                                                i = R.id.tvError;
                                                TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.tvError);
                                                if (textView3 != null) {
                                                    TextView textView4 = (TextView) zx0.m9291g(viewInflate, R.id.tvNote);
                                                    if (textView4 != null) {
                                                        view = null;
                                                        TextView textView5 = (TextView) zx0.m9291g(viewInflate, R.id.tvSelectedName);
                                                        if (textView5 != null) {
                                                            TextView textView6 = (TextView) zx0.m9291g(viewInflate, R.id.tvSelectedPrice);
                                                            if (textView6 != null) {
                                                                LinearLayout linearLayout4 = (LinearLayout) viewInflate;
                                                                z10 z10Var = new z10();
                                                                z10Var.f15202a = linearLayout4;
                                                                z10Var.f15203b = linearLayout;
                                                                z10Var.f15204c = scrollView;
                                                                z10Var.f15205d = linearLayout2;
                                                                z10Var.f15206e = gridLayout;
                                                                z10Var.f15207f = linearLayout3;
                                                                z10Var.f15208g = progressBar;
                                                                z10Var.f15209h = textView3;
                                                                z10Var.f15210i = textView4;
                                                                z10Var.f15211j = textView5;
                                                                z10Var.f15212k = textView6;
                                                                this.f6421e0 = z10Var;
                                                                linearLayout4.getClass();
                                                                do0.m2299a(linearLayout4);
                                                                final int i2 = 0;
                                                                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: gv2

                                                                    /* JADX INFO: renamed from: b */
                                                                    public final /* synthetic */ jv2 f4707b;

                                                                    {
                                                                        this.f4707b = this;
                                                                    }

                                                                    /* JADX WARN: Multi-variable type inference failed */
                                                                    /* JADX WARN: Type inference failed for: r2v11 */
                                                                    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
                                                                    /* JADX WARN: Type inference failed for: r2v25 */
                                                                    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.LayoutInflater] */
                                                                    /* JADX WARN: Type inference failed for: r4v3 */
                                                                    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
                                                                    /* JADX WARN: Type inference failed for: r4v7 */
                                                                    /* JADX WARN: Type inference failed for: r6v11 */
                                                                    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.View, android.widget.TextView] */
                                                                    /* JADX WARN: Type inference failed for: r6v7 */
                                                                    /* JADX WARN: Type inference failed for: r6v8, types: [boolean] */
                                                                    @Override // android.view.View.OnClickListener
                                                                    public final void onClick(View view2) {
                                                                        int color;
                                                                        int i3 = i2;
                                                                        jv2 jv2Var = this.f4707b;
                                                                        switch (i3) {
                                                                            case 0:
                                                                                jv2Var.m3857r().m681N();
                                                                                break;
                                                                            case 1:
                                                                                jv2Var.m4595X(true);
                                                                                break;
                                                                            case 2:
                                                                                ks0 ks0VarM3852m = jv2Var.m3852m();
                                                                                MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                                                                                if (mainActivity != null) {
                                                                                    int i4 = MainActivity.f1823M;
                                                                                    mainActivity.m1484q(null);
                                                                                }
                                                                                break;
                                                                            default:
                                                                                final jv2 jv2Var2 = this.f4707b;
                                                                                final Payments payments = jv2Var2.f6425i0;
                                                                                final PaymentPlan paymentPlan = jv2Var2.f6424h0;
                                                                                if (payments != null && paymentPlan != null) {
                                                                                    final Context contextM3841R = jv2Var2.m3841R();
                                                                                    DialogC0608mj dialogC0608mj = jv2Var2.f6422f0;
                                                                                    if (dialogC0608mj != null) {
                                                                                        dialogC0608mj.dismiss();
                                                                                    }
                                                                                    TypedValue typedValue = new TypedValue();
                                                                                    final DialogC0608mj dialogC0608mj2 = new DialogC0608mj(contextM3841R, contextM3841R.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog);
                                                                                    dialogC0608mj2.f7834q = true;
                                                                                    dialogC0608mj2.f7835r = true;
                                                                                    dialogC0608mj2.f7840w = new C0534kj(dialogC0608mj2);
                                                                                    dialogC0608mj2.m7219e().mo3981e(1);
                                                                                    TypedArray typedArrayObtainStyledAttributes = dialogC0608mj2.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
                                                                                    ?? r4 = 0;
                                                                                    dialogC0608mj2.f7838u = typedArrayObtainStyledAttributes.getBoolean(0, false);
                                                                                    typedArrayObtainStyledAttributes.recycle();
                                                                                    TypedArray typedArrayObtainStyledAttributes2 = dialogC0608mj2.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
                                                                                    dialogC0608mj2.f7838u = typedArrayObtainStyledAttributes2.getBoolean(0, false);
                                                                                    typedArrayObtainStyledAttributes2.recycle();
                                                                                    View viewInflate2 = jv2Var2.m3855p().inflate(R.layout.dialog_payment_methods, (ViewGroup) null, false);
                                                                                    int i5 = R.id.btnSheetClose;
                                                                                    TextView textView7 = (TextView) zx0.m9291g(viewInflate2, R.id.btnSheetClose);
                                                                                    if (textView7 != null) {
                                                                                        i5 = R.id.methodsGrid;
                                                                                        GridLayout gridLayout2 = (GridLayout) zx0.m9291g(viewInflate2, R.id.methodsGrid);
                                                                                        if (gridLayout2 != null) {
                                                                                            i5 = R.id.sheetSubtitle;
                                                                                            TextView textView8 = (TextView) zx0.m9291g(viewInflate2, R.id.sheetSubtitle);
                                                                                            if (textView8 != null) {
                                                                                                NestedScrollView nestedScrollView = (NestedScrollView) viewInflate2;
                                                                                                textView8.setText(li2.m5069j("You selected: ", paymentPlan.getName(), " (", payments.price(paymentPlan), ")"));
                                                                                                textView7.setOnClickListener(new ViewOnClickListenerC1061yi(dialogC0608mj2, 6));
                                                                                                for (final PaymentMethod paymentMethod : payments.sortedMethods()) {
                                                                                                    View viewInflate3 = jv2Var2.m3855p().inflate(R.layout.item_payment_method, gridLayout2, r4);
                                                                                                    int i6 = R.id.methodDetail;
                                                                                                    ?? r6 = (TextView) zx0.m9291g(viewInflate3, R.id.methodDetail);
                                                                                                    if (r6 != 0) {
                                                                                                        i6 = R.id.methodIcon;
                                                                                                        TextView textView9 = (TextView) zx0.m9291g(viewInflate3, R.id.methodIcon);
                                                                                                        if (textView9 != null) {
                                                                                                            TextView textView10 = (TextView) zx0.m9291g(viewInflate3, R.id.methodName);
                                                                                                            if (textView10 != null) {
                                                                                                                LinearLayout linearLayout5 = (LinearLayout) viewInflate3;
                                                                                                                textView10.setText(paymentMethod.getName());
                                                                                                                r6.setText(paymentMethod.getDetail());
                                                                                                                r6.setVisibility(!al2.m260O(paymentMethod.getDetail()) ? r4 : 8);
                                                                                                                String icon = paymentMethod.getIcon();
                                                                                                                if (al2.m260O(icon)) {
                                                                                                                    icon = "payments";
                                                                                                                }
                                                                                                                textView9.setText(icon);
                                                                                                                GradientDrawable gradientDrawable = new GradientDrawable();
                                                                                                                gradientDrawable.setCornerRadius(do0.m2312o(jv2Var2.m3841R(), 14));
                                                                                                                try {
                                                                                                                    color = Color.parseColor(al2.m275d0(paymentMethod.getColor()).toString());
                                                                                                                } catch (Exception unused) {
                                                                                                                    color = jv2Var2.m3841R().getColor(R.color.accent_button);
                                                                                                                }
                                                                                                                gradientDrawable.setColor(color);
                                                                                                                textView9.setBackground(gradientDrawable);
                                                                                                                final ?? r7 = (paymentMethod.getMinMonths() <= 0 || paymentPlan.getMonths() <= 0 || paymentPlan.getMonths() >= paymentMethod.getMinMonths()) ? 1 : r4;
                                                                                                                linearLayout5.setAlpha(r7 != 0 ? 1.0f : 0.4f);
                                                                                                                linearLayout5.setOnClickListener(new View.OnClickListener() { // from class: hv2
                                                                                                                    @Override // android.view.View.OnClickListener
                                                                                                                    public final void onClick(View view3) {
                                                                                                                        boolean z = r7;
                                                                                                                        PaymentMethod paymentMethod2 = paymentMethod;
                                                                                                                        if (z) {
                                                                                                                            dialogC0608mj2.dismiss();
                                                                                                                            ks0 ks0VarM3852m2 = jv2Var2.m3852m();
                                                                                                                            MainActivity mainActivity2 = ks0VarM3852m2 instanceof MainActivity ? (MainActivity) ks0VarM3852m2 : null;
                                                                                                                            if (mainActivity2 != null) {
                                                                                                                                mainActivity2.m1484q(payments.buildMessage(paymentPlan, paymentMethod2));
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        Toast.makeText(contextM3841R, paymentMethod2.getName() + " needs a plan of at least " + paymentMethod2.getMinMonths() + " months", 0).show();
                                                                                                                    }
                                                                                                                });
                                                                                                                GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams(GridLayout.spec(Integer.MIN_VALUE), GridLayout.spec(Integer.MIN_VALUE, 1.0f));
                                                                                                                layoutParams.width = r4;
                                                                                                                layoutParams.setMargins(do0.m2312o(jv2Var2.m3841R(), 6), do0.m2312o(jv2Var2.m3841R(), 6), do0.m2312o(jv2Var2.m3841R(), 6), do0.m2312o(jv2Var2.m3841R(), 6));
                                                                                                                gridLayout2.addView(linearLayout5, layoutParams);
                                                                                                                r4 = 0;
                                                                                                            } else {
                                                                                                                i6 = R.id.methodName;
                                                                                                            }
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                    C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate3.getResources().getResourceName(i6)));
                                                                                                }
                                                                                                dialogC0608mj2.setContentView(nestedScrollView);
                                                                                                Object parent = nestedScrollView.getParent();
                                                                                                View view3 = parent instanceof View ? (View) parent : null;
                                                                                                if (view3 != null) {
                                                                                                    view3.setBackgroundColor(0);
                                                                                                }
                                                                                                if (dialogC0608mj2.f7830m == null) {
                                                                                                    dialogC0608mj2.m5352g();
                                                                                                }
                                                                                                dialogC0608mj2.f7830m.m1551K(3);
                                                                                                if (dialogC0608mj2.f7830m == null) {
                                                                                                    dialogC0608mj2.m5352g();
                                                                                                }
                                                                                                dialogC0608mj2.f7830m.f2010K = true;
                                                                                                dialogC0608mj2.setOnDismissListener(new DialogInterfaceOnDismissListenerC0635n9(2, jv2Var2, dialogC0608mj2));
                                                                                                jv2Var2.f6422f0 = dialogC0608mj2;
                                                                                                dialogC0608mj2.show();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i5)));
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                    }
                                                                });
                                                                final int i3 = 1;
                                                                materialButton2.setOnClickListener(new View.OnClickListener(this) { // from class: gv2

                                                                    /* JADX INFO: renamed from: b */
                                                                    public final /* synthetic */ jv2 f4707b;

                                                                    {
                                                                        this.f4707b = this;
                                                                    }

                                                                    /* JADX WARN: Multi-variable type inference failed */
                                                                    /* JADX WARN: Type inference failed for: r2v11 */
                                                                    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
                                                                    /* JADX WARN: Type inference failed for: r2v25 */
                                                                    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.LayoutInflater] */
                                                                    /* JADX WARN: Type inference failed for: r4v3 */
                                                                    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
                                                                    /* JADX WARN: Type inference failed for: r4v7 */
                                                                    /* JADX WARN: Type inference failed for: r6v11 */
                                                                    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.View, android.widget.TextView] */
                                                                    /* JADX WARN: Type inference failed for: r6v7 */
                                                                    /* JADX WARN: Type inference failed for: r6v8, types: [boolean] */
                                                                    @Override // android.view.View.OnClickListener
                                                                    public final void onClick(View view2) {
                                                                        int color;
                                                                        int i4 = i3;
                                                                        jv2 jv2Var = this.f4707b;
                                                                        switch (i4) {
                                                                            case 0:
                                                                                jv2Var.m3857r().m681N();
                                                                                break;
                                                                            case 1:
                                                                                jv2Var.m4595X(true);
                                                                                break;
                                                                            case 2:
                                                                                ks0 ks0VarM3852m = jv2Var.m3852m();
                                                                                MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                                                                                if (mainActivity != null) {
                                                                                    int i5 = MainActivity.f1823M;
                                                                                    mainActivity.m1484q(null);
                                                                                }
                                                                                break;
                                                                            default:
                                                                                final jv2 jv2Var2 = this.f4707b;
                                                                                final Payments payments = jv2Var2.f6425i0;
                                                                                final PaymentPlan paymentPlan = jv2Var2.f6424h0;
                                                                                if (payments != null && paymentPlan != null) {
                                                                                    final Context contextM3841R = jv2Var2.m3841R();
                                                                                    DialogC0608mj dialogC0608mj = jv2Var2.f6422f0;
                                                                                    if (dialogC0608mj != null) {
                                                                                        dialogC0608mj.dismiss();
                                                                                    }
                                                                                    TypedValue typedValue = new TypedValue();
                                                                                    final DialogC0608mj dialogC0608mj2 = new DialogC0608mj(contextM3841R, contextM3841R.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog);
                                                                                    dialogC0608mj2.f7834q = true;
                                                                                    dialogC0608mj2.f7835r = true;
                                                                                    dialogC0608mj2.f7840w = new C0534kj(dialogC0608mj2);
                                                                                    dialogC0608mj2.m7219e().mo3981e(1);
                                                                                    TypedArray typedArrayObtainStyledAttributes = dialogC0608mj2.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
                                                                                    ?? r4 = 0;
                                                                                    dialogC0608mj2.f7838u = typedArrayObtainStyledAttributes.getBoolean(0, false);
                                                                                    typedArrayObtainStyledAttributes.recycle();
                                                                                    TypedArray typedArrayObtainStyledAttributes2 = dialogC0608mj2.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
                                                                                    dialogC0608mj2.f7838u = typedArrayObtainStyledAttributes2.getBoolean(0, false);
                                                                                    typedArrayObtainStyledAttributes2.recycle();
                                                                                    View viewInflate2 = jv2Var2.m3855p().inflate(R.layout.dialog_payment_methods, (ViewGroup) null, false);
                                                                                    int i6 = R.id.btnSheetClose;
                                                                                    TextView textView7 = (TextView) zx0.m9291g(viewInflate2, R.id.btnSheetClose);
                                                                                    if (textView7 != null) {
                                                                                        i6 = R.id.methodsGrid;
                                                                                        GridLayout gridLayout2 = (GridLayout) zx0.m9291g(viewInflate2, R.id.methodsGrid);
                                                                                        if (gridLayout2 != null) {
                                                                                            i6 = R.id.sheetSubtitle;
                                                                                            TextView textView8 = (TextView) zx0.m9291g(viewInflate2, R.id.sheetSubtitle);
                                                                                            if (textView8 != null) {
                                                                                                NestedScrollView nestedScrollView = (NestedScrollView) viewInflate2;
                                                                                                textView8.setText(li2.m5069j("You selected: ", paymentPlan.getName(), " (", payments.price(paymentPlan), ")"));
                                                                                                textView7.setOnClickListener(new ViewOnClickListenerC1061yi(dialogC0608mj2, 6));
                                                                                                for (final PaymentMethod paymentMethod : payments.sortedMethods()) {
                                                                                                    View viewInflate3 = jv2Var2.m3855p().inflate(R.layout.item_payment_method, gridLayout2, r4);
                                                                                                    int i7 = R.id.methodDetail;
                                                                                                    ?? r6 = (TextView) zx0.m9291g(viewInflate3, R.id.methodDetail);
                                                                                                    if (r6 != 0) {
                                                                                                        i7 = R.id.methodIcon;
                                                                                                        TextView textView9 = (TextView) zx0.m9291g(viewInflate3, R.id.methodIcon);
                                                                                                        if (textView9 != null) {
                                                                                                            TextView textView10 = (TextView) zx0.m9291g(viewInflate3, R.id.methodName);
                                                                                                            if (textView10 != null) {
                                                                                                                LinearLayout linearLayout5 = (LinearLayout) viewInflate3;
                                                                                                                textView10.setText(paymentMethod.getName());
                                                                                                                r6.setText(paymentMethod.getDetail());
                                                                                                                r6.setVisibility(!al2.m260O(paymentMethod.getDetail()) ? r4 : 8);
                                                                                                                String icon = paymentMethod.getIcon();
                                                                                                                if (al2.m260O(icon)) {
                                                                                                                    icon = "payments";
                                                                                                                }
                                                                                                                textView9.setText(icon);
                                                                                                                GradientDrawable gradientDrawable = new GradientDrawable();
                                                                                                                gradientDrawable.setCornerRadius(do0.m2312o(jv2Var2.m3841R(), 14));
                                                                                                                try {
                                                                                                                    color = Color.parseColor(al2.m275d0(paymentMethod.getColor()).toString());
                                                                                                                } catch (Exception unused) {
                                                                                                                    color = jv2Var2.m3841R().getColor(R.color.accent_button);
                                                                                                                }
                                                                                                                gradientDrawable.setColor(color);
                                                                                                                textView9.setBackground(gradientDrawable);
                                                                                                                final boolean r7 = (paymentMethod.getMinMonths() <= 0 || paymentPlan.getMonths() <= 0 || paymentPlan.getMonths() >= paymentMethod.getMinMonths()) ? 1 : r4;
                                                                                                                linearLayout5.setAlpha(r7 != 0 ? 1.0f : 0.4f);
                                                                                                                linearLayout5.setOnClickListener(new View.OnClickListener() { // from class: hv2
                                                                                                                    @Override // android.view.View.OnClickListener
                                                                                                                    public final void onClick(View view3) {
                                                                                                                        boolean z = r7;
                                                                                                                        PaymentMethod paymentMethod2 = paymentMethod;
                                                                                                                        if (z) {
                                                                                                                            dialogC0608mj2.dismiss();
                                                                                                                            ks0 ks0VarM3852m2 = jv2Var2.m3852m();
                                                                                                                            MainActivity mainActivity2 = ks0VarM3852m2 instanceof MainActivity ? (MainActivity) ks0VarM3852m2 : null;
                                                                                                                            if (mainActivity2 != null) {
                                                                                                                                mainActivity2.m1484q(payments.buildMessage(paymentPlan, paymentMethod2));
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        Toast.makeText(contextM3841R, paymentMethod2.getName() + " needs a plan of at least " + paymentMethod2.getMinMonths() + " months", 0).show();
                                                                                                                    }
                                                                                                                });
                                                                                                                GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams(GridLayout.spec(Integer.MIN_VALUE), GridLayout.spec(Integer.MIN_VALUE, 1.0f));
                                                                                                                layoutParams.width = r4;
                                                                                                                layoutParams.setMargins(do0.m2312o(jv2Var2.m3841R(), 6), do0.m2312o(jv2Var2.m3841R(), 6), do0.m2312o(jv2Var2.m3841R(), 6), do0.m2312o(jv2Var2.m3841R(), 6));
                                                                                                                gridLayout2.addView(linearLayout5, layoutParams);
                                                                                                                r4 = 0;
                                                                                                            } else {
                                                                                                                i7 = R.id.methodName;
                                                                                                            }
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                    C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate3.getResources().getResourceName(i7)));
                                                                                                }
                                                                                                dialogC0608mj2.setContentView(nestedScrollView);
                                                                                                Object parent = nestedScrollView.getParent();
                                                                                                View view3 = parent instanceof View ? (View) parent : null;
                                                                                                if (view3 != null) {
                                                                                                    view3.setBackgroundColor(0);
                                                                                                }
                                                                                                if (dialogC0608mj2.f7830m == null) {
                                                                                                    dialogC0608mj2.m5352g();
                                                                                                }
                                                                                                dialogC0608mj2.f7830m.m1551K(3);
                                                                                                if (dialogC0608mj2.f7830m == null) {
                                                                                                    dialogC0608mj2.m5352g();
                                                                                                }
                                                                                                dialogC0608mj2.f7830m.f2010K = true;
                                                                                                dialogC0608mj2.setOnDismissListener(new DialogInterfaceOnDismissListenerC0635n9(2, jv2Var2, dialogC0608mj2));
                                                                                                jv2Var2.f6422f0 = dialogC0608mj2;
                                                                                                dialogC0608mj2.show();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i6)));
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                    }
                                                                });
                                                                final int i4 = 2;
                                                                textView.setOnClickListener(new View.OnClickListener(this) { // from class: gv2

                                                                    /* JADX INFO: renamed from: b */
                                                                    public final /* synthetic */ jv2 f4707b;

                                                                    {
                                                                        this.f4707b = this;
                                                                    }

                                                                    /* JADX WARN: Multi-variable type inference failed */
                                                                    /* JADX WARN: Type inference failed for: r2v11 */
                                                                    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
                                                                    /* JADX WARN: Type inference failed for: r2v25 */
                                                                    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.LayoutInflater] */
                                                                    /* JADX WARN: Type inference failed for: r4v3 */
                                                                    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
                                                                    /* JADX WARN: Type inference failed for: r4v7 */
                                                                    /* JADX WARN: Type inference failed for: r6v11 */
                                                                    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.View, android.widget.TextView] */
                                                                    /* JADX WARN: Type inference failed for: r6v7 */
                                                                    /* JADX WARN: Type inference failed for: r6v8, types: [boolean] */
                                                                    @Override // android.view.View.OnClickListener
                                                                    public final void onClick(View view2) {
                                                                        int color;
                                                                        int i5 = i4;
                                                                        jv2 jv2Var = this.f4707b;
                                                                        switch (i5) {
                                                                            case 0:
                                                                                jv2Var.m3857r().m681N();
                                                                                break;
                                                                            case 1:
                                                                                jv2Var.m4595X(true);
                                                                                break;
                                                                            case 2:
                                                                                ks0 ks0VarM3852m = jv2Var.m3852m();
                                                                                MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                                                                                if (mainActivity != null) {
                                                                                    int i6 = MainActivity.f1823M;
                                                                                    mainActivity.m1484q(null);
                                                                                }
                                                                                break;
                                                                            default:
                                                                                final jv2 jv2Var2 = this.f4707b;
                                                                                final Payments payments = jv2Var2.f6425i0;
                                                                                final PaymentPlan paymentPlan = jv2Var2.f6424h0;
                                                                                if (payments != null && paymentPlan != null) {
                                                                                    final Context contextM3841R = jv2Var2.m3841R();
                                                                                    DialogC0608mj dialogC0608mj = jv2Var2.f6422f0;
                                                                                    if (dialogC0608mj != null) {
                                                                                        dialogC0608mj.dismiss();
                                                                                    }
                                                                                    TypedValue typedValue = new TypedValue();
                                                                                    final DialogC0608mj dialogC0608mj2 = new DialogC0608mj(contextM3841R, contextM3841R.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog);
                                                                                    dialogC0608mj2.f7834q = true;
                                                                                    dialogC0608mj2.f7835r = true;
                                                                                    dialogC0608mj2.f7840w = new C0534kj(dialogC0608mj2);
                                                                                    dialogC0608mj2.m7219e().mo3981e(1);
                                                                                    TypedArray typedArrayObtainStyledAttributes = dialogC0608mj2.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
                                                                                    ?? r4 = 0;
                                                                                    dialogC0608mj2.f7838u = typedArrayObtainStyledAttributes.getBoolean(0, false);
                                                                                    typedArrayObtainStyledAttributes.recycle();
                                                                                    TypedArray typedArrayObtainStyledAttributes2 = dialogC0608mj2.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
                                                                                    dialogC0608mj2.f7838u = typedArrayObtainStyledAttributes2.getBoolean(0, false);
                                                                                    typedArrayObtainStyledAttributes2.recycle();
                                                                                    View viewInflate2 = jv2Var2.m3855p().inflate(R.layout.dialog_payment_methods, (ViewGroup) null, false);
                                                                                    int i7 = R.id.btnSheetClose;
                                                                                    TextView textView7 = (TextView) zx0.m9291g(viewInflate2, R.id.btnSheetClose);
                                                                                    if (textView7 != null) {
                                                                                        i7 = R.id.methodsGrid;
                                                                                        GridLayout gridLayout2 = (GridLayout) zx0.m9291g(viewInflate2, R.id.methodsGrid);
                                                                                        if (gridLayout2 != null) {
                                                                                            i7 = R.id.sheetSubtitle;
                                                                                            TextView textView8 = (TextView) zx0.m9291g(viewInflate2, R.id.sheetSubtitle);
                                                                                            if (textView8 != null) {
                                                                                                NestedScrollView nestedScrollView = (NestedScrollView) viewInflate2;
                                                                                                textView8.setText(li2.m5069j("You selected: ", paymentPlan.getName(), " (", payments.price(paymentPlan), ")"));
                                                                                                textView7.setOnClickListener(new ViewOnClickListenerC1061yi(dialogC0608mj2, 6));
                                                                                                for (final PaymentMethod paymentMethod : payments.sortedMethods()) {
                                                                                                    View viewInflate3 = jv2Var2.m3855p().inflate(R.layout.item_payment_method, gridLayout2, r4);
                                                                                                    int i8 = R.id.methodDetail;
                                                                                                    ?? r6 = (TextView) zx0.m9291g(viewInflate3, R.id.methodDetail);
                                                                                                    if (r6 != 0) {
                                                                                                        i8 = R.id.methodIcon;
                                                                                                        TextView textView9 = (TextView) zx0.m9291g(viewInflate3, R.id.methodIcon);
                                                                                                        if (textView9 != null) {
                                                                                                            TextView textView10 = (TextView) zx0.m9291g(viewInflate3, R.id.methodName);
                                                                                                            if (textView10 != null) {
                                                                                                                LinearLayout linearLayout5 = (LinearLayout) viewInflate3;
                                                                                                                textView10.setText(paymentMethod.getName());
                                                                                                                r6.setText(paymentMethod.getDetail());
                                                                                                                r6.setVisibility(!al2.m260O(paymentMethod.getDetail()) ? r4 : 8);
                                                                                                                String icon = paymentMethod.getIcon();
                                                                                                                if (al2.m260O(icon)) {
                                                                                                                    icon = "payments";
                                                                                                                }
                                                                                                                textView9.setText(icon);
                                                                                                                GradientDrawable gradientDrawable = new GradientDrawable();
                                                                                                                gradientDrawable.setCornerRadius(do0.m2312o(jv2Var2.m3841R(), 14));
                                                                                                                try {
                                                                                                                    color = Color.parseColor(al2.m275d0(paymentMethod.getColor()).toString());
                                                                                                                } catch (Exception unused) {
                                                                                                                    color = jv2Var2.m3841R().getColor(R.color.accent_button);
                                                                                                                }
                                                                                                                gradientDrawable.setColor(color);
                                                                                                                textView9.setBackground(gradientDrawable);
                                                                                                                final boolean r7 = (paymentMethod.getMinMonths() <= 0 || paymentPlan.getMonths() <= 0 || paymentPlan.getMonths() >= paymentMethod.getMinMonths()) ? 1 : r4;
                                                                                                                linearLayout5.setAlpha(r7 != 0 ? 1.0f : 0.4f);
                                                                                                                linearLayout5.setOnClickListener(new View.OnClickListener() { // from class: hv2
                                                                                                                    @Override // android.view.View.OnClickListener
                                                                                                                    public final void onClick(View view3) {
                                                                                                                        boolean z = r7;
                                                                                                                        PaymentMethod paymentMethod2 = paymentMethod;
                                                                                                                        if (z) {
                                                                                                                            dialogC0608mj2.dismiss();
                                                                                                                            ks0 ks0VarM3852m2 = jv2Var2.m3852m();
                                                                                                                            MainActivity mainActivity2 = ks0VarM3852m2 instanceof MainActivity ? (MainActivity) ks0VarM3852m2 : null;
                                                                                                                            if (mainActivity2 != null) {
                                                                                                                                mainActivity2.m1484q(payments.buildMessage(paymentPlan, paymentMethod2));
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        Toast.makeText(contextM3841R, paymentMethod2.getName() + " needs a plan of at least " + paymentMethod2.getMinMonths() + " months", 0).show();
                                                                                                                    }
                                                                                                                });
                                                                                                                GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams(GridLayout.spec(Integer.MIN_VALUE), GridLayout.spec(Integer.MIN_VALUE, 1.0f));
                                                                                                                layoutParams.width = r4;
                                                                                                                layoutParams.setMargins(do0.m2312o(jv2Var2.m3841R(), 6), do0.m2312o(jv2Var2.m3841R(), 6), do0.m2312o(jv2Var2.m3841R(), 6), do0.m2312o(jv2Var2.m3841R(), 6));
                                                                                                                gridLayout2.addView(linearLayout5, layoutParams);
                                                                                                                r4 = 0;
                                                                                                            } else {
                                                                                                                i8 = R.id.methodName;
                                                                                                            }
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                    C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate3.getResources().getResourceName(i8)));
                                                                                                }
                                                                                                dialogC0608mj2.setContentView(nestedScrollView);
                                                                                                Object parent = nestedScrollView.getParent();
                                                                                                View view3 = parent instanceof View ? (View) parent : null;
                                                                                                if (view3 != null) {
                                                                                                    view3.setBackgroundColor(0);
                                                                                                }
                                                                                                if (dialogC0608mj2.f7830m == null) {
                                                                                                    dialogC0608mj2.m5352g();
                                                                                                }
                                                                                                dialogC0608mj2.f7830m.m1551K(3);
                                                                                                if (dialogC0608mj2.f7830m == null) {
                                                                                                    dialogC0608mj2.m5352g();
                                                                                                }
                                                                                                dialogC0608mj2.f7830m.f2010K = true;
                                                                                                dialogC0608mj2.setOnDismissListener(new DialogInterfaceOnDismissListenerC0635n9(2, jv2Var2, dialogC0608mj2));
                                                                                                jv2Var2.f6422f0 = dialogC0608mj2;
                                                                                                dialogC0608mj2.show();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i7)));
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                    }
                                                                });
                                                                final int i5 = 3;
                                                                materialButton.setOnClickListener(new View.OnClickListener(this) { // from class: gv2

                                                                    /* JADX INFO: renamed from: b */
                                                                    public final /* synthetic */ jv2 f4707b;

                                                                    {
                                                                        this.f4707b = this;
                                                                    }

                                                                    /* JADX WARN: Multi-variable type inference failed */
                                                                    /* JADX WARN: Type inference failed for: r2v11 */
                                                                    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
                                                                    /* JADX WARN: Type inference failed for: r2v25 */
                                                                    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.LayoutInflater] */
                                                                    /* JADX WARN: Type inference failed for: r4v3 */
                                                                    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
                                                                    /* JADX WARN: Type inference failed for: r4v7 */
                                                                    /* JADX WARN: Type inference failed for: r6v11 */
                                                                    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.View, android.widget.TextView] */
                                                                    /* JADX WARN: Type inference failed for: r6v7 */
                                                                    /* JADX WARN: Type inference failed for: r6v8, types: [boolean] */
                                                                    @Override // android.view.View.OnClickListener
                                                                    public final void onClick(View view2) {
                                                                        int color;
                                                                        int i6 = i5;
                                                                        jv2 jv2Var = this.f4707b;
                                                                        switch (i6) {
                                                                            case 0:
                                                                                jv2Var.m3857r().m681N();
                                                                                break;
                                                                            case 1:
                                                                                jv2Var.m4595X(true);
                                                                                break;
                                                                            case 2:
                                                                                ks0 ks0VarM3852m = jv2Var.m3852m();
                                                                                MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                                                                                if (mainActivity != null) {
                                                                                    int i7 = MainActivity.f1823M;
                                                                                    mainActivity.m1484q(null);
                                                                                }
                                                                                break;
                                                                            default:
                                                                                final jv2 jv2Var2 = this.f4707b;
                                                                                final Payments payments = jv2Var2.f6425i0;
                                                                                final PaymentPlan paymentPlan = jv2Var2.f6424h0;
                                                                                if (payments != null && paymentPlan != null) {
                                                                                    final Context contextM3841R = jv2Var2.m3841R();
                                                                                    DialogC0608mj dialogC0608mj = jv2Var2.f6422f0;
                                                                                    if (dialogC0608mj != null) {
                                                                                        dialogC0608mj.dismiss();
                                                                                    }
                                                                                    TypedValue typedValue = new TypedValue();
                                                                                    final DialogC0608mj dialogC0608mj2 = new DialogC0608mj(contextM3841R, contextM3841R.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog);
                                                                                    dialogC0608mj2.f7834q = true;
                                                                                    dialogC0608mj2.f7835r = true;
                                                                                    dialogC0608mj2.f7840w = new C0534kj(dialogC0608mj2);
                                                                                    dialogC0608mj2.m7219e().mo3981e(1);
                                                                                    TypedArray typedArrayObtainStyledAttributes = dialogC0608mj2.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
                                                                                    ?? r4 = 0;
                                                                                    dialogC0608mj2.f7838u = typedArrayObtainStyledAttributes.getBoolean(0, false);
                                                                                    typedArrayObtainStyledAttributes.recycle();
                                                                                    TypedArray typedArrayObtainStyledAttributes2 = dialogC0608mj2.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
                                                                                    dialogC0608mj2.f7838u = typedArrayObtainStyledAttributes2.getBoolean(0, false);
                                                                                    typedArrayObtainStyledAttributes2.recycle();
                                                                                    View viewInflate2 = jv2Var2.m3855p().inflate(R.layout.dialog_payment_methods, (ViewGroup) null, false);
                                                                                    int i8 = R.id.btnSheetClose;
                                                                                    TextView textView7 = (TextView) zx0.m9291g(viewInflate2, R.id.btnSheetClose);
                                                                                    if (textView7 != null) {
                                                                                        i8 = R.id.methodsGrid;
                                                                                        GridLayout gridLayout2 = (GridLayout) zx0.m9291g(viewInflate2, R.id.methodsGrid);
                                                                                        if (gridLayout2 != null) {
                                                                                            i8 = R.id.sheetSubtitle;
                                                                                            TextView textView8 = (TextView) zx0.m9291g(viewInflate2, R.id.sheetSubtitle);
                                                                                            if (textView8 != null) {
                                                                                                NestedScrollView nestedScrollView = (NestedScrollView) viewInflate2;
                                                                                                textView8.setText(li2.m5069j("You selected: ", paymentPlan.getName(), " (", payments.price(paymentPlan), ")"));
                                                                                                textView7.setOnClickListener(new ViewOnClickListenerC1061yi(dialogC0608mj2, 6));
                                                                                                for (final PaymentMethod paymentMethod : payments.sortedMethods()) {
                                                                                                    View viewInflate3 = jv2Var2.m3855p().inflate(R.layout.item_payment_method, gridLayout2, r4);
                                                                                                    int i9 = R.id.methodDetail;
                                                                                                    ?? r6 = (TextView) zx0.m9291g(viewInflate3, R.id.methodDetail);
                                                                                                    if (r6 != 0) {
                                                                                                        i9 = R.id.methodIcon;
                                                                                                        TextView textView9 = (TextView) zx0.m9291g(viewInflate3, R.id.methodIcon);
                                                                                                        if (textView9 != null) {
                                                                                                            TextView textView10 = (TextView) zx0.m9291g(viewInflate3, R.id.methodName);
                                                                                                            if (textView10 != null) {
                                                                                                                LinearLayout linearLayout5 = (LinearLayout) viewInflate3;
                                                                                                                textView10.setText(paymentMethod.getName());
                                                                                                                r6.setText(paymentMethod.getDetail());
                                                                                                                r6.setVisibility(!al2.m260O(paymentMethod.getDetail()) ? r4 : 8);
                                                                                                                String icon = paymentMethod.getIcon();
                                                                                                                if (al2.m260O(icon)) {
                                                                                                                    icon = "payments";
                                                                                                                }
                                                                                                                textView9.setText(icon);
                                                                                                                GradientDrawable gradientDrawable = new GradientDrawable();
                                                                                                                gradientDrawable.setCornerRadius(do0.m2312o(jv2Var2.m3841R(), 14));
                                                                                                                try {
                                                                                                                    color = Color.parseColor(al2.m275d0(paymentMethod.getColor()).toString());
                                                                                                                } catch (Exception unused) {
                                                                                                                    color = jv2Var2.m3841R().getColor(R.color.accent_button);
                                                                                                                }
                                                                                                                gradientDrawable.setColor(color);
                                                                                                                textView9.setBackground(gradientDrawable);
                                                                                                                final boolean r7 = (paymentMethod.getMinMonths() <= 0 || paymentPlan.getMonths() <= 0 || paymentPlan.getMonths() >= paymentMethod.getMinMonths()) ? 1 : r4;
                                                                                                                linearLayout5.setAlpha(r7 != 0 ? 1.0f : 0.4f);
                                                                                                                linearLayout5.setOnClickListener(new View.OnClickListener() { // from class: hv2
                                                                                                                    @Override // android.view.View.OnClickListener
                                                                                                                    public final void onClick(View view3) {
                                                                                                                        boolean z = r7;
                                                                                                                        PaymentMethod paymentMethod2 = paymentMethod;
                                                                                                                        if (z) {
                                                                                                                            dialogC0608mj2.dismiss();
                                                                                                                            ks0 ks0VarM3852m2 = jv2Var2.m3852m();
                                                                                                                            MainActivity mainActivity2 = ks0VarM3852m2 instanceof MainActivity ? (MainActivity) ks0VarM3852m2 : null;
                                                                                                                            if (mainActivity2 != null) {
                                                                                                                                mainActivity2.m1484q(payments.buildMessage(paymentPlan, paymentMethod2));
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        Toast.makeText(contextM3841R, paymentMethod2.getName() + " needs a plan of at least " + paymentMethod2.getMinMonths() + " months", 0).show();
                                                                                                                    }
                                                                                                                });
                                                                                                                GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams(GridLayout.spec(Integer.MIN_VALUE), GridLayout.spec(Integer.MIN_VALUE, 1.0f));
                                                                                                                layoutParams.width = r4;
                                                                                                                layoutParams.setMargins(do0.m2312o(jv2Var2.m3841R(), 6), do0.m2312o(jv2Var2.m3841R(), 6), do0.m2312o(jv2Var2.m3841R(), 6), do0.m2312o(jv2Var2.m3841R(), 6));
                                                                                                                gridLayout2.addView(linearLayout5, layoutParams);
                                                                                                                r4 = 0;
                                                                                                            } else {
                                                                                                                i9 = R.id.methodName;
                                                                                                            }
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                    C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate3.getResources().getResourceName(i9)));
                                                                                                }
                                                                                                dialogC0608mj2.setContentView(nestedScrollView);
                                                                                                Object parent = nestedScrollView.getParent();
                                                                                                View view3 = parent instanceof View ? (View) parent : null;
                                                                                                if (view3 != null) {
                                                                                                    view3.setBackgroundColor(0);
                                                                                                }
                                                                                                if (dialogC0608mj2.f7830m == null) {
                                                                                                    dialogC0608mj2.m5352g();
                                                                                                }
                                                                                                dialogC0608mj2.f7830m.m1551K(3);
                                                                                                if (dialogC0608mj2.f7830m == null) {
                                                                                                    dialogC0608mj2.m5352g();
                                                                                                }
                                                                                                dialogC0608mj2.f7830m.f2010K = true;
                                                                                                dialogC0608mj2.setOnDismissListener(new DialogInterfaceOnDismissListenerC0635n9(2, jv2Var2, dialogC0608mj2));
                                                                                                jv2Var2.f6422f0 = dialogC0608mj2;
                                                                                                dialogC0608mj2.show();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i8)));
                                                                                    break;
                                                                                }
                                                                                break;
                                                                        }
                                                                    }
                                                                });
                                                                Context contextM3841R = m3841R();
                                                                ThreadLocal threadLocal = z82.f15309a;
                                                                Typeface typefaceM9085a = contextM3841R.isRestricted() ? null : z82.m9085a(contextM3841R, R.font.material_icons, new TypedValue(), 0, null, false, false);
                                                                z10 z10Var2 = this.f6421e0;
                                                                z10Var2.getClass();
                                                                ((GridLayout) z10Var2.f15206e).removeAllViews();
                                                                for (wv1 wv1Var : this.f6426j0) {
                                                                    String str = (String) wv1Var.f14111a;
                                                                    String str2 = (String) wv1Var.f14112b;
                                                                    LinearLayout linearLayout5 = new LinearLayout(contextM3841R);
                                                                    linearLayout5.setOrientation(0);
                                                                    linearLayout5.setGravity(16);
                                                                    linearLayout5.setBackgroundResource(R.drawable.bg_card);
                                                                    linearLayout5.setPadding(do0.m2312o(m3841R(), 12), do0.m2312o(m3841R(), 12), do0.m2312o(m3841R(), 12), do0.m2312o(m3841R(), 12));
                                                                    TextView textView7 = new TextView(contextM3841R);
                                                                    textView7.setText(str);
                                                                    textView7.setTypeface(typefaceM9085a);
                                                                    textView7.setIncludeFontPadding(false);
                                                                    textView7.setTextSize(20.0f);
                                                                    textView7.setTextColor(contextM3841R.getColor(R.color.accent_text));
                                                                    linearLayout5.addView(textView7);
                                                                    TextView textView8 = new TextView(contextM3841R);
                                                                    textView8.setText(str2);
                                                                    textView8.setTextSize(13.0f);
                                                                    textView8.setMaxLines(2);
                                                                    textView8.setTextColor(contextM3841R.getColor(R.color.text_color));
                                                                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                                                                    layoutParams.setMarginStart(do0.m2312o(m3841R(), 10));
                                                                    textView8.setLayoutParams(layoutParams);
                                                                    linearLayout5.addView(textView8);
                                                                    GridLayout.LayoutParams layoutParams2 = new GridLayout.LayoutParams(GridLayout.spec(Integer.MIN_VALUE), GridLayout.spec(Integer.MIN_VALUE, 1.0f));
                                                                    layoutParams2.width = 0;
                                                                    layoutParams2.setMargins(do0.m2312o(m3841R(), 4), do0.m2312o(m3841R(), 4), do0.m2312o(m3841R(), 4), do0.m2312o(m3841R(), 4));
                                                                    z10 z10Var3 = this.f6421e0;
                                                                    z10Var3.getClass();
                                                                    ((GridLayout) z10Var3.f15206e).addView(linearLayout5, layoutParams2);
                                                                }
                                                                C0598m9.INSTANCE.getClass();
                                                                Payments payments = C0598m9.m5275g().getPayments();
                                                                if (payments.ready()) {
                                                                    m4596Y(payments);
                                                                    m4595X(false);
                                                                } else {
                                                                    m4595X(true);
                                                                }
                                                                LinearLayout linearLayout6 = (LinearLayout) z10Var.f15202a;
                                                                linearLayout6.getClass();
                                                                return linearLayout6;
                                                            }
                                                            i = R.id.tvSelectedPrice;
                                                        } else {
                                                            i = R.id.tvSelectedName;
                                                        }
                                                    } else {
                                                        view = null;
                                                        i = R.id.tvNote;
                                                    }
                                                } else {
                                                    view = null;
                                                }
                                            } else {
                                                view = null;
                                            }
                                        } else {
                                            view = null;
                                        }
                                    } else {
                                        view = null;
                                    }
                                } else {
                                    view = null;
                                }
                            } else {
                                view = null;
                            }
                        } else {
                            view = null;
                        }
                    } else {
                        view = null;
                    }
                } else {
                    view = null;
                }
            } else {
                view = null;
            }
        } else {
            view = null;
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return view;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: F */
    public final void mo986F() {
        DialogC0608mj dialogC0608mj = this.f6422f0;
        if (dialogC0608mj != null) {
            dialogC0608mj.dismiss();
        }
        this.f6422f0 = null;
        this.f6423g0.clear();
        this.f6421e0 = null;
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: W */
    public final void m4594W(Payments payments) {
        z10 z10Var = this.f6421e0;
        if (z10Var == null) {
            return;
        }
        PaymentPlan paymentPlan = this.f6424h0;
        Iterator it = this.f6423g0.iterator();
        it.getClass();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            next.getClass();
            iv2 iv2Var = (iv2) next;
            te0 te0Var = iv2Var.f5833b;
            if (paymentPlan != null && iv2Var.f5832a == paymentPlan) {
                i = 1;
            }
            ((LinearLayout) te0Var.f12359b).setBackgroundResource(i != 0 ? R.drawable.bg_plan_selected : R.drawable.bg_plan);
            ((TextView) te0Var.f12360c).setText(i != 0 ? "radio_button_checked" : "radio_button_unchecked");
        }
        ((LinearLayout) z10Var.f15203b).setVisibility(paymentPlan == null ? 8 : 0);
        if (paymentPlan != null) {
            ((TextView) z10Var.f15211j).setText(paymentPlan.getName());
            ((TextView) z10Var.f15212k).setText(payments.price(paymentPlan));
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m4595X(boolean z) {
        z10 z10Var = this.f6421e0;
        if (z10Var == null) {
            return;
        }
        if (z) {
            ((ProgressBar) z10Var.f15208g).setVisibility(0);
            ((ScrollView) z10Var.f15204c).setVisibility(8);
            ((LinearLayout) z10Var.f15203b).setVisibility(8);
            ((LinearLayout) z10Var.f15205d).setVisibility(8);
        }
        C0598m9 c0598m9 = C0598m9.INSTANCE;
        Context applicationContext = m3841R().getApplicationContext();
        applicationContext.getClass();
        C0782r c0782r = new C0782r(this, 17);
        c0598m9.getClass();
        int i = 1;
        C0331f c0331f = new C0331f(c0782r, i);
        if (C0598m9.m5276h()) {
            c0331f.invoke();
        } else {
            C0598m9.m5279k(applicationContext, new f11(i, c0331f, c0782r));
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m4596Y(Payments payments) {
        Object next;
        PaymentPlan paymentPlan;
        z10 z10Var = this.f6421e0;
        if (z10Var == null) {
            return;
        }
        TextView textView = (TextView) z10Var.f15210i;
        LinearLayout linearLayout = (LinearLayout) z10Var.f15207f;
        this.f6425i0 = payments;
        boolean z = false;
        ((ScrollView) z10Var.f15204c).setVisibility(0);
        int i = 8;
        ((LinearLayout) z10Var.f15205d).setVisibility(8);
        ((ProgressBar) z10Var.f15208g).setVisibility(8);
        List<PaymentPlan> listSortedPlans = payments.sortedPlans();
        Iterator<T> it = listSortedPlans.iterator();
        Object obj = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iM4593Z = m4593Z(payments, (PaymentPlan) next);
                do {
                    Object next2 = it.next();
                    int iM4593Z2 = m4593Z(payments, (PaymentPlan) next2);
                    if (iM4593Z < iM4593Z2) {
                        next = next2;
                        iM4593Z = iM4593Z2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        PaymentPlan paymentPlan2 = (PaymentPlan) next;
        if (paymentPlan2 == null || m4593Z(payments, paymentPlan2) <= 0) {
            paymentPlan2 = null;
        }
        for (Object obj2 : listSortedPlans) {
            PaymentPlan paymentPlan3 = (PaymentPlan) obj2;
            String name = paymentPlan3.getName();
            PaymentPlan paymentPlan4 = this.f6424h0;
            if (mb1.m5298b(name, paymentPlan4 != null ? paymentPlan4.getName() : null) && (paymentPlan = this.f6424h0) != null && paymentPlan3.getMonths() == paymentPlan.getMonths()) {
                obj = obj2;
                break;
            }
        }
        PaymentPlan paymentPlan5 = (PaymentPlan) obj;
        if (paymentPlan5 == null) {
            paymentPlan5 = paymentPlan2 == null ? (PaymentPlan) AbstractC0617ms.m5427M(listSortedPlans) : paymentPlan2;
        }
        this.f6424h0 = paymentPlan5;
        linearLayout.removeAllViews();
        ArrayList arrayList = this.f6423g0;
        arrayList.clear();
        Iterator<PaymentPlan> it2 = listSortedPlans.iterator();
        while (it2.hasNext()) {
            PaymentPlan next3 = it2.next();
            View viewInflate = m3855p().inflate(R.layout.item_vip_plan, linearLayout, z);
            int i2 = R.id.planBadge;
            TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.planBadge);
            if (textView2 != null) {
                i2 = R.id.planCheck;
                TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.planCheck);
                if (textView3 != null) {
                    i2 = R.id.planName;
                    TextView textView4 = (TextView) zx0.m9291g(viewInflate, R.id.planName);
                    if (textView4 != null) {
                        i2 = R.id.planPrice;
                        TextView textView5 = (TextView) zx0.m9291g(viewInflate, R.id.planPrice);
                        if (textView5 != null) {
                            LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                            i2 = R.id.planSub;
                            TextView textView6 = (TextView) zx0.m9291g(viewInflate, R.id.planSub);
                            if (textView6 != null) {
                                te0 te0Var = new te0(linearLayout2, textView2, textView3, textView4, textView5, textView6);
                                textView4.setText(next3.getName());
                                textView5.setText(payments.price(next3));
                                int iM4593Z3 = m4593Z(payments, next3);
                                textView2.setVisibility(iM4593Z3 > 0 ? 0 : i);
                                if (iM4593Z3 > 0) {
                                    textView2.setText(li2.m5066g(next3 == paymentPlan2 ? "BEST VALUE  •  SAVE " : "SAVE ", iM4593Z3, "%"));
                                }
                                textView6.setVisibility(next3.getMonths() > 1 ? 0 : i);
                                if (next3.getMonths() > 1) {
                                    textView6.setText(payments.getCurrency() + Payments.Companion.formatNumber(Math.round((next3.getPrice() / ((double) next3.getMonths())) * 100.0d) / 100.0d) + " / month");
                                }
                                linearLayout2.setOnClickListener(new ViewOnClickListenerC0576lo(8, this, next3));
                                arrayList.add(new iv2(next3, te0Var));
                                linearLayout.addView(linearLayout2);
                                i = 8;
                                paymentPlan2 = paymentPlan2;
                                z = false;
                            }
                        }
                    }
                }
            }
            C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
            return;
        }
        int i3 = i;
        m4594W(payments);
        textView.setVisibility(!al2.m260O(payments.getNote()) ? 0 : i3);
        if (al2.m260O(payments.getNote())) {
            return;
        }
        ho3.m3810n(textView, payments.getNote());
    }
}
