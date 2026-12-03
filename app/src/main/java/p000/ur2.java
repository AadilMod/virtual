package p000;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.aadil.virtual.R;
import com.google.android.material.button.MaterialButton;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ur2 implements fc3 {

    /* JADX INFO: renamed from: a */
    public final Object f12958a;

    /* JADX INFO: renamed from: b */
    public final Object f12959b;

    /* JADX INFO: renamed from: c */
    public final Object f12960c;

    /* JADX INFO: renamed from: d */
    public final Object f12961d;

    /* JADX INFO: renamed from: e */
    public final Object f12962e;

    /* JADX INFO: renamed from: f */
    public final Object f12963f;

    /* JADX INFO: renamed from: m */
    public final Object f12964m;

    public ur2(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f12961d = layoutParams;
        this.f12962e = new Rect();
        this.f12963f = new int[2];
        this.f12964m = new int[2];
        this.f12958a = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f12959b = viewInflate;
        this.f12960c = (TextView) viewInflate.findViewById(R.id.message);
        layoutParams.setTitle(ur2.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    /* JADX INFO: renamed from: a */
    public za3 m7793a() {
        return new za3((HashMap) this.f12958a, (HashMap) this.f12959b, (HashMap) this.f12960c, new cp3((HashMap) this.f12961d, (HashMap) this.f12962e, (HashMap) this.f12963f, (HashMap) this.f12964m));
    }

    /* JADX INFO: renamed from: b */
    public void m7794b(Class cls, eh3 eh3Var) {
        HashMap map = (HashMap) this.f12958a;
        if (map.containsKey(cls)) {
            pt1.m6581o(hl0.m3742g("KeyCreator for ", cls.toString(), " already added."));
        } else {
            map.put(cls, eh3Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m7795c(String str, lh3 lh3Var) {
        HashMap map = (HashMap) this.f12963f;
        if (map.containsKey(str)) {
            pt1.m6581o(hl0.m3742g("KeyParser for ", str, " already added."));
        } else {
            map.put(str, lh3Var);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m7796d(Class cls, hh3 hh3Var) {
        HashMap map = (HashMap) this.f12961d;
        if (map.containsKey(cls)) {
            pt1.m6581o(hl0.m3742g("KeySerializer for ", cls.toString(), " already added."));
        } else {
            map.put(cls, hh3Var);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m7797e(String str, mh3 mh3Var) {
        HashMap map = (HashMap) this.f12964m;
        if (map.containsKey(str)) {
            pt1.m6581o(hl0.m3742g("ParametersParser for ", str, " already added."));
        } else {
            map.put(str, mh3Var);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m7798f(Class cls, jh3 jh3Var) {
        HashMap map = (HashMap) this.f12962e;
        if (map.containsKey(cls)) {
            pt1.m6581o(hl0.m3742g("ParametersSerializer for ", cls.toString(), " already added."));
        } else {
            map.put(cls, jh3Var);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m7799g(Class cls, Class cls2, yo3 yo3Var) {
        dp3 dp3Var = new dp3(cls, cls2);
        HashMap map = (HashMap) this.f12959b;
        if (map.containsKey(dp3Var)) {
            pt1.m6581o(li2.m5069j("PrimitiveConstructor for ", cls.toString(), " and primitive ", cls2.toString(), " already added."));
        } else {
            map.put(dp3Var, new xo3(cls, cls2, yo3Var));
        }
    }

    /* JADX INFO: renamed from: h */
    public void m7800h(Class cls, Class cls2, ep3 ep3Var) {
        HashMap map = (HashMap) this.f12960c;
        if (map.containsKey(cls)) {
            pt1.m6581o(hl0.m3742g("PrimitiveWrapper for ", cls.toString(), " already added."));
        } else {
            map.put(cls, new fp3(cls2, ep3Var));
        }
    }

    @Override // p000.fc3
    /* JADX INFO: renamed from: l */
    public void mo821l(cc3 cc3Var) {
        String str = (String) this.f12960c;
        List list = (List) ((mc3) cc3Var).f7725a.f14159b;
        if (list == null || list.isEmpty()) {
            ((fc3) this.f12958a).zza("No users.");
            return;
        }
        nc3 nc3Var = (nc3) list.get(0);
        z42 z42Var = nc3Var.f8371f;
        List list2 = z42Var != null ? (List) z42Var.f15249a : null;
        if (list2 != null && !list2.isEmpty()) {
            String str2 = (String) this.f12959b;
            if (TextUtils.isEmpty(str2)) {
                ((rc3) list2.get(0)).f11471e = str;
            } else {
                for (int i = 0; i < list2.size(); i++) {
                    if (((rc3) list2.get(i)).f11470d.equals(str2)) {
                        ((rc3) list2.get(i)).f11471e = str;
                        break;
                    }
                }
            }
        }
        nc3Var.f8375j = ((Boolean) this.f12961d).booleanValue();
        nc3Var.f8376k = (wh3) this.f12962e;
        ((sy2) this.f12963f).mo6941h((pc3) this.f12964m, nc3Var);
    }

    @Override // p000.fc3
    public void zza(String str) {
        ((fc3) this.f12958a).zza(str);
    }

    public ur2(z42 z42Var, fc3 fc3Var, String str, String str2, Boolean bool, wh3 wh3Var, sy2 sy2Var, pc3 pc3Var) {
        this.f12958a = fc3Var;
        this.f12959b = str;
        this.f12960c = str2;
        this.f12961d = bool;
        this.f12962e = wh3Var;
        this.f12963f = sy2Var;
        this.f12964m = pc3Var;
    }

    public ur2(ug1 ug1Var, C0058b5 c0058b5, C0058b5 c0058b6, C0831sb c0831sb, String str, String str2, String str3) {
        this.f12961d = ug1Var;
        this.f12959b = c0058b5;
        this.f12960c = c0058b6;
        this.f12958a = c0831sb;
        this.f12962e = str;
        this.f12963f = str2;
        this.f12964m = str3;
    }

    public ur2(k41 k41Var, no2 no2Var, ld2 ld2Var, d42 d42Var, C0841sl c0841sl, C1020xe c1020xe, vn1 vn1Var, C0097c8 c0097c8) {
        this.f12958a = k41Var;
        this.f12959b = no2Var;
        this.f12960c = ld2Var;
        this.f12961d = d42Var;
        this.f12962e = c1020xe;
        this.f12963f = vn1Var;
        this.f12964m = c0097c8;
    }

    public ur2(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, MaterialButton materialButton, TextView textView3, TextView textView4) {
        this.f12958a = linearLayout;
        this.f12959b = imageView;
        this.f12960c = textView;
        this.f12961d = textView2;
        this.f12962e = materialButton;
        this.f12963f = textView3;
        this.f12964m = textView4;
    }

    public ur2(LinearLayout linearLayout, TextView textView, FrameLayout frameLayout, LinearLayout linearLayout2, HorizontalScrollView horizontalScrollView, EditText editText, LinearLayout linearLayout3, ImageView imageView, RecyclerView recyclerView, TextView textView2) {
        this.f12958a = linearLayout;
        this.f12959b = linearLayout2;
        this.f12961d = horizontalScrollView;
        this.f12962e = editText;
        this.f12963f = linearLayout3;
        this.f12964m = recyclerView;
        this.f12960c = textView2;
    }

    public ur2() {
        this.f12958a = new HashMap();
        this.f12959b = new HashMap();
        this.f12960c = new HashMap();
        this.f12961d = new HashMap();
        this.f12962e = new HashMap();
        this.f12963f = new HashMap();
        this.f12964m = new HashMap();
    }
}
