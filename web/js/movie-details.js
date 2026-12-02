(() => {
'use strict';
const API_BASE_URL=(window.CINETICKETS_API_URL||'https://cinetickets-api-eqww.onrender.com').replace(/\\/+$/,'');
const $=s=>document.querySelector(s);
const escapeHTML=v=>String(v??'').replace(/[&<>"']/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
async function apiGet(path){
 let response;
 try{response=await fetch(API_BASE_URL+path,{headers:{Accept:'application/json'},credentials:'omit',mode:'cors'});}
 catch{throw new Error('Não foi possível conectar à API. Verifique a disponibilidade do servidor e a configuração de CORS.');}
 if(!response.ok){let message='';try{const body=await response.json();message=body.message||body.detail||body.mensagem||'';}catch{}const error=new Error(message||'A API respondeu com HTTP '+response.status+'.');error.status=response.status;throw error;}
 return response.status===204?null:response.json();
}
function showState(element,message,kind='info'){element.className='sessions-state'+(kind==='error'?' is-error':'');element.textContent=message;}
function renderMovie(film){
 $('#details-title').textContent=film.titulo||'Filme sem título';
 $('#details-meta').textContent=[film.genero,film.duracaoMinutos?film.duracaoMinutos+' min':null,film.classificacaoIndicativa].filter(Boolean).join(' · ');
 $('#details-synopsis').textContent=film.sinopse||'A sinopse deste filme ainda não foi cadastrada.';
 $('#details-genre').textContent=film.genero||'Não informado';
 $('#details-duration').textContent=film.duracaoMinutos?film.duracaoMinutos+' minutos':'Não informada';
 $('#details-rating').textContent=film.classificacaoIndicativa||'Não informada';
 const poster=$('#details-poster');
 if(film.cartazUrl){poster.src=API_BASE_URL+film.cartazUrl;poster.alt='Cartaz de '+(film.titulo||'filme');poster.hidden=false;}
 else{poster.hidden=true;poster.parentElement.classList.add('no-poster');poster.parentElement.textContent='CINE';}
 if(film.bannerUrl){const backdrop=$('#details-backdrop');backdrop.style.backgroundImage='linear-gradient(90deg,rgba(7,17,31,.98),rgba(7,17,31,.76)),url("'+API_BASE_URL+film.bannerUrl.replace(/["\\\\]/g,'')+'")';backdrop.classList.add('has-image');}
 $('#movie-details-state').hidden=true;$('#movie-details').hidden=false;
}
function renderSessions(movieId){
 const target=$('#movie-sessions');
 const demoSessions=[
  {day:'Hoje · Sessão demonstrativa',time:'14:00',room:'Sala 01',roomType:'Tradicional',format:'2D'},
  {day:'Hoje · Sessão demonstrativa',time:'16:30',room:'Sala 02',roomType:'VIP',format:'3D'},
  {day:'Hoje · Sessão demonstrativa',time:'19:00',room:'Sala 01',roomType:'Premium',format:'2D'},
  {day:'Hoje · Sessão demonstrativa',time:'21:30',room:'Sala 03',roomType:'VIP',format:'4D'}
 ];
 target.className='sessions-grid';
 target.innerHTML=demoSessions.map(session=>'<article class="session-card"><div class="session-date">'+escapeHTML(session.day)+'</div><strong class="session-time">'+escapeHTML(session.time)+'</strong><div class="session-tags"><span>'+escapeHTML(session.room)+'</span><span>'+escapeHTML(session.roomType)+'</span><span>'+escapeHTML(session.format)+'</span></div><div class="session-card-bottom"><span class="demo-session-note">Exemplo de horário</span><a class="button button-primary session-select" href="assentos.html?movie='+encodeURIComponent(movieId)+'">Escolher <span>→</span></a></div></article>').join('');
}
async function load(){
 const state=$('#movie-details-state'),id=new URLSearchParams(location.search).get('id');
 if(!id){showState(state,'Não foi informado qual filme deve ser exibido.','error');return;}
 try{
  const film=await apiGet('/api/filmes/'+encodeURIComponent(id));renderMovie(film);
  renderSessions(id);
 }catch(error){showState(state,'Não foi possível carregar este filme: '+error.message,'error');}
}
document.addEventListener('DOMContentLoaded',load);
})();
