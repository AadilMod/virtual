package p000;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aadil.virtual.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class s80 extends hs0 {

    /* JADX INFO: renamed from: e0 */
    public C0925uu f11863e0;

    /* JADX INFO: renamed from: f0 */
    public o80 f11864f0;

    /* JADX INFO: renamed from: h0 */
    public EditText f11866h0;

    /* JADX INFO: renamed from: g0 */
    public final k80 f11865g0 = new k80(this, 2);

    /* JADX INFO: renamed from: i0 */
    public String f11867i0 = "";

    /* JADX INFO: renamed from: j0 */
    public String f11868j0 = "";

    /* JADX INFO: renamed from: k0 */
    public final bs0 f11869k0 = m3839P(new C1084z4(this, 10), new C0093c4(0));

    /* JADX INFO: renamed from: b0 */
    public static final void m7221b0(C0640ne c0640ne) {
        ((LinearLayout) c0640ne.f8400e).setVisibility(((RadioButton) c0640ne.f8401f).isChecked() ? 0 : 8);
        ((LinearLayout) c0640ne.f8398c).setVisibility(((RadioButton) c0640ne.f8402g).isChecked() ? 8 : 0);
    }

    /* JADX INFO: renamed from: c0 */
    public static final void m7222c0(o51 o51Var, w52 w52Var, o80 o80Var) {
        List list;
        String lowerCase = al2.m275d0(((EditText) o51Var.f8859b).getText().toString()).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int length = lowerCase.length();
        Object obj = w52Var.f13714a;
        if (length == 0) {
            list = (List) obj;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                v70 v70Var = (v70) obj2;
                String str = v70Var.f13192b;
                Locale locale = Locale.ROOT;
                String lowerCase2 = str.toLowerCase(locale);
                lowerCase2.getClass();
                if (!al2.m253H(lowerCase2, lowerCase, false)) {
                    String lowerCase3 = v70Var.f13191a.toLowerCase(locale);
                    lowerCase3.getClass();
                    if (al2.m253H(lowerCase3, lowerCase, false)) {
                    }
                }
                arrayList.add(obj2);
            }
            list = arrayList;
        }
        list.getClass();
        o80Var.f8887d = list;
        o80Var.f11826a.m7417a();
        ((TextView) o51Var.f8861d).setVisibility((((LinearProgressIndicator) o51Var.f8860c).getVisibility() == 0 || !list.isEmpty()) ? 8 : 0);
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: D */
    public final View mo2099D(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_developer, viewGroup, false);
        int i2 = R.id.btnAdd;
        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.btnAdd);
        if (textView != null) {
            i2 = R.id.btnAllFiles;
            TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.btnAllFiles);
            if (textView2 != null) {
                i2 = R.id.btnDocs;
                TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.btnDocs);
                if (textView3 != null) {
                    i2 = R.id.btnInstallFirst;
                    MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnInstallFirst);
                    if (materialButton != null) {
                        i2 = R.id.emptyState;
                        LinearLayout linearLayout = (LinearLayout) zx0.m9291g(viewInflate, R.id.emptyState);
                        if (linearLayout != null) {
                            i2 = R.id.list;
                            RecyclerView recyclerView = (RecyclerView) zx0.m9291g(viewInflate, R.id.list);
                            if (recyclerView != null) {
                                i2 = R.id.tvTitle;
                                if (((TextView) zx0.m9291g(viewInflate, R.id.tvTitle)) != null) {
                                    C0925uu c0925uu = new C0925uu();
                                    c0925uu.f12994a = (LinearLayout) viewInflate;
                                    c0925uu.f12995b = textView;
                                    c0925uu.f12996c = textView2;
                                    c0925uu.f12997d = textView3;
                                    c0925uu.f12998e = materialButton;
                                    c0925uu.f12999f = linearLayout;
                                    c0925uu.f13000m = recyclerView;
                                    this.f11863e0 = c0925uu;
                                    this.f11864f0 = new o80(this);
                                    C0925uu c0925uu2 = this.f11863e0;
                                    c0925uu2.getClass();
                                    RecyclerView recyclerView2 = (RecyclerView) c0925uu2.f13000m;
                                    m3841R();
                                    recyclerView2.setLayoutManager(new LinearLayoutManager(1));
                                    C0925uu c0925uu3 = this.f11863e0;
                                    c0925uu3.getClass();
                                    RecyclerView recyclerView3 = (RecyclerView) c0925uu3.f13000m;
                                    o80 o80Var = this.f11864f0;
                                    if (o80Var == null) {
                                        mb1.m5284A("adapter");
                                        throw null;
                                    }
                                    recyclerView3.setAdapter(o80Var);
                                    C0925uu c0925uu4 = this.f11863e0;
                                    c0925uu4.getClass();
                                    ((TextView) c0925uu4.f12995b).setOnClickListener(new f80(this, i));
                                    C0925uu c0925uu5 = this.f11863e0;
                                    c0925uu5.getClass();
                                    ((MaterialButton) c0925uu5.f12998e).setOnClickListener(new f80(this, 3));
                                    C0925uu c0925uu6 = this.f11863e0;
                                    c0925uu6.getClass();
                                    ((TextView) c0925uu6.f12996c).setOnClickListener(new f80(this, 4));
                                    C0925uu c0925uu7 = this.f11863e0;
                                    c0925uu7.getClass();
                                    ((TextView) c0925uu7.f12997d).setOnClickListener(new f80(this, 5));
                                    C0925uu c0925uu8 = this.f11863e0;
                                    c0925uu8.getClass();
                                    LinearLayout linearLayout2 = (LinearLayout) c0925uu8.f12994a;
                                    linearLayout2.getClass();
                                    return linearLayout2;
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
        this.f11866h0 = null;
        this.f11863e0 = null;
        this.f5166L = true;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: J */
    public final void mo2101J() {
        this.f5166L = true;
        C0925uu c0925uu = this.f11863e0;
        if (c0925uu != null) {
            TextView textView = (TextView) c0925uu.f12996c;
            int i = Build.VERSION.SDK_INT;
            textView.setVisibility((i < 30 || (i >= 30 && Environment.isExternalStorageManager())) ? 8 : 0);
        }
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: L */
    public final void mo990L() {
        this.f5166L = true;
        e80.INSTANCE.getClass();
        e80.m2607b(this.f11865g0);
        m7225Y();
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: M */
    public final void mo991M() {
        e80.INSTANCE.getClass();
        e80.m2609f(this.f11865g0);
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: W */
    public final void m7223W() {
        Context contextM3841R = m3841R();
        int i = Build.VERSION.SDK_INT;
        bs0 bs0Var = this.f11869k0;
        if (i < 30 || !Environment.isExternalStorageManager() || this.f11868j0.length() <= 0) {
            if (iw2.m4237I(contextM3841R) == null) {
                bs0Var.mo1190a(null);
                return;
            } else {
                by0.m1226A("dev-lib-list", new C0561l9(6, contextM3841R.getApplicationContext(), this), 23);
                return;
            }
        }
        String str = this.f11868j0;
        e80 e80Var = e80.INSTANCE;
        Context contextM3841R2 = m3841R();
        e80Var.getClass();
        str.getClass();
        String string = contextM3841R2.getApplicationContext().getSharedPreferences("dev_apps", 0).getString("dir_".concat(str), "");
        String str2 = string != null ? string : "";
        if (str2.length() != 0 && new File(str2).isDirectory()) {
            by0.m1226A("dev-lib-list", new C0561l9(3, str2, this), 23);
        } else {
            bs0Var.mo1190a(null);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m7224X(String str, String str2, String str3, String str4, tt0 tt0Var) {
        ae0.m158j(m3840Q(), str, str2, str3, null, new C0829s9(str4, tt0Var), null, "Cancel", null, null, null, 16208);
    }

    /* JADX INFO: renamed from: Y */
    public final void m7225Y() {
        C0925uu c0925uu = this.f11863e0;
        if (c0925uu == null) {
            return;
        }
        List listM2612d = e80.INSTANCE.m2612d(m3841R());
        o80 o80Var = this.f11864f0;
        if (o80Var == null) {
            mb1.m5284A("adapter");
            throw null;
        }
        o80Var.f8887d = listM2612d;
        o80Var.f11826a.m7417a();
        ((LinearLayout) c0925uu.f12999f).setVisibility(listM2612d.isEmpty() ? 0 : 8);
        ((RecyclerView) c0925uu.f13000m).setVisibility(listM2612d.isEmpty() ? 8 : 0);
    }

    /* JADX INFO: renamed from: Z */
    public final String m7226Z(String str, String str2, String str3) {
        if (str3 == null) {
            return null;
        }
        Context contextM3854o = m3854o();
        if (contextM3854o != null) {
            File file = C0661nz.f8742a;
            String strM273b0 = al2.m273b0(500, str3);
            StringBuilder sbM5074o = li2.m5074o("Developer ", str, " failed (", str2, "): ");
            sbM5074o.append(strM273b0);
            C0661nz.m5742s(contextM3854o, "DOWNLOAD", sbM5074o.toString(), null);
        }
        File file2 = C0661nz.f8742a;
        return C0661nz.m5712J(str3);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m7227a0() {
        View viewInflate = m3855p().inflate(R.layout.view_dev_add, (ViewGroup) null, false);
        int i = R.id.btnPick;
        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.btnPick);
        if (textView != null) {
            i = R.id.etPackage;
            EditText editText = (EditText) zx0.m9291g(viewInflate, R.id.etPackage);
            if (editText != null) {
                LinearLayout linearLayout = (LinearLayout) viewInflate;
                z42 z42Var = new z42(linearLayout, textView, editText);
                w52 w52Var = new w52();
                textView.setOnClickListener(new ViewOnClickListenerC0576lo(1, this, z42Var));
                w52Var.f13714a = ae0.m158j(m3840Q(), "add_circle_outline", "Install an app", "Type the package name of an app that is installed on this device, or choose it from your apps.", null, new C0829s9("Install", new C0430ho(z42Var, this, w52Var, 4)), null, "Close", null, linearLayout, null, 13136);
                return;
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: d0 */
    public final void m7228d0(String str) {
        Context contextM3854o = m3854o();
        if (contextM3854o != null) {
            Toast.makeText(contextM3854o, str, 1).show();
        }
    }
}
