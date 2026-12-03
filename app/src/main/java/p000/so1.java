package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.aadil.virtual.ui.fragments.mods.AppData;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class so1 extends s42 {

    /* JADX INFO: renamed from: c */
    public final C0719pb f12076c;

    /* JADX INFO: renamed from: d */
    public final qo1 f12077d;

    /* JADX INFO: renamed from: e */
    public boolean f12078e;

    public so1(qo1 qo1Var) {
        id1 id1Var = new id1(this);
        C0777qv c0777qv = new C0777qv(this, 5);
        synchronized (do0.f3083c) {
            try {
                if (do0.f3084d == null) {
                    do0.f3084d = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C0719pb c0719pb = new C0719pb(c0777qv, new my0(do0.f3084d, 7));
        this.f12076c = c0719pb;
        c0719pb.f10248d.add(id1Var);
        this.f12077d = qo1Var;
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: a */
    public final int mo3434a() {
        return this.f12076c.f10250f.size();
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: b */
    public final int mo3435b(int i) {
        return !(this.f12076c.f10250f.get(i) instanceof qd1) ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00b9  */
    @Override // p000.s42
    /* JADX INFO: renamed from: c */
    public final void mo3436c(q52 q52Var, int i) {
        int i2;
        rd1 rd1Var = (rd1) this.f12076c.f10250f.get(i);
        if (rd1Var instanceof qd1) {
            TextView textView = (TextView) ((po1) q52Var).f10418t.f12360c;
            String upperCase = ((qd1) rd1Var).f10873a.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            textView.setText(upperCase);
            return;
        }
        if (!(rd1Var instanceof pd1)) {
            p41.m6402a();
            return;
        }
        ur2 ur2Var = ((oo1) q52Var).f9888t;
        AppData appData = ((pd1) rd1Var).f10283a;
        Context context = ((LinearLayout) ur2Var.f12958a).getContext();
        ImageView imageView = (ImageView) ur2Var.f12959b;
        z72 z72VarM1492d = ComponentCallbacks2C0115a.m1492d(imageView);
        String icon = appData.getIcon();
        if (al2.m260O(icon)) {
            icon = null;
        }
        t72 t72VarM7448E = z72VarM1492d.m9080l(Drawable.class).m7448E(icon);
        C1065ym c1065ym = new C1065ym();
        context.getClass();
        ((t72) ((t72) ((t72) t72VarM7448E.m9183u(c1065ym, new ua2(do0.m2312o(context, 14)))).m9172j(R.color.card_color)).m9168e(R.color.card_color2)).m7446C(imageView);
        ((TextView) ur2Var.f12960c).setText(appData.getName());
        TextView textView2 = (TextView) ur2Var.f12963f;
        long jDateMillis = appData.dateMillis();
        if (jDateMillis > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - jDateMillis;
            i2 = (0 > jCurrentTimeMillis || jCurrentTimeMillis > 259200000) ? 8 : 0;
        }
        textView2.setVisibility(i2);
        ((TextView) ur2Var.f12964m).setText(appData.getPackageName());
        ((TextView) ur2Var.f12961d).setText("Updated on " + appData.dateText());
        m7337f(ur2Var, appData);
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: d */
    public final void mo7217d(q52 q52Var, int i, List list) {
        list.getClass();
        rd1 rd1Var = (rd1) this.f12076c.f10250f.get(i);
        if (list.contains("state") && (q52Var instanceof oo1) && (rd1Var instanceof pd1)) {
            m7337f(((oo1) q52Var).f9888t, ((pd1) rd1Var).f10283a);
        } else {
            mo3436c(q52Var, i);
        }
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: e */
    public final q52 mo3437e(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        final int i2 = 0;
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.item_section_header, viewGroup, false);
            if (viewInflate != null) {
                TextView textView = (TextView) viewInflate;
                return new po1(new te0(16, textView, textView));
            }
            C0933v1.m7865l("rootView");
            return null;
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.recycler_app_main_adapter, viewGroup, false);
        int i3 = R.id.asr_appicon;
        ImageView imageView = (ImageView) zx0.m9291g(viewInflate2, R.id.asr_appicon);
        if (imageView != null) {
            i3 = R.id.asr_appname;
            TextView textView2 = (TextView) zx0.m9291g(viewInflate2, R.id.asr_appname);
            if (textView2 != null) {
                i3 = R.id.asr_apppublish;
                TextView textView3 = (TextView) zx0.m9291g(viewInflate2, R.id.asr_apppublish);
                if (textView3 != null) {
                    i3 = R.id.asr_launch;
                    MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate2, R.id.asr_launch);
                    if (materialButton != null) {
                        i3 = R.id.asr_newicon;
                        TextView textView4 = (TextView) zx0.m9291g(viewInflate2, R.id.asr_newicon);
                        if (textView4 != null) {
                            i3 = R.id.asr_packagename;
                            TextView textView5 = (TextView) zx0.m9291g(viewInflate2, R.id.asr_packagename);
                            if (textView5 != null) {
                                final oo1 oo1Var = new oo1(new ur2((LinearLayout) viewInflate2, imageView, textView2, textView3, materialButton, textView4, textView5));
                                ur2 ur2Var = oo1Var.f9888t;
                                ((LinearLayout) ur2Var.f12958a).setOnClickListener(new View.OnClickListener() { // from class: no1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        pd1 pd1Var;
                                        int i4 = i2;
                                        so1 so1Var = this;
                                        oo1 oo1Var2 = oo1Var;
                                        switch (i4) {
                                            case 0:
                                                int iM6640b = oo1Var2.m6640b();
                                                rd1 rd1Var = iM6640b == -1 ? null : (rd1) so1Var.f12076c.f10250f.get(iM6640b);
                                                pd1Var = rd1Var instanceof pd1 ? (pd1) rd1Var : null;
                                                if (pd1Var != null) {
                                                    so1Var.f12077d.mo4390e(pd1Var.f10283a);
                                                }
                                                break;
                                            default:
                                                int iM6640b2 = oo1Var2.m6640b();
                                                rd1 rd1Var2 = iM6640b2 == -1 ? null : (rd1) so1Var.f12076c.f10250f.get(iM6640b2);
                                                pd1Var = rd1Var2 instanceof pd1 ? (pd1) rd1Var2 : null;
                                                if (pd1Var != null) {
                                                    so1Var.f12077d.mo4389a(pd1Var.f10283a);
                                                }
                                                break;
                                        }
                                    }
                                });
                                final int i4 = 1;
                                ((MaterialButton) ur2Var.f12962e).setOnClickListener(new View.OnClickListener() { // from class: no1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        pd1 pd1Var;
                                        int i5 = i4;
                                        so1 so1Var = this;
                                        oo1 oo1Var2 = oo1Var;
                                        switch (i5) {
                                            case 0:
                                                int iM6640b = oo1Var2.m6640b();
                                                rd1 rd1Var = iM6640b == -1 ? null : (rd1) so1Var.f12076c.f10250f.get(iM6640b);
                                                pd1Var = rd1Var instanceof pd1 ? (pd1) rd1Var : null;
                                                if (pd1Var != null) {
                                                    so1Var.f12077d.mo4390e(pd1Var.f10283a);
                                                }
                                                break;
                                            default:
                                                int iM6640b2 = oo1Var2.m6640b();
                                                rd1 rd1Var2 = iM6640b2 == -1 ? null : (rd1) so1Var.f12076c.f10250f.get(iM6640b2);
                                                pd1Var = rd1Var2 instanceof pd1 ? (pd1) rd1Var2 : null;
                                                if (pd1Var != null) {
                                                    so1Var.f12077d.mo4389a(pd1Var.f10283a);
                                                }
                                                break;
                                        }
                                    }
                                });
                                return oo1Var;
                            }
                        }
                    }
                }
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i3)));
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m7337f(ur2 ur2Var, AppData appData) {
        String str;
        MaterialButton materialButton = (MaterialButton) ur2Var.f12962e;
        materialButton.setVisibility(this.f12078e ? 0 : 8);
        h61.INSTANCE.getClass();
        g61 g61VarM3639m = h61.m3639m(appData);
        g61 g61Var = g61.BUSY;
        if (g61VarM3639m != g61Var) {
            Context context = ((LinearLayout) ur2Var.f12958a).getContext();
            context.getClass();
            if (!appData.isFree()) {
                x03.INSTANCE.getClass();
                if (x03.m8442j(context) != w03.ACTIVE) {
                    materialButton.setText("Upgrade");
                    materialButton.setEnabled(true);
                    return;
                }
            }
        }
        int i = ro1.f11625a[g61VarM3639m.ordinal()];
        if (i == 1) {
            str = "Working...";
        } else if (i == 2) {
            str = "Launch";
        } else if (i == 3) {
            str = "Update";
        } else {
            if (i != 4) {
                p41.m6402a();
                return;
            }
            str = "Install";
        }
        materialButton.setText(str);
        materialButton.setEnabled(g61VarM3639m != g61Var);
    }

    /* JADX INFO: renamed from: g */
    public final void m7338g(ArrayList arrayList) {
        C0719pb c0719pb = this.f12076c;
        C0777qv c0777qv = c0719pb.f10245a;
        int i = c0719pb.f10251g + 1;
        c0719pb.f10251g = i;
        ArrayList arrayList2 = c0719pb.f10249e;
        if (arrayList == arrayList2) {
            return;
        }
        if (arrayList2 != null) {
            ((Executor) c0719pb.f10246b.f8105b).execute(new RunnableC0637nb(c0719pb, arrayList2, arrayList, i));
            return;
        }
        c0719pb.f10249e = arrayList;
        c0719pb.f10250f = Collections.unmodifiableList(arrayList);
        c0777qv.mo6763u(0, arrayList.size());
        c0719pb.m6440a();
    }
}
