package com.aadil.virtual.ui.activities.imageview;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.aadil.virtual.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p000.AbstractActivityC1012x6;
import p000.C0933v1;
import p000.ViewOnClickListenerC1061yi;
import p000.al2;
import p000.fz2;
import p000.gf2;
import p000.hf0;
import p000.if2;
import p000.lw1;
import p000.mb1;
import p000.mo2;
import p000.qm0;
import p000.rd0;
import p000.u31;
import p000.vv0;
import p000.xy2;
import p000.zx0;

/* JADX INFO: loaded from: classes.dex */
public final class ImageViewActivity extends AbstractActivityC1012x6 {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ int f1816H = 0;

    /* JADX INFO: renamed from: G */
    public if2 f1817G;

    @Override // p000.ks0, p000.AbstractActivityC0619mu, p000.AbstractActivityC0582lu, android.app.Activity
    public final void onCreate(Bundle bundle) {
        rd0.m6950a(this, new mo2(0, 0, 2, new lw1(7)), new mo2(0, 0, 2, new lw1(7)));
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_image_view, (ViewGroup) null, false);
        int i = R.id.textBack;
        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.textBack);
        if (textView != null) {
            i = R.id.topBar;
            FrameLayout frameLayout = (FrameLayout) zx0.m9291g(viewInflate, R.id.topBar);
            if (frameLayout != null) {
                i = R.id.tvCounter;
                TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.tvCounter);
                if (textView2 != null) {
                    i = R.id.viewpager;
                    ViewPager2 viewPager2 = (ViewPager2) zx0.m9291g(viewInflate, R.id.viewpager);
                    if (viewPager2 != null) {
                        FrameLayout frameLayout2 = (FrameLayout) viewInflate;
                        this.f1817G = new if2(frameLayout2, textView, frameLayout, textView2, viewPager2, 5);
                        setContentView(frameLayout2);
                        if2 if2Var = this.f1817G;
                        if (if2Var == null) {
                            mb1.m5284A("binding");
                            throw null;
                        }
                        FrameLayout frameLayout3 = (FrameLayout) if2Var.f5507c;
                        qm0 qm0Var = new qm0(19);
                        WeakHashMap weakHashMap = fz2.f4305a;
                        xy2.m8701c(frameLayout3, qm0Var);
                        Iterable stringArrayListExtra = getIntent().getStringArrayListExtra("imageurls");
                        if (stringArrayListExtra == null) {
                            stringArrayListExtra = hf0.f4949a;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : stringArrayListExtra) {
                            String str = (String) obj;
                            str.getClass();
                            if (!al2.m260O(str)) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            finish();
                            return;
                        }
                        int iM3355d = gf2.m3355d(getIntent().getIntExtra("imageindex", 0), arrayList.size() - 1);
                        if2 if2Var2 = this.f1817G;
                        if (if2Var2 == null) {
                            mb1.m5284A("binding");
                            throw null;
                        }
                        ((ViewPager2) if2Var2.f5509e).setAdapter(new vv0(arrayList));
                        if2 if2Var3 = this.f1817G;
                        if (if2Var3 == null) {
                            mb1.m5284A("binding");
                            throw null;
                        }
                        ViewPager2 viewPager3 = (ViewPager2) if2Var3.f5509e;
                        Object obj2 = viewPager3.f874t.f6097b;
                        viewPager3.m587c(iM3355d, false);
                        if2 if2Var4 = this.f1817G;
                        if (if2Var4 == null) {
                            mb1.m5284A("binding");
                            throw null;
                        }
                        ((TextView) if2Var4.f5508d).setText((iM3355d + 1) + " / " + arrayList.size());
                        if2 if2Var5 = this.f1817G;
                        if (if2Var5 == null) {
                            mb1.m5284A("binding");
                            throw null;
                        }
                        ((ArrayList) ((ViewPager2) if2Var5.f5509e).f863c.f14161b).add(new u31(this, arrayList));
                        if2 if2Var6 = this.f1817G;
                        if (if2Var6 != null) {
                            ((TextView) if2Var6.f5506b).setOnClickListener(new ViewOnClickListenerC1061yi(this, 3));
                            return;
                        } else {
                            mb1.m5284A("binding");
                            throw null;
                        }
                    }
                }
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }
}
