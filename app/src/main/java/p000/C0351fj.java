package p000;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: renamed from: fj */
/* JADX INFO: loaded from: classes.dex */
public final class C0351fj implements k03, kt1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3999a;

    /* JADX INFO: renamed from: b */
    public boolean f4000b;

    /* JADX INFO: renamed from: c */
    public final Object f4001c;

    public C0351fj() {
        this.f3999a = 2;
        this.f4001c = new Handler(Looper.getMainLooper(), new C0106ch(1));
    }

    /* JADX INFO: renamed from: a */
    public boolean m3086a() {
        return this.f4000b;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    @Override // p000.k03
    /* JADX INFO: renamed from: b */
    public y23 mo163b(View view, y23 y23Var, jv1 jv1Var) {
        boolean z;
        v23 v23Var = y23Var.f14701a;
        a61 a61VarMo5527h = v23Var.mo5527h(519);
        a61 a61VarMo5527h2 = v23Var.mo5527h(32);
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f4001c;
        boolean z2 = bottomSheetBehavior.f2054p;
        int i = a61VarMo5527h.f77b;
        int i2 = a61VarMo5527h.f78c;
        int i3 = a61VarMo5527h.f76a;
        bottomSheetBehavior.f2062x = i;
        boolean z3 = true;
        boolean z4 = view.getLayoutDirection() == 1;
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (z2) {
            int iM8717a = y23Var.m8717a();
            bottomSheetBehavior.f2061w = iM8717a;
            paddingBottom = iM8717a + jv1Var.f6420d;
        }
        if (bottomSheetBehavior.f2055q) {
            paddingLeft = (z4 ? jv1Var.f6419c : jv1Var.f6417a) + i3;
        }
        if (bottomSheetBehavior.f2056r) {
            paddingRight = (z4 ? jv1Var.f6417a : jv1Var.f6419c) + i2;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (!bottomSheetBehavior.f2058t || marginLayoutParams.leftMargin == i3) {
            z = false;
        } else {
            marginLayoutParams.leftMargin = i3;
            z = true;
        }
        if (bottomSheetBehavior.f2059u && marginLayoutParams.rightMargin != i2) {
            marginLayoutParams.rightMargin = i2;
            z = true;
        }
        if (bottomSheetBehavior.f2060v) {
            int i4 = marginLayoutParams.topMargin;
            int i5 = a61VarMo5527h.f77b;
            if (i4 != i5) {
                marginLayoutParams.topMargin = i5;
            } else {
                z3 = z;
            }
        } else {
            z3 = z;
        }
        if (z3) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z5 = this.f4000b;
        if (z5) {
            bottomSheetBehavior.f2052n = a61VarMo5527h2.f79d;
        }
        if (!z2 && !z5) {
            return y23Var;
        }
        bottomSheetBehavior.m1558R();
        return y23Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0036  */
    /* JADX INFO: renamed from: c */
    public boolean m3087c(CharSequence charSequence, int i) {
        char c = 0;
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            pt1.m6578l();
            return false;
        }
        if (((po2) this.f4001c) == null) {
            return m3086a();
        }
        c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            C0351fj c0351fj = yp2.f15076a;
            if (directionality == 0) {
                c = 1;
                continue;
            } else if (directionality != 1 && directionality != 2) {
                switch (directionality) {
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                    case 15:
                        c = 1;
                        continue;
                    case 16:
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        break;
                    default:
                        c = 2;
                        continue;
                }
            }
        }
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return m3086a();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m3088d(j82 j82Var, boolean z) {
        try {
            if (this.f4000b || z) {
                ((Handler) this.f4001c).obtainMessage(1, j82Var).sendToTarget();
            } else {
                this.f4000b = true;
                j82Var.mo3710e();
                this.f4000b = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p000.kt1
    /* JADX INFO: renamed from: l */
    public void mo3089l(Object obj) {
        this.f4000b = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((s82) this.f4001c).f11874a;
        signInHubActivity.setResult(signInHubActivity.f1880I, signInHubActivity.f1881J);
        signInHubActivity.finish();
    }

    public String toString() {
        switch (this.f3999a) {
            case 1:
                return ((s82) this.f4001c).toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0351fj(int i, Object obj, boolean z) {
        this.f3999a = i;
        this.f4001c = obj;
        this.f4000b = z;
    }

    public C0351fj(po2 po2Var, boolean z) {
        this.f3999a = 3;
        this.f3999a = 3;
        this.f4001c = po2Var;
        this.f4000b = z;
    }

    public C0351fj(n73 n73Var, s82 s82Var) {
        this.f3999a = 1;
        this.f4000b = false;
        this.f4001c = s82Var;
    }
}
