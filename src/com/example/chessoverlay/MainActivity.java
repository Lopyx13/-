package com.example.chessoverlay;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {

    private WebView webView;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        getWindow().setStatusBarColor(Color.parseColor("#1a1a1a"));

        webView = new WebView(this);
        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        s.setUserAgentString("Mozilla/5.0 (Linux; Android 14; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Mobile Safari/537.36");

        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                injectOverlay();
            }
        });

        webView.loadUrl("https://www.chess.com/play");
        setContentView(webView);
    }

    private void injectOverlay() {
        String js = "(function(){"
            + "if(window.__co)return;window.__co=1;"
            + "var st={mode:'squares',depth:14,multi:1,delay:1,fen:'',busy:0};"
            + "var css=document.createElement('style');"
            + "css.textContent='#co-m{position:fixed;top:50%;left:50%;transform:translate(-50%,-50%);width:300px;max-width:92vw;background:rgba(30,36,30,0.85);backdrop-filter:blur(12px);border:1px solid rgba(255,255,255,0.16);border-radius:16px;padding:14px;color:#fff;font-family:sans-serif;z-index:999999;display:none}.co-h{display:flex;justify-content:space-between;font-weight:700;margin-bottom:8px}.co-t{font-size:12px;color:#ccc;margin:8px 0 4px}.co-g{display:flex;gap:6px;background:rgba(0,0,0,0.35);padding:4px;border-radius:10px}.co-b{flex:1;border:0;background:0;color:#bbb;padding:7px;border-radius:8px;font-size:12px}.co-b.on{background:#5f8d4e;color:#fff}.co-r{margin-top:8px;display:flex;justify-content:space-between;background:rgba(255,255,255,0.08);padding:9px 11px;border-radius:10px;font-size:12px}#co-f{position:fixed;right:14px;bottom:72px;width:44px;height:44px;border-radius:50%;background:rgba(30,30,30,0.92);border:2px solid #5f8d4e;color:#fff;font-size:20px;display:flex;align-items:center;justify-content:center;z-index:999998}#co-p{position:fixed;left:50%;bottom:124px;transform:translateX(-50%);background:rgba(20,20,20,0.92);color:#fff;padding:7px 14px;border-radius:999px;font-size:12px;z-index:999997;opacity:0;pointer-events:none;transition:opacity .2s;white-space:nowrap}.co-s{position:absolute;width:12.5%;height:12.5%;pointer-events:none;z-index:60}#co-v{position:absolute;inset:0;width:100%;height:100%;pointer-events:none;z-index:65}';"
            + "document.head.appendChild(css);"
            + "var fab=document.createElement('div');fab.id='co-f';fab.textContent='\\u265F';document.body.appendChild(fab);"
            + "var popEl=document.createElement('div');popEl.id='co-p';document.body.appendChild(popEl);"
            + "var mod=document.createElement('div');mod.id='co-m';"
            + "mod.innerHTML='<div class=\"co-h\"><span>Chess Overlay</span><span id=\"co-x\">\\u2715</span></div>'"
            + "+'<div class=\"co-t\">\\u0420\\u0435\\u0436\\u0438\\u043c</div><div class=\"co-g\"><button class=\"co-b\" data-m=\"arrows\">\\u0421\\u0442\\u0440\\u0435\\u043b\\u043a\\u0438</button><button class=\"co-b on\" data-m=\"squares\">\\u041a\\u0432\\u0430\\u0434\\u0440\\u0430\\u0442\\u044b</button></div>'"
            + "+'<div class=\"co-t\">\\u0413\\u043b\\u0443\\u0431\\u0438\\u043d\\u0430</div><div class=\"co-g\"><button class=\"co-b\" data-d=\"6\">6</button><button class=\"co-b on\" data-d=\"14\">14</button><button class=\"co-b\" data-d=\"18\">18</button></div>'"
            + "+'<div class=\"co-r\" id=\"co-mr\"><span>\\u0412\\u0430\\u0440\\u0438\\u0430\\u043d\\u0442\\u044b</span><span id=\"co-mv\" style=\"color:#9be87a\">\\u0412\\u041a\\u041b</span></div>'"
            + "+'<div class=\"co-r\" id=\"co-dr\"><span>\\u0417\\u0430\\u0434\\u0435\\u0440\\u0436\\u043a\\u0430</span><span id=\"co-dv\" style=\"color:#9be87a\">\\u0412\\u041a\\u041b</span></div>';"
            + "document.body.appendChild(mod);"
            + "var tm=0;function toast(t,ms){if(ms===undefined)ms=1800;popEl.textContent=t;popEl.style.opacity='1';clearTimeout(tm);if(ms>0)tm=setTimeout(function(){popEl.style.opacity='0';},ms);}"
            + "fab.onclick=function(){mod.style.display=mod.style.display==='block'?'none':'block';};"
            + "document.getElementById('co-x').onclick=function(){mod.style.display='none';};"
            + "var mb=mod.querySelectorAll('[data-m]');for(var i=0;i<mb.length;i++)mb[i].onclick=function(){for(var j=0;j<mb.length;j++)mb[j].classList.remove('on');this.classList.add('on');st.mode=this.getAttribute('data-m');st.fen='';};"
            + "var db=mod.querySelectorAll('[data-d]');for(var i=0;i<db.length;i++)db[i].onclick=function(){for(var j=0;j<db.length;j++)db[j].classList.remove('on');this.classList.add('on');st.depth=parseInt(this.getAttribute('data-d'),10);st.fen='';};"
            + "document.getElementById('co-mr').onclick=function(){st.multi=st.multi?0:1;var v=document.getElementById('co-mv');v.textContent=st.multi?'\\u0412\\u041a\\u041b':'\\u0412\\u042b\\u041a\\u041b';v.style.color=st.multi?'#9be87a':'#ff7676';st.fen='';};"
            + "document.getElementById('co-dr').onclick=function(){st.delay=st.delay?0:1;var v=document.getElementById('co-dv');v.textContent=st.delay?'\\u0412\\u041a\\u041b':'\\u042b\\u041a\\u041b';v.style.color=st.delay?'#9be87a':'#ff7676';};"
            + "function brd(){return document.querySelector('wc-chess-board,chess-board');}"
            + "function getFen(){var b=brd();if(!b)return null;var g=[];for(var r=0;r<8;r++){g[r]=[];for(var c=0;c<8;c++)g[r][c]=null;}var ps=b.querySelectorAll('.piece');for(var i=0;i<ps.length;i++){var cl=Array.prototype.slice.call(ps[i].classList),pc=null,sq=null;for(var k=0;k<cl.length;k++){if(/^[wb][prnbqk]$/.test(cl[k]))pc=cl[k];if(/^square-\\d\\d$/.test(cl[k]))sq=cl[k];}if(pc&&sq){var xy=sq.split('-')[1],col=parseInt(xy.charAt(0),10)-1,row=8-parseInt(xy.charAt(1),10);if(row>=0&&row<8&&col>=0&&col<8)g[row][col]=pc.charAt(0)==='w'?pc.charAt(1).toUpperCase():pc.charAt(1).toLowerCase();}}var rows=[];for(var r=0;r<8;r++){var e=0,o='';for(var c=0;c<8;c++){if(!g[r][c])e++;else{if(e){o+=e;e=0;}o+=g[r][c];}}if(e)o+=e;rows.push(o);}var fl=b.classList.contains('flipped');var mv=document.querySelectorAll('.move-list .node,.move-list-wrapper .node,[data-ply]').length;var trn=mv>0?(mv%2===1?'b':'w'):(fl?'b':'w');return rows.join('/')+' '+trn+' KQkq - 0 1';}"
            + "function clr(){var e=document.querySelectorAll('.co-s,#co-v');for(var i=0;i<e.length;i++)e[i].remove();}"
            + "function pt(sq,fl){var f=sq.charCodeAt(0)-97,r=parseInt(sq.charAt(1),10)-1;return{x:(fl?7-f:f)*12.5+6.25,y:(fl?r:7-r)*12.5+6.25};}"
            + "function draw(list){clr();var b=brd();if(!b||!list.length)return;var fl=b.classList.contains('flipped');var pal=[{bg:'rgba(110,195,75,0.52)',bd:'#9be87a',st:'#9be87a',w:2.3,a:0.9},{bg:'rgba(85,165,220,0.35)',bd:'#7ec8f8',st:'#7ec8f8',w:1.7,a:0.65},{bg:'rgba(235,190,60,0.3)',bd:'#f5d36c',st:'#f5d36c',w:1.4,a:0.55}];var svg=null;if(st.mode==='arrows'){svg=document.createElementNS('http://www.w3.org/2000/svg','svg');svg.id='co-v';svg.setAttribute('viewBox','0 0 100 100');b.appendChild(svg);}var lim=st.multi?Math.min(list.length,3):1;for(var i=0;i<lim;i++){var u=list[i];if(!u||u.length<4)continue;var c=pal[i]||pal[2],s1=u.slice(0,2),s2=u.slice(2,4);if(st.mode==='squares'){var two=[s1,s2];for(var k=0;k<2;k++){var sq=two[k],f=sq.charCodeAt(0)-97,r=parseInt(sq.charAt(1),10)-1,d=document.createElement('div');d.className='co-s';d.style.left=((fl?7-f:f)*12.5)+'%';d.style.top=((fl?r:7-r)*12.5)+'%';d.style.background=c.bg;d.style.border='2px solid '+c.bd;b.appendChild(d);}}else if(svg){var p1=pt(s1,fl),p2=pt(s2,fl),mid='co-a-'+i;svg.insertAdjacentHTML('beforeend','<defs><marker id=\"'+mid+'\" markerWidth=\"4\" markerHeight=\"4\" refX=\"2.5\" refY=\"2\" orient=\"auto\"><path d=\"M0,0 L4,2 L0,4 Z\" fill=\"'+c.st+'\"/></marker></defs><line x1=\"'+p1.x+'\" y1=\"'+p1.y+'\" x2=\"'+p2.x+'\" y2=\"'+p2.y+'\" stroke=\"'+c.st+'\" stroke-width=\"'+c.w+'\" stroke-opacity=\"'+c.a+'\" marker-end=\"url(#'+mid+')\"/>');}}}"
            + "function ask(f){if(st.busy)return;st.busy=1;fetch('https://stockfish.online/api/s/v2.php?fen='+encodeURIComponent(f)+'&depth='+st.depth).then(function(r){return r.json();}).then(function(d){if(d&&d.success&&d.bestmove){var m=d.bestmove.split(' ')[1],list=[m];if(st.multi&&typeof d.continuation==='string'){var tk=d.continuation.trim().split(/\\s+/);for(var i=0;i<tk.length;i++){var t=tk[i];if(/^[a-h][1-8][a-h][1-8][qrbn]?$/i.test(t)&&list.indexOf(t)===-1&&list.length<3)list.push(t);}}var ev=(typeof d.evaluation==='number')?(' ('+(d.evaluation>0?'+':'')+d.evaluation+')'):'';if(st.delay){var sec=Math.floor(Math.random()*2)+1;toast('\\u0427\\u0435\\u0440\\u0435\\u0437 '+sec+' \\u0441\\u0435\\u043a.',0);setTimeout(function(){draw(list);toast('\\u0425\\u043e\\u0434: '+m+ev,1800);},sec*1000);}else{draw(list);toast('\\u0425\\u043e\\u0434: '+m+ev,1600);}}}).catch(function(){}).finally(function(){st.busy=0;});}"
            + "setInterval(function(){var f=getFen();if(f&&f!==st.fen){st.fen=f;clr();ask(f);}},1000);"
            + "})();";
        webView.evaluateJavascript(js, null);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
