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
            + "var st={mode:'arrows',power:76,multi:1,delay:0,drawnKey:'',busy:0};"
            + "var css=document.createElement('style');"
            + "css.textContent='#co-m{position:fixed;top:50%;left:50%;transform:translate(-50%,-50%);width:310px;max-width:94vw;background:rgba(28,32,28,0.95);backdrop-filter:blur(12px);border:1px solid rgba(255,255,255,0.18);border-radius:16px;padding:14px;color:#fff;font-family:sans-serif;z-index:2147483647;display:none}.co-h{display:flex;justify-content:space-between;align-items:center;font-weight:700;margin-bottom:8px}.co-bad{font-size:10px;background:rgba(255,82,82,0.22);color:#ff8a8a;border:1px solid rgba(255,82,82,0.5);padding:2px 7px;border-radius:999px;font-weight:700}.co-t{font-size:12px;color:#ccc;margin:8px 0 4px;display:flex;justify-content:space-between;align-items:center}.co-g{display:flex;gap:6px;background:rgba(0,0,0,0.35);padding:4px;border-radius:10px}.co-b{flex:1;border:0;background:0;color:#bbb;padding:7px 4px;border-radius:8px;font-size:11px;line-height:1.25}.co-b.on{background:#81b64c;color:#fff;font-weight:700}.co-r{margin-top:8px;display:flex;justify-content:space-between;background:rgba(255,255,255,0.08);padding:9px 11px;border-radius:10px;font-size:12px}.co-sw{background:rgba(0,0,0,0.35);padding:10px;border-radius:10px;margin-top:4px}.co-sl{width:100%;accent-color:#81b64c;cursor:pointer}#co-f{position:fixed;right:14px;bottom:72px;width:44px;height:44px;border-radius:50%;background:rgba(30,30,30,0.92);border:2px solid #81b64c;color:#fff;font-size:20px;display:flex;align-items:center;justify-content:center;z-index:2147483646}#co-p{position:fixed;left:50%;bottom:124px;transform:translateX(-50%);background:rgba(20,20,20,0.94);color:#fff;padding:7px 14px;border-radius:999px;font-size:12px;z-index:2147483646;opacity:0;pointer-events:none;transition:opacity .2s;white-space:nowrap}.co-s{position:absolute;width:12.5%;height:12.5%;pointer-events:none;z-index:999;box-sizing:border-box}#co-v{position:absolute;left:0;top:0;width:100%;height:100%;pointer-events:none;z-index:1000}';"
            + "document.head.appendChild(css);"
            + "var fab=document.createElement('div');fab.id='co-f';fab.textContent='\\u265F';document.body.appendChild(fab);"
            + "var popEl=document.createElement('div');popEl.id='co-p';document.body.appendChild(popEl);"
            + "var mod=document.createElement('div');mod.id='co-m';"
            + "mod.innerHTML='<div class=\"co-h\"><span>Stockfish</span><span id=\"co-nl\" class=\"co-bad\">\\u043d\\u0435 \\u043b\\u0435\\u0433\\u0438\\u0442</span><span id=\"co-x\" style=\"cursor:pointer\">\\u2715</span></div>'"
            + "+'<div class=\"co-t\">\\u0420\\u0435\\u0436\\u0438\\u043c</div><div class=\"co-g\"><button class=\"co-b on\" data-m=\"arrows\">\\u0421\\u0442\\u0440\\u0435\\u043b\\u043a\\u0438</button><button class=\"co-b\" data-m=\"squares\">\\u041a\\u0432\\u0430\\u0434\\u0440\\u0430\\u0442\\u044b</button></div>'"
            + "+'<div class=\"co-t\"><span>\\u0422\\u043e\\u0447\\u043d\\u043e\\u0441\\u0442\\u044c: <b id=\"co-pv\">76</b>%</span><span id=\"co-pt\" style=\"color:#f5d36c\">\\u0421\\u0440\\u0435\\u0434\\u043d\\u044f\\u044f</span></div>'"
            + "+'<div class=\"co-sw\"><input id=\"co-sl\" class=\"co-sl\" type=\"range\" min=\"0\" max=\"100\" step=\"1\" value=\"76\"></div>'"
            + "+'<div class=\"co-r\" id=\"co-mr\"><span>\\u0412\\u0430\\u0440\\u0438\\u0430\\u043d\\u0442\\u044b</span><span id=\"co-mv\" style=\"color:#9be87a\">\\u0412\\u041a\\u041b</span></div>'"
            + "+'<div class=\"co-r\" id=\"co-dr\"><span>\\u0417\\u0430\\u0434\\u0435\\u0440\\u0436\\u043a\\u0430</span><span id=\"co-dv\" style=\"color:#ff7676\">\\u0412\\u042b\\u041a\\u041b</span></div>';"
            + "document.body.appendChild(mod);"
            + "var tm=0;function toast(t,ms){if(ms===undefined)ms=1800;popEl.textContent=t;popEl.style.opacity='1';clearTimeout(tm);if(ms>0)tm=setTimeout(function(){popEl.style.opacity='0';},ms);}"
            + "function syncPowerUi(){"
            + "var p=st.power;"
            + "document.getElementById('co-pv').textContent=p;"
            + "var pt=document.getElementById('co-pt');"
            + "if(p<=45){pt.textContent='\\u041d\\u0438\\u0437\\u043a\\u0430\\u044f';pt.style.color='#bbb';}"
            + "else if(p<=79){pt.textContent='\\u0421\\u0440\\u0435\\u0434\\u043d\\u044f\\u044f';pt.style.color='#f5d36c';}"
            + "else{pt.textContent='\\u0412\\u044b\\u0441\\u043e\\u043a\\u0430\\u044f';pt.style.color='#9be87a';}"
            + "var nl=document.getElementById('co-nl');"
            + "nl.style.display=(p>=80)?'inline-block':'none';"
            + "}"
            + "syncPowerUi();"
            + "fab.onclick=function(){mod.style.display=mod.style.display==='block'?'none':'block';};"
            + "document.getElementById('co-x').onclick=function(){mod.style.display='none';};"
            + "var mb=mod.querySelectorAll('[data-m]');for(var i=0;i<mb.length;i++)mb[i].onclick=function(){for(var j=0;j<mb.length;j++)mb[j].classList.remove('on');this.classList.add('on');st.mode=this.getAttribute('data-m');st.drawnKey='';};"
            + "var sl=document.getElementById('co-sl');"
            + "sl.oninput=function(){st.power=parseInt(this.value,10);syncPowerUi();};"
            + "sl.onchange=function(){st.power=parseInt(this.value,10);syncPowerUi();st.drawnKey='';toast('\\u0422\\u043e\\u0447\\u043d\\u043e\\u0441\\u0442\\u044c: '+st.power+'%'+(st.power>=80?' (\\u043d\\u0435 \\u043b\\u0435\\u0433\\u0438\\u0442)':''),1400);};"
            + "document.getElementById('co-mr').onclick=function(){st.multi=st.multi?0:1;var v=document.getElementById('co-mv');v.textContent=st.multi?'\\u0412\\u041a\\u041b':'\\u0412\\u042b\\u041a\\u041b';v.style.color=st.multi?'#9be87a':'#ff7676';st.drawnKey='';};"
            + "document.getElementById('co-dr').onclick=function(){st.delay=st.delay?0:1;var v=document.getElementById('co-dv');v.textContent=st.delay?'\\u0412\\u041a\\u041b':'\\u0412\\u042b\\u041a\\u041b';v.style.color=st.delay?'#9be87a':'#ff7676';};"
            + "function brd(){var els=document.querySelectorAll('wc-chess-board,chess-board');var best=null,bestArea=0;for(var i=0;i<els.length;i++){var r=els[i].getBoundingClientRect();var a=r.width*r.height;if(a>bestArea&&r.width>120){bestArea=a;best=els[i];}}return best;}"
            + "function detectBottomSide(b){"
            + "if(!b)return 'b';"
            + "var ps=b.querySelectorAll('.piece');"
            + "var wSum=0,wCnt=0,bSum=0,bCnt=0;"
            + "for(var i=0;i<ps.length;i++){"
            + "var cl=Array.prototype.slice.call(ps[i].classList),side=null;"
            + "for(var k=0;k<cl.length;k++){if(cl[k]==='w'||cl[k]==='b'||/^[wb][prnbqk]$/.test(cl[k])){side=cl[k].charAt(0);break;}}"
            + "if(!side)continue;"
            + "var r=ps[i].getBoundingClientRect();"
            + "if(r.width<=0)continue;"
            + "var cy=r.top+r.height/2;"
            + "if(side==='w'){wSum+=cy;wCnt++;}else{bSum+=cy;bCnt++;}"
            + "}"
            + "if(wCnt>0&&bCnt>0){return (bSum/bCnt)>(wSum/wCnt)?'b':'w';}"
            + "return 'b';"
            + "}"
            + "function getPieceCoords(el,br){"
            + "var cl=Array.prototype.slice.call(el.classList),pc=null,sq=null;"
            + "for(var k=0;k<cl.length;k++){if(/^[wb][prnbqk]$/.test(cl[k]))pc=cl[k];if(/^square-\\d\\d$/.test(cl[k]))sq=cl[k];}"
            + "if(!pc)return null;"
            + "if(sq){var xy=sq.split('-')[1],col=parseInt(xy.charAt(0),10)-1,row=8-parseInt(xy.charAt(1),10);if(row>=0&&row<8&&col>=0&&col<8)return{pc:pc,col:col,row:row};}"
            + "var r=el.getBoundingClientRect();"
            + "if(r.width<=0||br.width<=0||br.height<=0)return null;"
            + "var relX=(r.left+r.width/2-br.left)/br.width;"
            + "var relY=(r.top+r.height/2-br.top)/br.height;"
            + "var cIdx=Math.max(0,Math.min(7,Math.floor(relX*8)));"
            + "var rIdx=Math.max(0,Math.min(7,Math.floor(relY*8)));"
            + "var fl=(detectBottomSide(brd())==='b');"
            + "var col=fl?(7-cIdx):cIdx;"
            + "var row=fl?rIdx:(7-rIdx);"
            + "return{pc:pc,col:col,row:row};"
            + "}"
            + "function parseBoard(){var b=brd();if(!b)return null;var br=b.getBoundingClientRect();if(br.width<=0||br.height<=0)return null;var mySide=detectBottomSide(b);var fl=(mySide==='b');var g=[];for(var r=0;r<8;r++){g[r]=[];for(var c=0;c<8;c++)g[r][c]=null;}var pieces=[];var sqSide={};var ps=b.querySelectorAll('.piece');if(ps.length<2)return null;for(var i=0;i<ps.length;i++){var info=getPieceCoords(ps[i],br);if(!info)continue;var side=info.pc.charAt(0),tp=info.pc.charAt(1);g[info.row][info.col]=side==='w'?tp.toUpperCase():tp.toLowerCase();sqSide[''+(info.col+1)+(8-info.row)]=side;pieces.push({side:side,tp:tp,col:info.col,row:info.row,sq:String.fromCharCode(97+info.col)+(8-info.row)});}var rows=[];for(var r=0;r<8;r++){var e=0,o='';for(var c=0;c<8;c++){if(!g[r][c])e++;else{if(e){o+=e;e=0;}o+=g[r][c];}}if(e)o+=e;rows.push(o);}var mv=document.querySelectorAll('.move-list .node,.move-list-wrapper .node,[data-ply]').length;var trn=(mv%2===1)?'b':'w';var hl=b.querySelectorAll('.highlight');for(var i=0;i<hl.length;i++){var hcl=Array.prototype.slice.call(hl[i].classList);for(var k=0;k<hcl.length;k++){if(/^square-\\d\\d$/.test(hcl[k])){var hxy=hcl[k].split('-')[1];if(sqSide[hxy]){trn=(sqSide[hxy]==='w')?'b':'w';}}}}return{fen:rows.join('/')+' '+trn+' KQkq - 0 1',trn:trn,mySide:mySide,fl:fl,pieces:pieces,g:g};}"
            + "function isFriendly(g,r,c,side){if(r<0||r>7||c<0||c>7)return true;var ch=g[r][c];if(!ch)return false;var isW=(ch===ch.toUpperCase());return side==='w'?isW:!isW;}"
            + "function fallbackMoves(info){var side=info.mySide,g=info.g,list=[];var own=info.pieces.filter(function(p){return p.side===side;});for(var i=0;i<own.length&&list.length<4;i++){var p=own[i];var fromSq=String.fromCharCode(97+p.col)+(8-p.row);if(p.tp==='p'){var dir=(side==='w')?-1:1;var nr=p.row+dir;if(nr>=0&&nr<8&&!g[nr][p.col]){list.push(fromSq+String.fromCharCode(97+p.col)+(8-nr));var startRow=(side==='w')?6:1;var nr2=p.row+dir*2;if(p.row===startRow&&nr2>=0&&nr2<8&&!g[nr2][p.col]){list.push(fromSq+String.fromCharCode(97+p.col)+(8-nr2));}}var caps=[-1,1];for(var cIdx=0;cIdx<2;cIdx++){var nc=p.col+caps[cIdx];if(nr>=0&&nr<8&&nc>=0&&nc<8&&g[nr][nc]&&!isFriendly(g,nr,nc,side)){list.push(fromSq+String.fromCharCode(97+nc)+(8-nr));}}}else if(p.tp==='n'){var d=[[-2,-1],[-2,1],[-1,-2],[-1,2],[1,-2],[1,2],[2,-1],[2,1]];for(var k=0;k<d.length&&list.length<4;k++){var nr=p.row+d[k][0],nc=p.col+d[k][1];if(!isFriendly(g,nr,nc,side))list.push(fromSq+String.fromCharCode(97+nc)+(8-nr));}}else{var dirs=[[1,0],[-1,0],[0,1],[0,-1],[1,1],[1,-1],[-1,1],[-1,-1]];for(var k=0;k<dirs.length&&list.length<4;k++){for(var step=1;step<=7;step++){var nr=p.row+dirs[k][0]*step,nc=p.col+dirs[k][1]*step;if(nr<0||nr>7||nc<0||nc>7)break;if(isFriendly(g,nr,nc,side))break;list.push(fromSq+String.fromCharCode(97+nc)+(8-nr));if(g[nr][nc])break;if(list.length>=4)break;}}}}return list.length?list:[];}"
            + "function clr(){var e=document.querySelectorAll('.co-s,#co-v');for(var i=0;i<e.length;i++)e[i].remove();}"
            + "function sqToPct(sq,fl){var f=sq.charCodeAt(0)-97,r=parseInt(sq.charAt(1),10)-1;var colIdx=fl?(7-f):f;var rowIdx=fl?r:(7-r);return{left:colIdx*12.5,top:rowIdx*12.5,cx:colIdx*12.5+6.25,cy:rowIdx*12.5+6.25};}"
            + "function draw(list,fl){clr();var b=brd();if(!b||!list.length)return;if(getComputedStyle(b).position==='static'){b.style.position='relative';}var pal=[{bg:'rgba(129,182,76,0.58)',bd:'#9be87a',st:'#81b64c',w:3.2,a:0.96},{bg:'rgba(85,165,220,0.40)',bd:'#7ec8f8',st:'#7ec8f8',w:2.2,a:0.75},{bg:'rgba(235,190,60,0.36)',bd:'#f5d36c',st:'#f5d36c',w:1.8,a:0.65}];var svg=null;if(st.mode==='arrows'){svg=document.createElementNS('http://www.w3.org/2000/svg','svg');svg.id='co-v';svg.setAttribute('viewBox','0 0 100 100');b.appendChild(svg);}var lim=st.multi?Math.min(list.length,3):1;for(var i=0;i<lim;i++){var u=list[i];if(!u||u.length<4)continue;var c=pal[i]||pal[2],s1=u.slice(0,2),s2=u.slice(2,4);if(!/^[a-h][1-8]$/.test(s1)||!/^[a-h][1-8]$/.test(s2))continue;if(st.mode==='squares'){var two=[s1,s2];for(var k=0;k<2;k++){var p=sqToPct(two[k],fl),d=document.createElement('div');d.className='co-s';d.style.left=p.left+'%';d.style.top=p.top+'%';d.style.background=c.bg;d.style.border='2.5px solid '+c.bd;b.appendChild(d);}}else if(svg){var p1=sqToPct(s1,fl),p2=sqToPct(s2,fl);var ln=document.createElementNS('http://www.w3.org/2000/svg','line');ln.setAttribute('x1',p1.cx);ln.setAttribute('y1',p1.cy);ln.setAttribute('x2',p2.cx);ln.setAttribute('y2',p2.cy);ln.setAttribute('stroke',c.st);ln.setAttribute('stroke-width',c.w);ln.setAttribute('stroke-opacity',c.a);ln.setAttribute('stroke-linecap','round');svg.appendChild(ln);var dot=document.createElementNS('http://www.w3.org/2000/svg','circle');dot.setAttribute('cx',p2.cx);dot.setAttribute('cy',p2.cy);dot.setAttribute('r',3.8);dot.setAttribute('fill',c.st);dot.setAttribute('fill-opacity',c.a);svg.appendChild(dot);}}}"
            + "function renderResult(cands,ev,fl,key){if(!cands||!cands.length)return;var best=cands[0],m=best;var altChance=(st.power>=92)?0.05:Math.min(0.88,Math.max(0.08,(100-st.power)/100));if(cands.length>1&&Math.random()<altChance){var idx=1+Math.floor(Math.random()*(cands.length-1));m=cands[Math.min(cands.length-1,idx)];}var list=[m];for(var i=0;i<cands.length&&list.length<3;i++){if(list.indexOf(cands[i])===-1)list.push(cands[i]);}var tag=(st.power>=80)?' [\\u043d\\u0435 \\u043b\\u0435\\u0433\\u0438\\u0442]':'';var go=function(){draw(list,fl);st.drawnKey=key;toast('\\u0425\\u043e\\u0434: '+m+ev+tag,1800);};if(st.delay){var sec=Math.floor(Math.random()*2)+1;toast('\\u0427\\u0435\\u0440\\u0435\\u0437 '+sec+' \\u0441\\u0435\\u043a.'+tag,0);setTimeout(go,sec*1000);}else{go();}}"
            + "function ask(info,key){if(st.busy)return;st.busy=1;var done=false;var fb=fallbackMoves(info);var depth=Math.max(4,Math.min(16,Math.round(4+(st.power/100)*12)));var guard=setTimeout(function(){if(!done){done=true;st.busy=0;renderResult(fb,'',info.fl,key);}},2600);fetch('https://stockfish.online/api/s/v2.php?fen='+encodeURIComponent(info.fen)+'&depth='+depth).then(function(r){return r.json();}).then(function(d){if(done)return;done=true;clearTimeout(guard);if(d&&d.success&&d.bestmove){var best=d.bestmove.split(' ')[1],cands=[best];if(typeof d.continuation==='string'){var tk=d.continuation.trim().split(/\\s+/);for(var i=0;i<tk.length;i++){var t=tk[i];if(/^[a-h][1-8][a-h][1-8][qrbn]?$/i.test(t)&&cands.indexOf(t)===-1&&cands.length<4)cands.push(t);}}var ev=(typeof d.evaluation==='number')?(' ('+(d.evaluation>0?'+':'')+d.evaluation+')'):'';renderResult(cands,ev,info.fl,key);}else{renderResult(fb,'',info.fl,key);}}).catch(function(){if(!done){done=true;clearTimeout(guard);renderResult(fb,'',info.fl,key);}}).finally(function(){st.busy=0;});}"
            + "setInterval(function(){var info=parseBoard();if(!info)return;if(info.trn!==info.mySide)return;var key=info.fen+'|'+st.mode+'|'+st.power+'|'+st.multi;if(key!==st.drawnKey){ask(info,key);}},650);"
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
