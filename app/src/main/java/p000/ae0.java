package p000;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.aadil.virtual.helper.MaxHeightScrollView;
import com.google.android.material.button.MaterialButton;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes.dex */
public class ae0 implements InterfaceC1076yx, InterfaceC0813ru, k03, fo1, InterfaceC0989wk, InterfaceC1026xk, InterfaceC1110zu, InterfaceC0773qr, nt0, InterfaceC1008x2, vy1, vm2, hf2 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ ae0 f201b = new ae0(2);

    /* JADX INFO: renamed from: c */
    public static final ae0 f202c = new ae0(3);

    /* JADX INFO: renamed from: d */
    public static final ae0 f203d = new ae0(4);

    /* JADX INFO: renamed from: e */
    public static final ae0 f204e = new ae0(6);

    /* JADX INFO: renamed from: f */
    public static final ae0 f205f = new ae0(7);

    /* JADX INFO: renamed from: m */
    public static final ae0 f206m = new ae0(8);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f207a;

    public ae0(SSLSession sSLSession) {
        this.f207a = 28;
        sSLSession.getCipherSuite();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            Certificate certificate = localCertificates[0];
        }
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            if (peerCertificates != null) {
                Certificate certificate2 = peerCertificates[0];
            }
        } catch (SSLPeerUnverifiedException e) {
            e71.f3367d.log(Level.FINE, "Peer cert not available for peerHost=" + sSLSession.getPeerHost(), (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m154d(MaterialButton materialButton, final C0829s9 c0829s9, final DialogInterfaceC0787r4 dialogInterfaceC0787r4, final boolean z, final tt0 tt0Var) {
        materialButton.setVisibility(c0829s9 != null ? 0 : 8);
        if (c0829s9 == null) {
            return;
        }
        materialButton.setText(c0829s9.f11875a);
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: r9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                if (z2) {
                    tt0Var.invoke();
                }
                if (z2) {
                    dialogInterfaceC0787r4.dismiss();
                }
                c0829s9.f11876b.invoke();
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static ByteArrayInputStream m155e(String str) {
        if (!str.startsWith("data:image")) {
            pt1.m6581o("Not a valid image data URL.");
            return null;
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            pt1.m6581o("Missing comma in data URL.");
            return null;
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        pt1.m6581o("Not a base64 image data URL.");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m156f(pe0 pe0Var, Editable editable, int i, int i2, boolean z) {
        int iMin;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int iMax = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z2) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z2) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z2 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i2, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z3) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                ut2[] ut2VarArr = (ut2[]) editable.getSpans(selectionStart, iMin, ut2.class);
                if (ut2VarArr != null && ut2VarArr.length > 0) {
                    for (ut2 ut2Var : ut2VarArr) {
                        int spanStart = editable.getSpanStart(ut2Var);
                        int spanEnd = editable.getSpanEnd(ut2Var);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    pe0Var.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    pe0Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static mp1 m157g(FileInputStream fileInputStream) throws C0623my {
        byte[] bArr;
        try {
            ez1 ez1VarM2869o = ez1.m2869o(fileInputStream);
            mp1 mp1Var = new mp1(false);
            az1[] az1VarArr = (az1[]) Arrays.copyOf(new az1[0], 0);
            mp1Var.m5406b();
            if (az1VarArr.length > 0) {
                az1 az1Var = az1VarArr[0];
                throw null;
            }
            Map mapM2871m = ez1VarM2869o.m2871m();
            mapM2871m.getClass();
            for (Map.Entry entry : mapM2871m.entrySet()) {
                String str = (String) entry.getKey();
                iz1 iz1Var = (iz1) entry.getValue();
                str.getClass();
                iz1Var.getClass();
                int iM4293C = iz1Var.m4293C();
                switch (iM4293C == 0 ? -1 : bz1.f1505a[li2.m5079t(iM4293C)]) {
                    case -1:
                        throw new C0623my("Value case is null.", null);
                    case 0:
                    default:
                        p41.m6402a();
                        return null;
                    case 1:
                        mp1Var.m5408d(new zy1(str), Boolean.valueOf(iz1Var.m4294t()));
                        break;
                    case 2:
                        mp1Var.m5408d(new zy1(str), Float.valueOf(iz1Var.m4297x()));
                        break;
                    case 3:
                        mp1Var.m5408d(new zy1(str), Double.valueOf(iz1Var.m4296w()));
                        break;
                    case 4:
                        mp1Var.m5408d(new zy1(str), Integer.valueOf(iz1Var.m4298y()));
                        break;
                    case 5:
                        mp1Var.m5408d(new zy1(str), Long.valueOf(iz1Var.m4299z()));
                        break;
                    case 6:
                        zy1 zy1Var = new zy1(str);
                        String strM4291A = iz1Var.m4291A();
                        strM4291A.getClass();
                        mp1Var.m5408d(zy1Var, strM4291A);
                        break;
                    case 7:
                        zy1 zy1Var2 = new zy1(str);
                        y61 y61VarM3586n = iz1Var.m4292B().m3586n();
                        y61VarM3586n.getClass();
                        mp1Var.m5408d(zy1Var2, AbstractC0617ms.m5445e0(y61VarM3586n));
                        break;
                    case 8:
                        zy1 zy1Var3 = new zy1(str);
                        C0022al c0022alM4295u = iz1Var.m4295u();
                        int size = c0022alM4295u.size();
                        if (size == 0) {
                            bArr = a71.f93b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            c0022alM4295u.mo246s(bArr2, size);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        mp1Var.m5408d(zy1Var3, bArr);
                        break;
                    case 9:
                        throw new C0623my("Value not set.", null);
                }
            }
            return new mp1(new LinkedHashMap(mp1Var.m5405a()), true);
        } catch (g81 e) {
            throw new C0623my("Unable to parse preferences proto.", e);
        }
    }

    /* JADX INFO: renamed from: j */
    public static DialogInterfaceC0787r4 m158j(Activity activity, String str, String str2, String str3, String str4, C0829s9 c0829s9, C0829s9 c0829s10, String str5, List list, ViewGroup viewGroup, tt0 tt0Var, int i) {
        String str6 = (i & 16) != 0 ? null : str4;
        C0829s9 c0829s11 = (i & 32) != 0 ? null : c0829s9;
        C0829s9 c0829s12 = (i & 64) != 0 ? null : c0829s10;
        boolean z = (i & 256) == 0;
        List list2 = (i & 512) != 0 ? hf0.f4949a : list;
        View view = (i & 1024) != 0 ? null : viewGroup;
        boolean z2 = (i & 2048) != 0;
        boolean z3 = (i & 4096) != 0;
        tt0 tt0Var2 = (i & 8192) != 0 ? null : tt0Var;
        activity.getClass();
        str2.getClass();
        str3.getClass();
        if (activity.isFinishing() || activity.isDestroyed()) {
            return null;
        }
        View viewInflate = activity.getLayoutInflater().inflate(R.layout.dialog_app, (ViewGroup) null, false);
        int i2 = R.id.btnClose;
        MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnClose);
        if (materialButton != null) {
            MaterialButton materialButton2 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnPrimary);
            if (materialButton2 != null) {
                MaterialButton materialButton3 = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnSecondary);
                if (materialButton3 != null) {
                    LinearLayout linearLayout = (LinearLayout) zx0.m9291g(viewInflate, R.id.choices);
                    if (linearLayout != null) {
                        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.ivIcon);
                        if (textView != null) {
                            boolean z4 = z;
                            TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.tvDetail);
                            if (textView2 != null) {
                                List<C0829s9> list3 = list2;
                                TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.tvMessage);
                                if (textView3 != null) {
                                    TextView textView4 = (TextView) zx0.m9291g(viewInflate, R.id.tvTitle);
                                    if (textView4 != null) {
                                        MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) viewInflate;
                                        C0829s9 c0829s13 = c0829s12;
                                        aj1 aj1Var = new aj1(activity);
                                        C0630n4 c0630n4 = (C0630n4) aj1Var.f12786c;
                                        c0630n4.f8197j = maxHeightScrollView;
                                        c0630n4.f8193f = z3;
                                        final DialogInterfaceC0787r4 dialogInterfaceC0787r4Mo232d = aj1Var.mo232d();
                                        Window window = dialogInterfaceC0787r4Mo232d.getWindow();
                                        if (window != null) {
                                            window.setBackgroundDrawable(new InsetDrawable((Drawable) new ColorDrawable(0), do0.m2312o(activity, 16)));
                                        }
                                        final t52 t52Var = new t52();
                                        if (tt0Var2 != null) {
                                            dialogInterfaceC0787r4Mo232d.setOnDismissListener(new DialogInterfaceOnDismissListenerC0635n9(0, t52Var, tt0Var2));
                                        }
                                        maxHeightScrollView.setMaxHeightFraction(0.92f);
                                        textView.setText(str);
                                        textView4.setText(str2);
                                        textView3.setText(str3);
                                        textView2.setVisibility((str6 == null || al2.m260O(str6)) ? 8 : 0);
                                        textView2.setText(str6);
                                        if (z4) {
                                            textView.setTextColor(activity.getColor(R.color.red));
                                            materialButton2.setBackgroundTintList(ColorStateList.valueOf(activity.getColor(R.color.red)));
                                            materialButton2.setTextColor(activity.getColor(R.color.white));
                                        }
                                        linearLayout.setVisibility((list3.isEmpty() && view == null) ? 8 : 0);
                                        if (view != null) {
                                            linearLayout.addView(view);
                                        }
                                        for (final C0829s9 c0829s14 : list3) {
                                            MaterialButton materialButton4 = new MaterialButton(activity, null, R.attr.materialButtonOutlinedStyle);
                                            materialButton4.setText(c0829s14.f11875a);
                                            materialButton4.setAllCaps(false);
                                            materialButton4.setMaxLines(1);
                                            materialButton4.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                            materialButton4.setTextColor(activity.getColor(R.color.text_color));
                                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                                            layoutParams.topMargin = do0.m2312o(activity, 8);
                                            materialButton4.setLayoutParams(layoutParams);
                                            materialButton4.setOnClickListener(new View.OnClickListener() { // from class: o9
                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view2) {
                                                    t52Var.f12256a = true;
                                                    dialogInterfaceC0787r4Mo232d.dismiss();
                                                    c0829s14.f11876b.invoke();
                                                }
                                            });
                                            linearLayout.addView(materialButton4);
                                        }
                                        final int i3 = 0;
                                        m154d(materialButton2, c0829s11, dialogInterfaceC0787r4Mo232d, z2, new tt0() { // from class: p9
                                            @Override // p000.tt0
                                            public final Object invoke() {
                                                int i4 = i3;
                                                fu2 fu2Var = fu2.f4218a;
                                                t52 t52Var2 = t52Var;
                                                switch (i4) {
                                                    case 0:
                                                        t52Var2.f12256a = true;
                                                        break;
                                                    default:
                                                        t52Var2.f12256a = true;
                                                        break;
                                                }
                                                return fu2Var;
                                            }
                                        });
                                        final int i4 = 1;
                                        m154d(materialButton3, c0829s13, dialogInterfaceC0787r4Mo232d, true, new tt0() { // from class: p9
                                            @Override // p000.tt0
                                            public final Object invoke() {
                                                int i5 = i4;
                                                fu2 fu2Var = fu2.f4218a;
                                                t52 t52Var2 = t52Var;
                                                switch (i5) {
                                                    case 0:
                                                        t52Var2.f12256a = true;
                                                        break;
                                                    default:
                                                        t52Var2.f12256a = true;
                                                        break;
                                                }
                                                return fu2Var;
                                            }
                                        });
                                        materialButton.setVisibility(str5.length() > 0 ? 0 : 8);
                                        materialButton.setText(str5);
                                        materialButton.setOnClickListener(new ViewOnClickListenerC0755q9(dialogInterfaceC0787r4Mo232d, 0));
                                        dialogInterfaceC0787r4Mo232d.show();
                                        return dialogInterfaceC0787r4Mo232d;
                                    }
                                    i2 = R.id.tvTitle;
                                } else {
                                    i2 = R.id.tvMessage;
                                }
                            } else {
                                i2 = R.id.tvDetail;
                            }
                        } else {
                            i2 = R.id.ivIcon;
                        }
                    } else {
                        i2 = R.id.choices;
                    }
                } else {
                    i2 = R.id.btnSecondary;
                }
            } else {
                i2 = R.id.btnPrimary;
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static void m159k(Object obj, em1 em1Var) {
        lw0 lw0VarM3901a;
        Map mapM5405a = ((mp1) obj).m5405a();
        cz1 cz1VarM2868n = ez1.m2868n();
        for (Map.Entry entry : mapM5405a.entrySet()) {
            zy1 zy1Var = (zy1) entry.getKey();
            Object value = entry.getValue();
            String str = zy1Var.f15782a;
            if (value instanceof Boolean) {
                hz1 hz1VarM4281D = iz1.m4281D();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                hz1VarM4281D.m3903c();
                iz1.m4287q((iz1) hz1VarM4281D.f5261b, zBooleanValue);
                lw0VarM3901a = hz1VarM4281D.m3901a();
            } else if (value instanceof Float) {
                hz1 hz1VarM4281D2 = iz1.m4281D();
                float fFloatValue = ((Number) value).floatValue();
                hz1VarM4281D2.m3903c();
                iz1.m4288r((iz1) hz1VarM4281D2.f5261b, fFloatValue);
                lw0VarM3901a = hz1VarM4281D2.m3901a();
            } else if (value instanceof Double) {
                hz1 hz1VarM4281D3 = iz1.m4281D();
                double dDoubleValue = ((Number) value).doubleValue();
                hz1VarM4281D3.m3903c();
                iz1.m4285o((iz1) hz1VarM4281D3.f5261b, dDoubleValue);
                lw0VarM3901a = hz1VarM4281D3.m3901a();
            } else if (value instanceof Integer) {
                hz1 hz1VarM4281D4 = iz1.m4281D();
                int iIntValue = ((Number) value).intValue();
                hz1VarM4281D4.m3903c();
                iz1.m4289s((iz1) hz1VarM4281D4.f5261b, iIntValue);
                lw0VarM3901a = hz1VarM4281D4.m3901a();
            } else if (value instanceof Long) {
                hz1 hz1VarM4281D5 = iz1.m4281D();
                long jLongValue = ((Number) value).longValue();
                hz1VarM4281D5.m3903c();
                iz1.m4282l((iz1) hz1VarM4281D5.f5261b, jLongValue);
                lw0VarM3901a = hz1VarM4281D5.m3901a();
            } else if (value instanceof String) {
                hz1 hz1VarM4281D6 = iz1.m4281D();
                hz1VarM4281D6.m3903c();
                iz1.m4283m((iz1) hz1VarM4281D6.f5261b, (String) value);
                lw0VarM3901a = hz1VarM4281D6.m3901a();
            } else if (value instanceof Set) {
                hz1 hz1VarM4281D7 = iz1.m4281D();
                fz1 fz1VarM3585o = gz1.m3585o();
                fz1VarM3585o.m3903c();
                gz1.m3583l((gz1) fz1VarM3585o.f5261b, (Set) value);
                hz1VarM4281D7.m3903c();
                iz1.m4284n((iz1) hz1VarM4281D7.f5261b, (gz1) fz1VarM3585o.m3901a());
                lw0VarM3901a = hz1VarM4281D7.m3901a();
            } else {
                if (!(value instanceof byte[])) {
                    C0933v1.m7860g("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                hz1 hz1VarM4281D8 = iz1.m4281D();
                byte[] bArr = (byte[]) value;
                C0022al c0022alM244q = C0022al.m244q(bArr, 0, bArr.length);
                hz1VarM4281D8.m3903c();
                iz1.m4286p((iz1) hz1VarM4281D8.f5261b, c0022alM244q);
                lw0VarM3901a = hz1VarM4281D8.m3901a();
            }
            cz1VarM2868n.getClass();
            str.getClass();
            cz1VarM2868n.m3903c();
            ez1.m2867l((ez1) cz1VarM2868n.f5261b).put(str, (iz1) lw0VarM3901a);
        }
        ez1 ez1Var = (ez1) cz1VarM2868n.m3901a();
        int iMo5193a = ez1Var.mo5193a(null);
        Logger logger = C0397gs.f4668f;
        if (iMo5193a > 4096) {
            iMo5193a = 4096;
        }
        C0397gs c0397gs = new C0397gs(em1Var, iMo5193a);
        ez1Var.mo5194b(c0397gs);
        if (c0397gs.f4673d > 0) {
            c0397gs.m3488k();
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m160l(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Iterator<String> it = sharedPreferences.getAll().keySet().iterator();
        while (it.hasNext()) {
            editorEdit.remove(it.next());
        }
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: m */
    public static final SharedPreferences m161m(Context context, String str) {
        return context.getSharedPreferences("com.google.firebase.auth.internal.browserSignInSessionStore." + str, 0);
    }

    @Override // p000.k03
    /* JADX INFO: renamed from: b */
    public y23 mo163b(View view, y23 y23Var, jv1 jv1Var) {
        jv1Var.f6420d = y23Var.m8717a() + jv1Var.f6420d;
        boolean z = view.getLayoutDirection() == 1;
        int iM8718b = y23Var.m8718b();
        int iM8719c = y23Var.m8719c();
        int i = jv1Var.f6417a + (z ? iM8719c : iM8718b);
        jv1Var.f6417a = i;
        int i2 = jv1Var.f6419c;
        if (!z) {
            iM8718b = iM8719c;
        }
        int i3 = i2 + iM8718b;
        jv1Var.f6419c = i3;
        view.setPaddingRelative(i, jv1Var.f6418b, i3, jv1Var.f6420d);
        return y23Var;
    }

    @Override // p000.InterfaceC0989wk, p000.InterfaceC1026xk
    /* JADX INFO: renamed from: c */
    public byte[] mo164c(byte[] bArr, int i, int i2) {
        switch (this.f207a) {
            case 12:
                return Arrays.copyOfRange(bArr, i, i2 + i);
            default:
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, i, bArr2, 0, i2);
                return bArr2;
        }
    }

    @Override // p000.vm2
    public Object get() {
        return new hk2();
    }

    @Override // p000.hf2
    /* JADX INFO: renamed from: h */
    public boolean mo165h(Object obj) {
        ((ue1) obj).getClass();
        return true;
    }

    @Override // p000.hf2
    /* JADX INFO: renamed from: i */
    public int mo166i(Object obj) {
        ((ue1) obj).getClass();
        return 5;
    }

    @Override // p000.InterfaceC0773qr
    public long millis() {
        return System.currentTimeMillis();
    }

    @Override // p000.InterfaceC0813ru
    /* JADX INFO: renamed from: q */
    public Object mo167q(C0865t7 c0865t7) {
        Object objMo5693g = c0865t7.mo5693g(new d22(InterfaceC0681oi.class, Executor.class));
        objMo5693g.getClass();
        return ye3.m8841i((Executor) objMo5693g);
    }

    @Override // p000.InterfaceC0047av
    /* JADX INFO: renamed from: r */
    public int mo168r(AbstractC0969w0 abstractC0969w0, int i, Object obj, int i2) {
        abstractC0969w0.mo731D(i);
        return 0;
    }

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        return new C0352fk(new vg3(10), 0);
    }

    @Override // p000.vy1
    public boolean test(Object obj) {
        return true;
    }

    public String toString() {
        switch (this.f207a) {
            case 23:
                return "EmptyAction";
            default:
                return super.toString();
        }
    }

    @Override // p000.InterfaceC1008x2
    public void run() {
    }

    @Override // p000.nt0
    /* JADX INFO: renamed from: a */
    public void mo162a(ks0 ks0Var) {
    }

    public /* synthetic */ ae0(int i) {
        this.f207a = i;
    }
}
