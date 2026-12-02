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
function renderSessions(sessions){
 const target=$('#movie-sessions');
 if(!Array.isArray(sessions)||!sessions.length){showState(target,'Não há sessões cadastradas para este filme no momento.');return;}
 target.className='sessions-grid';
 target.innerHTML=sessions.map(session=>{
  const date=session.data||session.dataSessao||session.date||'Data a confirmar';
  const time=session.horario||session.hora||session.time||'Horário a confirmar';
  const room=session.salaNome||session.sala||session.room||'Sala a confirmar';
  const roomType=session.tipoSala||session.categoriaSala||session.roomType||'Tradicional';
  const format=session.formato||session.tipoFormato||'2D';
  const price=Number(session.preco??session.valorIngresso);
  const priceText=Number.isFinite(price)&&price>=0?new Intl.NumberFormat('pt-BR',{style:'currency',currency:'BRL'}).format(price):'';
  const id=session.id||session.sessaoId;
  const link=id?'<a class="button button-primary session-select" href="assentos.html?movie='+encodeURIComponent(new URLSearchParams(location.search).get('id')||'')+'&session='+encodeURIComponent(id)+'">Escolher <span>→</span></a>':'<span class="muted small">Agendamento indisponível</span>';
  return '<article class="session-card"><div class="session-date">'+escapeHTML(date)+'</div><strong class="session-time">'+escapeHTML(time)+'</strong><div class="session-tags"><span>'+escapeHTML(room)+'</span><span>'+escapeHTML(roomType)+'</span><span>'+escapeHTML(format)+'</span></div><div class="session-card-bottom"><strong>'+escapeHTML(priceText||'Preço a confirmar')+'</strong>'+link+'</div></article>';
 }).join('');
}
async function load(){
 const state=$('#movie-details-state'),id=new URLSearchParams(location.search).get('id');
 if(!id){showState(state,'Não foi informado qual filme deve ser exibido.','error');return;}
 try{
  const film=await apiGet('/api/filmes/'+encodeURIComponent(id));renderMovie(film);
  const target=$('#movie-sessions');
  try{renderSessions(await apiGet('/api/sessoes?filmeId='+encodeURIComponent(id)));}
  catch(error){if([401,403,404].includes(error.status))showState(target,'A API atual ainda não disponibiliza uma consulta pública de sessões para este filme. Os detalhes estão conectados e funcionando; a programação será exibida assim que o módulo de sessões for implementado no backend.');else showState(target,'Não foi possível consultar as sessões: '+error.message,'error');}
 }catch(error){showState(state,'Não foi possível carregar este filme: '+error.message,'error');}
}
document.addEventListener('DOMContentLoaded',load);
})();