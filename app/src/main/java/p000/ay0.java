package p000;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.aadil.virtual.R;
import java.math.RoundingMode;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ay0 {

    /* JADX INFO: renamed from: b */
    public static final ii3 f1041b;

    /* JADX INFO: renamed from: c */
    public static final ii3 f1042c;

    /* JADX INFO: renamed from: a */
    public static final mg3 f1040a = new mg3(4, "io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED", false);

    /* JADX INFO: renamed from: d */
    public static final Object f1043d = new Object();

    /* JADX INFO: renamed from: e */
    public static final eh3 f1044e = new eh3(14);

    /* JADX INFO: renamed from: f */
    public static final xo3 f1045f = new xo3(ik3.class, ve3.class, new eh1(27));

    static {
        int i = 5;
        f1041b = new ii3("io.grpc.internal.GrpcAttributes.securityLevel", i);
        f1042c = new ii3("io.grpc.internal.GrpcAttributes.clientEagAttrs", i);
    }

    /* JADX INFO: renamed from: L */
    public static InterfaceC1113zx m745L(InterfaceC1039xx interfaceC1039xx, InterfaceC1113zx interfaceC1113zx) {
        interfaceC1113zx.getClass();
        return interfaceC1113zx == ef0.f3479a ? interfaceC1039xx : (InterfaceC1113zx) interfaceC1113zx.fold(interfaceC1039xx, new C0453ia(3));
    }

    /* JADX INFO: renamed from: P */
    public static o51 m746P(ks0 ks0Var, String str, String str2, String str3, String str4) {
        str3.getClass();
        View viewInflate = ks0Var.getLayoutInflater().inflate(R.layout.dialog_busy, (ViewGroup) null, false);
        int i = R.id.ivIcon;
        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.ivIcon);
        if (textView != null) {
            i = R.id.tvHint;
            TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.tvHint);
            if (textView2 != null) {
                i = R.id.tvName;
                TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.tvName);
                if (textView3 != null) {
                    i = R.id.tvTitle;
                    TextView textView4 = (TextView) zx0.m9291g(viewInflate, R.id.tvTitle);
                    if (textView4 != null) {
                        LinearLayout linearLayout = (LinearLayout) viewInflate;
                        if2 if2Var = new if2(linearLayout, textView, textView2, textView3, textView4, 11);
                        textView.setText(str);
                        textView4.setText(str2);
                        textView3.setText(str3);
                        textView2.setText(str4);
                        aj1 aj1Var = new aj1(ks0Var);
                        C0630n4 c0630n4 = (C0630n4) aj1Var.f12786c;
                        c0630n4.f8197j = linearLayout;
                        c0630n4.f8193f = false;
                        DialogInterfaceC0787r4 dialogInterfaceC0787r4Mo232d = aj1Var.mo232d();
                        dialogInterfaceC0787r4Mo232d.setCanceledOnTouchOutside(false);
                        Window window = dialogInterfaceC0787r4Mo232d.getWindow();
                        if (window != null) {
                            window.setBackgroundDrawable(new InsetDrawable((Drawable) new ColorDrawable(0), do0.m2312o(ks0Var, 16)));
                        }
                        if (!ks0Var.isFinishing() && !ks0Var.isDestroyed()) {
                            dialogInterfaceC0787r4Mo232d.show();
                        }
                        return new o51(ks0Var, dialogInterfaceC0787r4Mo232d, if2Var, 9);
                    }
                }
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    /* JADX INFO: renamed from: Q */
    public static void m747Q(View view, List list) {
        Context context = view.getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(R.drawable.bg_popup);
        context.getClass();
        int i = 6;
        linearLayout.setPadding(0, do0.m2312o(context, 6), 0, do0.m2312o(context, 6));
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
        PopupWindow popupWindow = new PopupWindow((View) linearLayout, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wv1 wv1Var = (wv1) it.next();
            String str = (String) wv1Var.f14111a;
            tt0 tt0Var = (tt0) wv1Var.f14112b;
            TextView textView = new TextView(context);
            textView.setText(str);
            textView.setTextSize(15.0f);
            textView.setMinWidth(do0.m2312o(context, 200));
            textView.setTextColor(context.getColor(R.color.text_color));
            textView.setPadding(do0.m2312o(context, 20), do0.m2312o(context, 13), do0.m2312o(context, 20), do0.m2312o(context, 13));
            textView.setBackgroundResource(typedValue.resourceId);
            textView.setOnClickListener(new ViewOnClickListenerC0576lo(i, popupWindow, tt0Var));
            linearLayout.addView(textView);
        }
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = linearLayout.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        View rootView = view.getRootView();
        int height = rootView.getHeight();
        try {
            WeakHashMap weakHashMap = fz2.f4305a;
            y23 y23VarM8986a = yy2.m8986a(view);
            a61 a61VarMo5527h = y23VarM8986a != null ? y23VarM8986a.f14701a.mo5527h(519) : null;
            if (a61VarMo5527h != null) {
                height -= a61VarMo5527h.f79d;
            }
        } catch (Throwable unused) {
        }
        int[] iArr2 = new int[2];
        rootView.getLocationOnScreen(iArr2);
        int height2 = (iArr2[1] + height) - (view.getHeight() + iArr[1]);
        if (height2 >= measuredHeight || iArr[1] - iArr2[1] <= height2) {
            popupWindow.showAsDropDown(view, -do0.m2312o(context, 8), 0, 8388613);
        } else {
            popupWindow.showAsDropDown(view, -do0.m2312o(context, 8), -(view.getHeight() + measuredHeight), 8388613);
        }
    }

    /* JADX INFO: renamed from: U */
    public static int m748U(int i, int i2) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i2 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i3 = i / i2;
        int i4 = i - (i2 * i3);
        if (i4 == 0) {
            return i3;
        }
        int i5 = ((i ^ i2) >> 31) | 1;
        switch (ej3.f3533a[roundingMode.ordinal()]) {
            case 1:
                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
            case 2:
                return i3;
            case 3:
                if (i5 >= 0) {
                    return i3;
                }
                break;
            case 4:
                break;
            case 5:
                if (i5 <= 0) {
                    return i3;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i4);
                int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i3;
                }
                if (iAbs2 <= 0) {
                    return i3;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i3 + i5;
    }

    /* JADX INFO: renamed from: V */
    public static String m749V() {
        Locale locale = Locale.getDefault();
        StringBuilder sb = new StringBuilder();
        String language = locale.getLanguage();
        if (language != null) {
            sb.append(language);
            String country = locale.getCountry();
            if (country != null) {
                sb.append('-');
                sb.append(country);
            }
        }
        Locale locale2 = Locale.US;
        if (!locale.equals(locale2)) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            String language2 = locale2.getLanguage();
            if (language2 != null) {
                sb.append(language2);
                String country2 = locale2.getCountry();
                if (country2 != null) {
                    sb.append('-');
                    sb.append(country2);
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public static void m750c(Object obj) {
        if (obj != null) {
            return;
        }
        C0933v1.m7865l("Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: h */
    public static void m751h(String str, String str2, Object obj) {
        if (Log.isLoggable(m756n(str), 3)) {
            String.format(str2, obj);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final long m752j(long j) {
        long j2 = (j << 1) + 1;
        fd0.f3891a.getClass();
        int i = gd0.f4446a;
        return j2;
    }

    /* JADX INFO: renamed from: k */
    public static void m753k(Exception exc, String str, String str2) {
        String strM756n = m756n(str);
        if (Log.isLoggable(strM756n, 6)) {
            Log.e(strM756n, str2, exc);
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m754l(InterfaceC1113zx interfaceC1113zx) {
        c91 c91Var = (c91) interfaceC1113zx.get(w11.f13681e);
        if (c91Var != null && !c91Var.isActive()) {
            throw c91Var.getCancellationException();
        }
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceC1039xx m755m(InterfaceC1039xx interfaceC1039xx, InterfaceC1076yx interfaceC1076yx) {
        interfaceC1076yx.getClass();
        if (mb1.m5298b(interfaceC1039xx.getKey(), interfaceC1076yx)) {
            return interfaceC1039xx;
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static String m756n(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return "TRuntime.".concat(str);
        }
        String strConcat = "TRuntime.".concat(str);
        return strConcat.length() > 23 ? strConcat.substring(0, 23) : strConcat;
    }

    /* JADX INFO: renamed from: x */
    public static final ta0 m757x(c91 c91Var, boolean z, g91 g91Var) {
        if (c91Var instanceof q91) {
            return ((q91) c91Var).m6687A(z, g91Var);
        }
        return c91Var.invokeOnCompletion(g91Var.mo2239q(), z, new f91(1, g91Var, g91.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 0));
    }

    /* JADX INFO: renamed from: y */
    public static InterfaceC1113zx m758y(InterfaceC1039xx interfaceC1039xx, InterfaceC1076yx interfaceC1076yx) {
        interfaceC1076yx.getClass();
        return mb1.m5298b(interfaceC1039xx.getKey(), interfaceC1076yx) ? ef0.f3479a : interfaceC1039xx;
    }

    /* JADX INFO: renamed from: A */
    public abstract boolean mo114A();

    /* JADX INFO: renamed from: B */
    public abstract ak2 mo759B(vp1 vp1Var);

    /* JADX INFO: renamed from: D */
    public abstract void mo761D(int i);

    /* JADX INFO: renamed from: E */
    public abstract void mo762E(View view, int i, int i2);

    /* JADX INFO: renamed from: F */
    public abstract void mo763F(View view, float f, float f2);

    /* JADX INFO: renamed from: T */
    public abstract boolean mo774T(View view, int i);

    /* JADX INFO: renamed from: d */
    public abstract int mo775d(View view, int i);

    /* JADX INFO: renamed from: e */
    public abstract int mo776e(View view, int i);

    /* JADX INFO: renamed from: o */
    public int mo778o(View view) {
        return 0;
    }

    /* JADX INFO: renamed from: p */
    public int mo779p() {
        return 0;
    }

    /* JADX INFO: renamed from: r */
    public void mo781r(fn1 fn1Var) {
        mo780q();
    }

    /* JADX INFO: renamed from: z */
    public abstract View mo115z(int i);

    /* JADX INFO: renamed from: G */
    public void mo764G() {
    }

    /* JADX INFO: renamed from: M */
    public void mo769M() {
    }

    /* JADX INFO: renamed from: f */
    public void mo777f() {
    }

    /* JADX INFO: renamed from: q */
    public void mo780q() {
    }

    /* JADX INFO: renamed from: H */
    public void mo765H(int i) {
    }

    /* JADX INFO: renamed from: J */
    public void mo767J(long j) {
    }

    /* JADX INFO: renamed from: K */
    public void mo768K(long j) {
    }

    /* JADX INFO: renamed from: N */
    public void mo770N(String str) {
    }

    /* JADX INFO: renamed from: R */
    public void mo772R(ak2 ak2Var) {
    }

    /* JADX INFO: renamed from: s */
    public void mo782s(int i) {
    }

    /* JADX INFO: renamed from: u */
    public void mo784u(fn1 fn1Var) {
    }

    /* JADX INFO: renamed from: v */
    public void mo785v(long j) {
    }

    /* JADX INFO: renamed from: w */
    public void mo786w(long j) {
    }

    /* JADX INFO: renamed from: C */
    public void mo760C(View view, int i) {
    }

    /* JADX INFO: renamed from: O */
    public void mo771O(String str, String str2) {
    }

    /* JADX INFO: renamed from: S */
    public void mo773S(C0490jc c0490jc, fn1 fn1Var) {
    }

    /* JADX INFO: renamed from: I */
    public void mo766I(int i, long j, long j2) {
    }

    /* JADX INFO: renamed from: t */
    public void mo783t(int i, long j, long j2) {
    }
}
