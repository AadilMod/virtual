package p000;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.google.firebase.inappmessaging.display.internal.ResizableImageView;
import com.google.firebase.inappmessaging.display.internal.layout.FiamFrameLayout;
import com.google.firebase.inappmessaging.model.MessageType;
import java.util.HashMap;

/* JADX INFO: renamed from: cg */
/* JADX INFO: loaded from: classes.dex */
public final class C0105cg extends AbstractC0071bi {

    /* JADX INFO: renamed from: d */
    public FiamFrameLayout f1684d;

    /* JADX INFO: renamed from: e */
    public ViewGroup f1685e;

    /* JADX INFO: renamed from: f */
    public TextView f1686f;

    /* JADX INFO: renamed from: g */
    public ResizableImageView f1687g;

    /* JADX INFO: renamed from: h */
    public TextView f1688h;

    /* JADX INFO: renamed from: i */
    public ym0 f1689i;

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: a */
    public final m41 mo1049a() {
        return this.f1297b;
    }

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: b */
    public final View.OnClickListener mo1050b() {
        return this.f1689i;
    }

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: c */
    public final ImageView mo1051c() {
        return this.f1687g;
    }

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: d */
    public final ViewGroup mo1052d() {
        return this.f1684d;
    }

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: e */
    public final ViewTreeObserver.OnGlobalLayoutListener mo1053e(HashMap map, ym0 ym0Var) {
        View viewInflate = this.f1298c.inflate(R.layout.banner, (ViewGroup) null);
        this.f1684d = (FiamFrameLayout) viewInflate.findViewById(R.id.banner_root);
        this.f1685e = (ViewGroup) viewInflate.findViewById(R.id.banner_content_root);
        this.f1686f = (TextView) viewInflate.findViewById(R.id.banner_body);
        this.f1687g = (ResizableImageView) viewInflate.findViewById(R.id.banner_image);
        this.f1688h = (TextView) viewInflate.findViewById(R.id.banner_title);
        l41 l41Var = this.f1296a;
        if (l41Var.f7059a.equals(MessageType.BANNER)) {
            C0311eg c0311eg = (C0311eg) l41Var;
            String str = c0311eg.f3488g;
            up2 up2Var = c0311eg.f3485d;
            up2 up2Var2 = c0311eg.f3484c;
            if (!TextUtils.isEmpty(str)) {
                AbstractC0071bi.m1047f(this.f1685e, str);
            }
            ResizableImageView resizableImageView = this.f1687g;
            n31 n31Var = c0311eg.f3486e;
            resizableImageView.setVisibility((n31Var == null || TextUtils.isEmpty(n31Var.f8173a)) ? 8 : 0);
            if (up2Var2 != null) {
                String str2 = up2Var2.f12915b;
                String str3 = up2Var2.f12914a;
                if (!TextUtils.isEmpty(str3)) {
                    this.f1688h.setText(str3);
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.f1688h.setTextColor(Color.parseColor(str2));
                }
            }
            if (up2Var != null) {
                String str4 = up2Var.f12915b;
                String str5 = up2Var.f12914a;
                if (!TextUtils.isEmpty(str5)) {
                    this.f1686f.setText(str5);
                }
                if (!TextUtils.isEmpty(str4)) {
                    this.f1686f.setTextColor(Color.parseColor(str4));
                }
            }
            m41 m41Var = this.f1297b;
            int iMin = Math.min(m41Var.f7621d.intValue(), m41Var.f7620c.intValue());
            ViewGroup.LayoutParams layoutParams = this.f1684d.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -2);
            }
            layoutParams.width = iMin;
            this.f1684d.setLayoutParams(layoutParams);
            this.f1687g.setMaxHeight(m41Var.m5214a());
            this.f1687g.setMaxWidth(m41Var.m5215b());
            this.f1689i = ym0Var;
            this.f1684d.setDismissListener(ym0Var);
            this.f1685e.setOnClickListener((View.OnClickListener) map.get(c0311eg.f3487f));
        }
        return null;
    }
}
