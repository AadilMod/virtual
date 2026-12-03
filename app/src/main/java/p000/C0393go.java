package p000;

import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aadil.virtual.R;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: go */
/* JADX INFO: loaded from: classes.dex */
public final class C0393go extends s42 {

    /* JADX INFO: renamed from: c */
    public static final b62 f4609c = new b62("\\*\\*(.+?)\\*\\*");

    /* JADX INFO: renamed from: d */
    public static final b62 f4610d = new b62("<\\s*/?\\s*(b|i|u|br|p|a|ul|li|strong|em)\\b", 0);

    /* JADX INFO: renamed from: e */
    public static final Pattern f4611e;

    static {
        Pattern patternCompile = Pattern.compile("(?<![\\w@.])@([A-Za-z][A-Za-z0-9_]{3,31})");
        patternCompile.getClass();
        f4611e = patternCompile;
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: a */
    public final int mo3434a() {
        C0732po.INSTANCE.getClass();
        return C0732po.m6527a().size();
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: b */
    public final int mo3435b(int i) {
        C0732po.INSTANCE.getClass();
        return !((C0695oo) C0732po.m6527a().get(i)).m6271a() ? 1 : 0;
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: c */
    public final void mo3436c(q52 q52Var, int i) {
        String string;
        C0732po.INSTANCE.getClass();
        C0695oo c0695oo = (C0695oo) C0732po.m6527a().get(i);
        if (q52Var instanceof C0356fo) {
            s31 s31Var = ((C0356fo) q52Var).f4077t;
            ((TextView) s31Var.f11802c).setText(c0695oo.m6272b());
            TextView textView = (TextView) s31Var.f11803d;
            LinearLayout linearLayout = (LinearLayout) s31Var.f11801b;
            linearLayout.getClass();
            String str = DateFormat.getTimeFormat(linearLayout.getContext()).format(new Date(c0695oo.m6273c()));
            str.getClass();
            textView.setText(str);
            return;
        }
        if (q52Var instanceof C0319eo) {
            o81 o81Var = ((C0319eo) q52Var).f3588t;
            LinearLayout linearLayout2 = o81Var.f8890a;
            TextView textView2 = o81Var.f8893d;
            TextView textView3 = o81Var.f8892c;
            Context context = linearLayout2.getContext();
            o81Var.f8891b.setImageResource(R.mipmap.ic_launcher_round);
            CharSequence charSequenceSubSequence = "";
            if (c0695oo.m6274d()) {
                textView3.setText("Typing...");
                textView3.setTextColor(context.getColor(R.color.text_color3));
                textView2.setText("");
                return;
            }
            textView3.setTextColor(context.getColor(R.color.text_color));
            textView3.setLinkTextColor(context.getColor(R.color.accent_text));
            String strM4151E = il2.m4151E(al2.m275d0(c0695oo.m6272b()).toString(), false, "\r\n", "\n");
            b62 b62Var = f4609c;
            b62Var.getClass();
            if2 if2VarM974b = b62.m974b(b62Var, strM4151E);
            int i2 = 1;
            if (if2VarM974b == null) {
                string = strM4151E.toString();
            } else {
                int length = strM4151E.length();
                StringBuilder sb = new StringBuilder(length);
                int i3 = 0;
                while (true) {
                    sb.append((CharSequence) strM4151E, i3, if2VarM974b.m4042R().f11380a);
                    sb.append((CharSequence) ("<b>" + ((yi1) if2VarM974b.m4040M()).get(i2) + "</b>"));
                    i3 = if2VarM974b.m4042R().f11381b + i2;
                    CharSequence charSequence = (CharSequence) if2VarM974b.f5507c;
                    Matcher matcher = (Matcher) if2VarM974b.f5506b;
                    int i4 = i2;
                    int iEnd = matcher.end() + (matcher.end() == matcher.start() ? i4 : 0);
                    if (iEnd <= charSequence.length()) {
                        Matcher matcher2 = matcher.pattern().matcher(charSequence);
                        matcher2.getClass();
                        if2VarM974b = lt2.m5159c(matcher2, iEnd, charSequence);
                    } else {
                        if2VarM974b = null;
                    }
                    if (i3 >= length || if2VarM974b == null) {
                        break;
                    } else {
                        i2 = i4;
                    }
                }
                if (i3 < length) {
                    sb.append((CharSequence) strM4151E, i3, length);
                }
                string = sb.toString();
            }
            if (!f4610d.m975a(string) && !al2.m253H(string, "<b>", false)) {
                string = Html.escapeHtml(string);
                string.getClass();
            }
            Spanned spannedFromHtml = Html.fromHtml(il2.m4151E(string, false, "\n", "<br>"), 63);
            spannedFromHtml.getClass();
            int length2 = spannedFromHtml.length() - 1;
            if (length2 >= 0) {
                while (true) {
                    int i5 = length2 - 1;
                    if (!lt2.m5145A(spannedFromHtml.charAt(length2))) {
                        charSequenceSubSequence = spannedFromHtml.subSequence(0, length2 + 1);
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length2 = i5;
                    }
                }
            }
            SpannableString spannableString = new SpannableString(charSequenceSubSequence);
            Linkify.addLinks(spannableString, 3);
            Linkify.addLinks(spannableString, f4611e, "https://t.me/", (Linkify.MatchFilter) null, new C0113co());
            textView3.setText(spannableString);
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
            LinearLayout linearLayout3 = o81Var.f8890a;
            linearLayout3.getClass();
            String str2 = DateFormat.getTimeFormat(linearLayout3.getContext()).format(new Date(c0695oo.m6273c()));
            str2.getClass();
            textView2.setText(str2);
        }
    }

    @Override // p000.s42
    /* JADX INFO: renamed from: e */
    public final q52 mo3437e(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i2 = R.id.msgTime;
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.item_chat_user, viewGroup, false);
            TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.msgText);
            if (textView != null) {
                TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.msgTime);
                if (textView2 != null) {
                    return new C0356fo(new s31((LinearLayout) viewInflate, textView, textView2, 2));
                }
            } else {
                i2 = R.id.msgText;
            }
            C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
            return null;
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.item_chat_bot, viewGroup, false);
        ImageView imageView = (ImageView) zx0.m9291g(viewInflate2, R.id.msgAvatar);
        if (imageView != null) {
            TextView textView3 = (TextView) zx0.m9291g(viewInflate2, R.id.msgText);
            if (textView3 != null) {
                TextView textView4 = (TextView) zx0.m9291g(viewInflate2, R.id.msgTime);
                if (textView4 != null) {
                    return new C0319eo(new o81((LinearLayout) viewInflate2, imageView, textView3, textView4));
                }
            } else {
                i2 = R.id.msgText;
            }
        } else {
            i2 = R.id.msgAvatar;
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i2)));
        return null;
    }
}
